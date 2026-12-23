package io.grpc.internal;

import com.google.common.math.LongMath;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
final class InstantTimeProvider implements TimeProvider {
    InstantTimeProvider() {
    }

    @Override // io.grpc.internal.TimeProvider
    public long currentTimeNanos() {
        Instant instantNow = Instant.now();
        return LongMath.saturatedAdd(TimeUnit.SECONDS.toNanos(instantNow.getEpochSecond()), instantNow.getNano());
    }
}
