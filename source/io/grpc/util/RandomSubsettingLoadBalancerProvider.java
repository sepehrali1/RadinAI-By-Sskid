package io.grpc.util;

import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.NameResolver;
import io.grpc.Status;
import io.grpc.internal.JsonUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class RandomSubsettingLoadBalancerProvider extends LoadBalancerProvider {
    private static final String POLICY_NAME = "random_subsetting_experimental";

    @Override // io.grpc.LoadBalancerProvider
    public int getPriority() {
        return 5;
    }

    @Override // io.grpc.LoadBalancerProvider
    public boolean isAvailable() {
        return true;
    }

    @Override // io.grpc.LoadBalancer.Factory
    public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
        return new RandomSubsettingLoadBalancer(helper);
    }

    @Override // io.grpc.LoadBalancerProvider
    public String getPolicyName() {
        return POLICY_NAME;
    }

    @Override // io.grpc.LoadBalancerProvider
    public NameResolver.ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> map) {
        try {
            return parseLoadBalancingPolicyConfigInternal(map);
        } catch (RuntimeException e) {
            return NameResolver.ConfigOrError.fromError(Status.UNAVAILABLE.withCause(e).withDescription("Failed parsing configuration for " + getPolicyName()));
        }
    }

    private NameResolver.ConfigOrError parseLoadBalancingPolicyConfigInternal(Map<String, ?> map) {
        Long numberAsLong = JsonUtil.getNumberAsLong(map, "subsetSize");
        if (numberAsLong == null) {
            return NameResolver.ConfigOrError.fromError(Status.UNAVAILABLE.withDescription("Subset size missing in " + getPolicyName() + ", LB policy config=" + map));
        }
        NameResolver.ConfigOrError loadBalancingPolicyConfig = GracefulSwitchLoadBalancer.parseLoadBalancingPolicyConfig(JsonUtil.getListOfObjects(map, "childPolicy"));
        if (loadBalancingPolicyConfig.getError() != null) {
            return NameResolver.ConfigOrError.fromError(Status.UNAVAILABLE.withDescription("Failed to parse child in " + getPolicyName() + ", LB policy config=" + map).withCause(loadBalancingPolicyConfig.getError().asRuntimeException()));
        }
        return NameResolver.ConfigOrError.fromConfig(new RandomSubsettingLoadBalancer.RandomSubsettingLoadBalancerConfig.Builder().setSubsetSize(numberAsLong.longValue()).setChildConfig(loadBalancingPolicyConfig.getConfig()).build());
    }
}
