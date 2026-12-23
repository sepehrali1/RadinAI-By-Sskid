package io.grpc.util;

import com.google.common.base.Preconditions;
import com.google.common.base.Ticker;
import com.google.common.collect.ForwardingMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import io.grpc.Attributes;
import io.grpc.ChannelLogger;
import io.grpc.ClientStreamTracer;
import io.grpc.ConnectivityState;
import io.grpc.ConnectivityStateInfo;
import io.grpc.EquivalentAddressGroup;
import io.grpc.LoadBalancer;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: loaded from: classes6.dex */
public final class OutlierDetectionLoadBalancer extends LoadBalancer {
    private static final Attributes.Key<EndpointTracker> ENDPOINT_TRACKER_KEY = Attributes.Key.create("endpointTrackerKey");
    final Map<SocketAddress, EndpointTracker> addressMap = new HashMap();
    private final LoadBalancer.Helper childHelper;
    private SynchronizationContext.ScheduledHandle detectionTimerHandle;
    private Long detectionTimerStartNanos;
    final EndpointTrackerMap endpointTrackerMap;
    private final ChannelLogger logger;
    private final GracefulSwitchLoadBalancer switchLb;
    private final SynchronizationContext syncContext;
    private Ticker ticker;
    private final ScheduledExecutorService timeService;

    public OutlierDetectionLoadBalancer(LoadBalancer.Helper helper, Ticker ticker) {
        ChannelLogger channelLogger = helper.getChannelLogger();
        this.logger = channelLogger;
        ChildHelper childHelper = new ChildHelper((LoadBalancer.Helper) Preconditions.checkNotNull(helper, "helper"));
        this.childHelper = childHelper;
        this.switchLb = new GracefulSwitchLoadBalancer(childHelper);
        this.endpointTrackerMap = new EndpointTrackerMap();
        this.syncContext = (SynchronizationContext) Preconditions.checkNotNull(helper.getSynchronizationContext(), "syncContext");
        this.timeService = (ScheduledExecutorService) Preconditions.checkNotNull(helper.getScheduledExecutorService(), "timeService");
        this.ticker = ticker;
        channelLogger.log(ChannelLogger.ChannelLogLevel.DEBUG, "OutlierDetection lb created.");
    }

    @Override // io.grpc.LoadBalancer
    public Status acceptResolvedAddresses(LoadBalancer.ResolvedAddresses resolvedAddresses) {
        long jMax;
        this.logger.log(ChannelLogger.ChannelLogLevel.DEBUG, "Received resolution result: {0}", resolvedAddresses);
        OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig = (OutlierDetectionLoadBalancerConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        for (EquivalentAddressGroup equivalentAddressGroup : resolvedAddresses.getAddresses()) {
            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf((Collection) equivalentAddressGroup.getAddresses());
            hashSet.add(immutableSetCopyOf);
            for (SocketAddress socketAddress : equivalentAddressGroup.getAddresses()) {
                if (map.containsKey(socketAddress)) {
                    this.logger.log(ChannelLogger.ChannelLogLevel.WARNING, "Unexpected duplicated address {0} belongs to multiple endpoints", socketAddress);
                }
                map.put(socketAddress, immutableSetCopyOf);
            }
        }
        this.endpointTrackerMap.keySet().retainAll(hashSet);
        this.endpointTrackerMap.updateTrackerConfigs(outlierDetectionLoadBalancerConfig);
        this.endpointTrackerMap.putNewTrackers(outlierDetectionLoadBalancerConfig, hashSet);
        this.addressMap.clear();
        for (Map.Entry entry : map.entrySet()) {
            this.addressMap.put((SocketAddress) entry.getKey(), this.endpointTrackerMap.get(entry.getValue()));
        }
        if (outlierDetectionLoadBalancerConfig.outlierDetectionEnabled()) {
            if (this.detectionTimerStartNanos == null) {
                jMax = outlierDetectionLoadBalancerConfig.intervalNanos;
            } else {
                jMax = Math.max(0L, outlierDetectionLoadBalancerConfig.intervalNanos - (this.ticker.read() - this.detectionTimerStartNanos.longValue()));
            }
            long j = jMax;
            SynchronizationContext.ScheduledHandle scheduledHandle = this.detectionTimerHandle;
            if (scheduledHandle != null) {
                scheduledHandle.cancel();
                this.endpointTrackerMap.resetCallCounters();
            }
            this.detectionTimerHandle = this.syncContext.scheduleWithFixedDelay(new DetectionTimer(outlierDetectionLoadBalancerConfig, this.logger), j, outlierDetectionLoadBalancerConfig.intervalNanos, TimeUnit.NANOSECONDS, this.timeService);
        } else {
            SynchronizationContext.ScheduledHandle scheduledHandle2 = this.detectionTimerHandle;
            if (scheduledHandle2 != null) {
                scheduledHandle2.cancel();
                this.detectionTimerStartNanos = null;
                this.endpointTrackerMap.cancelTracking();
            }
        }
        return this.switchLb.acceptResolvedAddresses(resolvedAddresses.toBuilder().setLoadBalancingPolicyConfig(outlierDetectionLoadBalancerConfig.childConfig).build());
    }

    @Override // io.grpc.LoadBalancer
    public void handleNameResolutionError(Status status) {
        this.switchLb.handleNameResolutionError(status);
    }

    @Override // io.grpc.LoadBalancer
    public void shutdown() {
        this.switchLb.shutdown();
    }

    final class DetectionTimer implements Runnable {
        OutlierDetectionLoadBalancerConfig config;
        ChannelLogger logger;

        DetectionTimer(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig, ChannelLogger channelLogger) {
            this.config = outlierDetectionLoadBalancerConfig;
            this.logger = channelLogger;
        }

        @Override // java.lang.Runnable
        public void run() {
            OutlierDetectionLoadBalancer outlierDetectionLoadBalancer = OutlierDetectionLoadBalancer.this;
            outlierDetectionLoadBalancer.detectionTimerStartNanos = Long.valueOf(outlierDetectionLoadBalancer.ticker.read());
            OutlierDetectionLoadBalancer.this.endpointTrackerMap.swapCounters();
            Iterator<OutlierEjectionAlgorithm> it = OutlierEjectionAlgorithm.forConfig(this.config, this.logger).iterator();
            while (it.hasNext()) {
                it.next().ejectOutliers(OutlierDetectionLoadBalancer.this.endpointTrackerMap, OutlierDetectionLoadBalancer.this.detectionTimerStartNanos.longValue());
            }
            OutlierDetectionLoadBalancer.this.endpointTrackerMap.maybeUnejectOutliers(OutlierDetectionLoadBalancer.this.detectionTimerStartNanos.longValue());
        }
    }

    final class ChildHelper extends ForwardingLoadBalancerHelper {
        private LoadBalancer.Helper delegate;

        ChildHelper(LoadBalancer.Helper helper) {
            this.delegate = new HealthProducerHelper(helper);
        }

        @Override // io.grpc.util.ForwardingLoadBalancerHelper
        protected LoadBalancer.Helper delegate() {
            return this.delegate;
        }

        @Override // io.grpc.util.ForwardingLoadBalancerHelper, io.grpc.LoadBalancer.Helper
        public LoadBalancer.Subchannel createSubchannel(LoadBalancer.CreateSubchannelArgs createSubchannelArgs) {
            OutlierDetectionSubchannel outlierDetectionSubchannel = OutlierDetectionLoadBalancer.this.new OutlierDetectionSubchannel(createSubchannelArgs, this.delegate);
            List<EquivalentAddressGroup> addresses = createSubchannelArgs.getAddresses();
            if (OutlierDetectionLoadBalancer.hasSingleAddress(addresses) && OutlierDetectionLoadBalancer.this.addressMap.containsKey(addresses.get(0).getAddresses().get(0))) {
                EndpointTracker endpointTracker = OutlierDetectionLoadBalancer.this.addressMap.get(addresses.get(0).getAddresses().get(0));
                endpointTracker.addSubchannel(outlierDetectionSubchannel);
                if (endpointTracker.ejectionTimeNanos != null) {
                    outlierDetectionSubchannel.eject();
                }
            }
            return outlierDetectionSubchannel;
        }

        @Override // io.grpc.util.ForwardingLoadBalancerHelper, io.grpc.LoadBalancer.Helper
        public void updateBalancingState(ConnectivityState connectivityState, LoadBalancer.SubchannelPicker subchannelPicker) {
            this.delegate.updateBalancingState(connectivityState, OutlierDetectionLoadBalancer.this.new OutlierDetectionPicker(subchannelPicker));
        }
    }

    final class OutlierDetectionSubchannel extends ForwardingSubchannel {
        private final LoadBalancer.Subchannel delegate;
        private boolean ejected;
        private EndpointTracker endpointTracker;
        private ConnectivityStateInfo lastSubchannelState;
        private final ChannelLogger logger;
        private LoadBalancer.SubchannelStateListener subchannelStateListener;

        OutlierDetectionSubchannel(LoadBalancer.CreateSubchannelArgs createSubchannelArgs, LoadBalancer.Helper helper) {
            LoadBalancer.SubchannelStateListener subchannelStateListener = (LoadBalancer.SubchannelStateListener) createSubchannelArgs.getOption(LoadBalancer.HEALTH_CONSUMER_LISTENER_ARG_KEY);
            if (subchannelStateListener != null) {
                this.subchannelStateListener = subchannelStateListener;
                this.delegate = helper.createSubchannel(createSubchannelArgs.toBuilder().addOption(LoadBalancer.HEALTH_CONSUMER_LISTENER_ARG_KEY, new OutlierDetectionSubchannelStateListener(subchannelStateListener)).build());
            } else {
                this.delegate = helper.createSubchannel(createSubchannelArgs);
            }
            this.logger = this.delegate.getChannelLogger();
        }

        @Override // io.grpc.util.ForwardingSubchannel, io.grpc.LoadBalancer.Subchannel
        public void start(LoadBalancer.SubchannelStateListener subchannelStateListener) {
            if (this.subchannelStateListener != null) {
                super.start(subchannelStateListener);
            } else {
                this.subchannelStateListener = subchannelStateListener;
                super.start(new OutlierDetectionSubchannelStateListener(subchannelStateListener));
            }
        }

        @Override // io.grpc.util.ForwardingSubchannel, io.grpc.LoadBalancer.Subchannel
        public void shutdown() {
            EndpointTracker endpointTracker = this.endpointTracker;
            if (endpointTracker != null) {
                endpointTracker.removeSubchannel(this);
            }
            super.shutdown();
        }

        @Override // io.grpc.util.ForwardingSubchannel, io.grpc.LoadBalancer.Subchannel
        public Attributes getAttributes() {
            EndpointTracker endpointTracker = this.endpointTracker;
            LoadBalancer.Subchannel subchannel = this.delegate;
            if (endpointTracker != null) {
                return subchannel.getAttributes().toBuilder().set(OutlierDetectionLoadBalancer.ENDPOINT_TRACKER_KEY, this.endpointTracker).build();
            }
            return subchannel.getAttributes();
        }

        @Override // io.grpc.util.ForwardingSubchannel, io.grpc.LoadBalancer.Subchannel
        public void updateAddresses(List<EquivalentAddressGroup> list) {
            if (!OutlierDetectionLoadBalancer.hasSingleAddress(getAllAddresses()) || !OutlierDetectionLoadBalancer.hasSingleAddress(list)) {
                if (!OutlierDetectionLoadBalancer.hasSingleAddress(getAllAddresses()) || OutlierDetectionLoadBalancer.hasSingleAddress(list)) {
                    if (!OutlierDetectionLoadBalancer.hasSingleAddress(getAllAddresses()) && OutlierDetectionLoadBalancer.hasSingleAddress(list)) {
                        SocketAddress socketAddress = list.get(0).getAddresses().get(0);
                        if (OutlierDetectionLoadBalancer.this.addressMap.containsKey(socketAddress)) {
                            OutlierDetectionLoadBalancer.this.addressMap.get(socketAddress).addSubchannel(this);
                        }
                    }
                } else if (OutlierDetectionLoadBalancer.this.addressMap.containsKey(getAddresses().getAddresses().get(0))) {
                    EndpointTracker endpointTracker = OutlierDetectionLoadBalancer.this.addressMap.get(getAddresses().getAddresses().get(0));
                    endpointTracker.removeSubchannel(this);
                    endpointTracker.resetCallCounters();
                }
            } else {
                if (OutlierDetectionLoadBalancer.this.endpointTrackerMap.containsValue(this.endpointTracker)) {
                    this.endpointTracker.removeSubchannel(this);
                }
                SocketAddress socketAddress2 = list.get(0).getAddresses().get(0);
                if (OutlierDetectionLoadBalancer.this.addressMap.containsKey(socketAddress2)) {
                    OutlierDetectionLoadBalancer.this.addressMap.get(socketAddress2).addSubchannel(this);
                }
            }
            this.delegate.updateAddresses(list);
        }

        void setEndpointTracker(EndpointTracker endpointTracker) {
            this.endpointTracker = endpointTracker;
        }

        void clearEndpointTracker() {
            this.endpointTracker = null;
        }

        void eject() {
            this.ejected = true;
            this.subchannelStateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE.withDescription("The subchannel has been ejected by outlier detection")));
            this.logger.log(ChannelLogger.ChannelLogLevel.INFO, "Subchannel ejected: {0}", this);
        }

        void uneject() {
            this.ejected = false;
            ConnectivityStateInfo connectivityStateInfo = this.lastSubchannelState;
            if (connectivityStateInfo != null) {
                this.subchannelStateListener.onSubchannelState(connectivityStateInfo);
                this.logger.log(ChannelLogger.ChannelLogLevel.INFO, "Subchannel unejected: {0}", this);
            }
        }

        boolean isEjected() {
            return this.ejected;
        }

        @Override // io.grpc.util.ForwardingSubchannel
        protected LoadBalancer.Subchannel delegate() {
            return this.delegate;
        }

        final class OutlierDetectionSubchannelStateListener implements LoadBalancer.SubchannelStateListener {
            private final LoadBalancer.SubchannelStateListener delegate;

            OutlierDetectionSubchannelStateListener(LoadBalancer.SubchannelStateListener subchannelStateListener) {
                this.delegate = subchannelStateListener;
            }

            @Override // io.grpc.LoadBalancer.SubchannelStateListener
            public void onSubchannelState(ConnectivityStateInfo connectivityStateInfo) {
                OutlierDetectionSubchannel.this.lastSubchannelState = connectivityStateInfo;
                if (OutlierDetectionSubchannel.this.ejected) {
                    return;
                }
                this.delegate.onSubchannelState(connectivityStateInfo);
            }
        }

        @Override // io.grpc.util.ForwardingSubchannel
        public String toString() {
            return "OutlierDetectionSubchannel{addresses=" + this.delegate.getAllAddresses() + AbstractJsonLexerKt.END_OBJ;
        }
    }

    final class OutlierDetectionPicker extends LoadBalancer.SubchannelPicker {
        private final LoadBalancer.SubchannelPicker delegate;

        OutlierDetectionPicker(LoadBalancer.SubchannelPicker subchannelPicker) {
            this.delegate = subchannelPicker;
        }

        @Override // io.grpc.LoadBalancer.SubchannelPicker
        public LoadBalancer.PickResult pickSubchannel(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            LoadBalancer.PickResult pickResultPickSubchannel = this.delegate.pickSubchannel(pickSubchannelArgs);
            LoadBalancer.Subchannel subchannel = pickResultPickSubchannel.getSubchannel();
            if (subchannel == null) {
                return pickResultPickSubchannel;
            }
            EndpointTracker endpointTracker = (EndpointTracker) subchannel.getAttributes().get(OutlierDetectionLoadBalancer.ENDPOINT_TRACKER_KEY);
            if (subchannel instanceof OutlierDetectionSubchannel) {
                subchannel = ((OutlierDetectionSubchannel) subchannel).delegate();
            }
            return pickResultPickSubchannel.copyWithSubchannel(subchannel).copyWithStreamTracerFactory(new ResultCountingClientStreamTracerFactory(endpointTracker, pickResultPickSubchannel.getStreamTracerFactory()));
        }

        final class ResultCountingClientStreamTracerFactory extends ClientStreamTracer.Factory {

            @Nullable
            private final ClientStreamTracer.Factory delegateFactory;
            private final EndpointTracker tracker;

            ResultCountingClientStreamTracerFactory(@Nullable EndpointTracker endpointTracker, ClientStreamTracer.Factory factory) {
                this.tracker = endpointTracker;
                this.delegateFactory = factory;
            }

            @Override // io.grpc.ClientStreamTracer.Factory
            public ClientStreamTracer newClientStreamTracer(ClientStreamTracer.StreamInfo streamInfo, Metadata metadata) {
                ClientStreamTracer.Factory factory = this.delegateFactory;
                if (factory != null) {
                    final ClientStreamTracer clientStreamTracerNewClientStreamTracer = factory.newClientStreamTracer(streamInfo, metadata);
                    return new ForwardingClientStreamTracer() { // from class: io.grpc.util.OutlierDetectionLoadBalancer.OutlierDetectionPicker.ResultCountingClientStreamTracerFactory.1
                        @Override // io.grpc.util.ForwardingClientStreamTracer
                        protected ClientStreamTracer delegate() {
                            return clientStreamTracerNewClientStreamTracer;
                        }

                        @Override // io.grpc.util.ForwardingClientStreamTracer, io.grpc.StreamTracer
                        public void streamClosed(Status status) {
                            ResultCountingClientStreamTracerFactory.this.tracker.incrementCallCount(status.isOk());
                            delegate().streamClosed(status);
                        }
                    };
                }
                return new ClientStreamTracer() { // from class: io.grpc.util.OutlierDetectionLoadBalancer.OutlierDetectionPicker.ResultCountingClientStreamTracerFactory.2
                    @Override // io.grpc.StreamTracer
                    public void streamClosed(Status status) {
                        ResultCountingClientStreamTracerFactory.this.tracker.incrementCallCount(status.isOk());
                    }
                };
            }
        }
    }

    static final class EndpointTracker {
        private volatile CallCounter activeCallCounter;
        private OutlierDetectionLoadBalancerConfig config;
        private int ejectionTimeMultiplier;
        private Long ejectionTimeNanos;
        private CallCounter inactiveCallCounter;
        private final Set<OutlierDetectionSubchannel> subchannels = new HashSet();

        EndpointTracker(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig) {
            this.activeCallCounter = new CallCounter();
            this.inactiveCallCounter = new CallCounter();
            this.config = outlierDetectionLoadBalancerConfig;
        }

        void setConfig(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig) {
            this.config = outlierDetectionLoadBalancerConfig;
        }

        boolean addSubchannel(OutlierDetectionSubchannel outlierDetectionSubchannel) {
            if (subchannelsEjected() && !outlierDetectionSubchannel.isEjected()) {
                outlierDetectionSubchannel.eject();
            } else if (!subchannelsEjected() && outlierDetectionSubchannel.isEjected()) {
                outlierDetectionSubchannel.uneject();
            }
            outlierDetectionSubchannel.setEndpointTracker(this);
            return this.subchannels.add(outlierDetectionSubchannel);
        }

        boolean removeSubchannel(OutlierDetectionSubchannel outlierDetectionSubchannel) {
            outlierDetectionSubchannel.clearEndpointTracker();
            return this.subchannels.remove(outlierDetectionSubchannel);
        }

        boolean containsSubchannel(OutlierDetectionSubchannel outlierDetectionSubchannel) {
            return this.subchannels.contains(outlierDetectionSubchannel);
        }

        Set<OutlierDetectionSubchannel> getSubchannels() {
            return ImmutableSet.copyOf((Collection) this.subchannels);
        }

        void incrementCallCount(boolean z) {
            if (this.config.successRateEjection == null && this.config.failurePercentageEjection == null) {
                return;
            }
            CallCounter callCounter = this.activeCallCounter;
            if (z) {
                callCounter.successCount.getAndIncrement();
            } else {
                callCounter.failureCount.getAndIncrement();
            }
        }

        long activeVolume() {
            return this.activeCallCounter.successCount.get() + this.activeCallCounter.failureCount.get();
        }

        long inactiveVolume() {
            return this.inactiveCallCounter.successCount.get() + this.inactiveCallCounter.failureCount.get();
        }

        double successRate() {
            return this.inactiveCallCounter.successCount.get() / inactiveVolume();
        }

        double failureRate() {
            return this.inactiveCallCounter.failureCount.get() / inactiveVolume();
        }

        void resetCallCounters() {
            this.activeCallCounter.reset();
            this.inactiveCallCounter.reset();
        }

        void decrementEjectionTimeMultiplier() {
            int i = this.ejectionTimeMultiplier;
            this.ejectionTimeMultiplier = i == 0 ? 0 : i - 1;
        }

        void resetEjectionTimeMultiplier() {
            this.ejectionTimeMultiplier = 0;
        }

        void swapCounters() {
            this.inactiveCallCounter.reset();
            CallCounter callCounter = this.activeCallCounter;
            this.activeCallCounter = this.inactiveCallCounter;
            this.inactiveCallCounter = callCounter;
        }

        void ejectSubchannels(long j) {
            this.ejectionTimeNanos = Long.valueOf(j);
            this.ejectionTimeMultiplier++;
            Iterator<OutlierDetectionSubchannel> it = this.subchannels.iterator();
            while (it.hasNext()) {
                it.next().eject();
            }
        }

        void unejectSubchannels() {
            Preconditions.checkState(this.ejectionTimeNanos != null, "not currently ejected");
            this.ejectionTimeNanos = null;
            Iterator<OutlierDetectionSubchannel> it = this.subchannels.iterator();
            while (it.hasNext()) {
                it.next().uneject();
            }
        }

        boolean subchannelsEjected() {
            return this.ejectionTimeNanos != null;
        }

        public boolean maxEjectionTimeElapsed(long j) {
            return j - (this.ejectionTimeNanos.longValue() + Math.min(this.config.baseEjectionTimeNanos * ((long) this.ejectionTimeMultiplier), Math.max(this.config.baseEjectionTimeNanos, this.config.maxEjectionTimeNanos))) > 0;
        }

        private static final class CallCounter {
            AtomicLong failureCount;
            AtomicLong successCount;

            private CallCounter() {
                this.successCount = new AtomicLong();
                this.failureCount = new AtomicLong();
            }

            void reset() {
                this.successCount.set(0L);
                this.failureCount.set(0L);
            }
        }

        public String toString() {
            return "EndpointTracker{subchannels=" + this.subchannels + AbstractJsonLexerKt.END_OBJ;
        }
    }

    static final class EndpointTrackerMap extends ForwardingMap<Set<SocketAddress>, EndpointTracker> {
        private final Map<Set<SocketAddress>, EndpointTracker> trackerMap = new HashMap();

        EndpointTrackerMap() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        public Map<Set<SocketAddress>, EndpointTracker> delegate() {
            return this.trackerMap;
        }

        void updateTrackerConfigs(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig) {
            Iterator<EndpointTracker> it = this.trackerMap.values().iterator();
            while (it.hasNext()) {
                it.next().setConfig(outlierDetectionLoadBalancerConfig);
            }
        }

        void putNewTrackers(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig, Set<Set<SocketAddress>> set) {
            for (Set<SocketAddress> set2 : set) {
                if (!this.trackerMap.containsKey(set2)) {
                    this.trackerMap.put(set2, new EndpointTracker(outlierDetectionLoadBalancerConfig));
                }
            }
        }

        void resetCallCounters() {
            Iterator<EndpointTracker> it = this.trackerMap.values().iterator();
            while (it.hasNext()) {
                it.next().resetCallCounters();
            }
        }

        void cancelTracking() {
            for (EndpointTracker endpointTracker : this.trackerMap.values()) {
                if (endpointTracker.subchannelsEjected()) {
                    endpointTracker.unejectSubchannels();
                }
                endpointTracker.resetEjectionTimeMultiplier();
            }
        }

        void swapCounters() {
            Iterator<EndpointTracker> it = this.trackerMap.values().iterator();
            while (it.hasNext()) {
                it.next().swapCounters();
            }
        }

        void maybeUnejectOutliers(long j) {
            for (EndpointTracker endpointTracker : this.trackerMap.values()) {
                if (!endpointTracker.subchannelsEjected()) {
                    endpointTracker.decrementEjectionTimeMultiplier();
                }
                if (endpointTracker.subchannelsEjected() && endpointTracker.maxEjectionTimeElapsed(j)) {
                    endpointTracker.unejectSubchannels();
                }
            }
        }

        double ejectionPercentage() {
            if (this.trackerMap.isEmpty()) {
                return 0.0d;
            }
            Iterator<EndpointTracker> it = this.trackerMap.values().iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                i2++;
                if (it.next().subchannelsEjected()) {
                    i++;
                }
            }
            return (((double) i) / ((double) i2)) * 100.0d;
        }
    }

    interface OutlierEjectionAlgorithm {
        void ejectOutliers(EndpointTrackerMap endpointTrackerMap, long j);

        @Nullable
        static List<OutlierEjectionAlgorithm> forConfig(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig, ChannelLogger channelLogger) {
            ImmutableList.Builder builder = ImmutableList.builder();
            if (outlierDetectionLoadBalancerConfig.successRateEjection != null) {
                builder.add(new SuccessRateOutlierEjectionAlgorithm(outlierDetectionLoadBalancerConfig, channelLogger));
            }
            if (outlierDetectionLoadBalancerConfig.failurePercentageEjection != null) {
                builder.add(new FailurePercentageOutlierEjectionAlgorithm(outlierDetectionLoadBalancerConfig, channelLogger));
            }
            return builder.build();
        }
    }

    static final class SuccessRateOutlierEjectionAlgorithm implements OutlierEjectionAlgorithm {
        private final OutlierDetectionLoadBalancerConfig config;
        private final ChannelLogger logger;

        SuccessRateOutlierEjectionAlgorithm(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig, ChannelLogger channelLogger) {
            Preconditions.checkArgument(outlierDetectionLoadBalancerConfig.successRateEjection != null, "success rate ejection config is null");
            this.config = outlierDetectionLoadBalancerConfig;
            this.logger = channelLogger;
        }

        @Override // io.grpc.util.OutlierDetectionLoadBalancer.OutlierEjectionAlgorithm
        public void ejectOutliers(EndpointTrackerMap endpointTrackerMap, long j) {
            List<EndpointTracker> listTrackersWithVolume = OutlierDetectionLoadBalancer.trackersWithVolume(endpointTrackerMap, this.config.successRateEjection.requestVolume);
            if (listTrackersWithVolume.size() < this.config.successRateEjection.minimumHosts || listTrackersWithVolume.size() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = listTrackersWithVolume.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((EndpointTracker) it.next()).successRate()));
            }
            double dMean = mean(arrayList);
            double dStandardDeviation = standardDeviation(arrayList, dMean);
            double d = dMean - (((double) (this.config.successRateEjection.stdevFactor / 1000.0f)) * dStandardDeviation);
            for (EndpointTracker endpointTracker : listTrackersWithVolume) {
                if (endpointTrackerMap.ejectionPercentage() >= this.config.maxEjectionPercent) {
                    return;
                }
                if (endpointTracker.successRate() < d) {
                    this.logger.log(ChannelLogger.ChannelLogLevel.DEBUG, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", endpointTracker, Double.valueOf(endpointTracker.successRate()), Double.valueOf(dMean), Double.valueOf(dStandardDeviation), Double.valueOf(d));
                    if (new Random().nextInt(100) < this.config.successRateEjection.enforcementPercentage) {
                        endpointTracker.ejectSubchannels(j);
                    }
                }
            }
        }

        static double mean(Collection<Double> collection) {
            Iterator<Double> it = collection.iterator();
            double dDoubleValue = 0.0d;
            while (it.hasNext()) {
                dDoubleValue += it.next().doubleValue();
            }
            return dDoubleValue / ((double) collection.size());
        }

        static double standardDeviation(Collection<Double> collection, double d) {
            Iterator<Double> it = collection.iterator();
            double d2 = 0.0d;
            while (it.hasNext()) {
                double dDoubleValue = it.next().doubleValue() - d;
                d2 += dDoubleValue * dDoubleValue;
            }
            return Math.sqrt(d2 / ((double) collection.size()));
        }
    }

    static final class FailurePercentageOutlierEjectionAlgorithm implements OutlierEjectionAlgorithm {
        private final OutlierDetectionLoadBalancerConfig config;
        private final ChannelLogger logger;

        FailurePercentageOutlierEjectionAlgorithm(OutlierDetectionLoadBalancerConfig outlierDetectionLoadBalancerConfig, ChannelLogger channelLogger) {
            this.config = outlierDetectionLoadBalancerConfig;
            this.logger = channelLogger;
        }

        @Override // io.grpc.util.OutlierDetectionLoadBalancer.OutlierEjectionAlgorithm
        public void ejectOutliers(EndpointTrackerMap endpointTrackerMap, long j) {
            List<EndpointTracker> listTrackersWithVolume = OutlierDetectionLoadBalancer.trackersWithVolume(endpointTrackerMap, this.config.failurePercentageEjection.requestVolume);
            if (listTrackersWithVolume.size() < this.config.failurePercentageEjection.minimumHosts || listTrackersWithVolume.size() == 0) {
                return;
            }
            for (EndpointTracker endpointTracker : listTrackersWithVolume) {
                if (endpointTrackerMap.ejectionPercentage() >= this.config.maxEjectionPercent) {
                    return;
                }
                if (endpointTracker.inactiveVolume() >= this.config.failurePercentageEjection.requestVolume) {
                    if (endpointTracker.failureRate() > ((double) this.config.failurePercentageEjection.threshold) / 100.0d) {
                        this.logger.log(ChannelLogger.ChannelLogLevel.DEBUG, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", endpointTracker, Double.valueOf(endpointTracker.failureRate()));
                        if (new Random().nextInt(100) < this.config.failurePercentageEjection.enforcementPercentage) {
                            endpointTracker.ejectSubchannels(j);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<EndpointTracker> trackersWithVolume(EndpointTrackerMap endpointTrackerMap, int i) {
        ArrayList arrayList = new ArrayList();
        for (EndpointTracker endpointTracker : endpointTrackerMap.values()) {
            if (endpointTracker.inactiveVolume() >= i) {
                arrayList.add(endpointTracker);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hasSingleAddress(List<EquivalentAddressGroup> list) {
        Iterator<EquivalentAddressGroup> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().getAddresses().size();
            if (size > 1) {
                return false;
            }
        }
        return true;
    }

    public static final class OutlierDetectionLoadBalancerConfig {
        public final long baseEjectionTimeNanos;
        public final Object childConfig;
        public final FailurePercentageEjection failurePercentageEjection;
        public final long intervalNanos;
        public final int maxEjectionPercent;
        public final long maxEjectionTimeNanos;
        public final SuccessRateEjection successRateEjection;

        private OutlierDetectionLoadBalancerConfig(Builder builder) {
            this.intervalNanos = builder.intervalNanos;
            this.baseEjectionTimeNanos = builder.baseEjectionTimeNanos;
            this.maxEjectionTimeNanos = builder.maxEjectionTimeNanos;
            this.maxEjectionPercent = builder.maxEjectionPercent;
            this.successRateEjection = builder.successRateEjection;
            this.failurePercentageEjection = builder.failurePercentageEjection;
            this.childConfig = builder.childConfig;
        }

        public static final class Builder {
            Object childConfig;
            FailurePercentageEjection failurePercentageEjection;
            SuccessRateEjection successRateEjection;
            long intervalNanos = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
            long baseEjectionTimeNanos = 30000000000L;
            long maxEjectionTimeNanos = 300000000000L;
            int maxEjectionPercent = 10;

            public Builder setIntervalNanos(long j) {
                this.intervalNanos = j;
                return this;
            }

            public Builder setBaseEjectionTimeNanos(long j) {
                this.baseEjectionTimeNanos = j;
                return this;
            }

            public Builder setMaxEjectionTimeNanos(long j) {
                this.maxEjectionTimeNanos = j;
                return this;
            }

            public Builder setMaxEjectionPercent(int i) {
                this.maxEjectionPercent = i;
                return this;
            }

            public Builder setSuccessRateEjection(SuccessRateEjection successRateEjection) {
                this.successRateEjection = successRateEjection;
                return this;
            }

            public Builder setFailurePercentageEjection(FailurePercentageEjection failurePercentageEjection) {
                this.failurePercentageEjection = failurePercentageEjection;
                return this;
            }

            public Builder setChildConfig(Object obj) {
                Preconditions.checkState(obj != null);
                this.childConfig = obj;
                return this;
            }

            public OutlierDetectionLoadBalancerConfig build() {
                Preconditions.checkState(this.childConfig != null);
                return new OutlierDetectionLoadBalancerConfig(this);
            }
        }

        public static final class SuccessRateEjection {
            public final int enforcementPercentage;
            public final int minimumHosts;
            public final int requestVolume;
            public final int stdevFactor;

            SuccessRateEjection(Builder builder) {
                this.stdevFactor = builder.stdevFactor;
                this.enforcementPercentage = builder.enforcementPercentage;
                this.minimumHosts = builder.minimumHosts;
                this.requestVolume = builder.requestVolume;
            }

            public static final class Builder {
                int stdevFactor = 1900;
                int enforcementPercentage = 100;
                int minimumHosts = 5;
                int requestVolume = 100;

                public Builder setStdevFactor(int i) {
                    this.stdevFactor = i;
                    return this;
                }

                public Builder setEnforcementPercentage(int i) {
                    Preconditions.checkArgument(i >= 0 && i <= 100);
                    this.enforcementPercentage = i;
                    return this;
                }

                public Builder setMinimumHosts(int i) {
                    Preconditions.checkArgument(i >= 0);
                    this.minimumHosts = i;
                    return this;
                }

                public Builder setRequestVolume(int i) {
                    Preconditions.checkArgument(i >= 0);
                    this.requestVolume = i;
                    return this;
                }

                public SuccessRateEjection build() {
                    return new SuccessRateEjection(this);
                }
            }
        }

        public static final class FailurePercentageEjection {
            public final int enforcementPercentage;
            public final int minimumHosts;
            public final int requestVolume;
            public final int threshold;

            FailurePercentageEjection(Builder builder) {
                this.threshold = builder.threshold;
                this.enforcementPercentage = builder.enforcementPercentage;
                this.minimumHosts = builder.minimumHosts;
                this.requestVolume = builder.requestVolume;
            }

            public static class Builder {
                int threshold = 85;
                int enforcementPercentage = 100;
                int minimumHosts = 5;
                int requestVolume = 50;

                public Builder setThreshold(int i) {
                    Preconditions.checkArgument(i >= 0 && i <= 100);
                    this.threshold = i;
                    return this;
                }

                public Builder setEnforcementPercentage(int i) {
                    Preconditions.checkArgument(i >= 0 && i <= 100);
                    this.enforcementPercentage = i;
                    return this;
                }

                public Builder setMinimumHosts(int i) {
                    Preconditions.checkArgument(i >= 0);
                    this.minimumHosts = i;
                    return this;
                }

                public Builder setRequestVolume(int i) {
                    Preconditions.checkArgument(i >= 0);
                    this.requestVolume = i;
                    return this;
                }

                public FailurePercentageEjection build() {
                    return new FailurePercentageEjection(this);
                }
            }
        }

        boolean outlierDetectionEnabled() {
            return (this.successRateEjection == null && this.failurePercentageEjection == null) ? false : true;
        }
    }
}
