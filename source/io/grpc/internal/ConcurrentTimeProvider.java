package io.grpc.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
final class ConcurrentTimeProvider implements TimeProvider {
    ConcurrentTimeProvider() {
    }

    @Override // io.grpc.internal.TimeProvider
    public long currentTimeNanos() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }
}
