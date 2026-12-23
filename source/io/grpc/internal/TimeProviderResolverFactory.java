package io.grpc.internal;

/* JADX INFO: loaded from: classes6.dex */
final class TimeProviderResolverFactory {
    TimeProviderResolverFactory() {
    }

    static TimeProvider resolveTimeProvider() {
        try {
            Class.forName("java.time.Instant");
            return new InstantTimeProvider();
        } catch (ClassNotFoundException unused) {
            return new ConcurrentTimeProvider();
        }
    }
}
