package io.grpc.internal;

/* JADX INFO: loaded from: classes6.dex */
public interface TimeProvider {
    public static final TimeProvider SYSTEM_TIME_PROVIDER = TimeProviderResolverFactory.resolveTimeProvider();

    long currentTimeNanos();
}
