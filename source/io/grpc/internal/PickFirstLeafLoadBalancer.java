package io.grpc.internal;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.UnmodifiableIterator;
import com.google.errorprone.annotations.CheckReturnValue;
import io.grpc.Attributes;
import io.grpc.ConnectivityState;
import io.grpc.ConnectivityStateInfo;
import io.grpc.EquivalentAddressGroup;
import io.grpc.InternalEquivalentAddressGroup;
import io.grpc.LoadBalancer;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class PickFirstLeafLoadBalancer extends LoadBalancer {
    static final int CONNECTION_DELAY_INTERVAL_MS = 250;
    private static final Logger log = Logger.getLogger(PickFirstLeafLoadBalancer.class.getName());
    static boolean weightedShuffling = GrpcUtil.getFlag("GRPC_EXPERIMENTAL_PF_WEIGHTED_SHUFFLING", true);
    private final Index addressIndex;
    private final BackoffPolicy.Provider bkoffPolProvider;
    private ConnectivityState concludedState;
    private final boolean enableHappyEyeballs;
    private boolean firstPass;
    private final LoadBalancer.Helper helper;
    private boolean notAPetiolePolicy;
    private int numTf;
    private ConnectivityState rawConnectivityState;
    private BackoffPolicy reconnectPolicy;

    @Nullable
    private SynchronizationContext.ScheduledHandle reconnectTask;

    @Nullable
    private SynchronizationContext.ScheduledHandle scheduleConnectionTask;
    private final boolean serializingRetries;
    private final Map<SocketAddress, SubchannelData> subchannels;

    PickFirstLeafLoadBalancer(LoadBalancer.Helper helper) {
        boolean z = !isSerializingRetries() && PickFirstLoadBalancerProvider.isEnabledHappyEyeballs();
        this.enableHappyEyeballs = z;
        this.subchannels = new HashMap();
        this.addressIndex = new Index(ImmutableList.of(), z);
        this.numTf = 0;
        this.firstPass = true;
        this.scheduleConnectionTask = null;
        this.rawConnectivityState = ConnectivityState.IDLE;
        this.concludedState = ConnectivityState.IDLE;
        this.notAPetiolePolicy = true;
        this.bkoffPolProvider = new ExponentialBackoffPolicy.Provider();
        this.reconnectTask = null;
        this.serializingRetries = isSerializingRetries();
        this.helper = (LoadBalancer.Helper) Preconditions.checkNotNull(helper, "helper");
    }

    static boolean isSerializingRetries() {
        return GrpcUtil.getFlag("GRPC_SERIALIZE_RETRIES", false);
    }

    @Override // io.grpc.LoadBalancer
    public Status acceptResolvedAddresses(LoadBalancer.ResolvedAddresses resolvedAddresses) {
        if (this.rawConnectivityState == ConnectivityState.SHUTDOWN) {
            return Status.FAILED_PRECONDITION.withDescription("Already shut down");
        }
        Boolean bool = (Boolean) resolvedAddresses.getAttributes().get(IS_PETIOLE_POLICY);
        this.notAPetiolePolicy = bool == null || !bool.booleanValue();
        List<EquivalentAddressGroup> addresses = resolvedAddresses.getAddresses();
        if (addresses.isEmpty()) {
            Status statusWithDescription = Status.UNAVAILABLE.withDescription("NameResolver returned no usable address. addrs=" + resolvedAddresses.getAddresses() + ", attrs=" + resolvedAddresses.getAttributes());
            handleNameResolutionError(statusWithDescription);
            return statusWithDescription;
        }
        Iterator<EquivalentAddressGroup> it = addresses.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                Status statusWithDescription2 = Status.UNAVAILABLE.withDescription("NameResolver returned address list with null endpoint. addrs=" + resolvedAddresses.getAddresses() + ", attrs=" + resolvedAddresses.getAttributes());
                handleNameResolutionError(statusWithDescription2);
                return statusWithDescription2;
            }
        }
        this.firstPass = true;
        List<EquivalentAddressGroup> listDeDupAddresses = deDupAddresses(addresses);
        if (resolvedAddresses.getLoadBalancingPolicyConfig() instanceof PickFirstLeafLoadBalancerConfig) {
            PickFirstLeafLoadBalancerConfig pickFirstLeafLoadBalancerConfig = (PickFirstLeafLoadBalancerConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
            if (pickFirstLeafLoadBalancerConfig.shuffleAddressList != null && pickFirstLeafLoadBalancerConfig.shuffleAddressList.booleanValue()) {
                listDeDupAddresses = shuffle(listDeDupAddresses, pickFirstLeafLoadBalancerConfig.randomSeed != null ? new Random(pickFirstLeafLoadBalancerConfig.randomSeed.longValue()) : new Random());
            }
        }
        ImmutableList<EquivalentAddressGroup> immutableListCopyOf = ImmutableList.copyOf((Collection) listDeDupAddresses);
        if (this.rawConnectivityState == ConnectivityState.READY || (this.rawConnectivityState == ConnectivityState.CONNECTING && (!this.enableHappyEyeballs || this.addressIndex.isValid()))) {
            SocketAddress currentAddress = this.addressIndex.getCurrentAddress();
            this.addressIndex.updateGroups(immutableListCopyOf);
            if (this.addressIndex.seekTo(currentAddress)) {
                this.subchannels.get(currentAddress).getSubchannel().updateAddresses(this.addressIndex.getCurrentEagAsList());
                shutdownRemovedAddresses(immutableListCopyOf);
                return Status.OK;
            }
        } else {
            this.addressIndex.updateGroups(immutableListCopyOf);
        }
        if (shutdownRemovedAddresses(immutableListCopyOf)) {
            this.rawConnectivityState = ConnectivityState.CONNECTING;
            updateBalancingState(ConnectivityState.CONNECTING, new LoadBalancer.FixedResultPicker(LoadBalancer.PickResult.withNoResult("connecting", "pick_first: address list updated")));
        }
        if (this.rawConnectivityState == ConnectivityState.READY) {
            this.rawConnectivityState = ConnectivityState.IDLE;
            updateBalancingState(ConnectivityState.IDLE, new RequestConnectionPicker(this));
        } else if (this.rawConnectivityState == ConnectivityState.CONNECTING || this.rawConnectivityState == ConnectivityState.TRANSIENT_FAILURE) {
            cancelScheduleTask();
            requestConnection();
        }
        return Status.OK;
    }

    private boolean shutdownRemovedAddresses(ImmutableList<EquivalentAddressGroup> immutableList) {
        HashSet<SocketAddress> hashSet = new HashSet(this.subchannels.keySet());
        HashSet hashSet2 = new HashSet();
        UnmodifiableIterator<EquivalentAddressGroup> it = immutableList.iterator();
        while (it.hasNext()) {
            hashSet2.addAll(it.next().getAddresses());
        }
        for (SocketAddress socketAddress : hashSet) {
            if (!hashSet2.contains(socketAddress)) {
                this.subchannels.remove(socketAddress).getSubchannel().shutdown();
            }
        }
        return hashSet.isEmpty();
    }

    private static List<EquivalentAddressGroup> deDupAddresses(List<EquivalentAddressGroup> list) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (EquivalentAddressGroup equivalentAddressGroup : list) {
            ArrayList arrayList2 = new ArrayList();
            for (SocketAddress socketAddress : equivalentAddressGroup.getAddresses()) {
                if (hashSet.add(socketAddress)) {
                    arrayList2.add(socketAddress);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new EquivalentAddressGroup(arrayList2, equivalentAddressGroup.getAttributes()));
            }
        }
        return arrayList;
    }

    @CheckReturnValue
    static List<EquivalentAddressGroup> shuffle(List<EquivalentAddressGroup> list, Random random) {
        if (weightedShuffling) {
            ArrayList arrayList = new ArrayList(list.size());
            for (EquivalentAddressGroup equivalentAddressGroup : list) {
                arrayList.add(new WeightEntry(equivalentAddressGroup, eagToWeight(equivalentAddressGroup, random)));
            }
            Collections.sort(arrayList, Collections.reverseOrder());
            return Lists.transform(arrayList, new Function() { // from class: io.grpc.internal.PickFirstLeafLoadBalancer$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return ((PickFirstLeafLoadBalancer.WeightEntry) obj).eag;
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(list);
        Collections.shuffle(arrayList2, random);
        return arrayList2;
    }

    private static double eagToWeight(EquivalentAddressGroup equivalentAddressGroup, Random random) {
        Long l = (Long) equivalentAddressGroup.getAttributes().get(InternalEquivalentAddressGroup.ATTR_WEIGHT);
        if (l == null) {
            l = 1L;
        }
        return Math.pow(random.nextDouble(), 1.0d / l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class WeightEntry implements Comparable<WeightEntry> {
        final EquivalentAddressGroup eag;
        final double weight;

        public WeightEntry(EquivalentAddressGroup equivalentAddressGroup, double d) {
            this.eag = equivalentAddressGroup;
            this.weight = d;
        }

        @Override // java.lang.Comparable
        public int compareTo(WeightEntry weightEntry) {
            return Double.compare(this.weight, weightEntry.weight);
        }
    }

    @Override // io.grpc.LoadBalancer
    public void handleNameResolutionError(Status status) {
        if (this.rawConnectivityState == ConnectivityState.SHUTDOWN) {
            return;
        }
        Iterator<SubchannelData> it = this.subchannels.values().iterator();
        while (it.hasNext()) {
            it.next().getSubchannel().shutdown();
        }
        this.subchannels.clear();
        this.addressIndex.updateGroups(ImmutableList.of());
        this.rawConnectivityState = ConnectivityState.TRANSIENT_FAILURE;
        updateBalancingState(ConnectivityState.TRANSIENT_FAILURE, new LoadBalancer.FixedResultPicker(LoadBalancer.PickResult.withError(status)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: processSubchannelState, reason: merged with bridge method [inline-methods] */
    public void m9217x454d4b2e(SubchannelData subchannelData, ConnectivityStateInfo connectivityStateInfo) {
        ConnectivityState state = connectivityStateInfo.getState();
        if (subchannelData == this.subchannels.get(getAddress(subchannelData.subchannel)) && state != ConnectivityState.SHUTDOWN) {
            if (state == ConnectivityState.IDLE && subchannelData.state == ConnectivityState.READY) {
                this.helper.refreshNameResolution();
            }
            subchannelData.updateState(state);
            if (this.rawConnectivityState == ConnectivityState.TRANSIENT_FAILURE || this.concludedState == ConnectivityState.TRANSIENT_FAILURE) {
                if (state == ConnectivityState.CONNECTING) {
                    return;
                }
                if (state == ConnectivityState.IDLE) {
                    requestConnection();
                    return;
                }
            }
            int i = AnonymousClass1.$SwitchMap$io$grpc$ConnectivityState[state.ordinal()];
            if (i == 1) {
                this.addressIndex.reset();
                this.rawConnectivityState = ConnectivityState.IDLE;
                updateBalancingState(ConnectivityState.IDLE, new RequestConnectionPicker(this));
                return;
            }
            if (i == 2) {
                this.rawConnectivityState = ConnectivityState.CONNECTING;
                if ((!this.enableHappyEyeballs && !this.addressIndex.isValid()) || (this.addressIndex.isValid() && !this.subchannels.containsKey(this.addressIndex.getCurrentAddress()))) {
                    this.addressIndex.seekTo(getAddress(subchannelData.subchannel));
                }
                updateBalancingState(ConnectivityState.CONNECTING, new LoadBalancer.FixedResultPicker(LoadBalancer.PickResult.withNoResult("connecting", "pick_first: attempting to connect")));
                return;
            }
            if (i == 3) {
                shutdownRemaining(subchannelData);
                this.addressIndex.seekTo(getAddress(subchannelData.subchannel));
                this.rawConnectivityState = ConnectivityState.READY;
                updateHealthCheckedState(subchannelData);
                return;
            }
            if (i == 4) {
                if (this.addressIndex.isValid() && this.subchannels.get(this.addressIndex.getCurrentAddress()) == subchannelData) {
                    if (this.addressIndex.increment()) {
                        cancelScheduleTask();
                        requestConnection();
                    } else if (this.subchannels.size() >= this.addressIndex.size()) {
                        scheduleBackoff();
                    } else {
                        this.addressIndex.reset();
                        requestConnection();
                    }
                }
                if (isPassComplete()) {
                    this.rawConnectivityState = ConnectivityState.TRANSIENT_FAILURE;
                    updateBalancingState(ConnectivityState.TRANSIENT_FAILURE, new LoadBalancer.FixedResultPicker(LoadBalancer.PickResult.withError(connectivityStateInfo.getStatus())));
                    int i2 = this.numTf + 1;
                    this.numTf = i2;
                    if (i2 >= this.addressIndex.size() || this.firstPass) {
                        this.firstPass = false;
                        this.numTf = 0;
                        this.helper.refreshNameResolution();
                        return;
                    }
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Unsupported state:" + state);
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.PickFirstLeafLoadBalancer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$grpc$ConnectivityState;

        static {
            int[] iArr = new int[ConnectivityState.values().length];
            $SwitchMap$io$grpc$ConnectivityState = iArr;
            try {
                iArr[ConnectivityState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$grpc$ConnectivityState[ConnectivityState.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$grpc$ConnectivityState[ConnectivityState.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$grpc$ConnectivityState[ConnectivityState.TRANSIENT_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void scheduleBackoff() {
        if (this.serializingRetries && this.reconnectTask == null) {
            if (this.reconnectPolicy == null) {
                this.reconnectPolicy = this.bkoffPolProvider.get();
            }
            this.reconnectTask = this.helper.getSynchronizationContext().schedule(new Runnable() { // from class: io.grpc.internal.PickFirstLeafLoadBalancer.1EndOfCurrentBackoff
                @Override // java.lang.Runnable
                public void run() {
                    PickFirstLeafLoadBalancer.this.reconnectTask = null;
                    PickFirstLeafLoadBalancer.this.addressIndex.reset();
                    PickFirstLeafLoadBalancer.this.requestConnection();
                }
            }, this.reconnectPolicy.nextBackoffNanos(), TimeUnit.NANOSECONDS, this.helper.getScheduledExecutorService());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHealthCheckedState(SubchannelData subchannelData) {
        if (subchannelData.state != ConnectivityState.READY) {
            return;
        }
        if (this.notAPetiolePolicy || subchannelData.getHealthState() == ConnectivityState.READY) {
            updateBalancingState(ConnectivityState.READY, new LoadBalancer.FixedResultPicker(LoadBalancer.PickResult.withSubchannel(subchannelData.subchannel)));
        } else if (subchannelData.getHealthState() == ConnectivityState.TRANSIENT_FAILURE) {
            updateBalancingState(ConnectivityState.TRANSIENT_FAILURE, new LoadBalancer.FixedResultPicker(LoadBalancer.PickResult.withError(subchannelData.healthStateInfo.getStatus())));
        } else if (this.concludedState != ConnectivityState.TRANSIENT_FAILURE) {
            updateBalancingState(subchannelData.getHealthState(), new LoadBalancer.FixedResultPicker(LoadBalancer.PickResult.withNoResult("connecting", "health check state: " + subchannelData.getHealthState())));
        }
    }

    private void updateBalancingState(ConnectivityState connectivityState, LoadBalancer.SubchannelPicker subchannelPicker) {
        if (connectivityState == this.concludedState && (connectivityState == ConnectivityState.IDLE || connectivityState == ConnectivityState.CONNECTING)) {
            return;
        }
        this.concludedState = connectivityState;
        this.helper.updateBalancingState(connectivityState, subchannelPicker);
    }

    @Override // io.grpc.LoadBalancer
    public void shutdown() {
        log.log(Level.FINE, "Shutting down, currently have {} subchannels created", Integer.valueOf(this.subchannels.size()));
        this.rawConnectivityState = ConnectivityState.SHUTDOWN;
        this.concludedState = ConnectivityState.SHUTDOWN;
        cancelScheduleTask();
        SynchronizationContext.ScheduledHandle scheduledHandle = this.reconnectTask;
        if (scheduledHandle != null) {
            scheduledHandle.cancel();
            this.reconnectTask = null;
        }
        this.reconnectPolicy = null;
        Iterator<SubchannelData> it = this.subchannels.values().iterator();
        while (it.hasNext()) {
            it.next().getSubchannel().shutdown();
        }
        this.subchannels.clear();
    }

    private void shutdownRemaining(SubchannelData subchannelData) {
        SynchronizationContext.ScheduledHandle scheduledHandle = this.reconnectTask;
        if (scheduledHandle != null) {
            scheduledHandle.cancel();
            this.reconnectTask = null;
        }
        this.reconnectPolicy = null;
        cancelScheduleTask();
        for (SubchannelData subchannelData2 : this.subchannels.values()) {
            if (!subchannelData2.getSubchannel().equals(subchannelData.subchannel)) {
                subchannelData2.getSubchannel().shutdown();
            }
        }
        this.subchannels.clear();
        subchannelData.updateState(ConnectivityState.READY);
        this.subchannels.put(getAddress(subchannelData.subchannel), subchannelData);
    }

    @Override // io.grpc.LoadBalancer
    public void requestConnection() {
        if (this.addressIndex.isValid() && this.rawConnectivityState != ConnectivityState.SHUTDOWN && this.reconnectTask == null) {
            SocketAddress currentAddress = this.addressIndex.getCurrentAddress();
            SubchannelData subchannelDataCreateNewSubchannel = this.subchannels.get(currentAddress);
            if (subchannelDataCreateNewSubchannel == null) {
                subchannelDataCreateNewSubchannel = createNewSubchannel(currentAddress, this.addressIndex.getCurrentEagAttributes());
            }
            int i = AnonymousClass1.$SwitchMap$io$grpc$ConnectivityState[subchannelDataCreateNewSubchannel.getState().ordinal()];
            if (i == 1) {
                subchannelDataCreateNewSubchannel.subchannel.requestConnection();
                subchannelDataCreateNewSubchannel.updateState(ConnectivityState.CONNECTING);
                scheduleNextConnection();
                return;
            }
            if (i == 2) {
                scheduleNextConnection();
                return;
            }
            if (i != 4) {
                return;
            }
            boolean z = this.serializingRetries;
            Index index = this.addressIndex;
            if (!z) {
                index.increment();
                requestConnection();
            } else if (!index.isValid()) {
                scheduleBackoff();
            } else {
                subchannelDataCreateNewSubchannel.subchannel.requestConnection();
                subchannelDataCreateNewSubchannel.updateState(ConnectivityState.CONNECTING);
            }
        }
    }

    private void scheduleNextConnection() {
        if (this.enableHappyEyeballs) {
            SynchronizationContext.ScheduledHandle scheduledHandle = this.scheduleConnectionTask;
            if (scheduledHandle == null || !scheduledHandle.isPending()) {
                this.scheduleConnectionTask = this.helper.getSynchronizationContext().schedule(new Runnable() { // from class: io.grpc.internal.PickFirstLeafLoadBalancer.1StartNextConnection
                    @Override // java.lang.Runnable
                    public void run() {
                        PickFirstLeafLoadBalancer.this.scheduleConnectionTask = null;
                        if (PickFirstLeafLoadBalancer.this.addressIndex.increment()) {
                            PickFirstLeafLoadBalancer.this.requestConnection();
                        }
                    }
                }, 250L, TimeUnit.MILLISECONDS, this.helper.getScheduledExecutorService());
            }
        }
    }

    private void cancelScheduleTask() {
        SynchronizationContext.ScheduledHandle scheduledHandle = this.scheduleConnectionTask;
        if (scheduledHandle != null) {
            scheduledHandle.cancel();
            this.scheduleConnectionTask = null;
        }
    }

    private SubchannelData createNewSubchannel(SocketAddress socketAddress, Attributes attributes) {
        HealthListener healthListener = new HealthListener(this, null);
        LoadBalancer.Subchannel subchannelCreateSubchannel = this.helper.createSubchannel(LoadBalancer.CreateSubchannelArgs.newBuilder().setAddresses(Lists.newArrayList(new EquivalentAddressGroup(socketAddress, attributes))).addOption(HEALTH_CONSUMER_LISTENER_ARG_KEY, healthListener).addOption(LoadBalancer.DISABLE_SUBCHANNEL_RECONNECT_KEY, Boolean.valueOf(this.serializingRetries)).build());
        if (subchannelCreateSubchannel == null) {
            log.warning("Was not able to create subchannel for " + socketAddress);
            throw new IllegalStateException("Can't create subchannel");
        }
        final SubchannelData subchannelData = new SubchannelData(subchannelCreateSubchannel, ConnectivityState.IDLE);
        healthListener.subchannelData = subchannelData;
        this.subchannels.put(socketAddress, subchannelData);
        Attributes attributes2 = subchannelCreateSubchannel.getAttributes();
        if (this.notAPetiolePolicy || attributes2.get(LoadBalancer.HAS_HEALTH_PRODUCER_LISTENER_KEY) == null) {
            subchannelData.healthStateInfo = ConnectivityStateInfo.forNonError(ConnectivityState.READY);
        }
        subchannelCreateSubchannel.start(new LoadBalancer.SubchannelStateListener() { // from class: io.grpc.internal.PickFirstLeafLoadBalancer$$ExternalSyntheticLambda0
            @Override // io.grpc.LoadBalancer.SubchannelStateListener
            public final void onSubchannelState(ConnectivityStateInfo connectivityStateInfo) {
                this.f$0.m9217x454d4b2e(subchannelData, connectivityStateInfo);
            }
        });
        return subchannelData;
    }

    private boolean isPassComplete() {
        if (this.subchannels.size() < this.addressIndex.size()) {
            return false;
        }
        Iterator<SubchannelData> it = this.subchannels.values().iterator();
        while (it.hasNext()) {
            if (!it.next().isCompletedConnectivityAttempt()) {
                return false;
            }
        }
        return true;
    }

    private final class HealthListener implements LoadBalancer.SubchannelStateListener {
        private SubchannelData subchannelData;

        private HealthListener() {
        }

        /* synthetic */ HealthListener(PickFirstLeafLoadBalancer pickFirstLeafLoadBalancer, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.grpc.LoadBalancer.SubchannelStateListener
        public void onSubchannelState(ConnectivityStateInfo connectivityStateInfo) {
            if (PickFirstLeafLoadBalancer.this.notAPetiolePolicy) {
                PickFirstLeafLoadBalancer.log.log(Level.WARNING, "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy", new Object[]{connectivityStateInfo, this.subchannelData.subchannel});
                return;
            }
            PickFirstLeafLoadBalancer.log.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{connectivityStateInfo, this.subchannelData.subchannel});
            this.subchannelData.healthStateInfo = connectivityStateInfo;
            if (PickFirstLeafLoadBalancer.this.addressIndex.isValid() && this.subchannelData == PickFirstLeafLoadBalancer.this.subchannels.get(PickFirstLeafLoadBalancer.this.addressIndex.getCurrentAddress())) {
                PickFirstLeafLoadBalancer.this.updateHealthCheckedState(this.subchannelData);
            }
        }
    }

    private SocketAddress getAddress(LoadBalancer.Subchannel subchannel) {
        return subchannel.getAddresses().getAddresses().get(0);
    }

    ConnectivityState getConcludedConnectivityState() {
        return this.concludedState;
    }

    ConnectivityState getRawConnectivityState() {
        return this.rawConnectivityState;
    }

    private final class RequestConnectionPicker extends LoadBalancer.SubchannelPicker {
        private final AtomicBoolean connectionRequested = new AtomicBoolean(false);
        private final PickFirstLeafLoadBalancer pickFirstLeafLoadBalancer;

        RequestConnectionPicker(PickFirstLeafLoadBalancer pickFirstLeafLoadBalancer) {
            this.pickFirstLeafLoadBalancer = (PickFirstLeafLoadBalancer) Preconditions.checkNotNull(pickFirstLeafLoadBalancer, "pickFirstLeafLoadBalancer");
        }

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public LoadBalancer.PickResult pickSubchannel(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            if (this.connectionRequested.compareAndSet(false, true)) {
                SynchronizationContext synchronizationContext = PickFirstLeafLoadBalancer.this.helper.getSynchronizationContext();
                final PickFirstLeafLoadBalancer pickFirstLeafLoadBalancer = this.pickFirstLeafLoadBalancer;
                Objects.requireNonNull(pickFirstLeafLoadBalancer);
                synchronizationContext.execute(new Runnable() { // from class: io.grpc.internal.PickFirstLeafLoadBalancer$RequestConnectionPicker$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        pickFirstLeafLoadBalancer.requestConnection();
                    }
                });
            }
            return LoadBalancer.PickResult.withNoResult("connecting", "pick_first: requesting connection");
        }
    }

    static final class Index {
        private int activeElement = 0;
        private boolean enableHappyEyeballs;
        private List<UnwrappedEag> orderedAddresses;

        Index(List<EquivalentAddressGroup> list, boolean z) {
            this.enableHappyEyeballs = z;
            updateGroups(list);
        }

        public boolean isValid() {
            return this.activeElement < this.orderedAddresses.size();
        }

        public boolean isAtBeginning() {
            return this.activeElement == 0;
        }

        public boolean increment() {
            if (!isValid()) {
                return false;
            }
            this.activeElement++;
            return isValid();
        }

        public void reset() {
            this.activeElement = 0;
        }

        public SocketAddress getCurrentAddress() {
            if (!isValid()) {
                throw new IllegalStateException("Index is past the end of the address group list");
            }
            return this.orderedAddresses.get(this.activeElement).address;
        }

        public Attributes getCurrentEagAttributes() {
            if (!isValid()) {
                throw new IllegalStateException("Index is off the end of the address group list");
            }
            return this.orderedAddresses.get(this.activeElement).attributes;
        }

        public List<EquivalentAddressGroup> getCurrentEagAsList() {
            return Collections.singletonList(getCurrentEag());
        }

        private EquivalentAddressGroup getCurrentEag() {
            if (!isValid()) {
                throw new IllegalStateException("Index is past the end of the address group list");
            }
            return this.orderedAddresses.get(this.activeElement).asEag();
        }

        public void updateGroups(List<EquivalentAddressGroup> list) {
            List<UnwrappedEag> listUpdateGroupsNonHE;
            Preconditions.checkNotNull(list, "newGroups");
            if (this.enableHappyEyeballs) {
                listUpdateGroupsNonHE = updateGroupsHE(list);
            } else {
                listUpdateGroupsNonHE = updateGroupsNonHE(list);
            }
            this.orderedAddresses = listUpdateGroupsNonHE;
            reset();
        }

        public boolean seekTo(SocketAddress socketAddress) {
            Preconditions.checkNotNull(socketAddress, "needle");
            for (int i = 0; i < this.orderedAddresses.size(); i++) {
                if (this.orderedAddresses.get(i).address.equals(socketAddress)) {
                    this.activeElement = i;
                    return true;
                }
            }
            return false;
        }

        public int size() {
            return this.orderedAddresses.size();
        }

        private List<UnwrappedEag> updateGroupsNonHE(List<EquivalentAddressGroup> list) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                EquivalentAddressGroup equivalentAddressGroup = list.get(i);
                for (int i2 = 0; i2 < equivalentAddressGroup.getAddresses().size(); i2++) {
                    arrayList.add(new UnwrappedEag(equivalentAddressGroup.getAttributes(), equivalentAddressGroup.getAddresses().get(i2)));
                }
            }
            return arrayList;
        }

        private List<UnwrappedEag> updateGroupsHE(List<EquivalentAddressGroup> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Boolean bool = null;
            for (int i = 0; i < list.size(); i++) {
                EquivalentAddressGroup equivalentAddressGroup = list.get(i);
                for (int i2 = 0; i2 < equivalentAddressGroup.getAddresses().size(); i2++) {
                    SocketAddress socketAddress = equivalentAddressGroup.getAddresses().get(i2);
                    if ((socketAddress instanceof InetSocketAddress) && (((InetSocketAddress) socketAddress).getAddress() instanceof Inet4Address)) {
                        if (bool == null) {
                            bool = false;
                        }
                        arrayList.add(new UnwrappedEag(equivalentAddressGroup.getAttributes(), socketAddress));
                    } else {
                        if (bool == null) {
                            bool = true;
                        }
                        arrayList2.add(new UnwrappedEag(equivalentAddressGroup.getAttributes(), socketAddress));
                    }
                }
            }
            if (bool != null && bool.booleanValue()) {
                return interleave(arrayList2, arrayList);
            }
            return interleave(arrayList, arrayList2);
        }

        private List<UnwrappedEag> interleave(List<UnwrappedEag> list, List<UnwrappedEag> list2) {
            if (list.isEmpty()) {
                return list2;
            }
            if (list2.isEmpty()) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size() + list2.size());
            for (int i = 0; i < Math.max(list.size(), list2.size()); i++) {
                if (i < list.size()) {
                    arrayList.add(list.get(i));
                }
                if (i < list2.size()) {
                    arrayList.add(list2.get(i));
                }
            }
            return arrayList;
        }

        private static final class UnwrappedEag {
            private final SocketAddress address;
            private final Attributes attributes;

            public UnwrappedEag(Attributes attributes, SocketAddress socketAddress) {
                this.attributes = attributes;
                this.address = socketAddress;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public EquivalentAddressGroup asEag() {
                return new EquivalentAddressGroup(this.address, this.attributes);
            }
        }
    }

    int getIndexLocation() {
        return this.addressIndex.activeElement;
    }

    boolean isIndexValid() {
        return this.addressIndex.isValid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class SubchannelData {
        private boolean completedConnectivityAttempt = false;
        private ConnectivityStateInfo healthStateInfo = ConnectivityStateInfo.forNonError(ConnectivityState.IDLE);
        private ConnectivityState state;
        private final LoadBalancer.Subchannel subchannel;

        public SubchannelData(LoadBalancer.Subchannel subchannel, ConnectivityState connectivityState) {
            this.subchannel = subchannel;
            this.state = connectivityState;
        }

        public LoadBalancer.Subchannel getSubchannel() {
            return this.subchannel;
        }

        public ConnectivityState getState() {
            return this.state;
        }

        public boolean isCompletedConnectivityAttempt() {
            return this.completedConnectivityAttempt;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateState(ConnectivityState connectivityState) {
            this.state = connectivityState;
            if (connectivityState == ConnectivityState.READY || connectivityState == ConnectivityState.TRANSIENT_FAILURE) {
                this.completedConnectivityAttempt = true;
            } else if (connectivityState == ConnectivityState.IDLE) {
                this.completedConnectivityAttempt = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ConnectivityState getHealthState() {
            return this.healthStateInfo.getState();
        }
    }

    public static final class PickFirstLeafLoadBalancerConfig {

        @Nullable
        final Long randomSeed;

        @Nullable
        public final Boolean shuffleAddressList;

        public PickFirstLeafLoadBalancerConfig(@Nullable Boolean bool) {
            this(bool, null);
        }

        PickFirstLeafLoadBalancerConfig(@Nullable Boolean bool, @Nullable Long l) {
            this.shuffleAddressList = bool;
            this.randomSeed = l;
        }
    }
}
