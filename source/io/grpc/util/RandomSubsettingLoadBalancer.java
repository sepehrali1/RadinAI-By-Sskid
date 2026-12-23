package io.grpc.util;

import com.google.common.base.Preconditions;
import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;
import com.google.common.primitives.Ints;
import io.grpc.EquivalentAddressGroup;
import io.grpc.LoadBalancer;
import io.grpc.Status;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
final class RandomSubsettingLoadBalancer extends LoadBalancer {
    private final HashFunction hashFunc;
    private final GracefulSwitchLoadBalancer switchLb;

    public RandomSubsettingLoadBalancer(LoadBalancer.Helper helper) {
        this(helper, new Random().nextInt());
    }

    RandomSubsettingLoadBalancer(LoadBalancer.Helper helper, int i) {
        this.switchLb = new GracefulSwitchLoadBalancer((LoadBalancer.Helper) Preconditions.checkNotNull(helper, "helper"));
        this.hashFunc = Hashing.murmur3_128(i);
    }

    @Override // io.grpc.LoadBalancer
    public Status acceptResolvedAddresses(LoadBalancer.ResolvedAddresses resolvedAddresses) {
        RandomSubsettingLoadBalancerConfig randomSubsettingLoadBalancerConfig = (RandomSubsettingLoadBalancerConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
        return this.switchLb.acceptResolvedAddresses(filterEndpoints(resolvedAddresses, randomSubsettingLoadBalancerConfig.subsetSize).toBuilder().setLoadBalancingPolicyConfig(randomSubsettingLoadBalancerConfig.childConfig).build());
    }

    private LoadBalancer.ResolvedAddresses filterEndpoints(LoadBalancer.ResolvedAddresses resolvedAddresses, int i) {
        int i2;
        if (i >= resolvedAddresses.getAddresses().size()) {
            return resolvedAddresses;
        }
        ArrayList arrayList = new ArrayList(resolvedAddresses.getAddresses().size());
        Iterator<EquivalentAddressGroup> it = resolvedAddresses.getAddresses().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EquivalentAddressGroup next = it.next();
            arrayList.add(new EndpointWithHash(next, this.hashFunc.hashString(next.getAddresses().get(0).toString(), StandardCharsets.UTF_8).asLong()));
        }
        Collections.sort(arrayList, new HashAddressComparator());
        ArrayList arrayList2 = new ArrayList(i);
        for (i2 = 0; i2 < i; i2++) {
            arrayList2.add(((EndpointWithHash) arrayList.get(i2)).addressGroup);
        }
        return resolvedAddresses.toBuilder().setAddresses(arrayList2).build();
    }

    @Override // io.grpc.LoadBalancer
    public void handleNameResolutionError(Status status) {
        this.switchLb.handleNameResolutionError(status);
    }

    @Override // io.grpc.LoadBalancer
    public void shutdown() {
        this.switchLb.shutdown();
    }

    private static final class EndpointWithHash {
        public final EquivalentAddressGroup addressGroup;
        public final long hashCode;

        public EndpointWithHash(EquivalentAddressGroup equivalentAddressGroup, long j) {
            this.addressGroup = equivalentAddressGroup;
            this.hashCode = j;
        }
    }

    private static final class HashAddressComparator implements Comparator<EndpointWithHash> {
        private HashAddressComparator() {
        }

        @Override // java.util.Comparator
        public int compare(EndpointWithHash endpointWithHash, EndpointWithHash endpointWithHash2) {
            return Long.compare(endpointWithHash.hashCode, endpointWithHash2.hashCode);
        }
    }

    public static final class RandomSubsettingLoadBalancerConfig {
        public final Object childConfig;
        public final int subsetSize;

        private RandomSubsettingLoadBalancerConfig(int i, Object obj) {
            this.subsetSize = i;
            this.childConfig = obj;
        }

        public static class Builder {
            Object childConfig;
            int subsetSize;

            public Builder setSubsetSize(long j) {
                Preconditions.checkArgument(j > 0, "Subset size must be greater than 0");
                this.subsetSize = Ints.saturatedCast(j);
                return this;
            }

            public Builder setChildConfig(Object obj) {
                this.childConfig = Preconditions.checkNotNull(obj, "childConfig");
                return this;
            }

            public RandomSubsettingLoadBalancerConfig build() {
                Preconditions.checkState(((long) this.subsetSize) != 0, "Subset size must be set before building the config");
                return new RandomSubsettingLoadBalancerConfig(this.subsetSize, Preconditions.checkNotNull(this.childConfig, "childConfig"));
            }
        }
    }
}
