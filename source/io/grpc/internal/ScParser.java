package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.LoadBalancerProvider;
import io.grpc.NameResolver;
import io.grpc.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class ScParser extends NameResolver.ServiceConfigParser {
    private final int maxHedgedAttemptsLimit;
    private final int maxRetryAttemptsLimit;
    private final LoadBalancerProvider parser;
    private final boolean retryEnabled;

    public ScParser(boolean z, int i, int i2, LoadBalancerProvider loadBalancerProvider) {
        this.retryEnabled = z;
        this.maxRetryAttemptsLimit = i;
        this.maxHedgedAttemptsLimit = i2;
        this.parser = (LoadBalancerProvider) Preconditions.checkNotNull(loadBalancerProvider, "parser");
    }

    @Override // io.grpc.NameResolver.ServiceConfigParser
    public NameResolver.ConfigOrError parseServiceConfig(Map<String, ?> map) {
        Object config;
        try {
            NameResolver.ConfigOrError loadBalancingPolicyConfig = this.parser.parseLoadBalancingPolicyConfig(map);
            if (loadBalancingPolicyConfig == null) {
                config = null;
            } else {
                if (loadBalancingPolicyConfig.getError() != null) {
                    return NameResolver.ConfigOrError.fromError(loadBalancingPolicyConfig.getError());
                }
                config = loadBalancingPolicyConfig.getConfig();
            }
            return NameResolver.ConfigOrError.fromConfig(ManagedChannelServiceConfig.fromServiceConfig(map, this.retryEnabled, this.maxRetryAttemptsLimit, this.maxHedgedAttemptsLimit, config));
        } catch (RuntimeException e) {
            return NameResolver.ConfigOrError.fromError(Status.UNKNOWN.withDescription("failed to parse service config").withCause(e));
        } catch (Throwable th) {
            return NameResolver.ConfigOrError.fromError(Status.INTERNAL.withDescription("Unexpected error parsing service config").withCause(th));
        }
    }
}
