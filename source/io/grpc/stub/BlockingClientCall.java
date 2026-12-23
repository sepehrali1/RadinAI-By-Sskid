package io.grpc.stub;

import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import androidx.core.app.NotificationCompat;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import io.grpc.ClientCall;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.StatusException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class BlockingClientCall<ReqT, RespT> {
    private static final Logger logger = Logger.getLogger(BlockingClientCall.class.getName());
    private final ClientCall<ReqT, RespT> call;
    private final ClientCalls.ThreadSafeThreadlessExecutor executor;
    private boolean writeClosed;
    private AtomicReference<CloseState> closeState = new AtomicReference<>();
    private final BlockingQueue<RespT> buffer = new ArrayBlockingQueue(1);

    BlockingClientCall(ClientCall<ReqT, RespT> clientCall, ClientCalls.ThreadSafeThreadlessExecutor threadSafeThreadlessExecutor) {
        this.call = clientCall;
        this.executor = threadSafeThreadlessExecutor;
    }

    public RespT read() throws InterruptedException, StatusException {
        try {
            return read(true, 0L);
        } catch (TimeoutException e) {
            throw new AssertionError("should never happen", e);
        }
    }

    public RespT read(long j, TimeUnit timeUnit) throws InterruptedException, StatusException, TimeoutException {
        return read(false, System.nanoTime() + timeUnit.toNanos(j));
    }

    private RespT read(boolean z, long j) throws InterruptedException, StatusException, TimeoutException {
        this.executor.waitAndDrainWithTimeout(z, j, new Predicate() { // from class: io.grpc.stub.BlockingClientCall$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                return ((BlockingClientCall) obj).skipWaitingForRead();
            }
        }, this);
        RespT resptPoll = this.buffer.poll();
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINER)) {
            logger2.finer("Client Blocking read had value:  " + resptPoll);
        }
        if (resptPoll != null) {
            this.call.request(1);
            return resptPoll;
        }
        CloseState closeState = this.closeState.get();
        if (closeState == null) {
            throw new IllegalStateException("The message disappeared... are you reading from multiple threads?");
        }
        if (closeState.status.isOk()) {
            return null;
        }
        throw closeState.status.asException(closeState.trailers);
    }

    boolean skipWaitingForRead() {
        return (this.closeState.get() == null && this.buffer.isEmpty()) ? false : true;
    }

    static /* synthetic */ boolean lambda$hasNext$0(BlockingClientCall blockingClientCall) {
        return (blockingClientCall.buffer.isEmpty() && blockingClientCall.closeState.get() == null) ? false : true;
    }

    public boolean hasNext() throws InterruptedException, StatusException {
        this.executor.waitAndDrain(new Predicate() { // from class: io.grpc.stub.BlockingClientCall$$ExternalSyntheticLambda2
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                return BlockingClientCall.lambda$hasNext$0((BlockingClientCall) obj);
            }
        }, this);
        CloseState closeState = this.closeState.get();
        if (closeState != null && !closeState.status.isOk()) {
            throw closeState.status.asException(closeState.trailers);
        }
        return !this.buffer.isEmpty();
    }

    public boolean write(ReqT reqt) throws InterruptedException, StatusException {
        try {
            return write(true, (Object) reqt, 0L);
        } catch (TimeoutException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean write(ReqT reqt, long j, TimeUnit timeUnit) throws InterruptedException, StatusException, TimeoutException {
        return write(false, (Object) reqt, System.nanoTime() + timeUnit.toNanos(j));
    }

    private boolean write(boolean z, ReqT reqt, long j) throws InterruptedException, StatusException, TimeoutException {
        if (this.writeClosed) {
            throw new IllegalStateException("Writes cannot be done after calling halfClose or cancel");
        }
        this.executor.waitAndDrainWithTimeout(z, j, new Predicate() { // from class: io.grpc.stub.BlockingClientCall$$ExternalSyntheticLambda1
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                return BlockingClientCall.lambda$write$1((BlockingClientCall) obj);
            }
        }, this);
        CloseState closeState = this.closeState.get();
        if (closeState == null) {
            this.call.sendMessage(reqt);
            return true;
        }
        if (closeState.status.isOk()) {
            return false;
        }
        throw closeState.status.asException(closeState.trailers);
    }

    static /* synthetic */ boolean lambda$write$1(BlockingClientCall blockingClientCall) {
        return blockingClientCall.call.isReady() || blockingClientCall.closeState.get() != null;
    }

    void sendSingleRequest(ReqT reqt) {
        this.call.sendMessage(reqt);
    }

    public void cancel(String str, Throwable th) {
        this.writeClosed = true;
        this.call.cancel(str, th);
    }

    public void halfClose() {
        if (this.writeClosed) {
            throw new IllegalStateException("halfClose cannot be called after already half closed or cancelled");
        }
        this.writeClosed = true;
        this.call.halfClose();
    }

    Status getClosedStatus() {
        this.executor.drain();
        CloseState closeState = this.closeState.get();
        if (closeState == null) {
            return null;
        }
        return closeState.status;
    }

    boolean isEitherReadOrWriteReady() {
        return (isWriteLegal() && isWriteReady()) || isReadReady();
    }

    boolean isReadReady() {
        this.executor.drain();
        return !this.buffer.isEmpty();
    }

    boolean isWriteReady() {
        this.executor.drain();
        return isWriteLegal() && this.call.isReady();
    }

    private boolean isWriteLegal() {
        return !this.writeClosed && this.closeState.get() == null;
    }

    ClientCall.Listener<RespT> getListener() {
        return new QueuingListener();
    }

    private final class QueuingListener extends ClientCall.Listener<RespT> {
        private QueuingListener() {
        }

        @Override // io.grpc.ClientCall.Listener
        public void onMessage(RespT respt) {
            Preconditions.checkState(BlockingClientCall.this.closeState.get() == null, "ClientCall already closed");
            BlockingClientCall.this.buffer.add(respt);
        }

        @Override // io.grpc.ClientCall.Listener
        public void onClose(Status status, Metadata metadata) {
            Preconditions.checkState(MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(BlockingClientCall.this.closeState, null, new CloseState(status, metadata)), "ClientCall already closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class CloseState {
        final Status status;
        final Metadata trailers;

        CloseState(Status status, Metadata metadata) {
            this.status = (Status) Preconditions.checkNotNull(status, NotificationCompat.CATEGORY_STATUS);
            this.trailers = metadata;
        }
    }
}
