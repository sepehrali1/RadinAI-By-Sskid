package io.grpc.internal;

import com.google.errorprone.annotations.CheckReturnValue;
import io.grpc.Attributes;
import io.grpc.Status;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface ManagedClientTransport extends ClientTransport {

    public interface Listener {
        default Attributes filterTransport(Attributes attributes) {
            return attributes;
        }

        void transportInUse(boolean z);

        void transportReady();

        void transportShutdown(Status status, DisconnectError disconnectError);

        void transportTerminated();
    }

    void shutdown(Status status);

    void shutdownNow(Status status);

    @CheckReturnValue
    @Nullable
    Runnable start(Listener listener);
}
