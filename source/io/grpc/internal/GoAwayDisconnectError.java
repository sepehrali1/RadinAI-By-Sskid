package io.grpc.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class GoAwayDisconnectError implements DisconnectError {
    private static final String ERROR_TAG = "GOAWAY";
    private final GrpcUtil.Http2Error errorCode;

    public GoAwayDisconnectError(GrpcUtil.Http2Error http2Error) {
        if (http2Error == null) {
            throw new NullPointerException("Http2Error cannot be null for GOAWAY");
        }
        this.errorCode = http2Error;
    }

    @Override // io.grpc.internal.DisconnectError
    public String toErrorString() {
        return "GOAWAY " + this.errorCode.name();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.errorCode == ((GoAwayDisconnectError) obj).errorCode;
    }

    public int hashCode() {
        return this.errorCode.hashCode();
    }
}
