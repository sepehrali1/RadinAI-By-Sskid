package io.grpc;

import java.time.Duration;

/* JADX INFO: loaded from: classes6.dex */
public final class InternalTimeUtils {
    public static long convert(Duration duration) {
        return TimeUtils.convertToNanos(duration);
    }
}
