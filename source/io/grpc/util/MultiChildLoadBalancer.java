package io.grpc.util;

import com.google.common.base.Preconditions;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import com.google.common.primitives.UnsignedInts;
import io.grpc.Attributes;
import io.grpc.ConnectivityState;
import io.grpc.EquivalentAddressGroup;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.Status;
import io.grpc.internal.PickFirstLoadBalancerProvider;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MultiChildLoadBalancer extends LoadBalancer {
    protected ConnectivityState currentConnectivityState;
    private final LoadBalancer.Helper helper;
    protected boolean resolvingAddresses;
    private static final Logger logger = Logger.getLogger(MultiChildLoadBalancer.class.getName());
    private static final int OFFSET_SEED = new Random().nextInt();
    private List<ChildLbState> childLbStates = new ArrayList(0);
    protected final LoadBalancerProvider pickFirstLbProvider = new PickFirstLoadBalancerProvider();

    protected abstract void updateOverallBalancingState();

    protected MultiChildLoadBalancer(LoadBalancer.Helper helper) {
        this.helper = (LoadBalancer.Helper) Preconditions.checkNotNull(helper, "helper");
        logger.log(Level.FINE, "Created");
    }

    protected Map<Object, LoadBalancer.ResolvedAddresses> createChildAddressesMap(LoadBalancer.ResolvedAddresses resolvedAddresses) {
        LinkedHashMap linkedHashMapNewLinkedHashMapWithExpectedSize = Maps.newLinkedHashMapWithExpectedSize(resolvedAddresses.getAddresses().size());
        for (EquivalentAddressGroup equivalentAddressGroup : resolvedAddresses.getAddresses()) {
            linkedHashMapNewLinkedHashMapWithExpectedSize.put(new Endpoint(equivalentAddressGroup), resolvedAddresses.toBuilder().setAddresses(Collections.singletonList(equivalentAddressGroup)).setAttributes(Attributes.newBuilder().set(IS_PETIOLE_POLICY, true).build()).setLoadBalancingPolicyConfig(null).build());
        }
        return linkedHashMapNewLinkedHashMapWithExpectedSize;
    }

    protected ChildLbState createChildLbState(Object obj) {
        return new ChildLbState(obj, this.pickFirstLbProvider);
    }

    @Override // io.grpc.LoadBalancer
    public Status acceptResolvedAddresses(LoadBalancer.ResolvedAddresses resolvedAddresses) {
        logger.log(Level.FINE, "Received resolution result: {0}", resolvedAddresses);
        try {
            this.resolvingAddresses = true;
            Map<Object, LoadBalancer.ResolvedAddresses> mapCreateChildAddressesMap = createChildAddressesMap(resolvedAddresses);
            if (mapCreateChildAddressesMap.isEmpty()) {
                Status statusWithDescription = Status.UNAVAILABLE.withDescription("NameResolver returned no usable address. " + resolvedAddresses);
                handleNameResolutionError(statusWithDescription);
                return statusWithDescription;
            }
            return updateChildrenWithResolvedAddresses(mapCreateChildAddressesMap);
        } finally {
            this.resolvingAddresses = false;
        }
    }

    @Override // io.grpc.LoadBalancer
    public void handleNameResolutionError(Status status) {
        if (this.currentConnectivityState != ConnectivityState.READY) {
            this.helper.updateBalancingState(ConnectivityState.TRANSIENT_FAILURE, new LoadBalancer.FixedResultPicker(LoadBalancer.PickResult.withError(status)));
        }
    }

    @Override // io.grpc.LoadBalancer
    public void shutdown() {
        logger.log(Level.FINE, "Shutdown");
        Iterator<ChildLbState> it = this.childLbStates.iterator();
        while (it.hasNext()) {
            it.next().shutdown();
        }
        this.childLbStates.clear();
    }

    private Status updateChildrenWithResolvedAddresses(Map<Object, LoadBalancer.ResolvedAddresses> map) {
        LinkedHashMap linkedHashMapNewLinkedHashMapWithExpectedSize = Maps.newLinkedHashMapWithExpectedSize(this.childLbStates.size());
        for (ChildLbState childLbState : this.childLbStates) {
            linkedHashMapNewLinkedHashMapWithExpectedSize.put(childLbState.getKey(), childLbState);
        }
        Status status = Status.OK;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<Object, LoadBalancer.ResolvedAddresses> entry : map.entrySet()) {
            ChildLbState childLbStateCreateChildLbState = (ChildLbState) linkedHashMapNewLinkedHashMapWithExpectedSize.remove(entry.getKey());
            if (childLbStateCreateChildLbState == null) {
                childLbStateCreateChildLbState = createChildLbState(entry.getKey());
            }
            arrayList.add(childLbStateCreateChildLbState);
        }
        for (ChildLbState childLbState2 : offsetIterable(arrayList, OFFSET_SEED)) {
            LoadBalancer.ResolvedAddresses resolvedAddresses = map.get(childLbState2.getKey());
            if (resolvedAddresses != null) {
                Status statusAcceptResolvedAddresses = childLbState2.lb.acceptResolvedAddresses(resolvedAddresses);
                if (!statusAcceptResolvedAddresses.isOk()) {
                    status = statusAcceptResolvedAddresses;
                }
            }
        }
        this.childLbStates = arrayList;
        updateOverallBalancingState();
        Iterator it = linkedHashMapNewLinkedHashMapWithExpectedSize.values().iterator();
        while (it.hasNext()) {
            ((ChildLbState) it.next()).shutdown();
        }
        return status;
    }

    static <T> Iterable<T> offsetIterable(Collection<T> collection, int i) {
        int iRemainder = collection.isEmpty() ? 0 : UnsignedInts.remainder(i, collection.size());
        return Iterables.concat(Iterables.skip(collection, iRemainder), Iterables.limit(collection, iRemainder));
    }

    @Nullable
    protected static ConnectivityState aggregateState(@Nullable ConnectivityState connectivityState, ConnectivityState connectivityState2) {
        if (connectivityState == null) {
            return connectivityState2;
        }
        if (connectivityState == ConnectivityState.READY || connectivityState2 == ConnectivityState.READY) {
            return ConnectivityState.READY;
        }
        if (connectivityState == ConnectivityState.CONNECTING || connectivityState2 == ConnectivityState.CONNECTING) {
            return ConnectivityState.CONNECTING;
        }
        return (connectivityState == ConnectivityState.IDLE || connectivityState2 == ConnectivityState.IDLE) ? ConnectivityState.IDLE : connectivityState;
    }

    protected final LoadBalancer.Helper getHelper() {
        return this.helper;
    }

    public final Collection<ChildLbState> getChildLbStates() {
        return this.childLbStates;
    }

    protected final List<ChildLbState> getReadyChildren() {
        ArrayList arrayList = new ArrayList();
        for (ChildLbState childLbState : getChildLbStates()) {
            if (childLbState.getCurrentState() == ConnectivityState.READY) {
                arrayList.add(childLbState);
            }
        }
        return arrayList;
    }

    public class ChildLbState {
        private LoadBalancer.SubchannelPicker currentPicker = new LoadBalancer.FixedResultPicker(LoadBalancer.PickResult.withNoResult());
        private ConnectivityState currentState = ConnectivityState.CONNECTING;
        private final Object key;
        private final LoadBalancer lb;

        public ChildLbState(Object obj, LoadBalancer.Factory factory) {
            this.key = obj;
            this.lb = factory.newLoadBalancer(createChildHelper());
        }

        protected ChildLbStateHelper createChildHelper() {
            return new ChildLbStateHelper();
        }

        protected void shutdown() {
            this.lb.shutdown();
            this.currentState = ConnectivityState.SHUTDOWN;
            MultiChildLoadBalancer.logger.log(Level.FINE, "Child balancer {0} deleted", this.key);
        }

        public String toString() {
            return "Address = " + this.key + ", state = " + this.currentState + ", picker type: " + this.currentPicker.getClass() + ", lb: " + this.lb;
        }

        public final Object getKey() {
            return this.key;
        }

        public final LoadBalancer getLb() {
            return this.lb;
        }

        public final LoadBalancer.SubchannelPicker getCurrentPicker() {
            return this.currentPicker;
        }

        public final ConnectivityState getCurrentState() {
            return this.currentState;
        }

        protected final void setCurrentState(ConnectivityState connectivityState) {
            this.currentState = connectivityState;
        }

        protected final void setCurrentPicker(LoadBalancer.SubchannelPicker subchannelPicker) {
            this.currentPicker = subchannelPicker;
        }

        protected class ChildLbStateHelper extends ForwardingLoadBalancerHelper {
            protected ChildLbStateHelper() {
            }

            @Override // io.grpc.util.ForwardingLoadBalancerHelper, io.grpc.LoadBalancer.Helper
            public void updateBalancingState(ConnectivityState connectivityState, LoadBalancer.SubchannelPicker subchannelPicker) {
                if (ChildLbState.this.currentState == ConnectivityState.SHUTDOWN) {
                    return;
                }
                ChildLbState.this.currentState = connectivityState;
                ChildLbState.this.currentPicker = subchannelPicker;
                if (MultiChildLoadBalancer.this.resolvingAddresses) {
                    return;
                }
                MultiChildLoadBalancer.this.updateOverallBalancingState();
            }

            @Override // io.grpc.util.ForwardingLoadBalancerHelper
            protected LoadBalancer.Helper delegate() {
                return MultiChildLoadBalancer.this.helper;
            }
        }
    }

    protected static class Endpoint {
        final Collection<SocketAddress> addrs;
        final int hashCode;

        public Endpoint(EquivalentAddressGroup equivalentAddressGroup) {
            Preconditions.checkNotNull(equivalentAddressGroup, "eag");
            if (equivalentAddressGroup.getAddresses().size() < 10) {
                this.addrs = equivalentAddressGroup.getAddresses();
            } else {
                this.addrs = new HashSet(equivalentAddressGroup.getAddresses());
            }
            Iterator<SocketAddress> it = equivalentAddressGroup.getAddresses().iterator();
            int iHashCode = 0;
            while (it.hasNext()) {
                iHashCode += it.next().hashCode();
            }
            this.hashCode = iHashCode;
        }

        public int hashCode() {
            return this.hashCode;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Endpoint)) {
                return false;
            }
            Endpoint endpoint = (Endpoint) obj;
            if (endpoint.hashCode == this.hashCode && endpoint.addrs.size() == this.addrs.size()) {
                return endpoint.addrs.containsAll(this.addrs);
            }
            return false;
        }

        public String toString() {
            return this.addrs.toString();
        }
    }
}
