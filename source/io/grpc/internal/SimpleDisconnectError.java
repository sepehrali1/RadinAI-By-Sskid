package io.grpc.internal;

import androidx.core.os.EnvironmentCompat;

/* JADX INFO: loaded from: classes6.dex */
public enum SimpleDisconnectError implements DisconnectError {
    SUBCHANNEL_SHUTDOWN("subchannel shutdown"),
    CONNECTION_RESET("connection reset"),
    CONNECTION_TIMED_OUT("connection timed out"),
    CONNECTION_ABORTED("connection aborted"),
    SOCKET_ERROR("socket error"),
    UNKNOWN(EnvironmentCompat.MEDIA_UNKNOWN);

    private final String errorTag;

    SimpleDisconnectError(String str) {
        this.errorTag = str;
    }

    @Override // io.grpc.internal.DisconnectError
    public String toErrorString() {
        return this.errorTag;
    }
}
