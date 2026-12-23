package io.grpc.util;

import com.google.common.base.Ticker;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.NameResolver;
import io.grpc.Status;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.JsonUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class OutlierDetectionLoadBalancerProvider extends LoadBalancerProvider {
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
        return new OutlierDetectionLoadBalancer(helper, Ticker.systemTicker());
    }

    @Override // io.grpc.LoadBalancerProvider
    public String getPolicyName() {
        return "outlier_detection_experimental";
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
        Long stringAsDuration = JsonUtil.getStringAsDuration(map, "interval");
        Long stringAsDuration2 = JsonUtil.getStringAsDuration(map, "baseEjectionTime");
        Long stringAsDuration3 = JsonUtil.getStringAsDuration(map, "maxEjectionTime");
        Integer numberAsInteger = JsonUtil.getNumberAsInteger(map, "maxEjectionPercentage");
        OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.Builder builder = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.Builder();
        if (stringAsDuration != null) {
            builder.setIntervalNanos(stringAsDuration.longValue());
        }
        if (stringAsDuration2 != null) {
            builder.setBaseEjectionTimeNanos(stringAsDuration2.longValue());
        }
        if (stringAsDuration3 != null) {
            builder.setMaxEjectionTimeNanos(stringAsDuration3.longValue());
        }
        if (numberAsInteger != null) {
            builder.setMaxEjectionPercent(numberAsInteger.intValue());
        }
        Map<String, ?> object = JsonUtil.getObject(map, "successRateEjection");
        if (object != null) {
            OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.SuccessRateEjection.Builder builder2 = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.SuccessRateEjection.Builder();
            Integer numberAsInteger2 = JsonUtil.getNumberAsInteger(object, "stdevFactor");
            Integer numberAsInteger3 = JsonUtil.getNumberAsInteger(object, "enforcementPercentage");
            Integer numberAsInteger4 = JsonUtil.getNumberAsInteger(object, "minimumHosts");
            Integer numberAsInteger5 = JsonUtil.getNumberAsInteger(object, "requestVolume");
            if (numberAsInteger2 != null) {
                builder2.setStdevFactor(numberAsInteger2.intValue());
            }
            if (numberAsInteger3 != null) {
                builder2.setEnforcementPercentage(numberAsInteger3.intValue());
            }
            if (numberAsInteger4 != null) {
                builder2.setMinimumHosts(numberAsInteger4.intValue());
            }
            if (numberAsInteger5 != null) {
                builder2.setRequestVolume(numberAsInteger5.intValue());
            }
            builder.setSuccessRateEjection(builder2.build());
        }
        Map<String, ?> object2 = JsonUtil.getObject(map, "failurePercentageEjection");
        if (object2 != null) {
            OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.FailurePercentageEjection.Builder builder3 = new OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.FailurePercentageEjection.Builder();
            Integer numberAsInteger6 = JsonUtil.getNumberAsInteger(object2, "threshold");
            Integer numberAsInteger7 = JsonUtil.getNumberAsInteger(object2, "enforcementPercentage");
            Integer numberAsInteger8 = JsonUtil.getNumberAsInteger(object2, "minimumHosts");
            Integer numberAsInteger9 = JsonUtil.getNumberAsInteger(object2, "requestVolume");
            if (numberAsInteger6 != null) {
                builder3.setThreshold(numberAsInteger6.intValue());
            }
            if (numberAsInteger7 != null) {
                builder3.setEnforcementPercentage(numberAsInteger7.intValue());
            }
            if (numberAsInteger8 != null) {
                builder3.setMinimumHosts(numberAsInteger8.intValue());
            }
            if (numberAsInteger9 != null) {
                builder3.setRequestVolume(numberAsInteger9.intValue());
            }
            builder.setFailurePercentageEjection(builder3.build());
        }
        NameResolver.ConfigOrError loadBalancingPolicyConfig = GracefulSwitchLoadBalancer.parseLoadBalancingPolicyConfig(JsonUtil.getListOfObjects(map, "childPolicy"));
        if (loadBalancingPolicyConfig.getError() != null) {
            return NameResolver.ConfigOrError.fromError(GrpcUtil.statusWithDetails(Status.Code.UNAVAILABLE, "Failed to parse child in outlier_detection_experimental", loadBalancingPolicyConfig.getError()));
        }
        builder.setChildConfig(loadBalancingPolicyConfig.getConfig());
        return NameResolver.ConfigOrError.fromConfig(builder.build());
    }
}
