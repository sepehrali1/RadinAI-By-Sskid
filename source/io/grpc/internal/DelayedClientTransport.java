package io.grpc.internal;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.Context;
import io.grpc.InternalChannelz;
import io.grpc.InternalLogId;
import io.grpc.LoadBalancer;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class DelayedClientTransport implements ManagedClientTransport {
    private final Executor defaultAppExecutor;
    private ManagedClientTransport.Listener listener;
    private Runnable reportTransportInUse;
    private Runnable reportTransportNotInUse;
    private Runnable reportTransportTerminated;
    private final SynchronizationContext syncContext;
    private final InternalLogId logId = InternalLogId.allocate((Class<?>) DelayedClientTransport.class, (String) null);
    private final Object lock = new Object();

    @Nonnull
    private Collection<PendingStream> pendingStreams = new LinkedHashSet();
    private volatile PickerState pickerState = new PickerState(null, 0 == true ? 1 : 0);

    /* JADX WARN: Multi-variable type inference failed */
    DelayedClientTransport(Executor executor, SynchronizationContext synchronizationContext) {
        this.defaultAppExecutor = executor;
        this.syncContext = synchronizationContext;
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final Runnable start(final ManagedClientTransport.Listener listener) {
        this.listener = listener;
        this.reportTransportInUse = new Runnable() { // from class: io.grpc.internal.DelayedClientTransport.1
            @Override // java.lang.Runnable
            public void run() {
                listener.transportInUse(true);
            }
        };
        this.reportTransportNotInUse = new Runnable() { // from class: io.grpc.internal.DelayedClientTransport.2
            @Override // java.lang.Runnable
            public void run() {
                listener.transportInUse(false);
            }
        };
        this.reportTransportTerminated = new Runnable() { // from class: io.grpc.internal.DelayedClientTransport.3
            @Override // java.lang.Runnable
            public void run() {
                listener.transportTerminated();
            }
        };
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
    
        r8 = r10;
        r7 = r1;
        r11 = r3;
     */
    @Override // io.grpc.internal.ClientTransport
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.grpc.internal.ClientStream newStream(io.grpc.MethodDescriptor<?, ?> r8, io.grpc.Metadata r9, io.grpc.CallOptions r10, io.grpc.ClientStreamTracer[] r11) throws java.lang.Throwable {
        /*
            r7 = this;
            io.grpc.internal.PickSubchannelArgsImpl r2 = new io.grpc.internal.PickSubchannelArgsImpl     // Catch: java.lang.Throwable -> L9c
            io.grpc.internal.PickDetailsConsumerImpl r0 = new io.grpc.internal.PickDetailsConsumerImpl     // Catch: java.lang.Throwable -> L9c
            r0.<init>(r11)     // Catch: java.lang.Throwable -> L9c
            r2.<init>(r8, r9, r10, r0)     // Catch: java.lang.Throwable -> L9c
            io.grpc.internal.DelayedClientTransport$PickerState r8 = r7.pickerState     // Catch: java.lang.Throwable -> L9c
        Lc:
            io.grpc.Status r9 = r8.shutdownStatus     // Catch: java.lang.Throwable -> L9c
            if (r9 == 0) goto L22
            io.grpc.internal.FailingClientStream r9 = new io.grpc.internal.FailingClientStream     // Catch: java.lang.Throwable -> L1d
            io.grpc.Status r8 = r8.shutdownStatus     // Catch: java.lang.Throwable -> L1d
            r9.<init>(r8, r11)     // Catch: java.lang.Throwable -> L1d
            io.grpc.SynchronizationContext r7 = r7.syncContext
            r7.drain()
            return r9
        L1d:
            r0 = move-exception
            r8 = r0
            r1 = r7
            goto L9f
        L22:
            io.grpc.LoadBalancer$SubchannelPicker r9 = r8.lastPicker     // Catch: java.lang.Throwable -> L9c
            if (r9 == 0) goto L6d
            io.grpc.LoadBalancer$SubchannelPicker r9 = r8.lastPicker     // Catch: java.lang.Throwable -> L1d
            io.grpc.LoadBalancer$PickResult r9 = r9.pickSubchannel(r2)     // Catch: java.lang.Throwable -> L1d
            io.grpc.CallOptions r10 = r2.getCallOptions()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r0 = r10.getAuthority()     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L44
            java.lang.String r0 = r9.getAuthorityOverride()     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L44
            java.lang.String r0 = r9.getAuthorityOverride()     // Catch: java.lang.Throwable -> L1d
            io.grpc.CallOptions r10 = r10.withAuthority(r0)     // Catch: java.lang.Throwable -> L1d
        L44:
            boolean r0 = r10.isWaitForReady()     // Catch: java.lang.Throwable -> L1d
            io.grpc.internal.ClientTransport r0 = io.grpc.internal.GrpcUtil.getTransportFromPickResult(r9, r0)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L6e
            io.grpc.MethodDescriptor r8 = r2.getMethodDescriptor()     // Catch: java.lang.Throwable -> L1d
            io.grpc.Metadata r1 = r2.getHeaders()     // Catch: java.lang.Throwable -> L1d
            io.grpc.internal.ClientStream r8 = r0.newStream(r8, r1, r10, r11)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r10 = r9.getAuthorityOverride()     // Catch: java.lang.Throwable -> L1d
            if (r10 == 0) goto L67
            java.lang.String r9 = r9.getAuthorityOverride()     // Catch: java.lang.Throwable -> L1d
            r8.setAuthority(r9)     // Catch: java.lang.Throwable -> L1d
        L67:
            io.grpc.SynchronizationContext r7 = r7.syncContext
            r7.drain()
            return r8
        L6d:
            r9 = 0
        L6e:
            r4 = r9
            java.lang.Object r9 = r7.lock     // Catch: java.lang.Throwable -> L9c
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L9c
            io.grpc.internal.DelayedClientTransport$PickerState r10 = r7.pickerState     // Catch: java.lang.Throwable -> L93
            if (r8 != r10) goto L8b
            java.lang.String r5 = determineQueuingDelayType(r4)     // Catch: java.lang.Throwable -> L93
            java.lang.String r6 = determineQueuingDelayReason(r4)     // Catch: java.lang.Throwable -> L93
            r1 = r7
            r3 = r11
            io.grpc.internal.DelayedClientTransport$PendingStream r7 = r1.createPendingStream(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L9a
            io.grpc.SynchronizationContext r8 = r1.syncContext
            r8.drain()
            return r7
        L8b:
            r1 = r7
            r3 = r11
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L9a
            r8 = r10
            r7 = r1
            r11 = r3
            goto Lc
        L93:
            r0 = move-exception
            r1 = r7
        L95:
            r7 = r0
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L9a
            throw r7     // Catch: java.lang.Throwable -> L98
        L98:
            r0 = move-exception
            goto L9e
        L9a:
            r0 = move-exception
            goto L95
        L9c:
            r0 = move-exception
            r1 = r7
        L9e:
            r8 = r0
        L9f:
            io.grpc.SynchronizationContext r7 = r1.syncContext
            r7.drain()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.DelayedClientTransport.newStream(io.grpc.MethodDescriptor, io.grpc.Metadata, io.grpc.CallOptions, io.grpc.ClientStreamTracer[]):io.grpc.internal.ClientStream");
    }

    private PendingStream createPendingStream(LoadBalancer.PickSubchannelArgs pickSubchannelArgs, ClientStreamTracer[] clientStreamTracerArr, LoadBalancer.PickResult pickResult, @Nullable String str, @Nullable String str2) {
        PendingStream pendingStream = new PendingStream(pickSubchannelArgs, clientStreamTracerArr, str, str2);
        if (pickSubchannelArgs.getCallOptions().isWaitForReady() && pickResult != null && pickResult.hasResult()) {
            pendingStream.lastPickStatus = pickResult.getStatus();
        }
        this.pendingStreams.add(pendingStream);
        if (getPendingStreamsCount() == 1) {
            this.syncContext.executeLater(this.reportTransportInUse);
        }
        for (ClientStreamTracer clientStreamTracer : clientStreamTracerArr) {
            clientStreamTracer.createPendingStream();
        }
        return pendingStream;
    }

    @Override // io.grpc.internal.ClientTransport
    public final void ping(ClientTransport.PingCallback pingCallback, Executor executor) {
        throw new UnsupportedOperationException("This method is not expected to be called");
    }

    @Override // io.grpc.InternalInstrumented
    public ListenableFuture<InternalChannelz.SocketStats> getStats() {
        SettableFuture settableFutureCreate = SettableFuture.create();
        settableFutureCreate.set(null);
        return settableFutureCreate;
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final void shutdown(final Status status) {
        Runnable runnable;
        synchronized (this.lock) {
            if (this.pickerState.shutdownStatus != null) {
                return;
            }
            this.pickerState = this.pickerState.withShutdownStatus(status);
            this.syncContext.executeLater(new Runnable() { // from class: io.grpc.internal.DelayedClientTransport.4
                @Override // java.lang.Runnable
                public void run() {
                    DelayedClientTransport.this.listener.transportShutdown(status, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
                }
            });
            if (!hasPendingStreams() && (runnable = this.reportTransportTerminated) != null) {
                this.syncContext.executeLater(runnable);
                this.reportTransportTerminated = null;
            }
            this.syncContext.drain();
        }
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final void shutdownNow(Status status) {
        Collection<PendingStream> collection;
        Runnable runnable;
        shutdown(status);
        synchronized (this.lock) {
            collection = this.pendingStreams;
            runnable = this.reportTransportTerminated;
            this.reportTransportTerminated = null;
            if (!collection.isEmpty()) {
                this.pendingStreams = Collections.emptyList();
            }
        }
        if (runnable != null) {
            for (PendingStream pendingStream : collection) {
                Runnable streamAndEndDelay = pendingStream.setStreamAndEndDelay(new FailingClientStream(status, ClientStreamListener.RpcProgress.REFUSED, pendingStream.tracers));
                if (streamAndEndDelay != null) {
                    streamAndEndDelay.run();
                }
            }
            this.syncContext.execute(runnable);
        }
    }

    public final boolean hasPendingStreams() {
        boolean z;
        synchronized (this.lock) {
            z = !this.pendingStreams.isEmpty();
        }
        return z;
    }

    final int getPendingStreamsCount() {
        int size;
        synchronized (this.lock) {
            size = this.pendingStreams.size();
        }
        return size;
    }

    final void reprocess(@Nullable LoadBalancer.SubchannelPicker subchannelPicker) {
        Runnable runnable;
        synchronized (this.lock) {
            this.pickerState = this.pickerState.withPicker(subchannelPicker);
            if (subchannelPicker != null && hasPendingStreams()) {
                ArrayList<PendingStream> arrayList = new ArrayList(this.pendingStreams);
                ArrayList arrayList2 = new ArrayList();
                for (PendingStream pendingStream : arrayList) {
                    LoadBalancer.PickResult pickResultPickSubchannel = subchannelPicker.pickSubchannel(pendingStream.args);
                    CallOptions callOptions = pendingStream.args.getCallOptions();
                    if (callOptions.isWaitForReady() && pickResultPickSubchannel.hasResult()) {
                        pendingStream.lastPickStatus = pickResultPickSubchannel.getStatus();
                    }
                    ClientTransport transportFromPickResult = GrpcUtil.getTransportFromPickResult(pickResultPickSubchannel, callOptions.isWaitForReady());
                    if (transportFromPickResult != null) {
                        pendingStream.endDelay();
                        Executor executor = this.defaultAppExecutor;
                        if (callOptions.getExecutor() != null) {
                            executor = callOptions.getExecutor();
                        }
                        Runnable runnableCreateRealStream = pendingStream.createRealStream(transportFromPickResult, pickResultPickSubchannel.getAuthorityOverride());
                        if (runnableCreateRealStream != null) {
                            executor.execute(runnableCreateRealStream);
                        }
                        arrayList2.add(pendingStream);
                    } else {
                        pendingStream.updateDelay(determineQueuingDelayType(pickResultPickSubchannel), determineQueuingDelayReason(pickResultPickSubchannel));
                    }
                }
                synchronized (this.lock) {
                    if (hasPendingStreams()) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            this.pendingStreams.remove((PendingStream) it.next());
                        }
                        if (this.pendingStreams.isEmpty()) {
                            this.pendingStreams = new LinkedHashSet();
                        }
                        if (!hasPendingStreams()) {
                            this.syncContext.executeLater(this.reportTransportNotInUse);
                            if (this.pickerState.shutdownStatus != null && (runnable = this.reportTransportTerminated) != null) {
                                this.syncContext.executeLater(runnable);
                                this.reportTransportTerminated = null;
                            }
                        }
                        this.syncContext.drain();
                    }
                }
            }
        }
    }

    @Override // io.grpc.InternalWithLogId
    public InternalLogId getLogId() {
        return this.logId;
    }

    private static String determineQueuingDelayType(@Nullable LoadBalancer.PickResult pickResult) {
        if (pickResult == null) {
            return "connecting";
        }
        if (pickResult.getSubchannel() != null) {
            return "subchannel_state_mismatch";
        }
        if (!pickResult.getStatus().isOk()) {
            return "picker_failing_with_wait_for_ready";
        }
        if (pickResult.getDelayType() == null) {
            return "connecting";
        }
        return pickResult.getDelayType();
    }

    private static String determineQueuingDelayReason(@Nullable LoadBalancer.PickResult pickResult) {
        if (pickResult == null) {
            return "client channel: waiting for picker";
        }
        if (pickResult.getSubchannel() != null) {
            return "subchannel returned by LB picker has no connected subchannel";
        }
        if (!pickResult.getStatus().isOk()) {
            return "wait_for_ready RPC failed with status: " + pickResult.getStatus();
        }
        if (pickResult.getDelayReason() == null) {
            return "client channel: waiting for picker";
        }
        return pickResult.getDelayReason();
    }

    private class PendingStream extends DelayedStream {

        @Nullable
        private String activeDelayReason;

        @Nullable
        private String activeDelayType;
        private final LoadBalancer.PickSubchannelArgs args;
        private final Context context;
        private volatile Status lastPickStatus;
        private final ClientStreamTracer[] tracers;

        private PendingStream(LoadBalancer.PickSubchannelArgs pickSubchannelArgs, @Nullable ClientStreamTracer[] clientStreamTracerArr, @Nullable String str, String str2) {
            super("connecting_and_lb");
            this.context = Context.current();
            this.args = pickSubchannelArgs;
            this.tracers = clientStreamTracerArr;
            this.activeDelayType = str;
            this.activeDelayReason = str2;
            if (str != null) {
                for (ClientStreamTracer clientStreamTracer : clientStreamTracerArr) {
                    clientStreamTracer.recordAttemptDelayStart(str, str2 != null ? str2 : "");
                }
            }
        }

        synchronized void updateDelay(@Nullable String str, @Nullable String str2) {
            if (getRealStream() != null) {
                return;
            }
            if (!Objects.equals(this.activeDelayType, str)) {
                if (this.activeDelayType != null) {
                    for (ClientStreamTracer clientStreamTracer : this.tracers) {
                        clientStreamTracer.recordAttemptDelayEnd();
                    }
                }
                this.activeDelayType = str;
                this.activeDelayReason = null;
                if (str != null) {
                    for (ClientStreamTracer clientStreamTracer2 : this.tracers) {
                        clientStreamTracer2.recordAttemptDelayStart(str, str2 != null ? str2 : "");
                    }
                }
            }
            if (str != null && str2 != null && !Objects.equals(this.activeDelayReason, str2)) {
                this.activeDelayReason = str2;
                for (ClientStreamTracer clientStreamTracer3 : this.tracers) {
                    clientStreamTracer3.recordAttemptDelayReasonChanged(str2);
                }
            }
        }

        synchronized void endDelay() {
            if (this.activeDelayType != null) {
                for (ClientStreamTracer clientStreamTracer : this.tracers) {
                    clientStreamTracer.recordAttemptDelayEnd();
                }
                this.activeDelayType = null;
                this.activeDelayReason = null;
            }
        }

        Runnable setStreamAndEndDelay(ClientStream clientStream) {
            endDelay();
            return setStream(clientStream);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Runnable createRealStream(ClientTransport clientTransport, String str) {
            Context contextAttach = this.context.attach();
            try {
                ClientStream clientStreamNewStream = clientTransport.newStream(this.args.getMethodDescriptor(), this.args.getHeaders(), this.args.getCallOptions(), this.tracers);
                this.context.detach(contextAttach);
                if (str != null) {
                    clientStreamNewStream.setAuthority(str);
                }
                return setStreamAndEndDelay(clientStreamNewStream);
            } catch (Throwable th) {
                this.context.detach(contextAttach);
                throw th;
            }
        }

        @Override // io.grpc.internal.DelayedStream, io.grpc.internal.ClientStream
        public void cancel(Status status) {
            super.cancel(status);
            synchronized (DelayedClientTransport.this.lock) {
                if (DelayedClientTransport.this.reportTransportTerminated != null) {
                    boolean zRemove = DelayedClientTransport.this.pendingStreams.remove(this);
                    if (!DelayedClientTransport.this.hasPendingStreams() && zRemove) {
                        DelayedClientTransport.this.syncContext.executeLater(DelayedClientTransport.this.reportTransportNotInUse);
                        if (DelayedClientTransport.this.pickerState.shutdownStatus != null) {
                            DelayedClientTransport.this.syncContext.executeLater(DelayedClientTransport.this.reportTransportTerminated);
                            DelayedClientTransport.this.reportTransportTerminated = null;
                        }
                    }
                }
            }
            DelayedClientTransport.this.syncContext.drain();
        }

        @Override // io.grpc.internal.DelayedStream
        protected void onEarlyCancellation(Status status) {
            endDelay();
            for (ClientStreamTracer clientStreamTracer : this.tracers) {
                clientStreamTracer.streamClosed(status);
            }
        }

        @Override // io.grpc.internal.DelayedStream, io.grpc.internal.ClientStream
        public void appendTimeoutInsight(InsightBuilder insightBuilder) {
            if (this.args.getCallOptions().isWaitForReady()) {
                insightBuilder.append("wait_for_ready");
                Status status = this.lastPickStatus;
                if (status != null && !status.isOk()) {
                    insightBuilder.appendKeyValue("Last Pick Failure", status);
                }
            }
            super.appendTimeoutInsight(insightBuilder);
        }
    }

    static final class PickerState {

        @Nullable
        final LoadBalancer.SubchannelPicker lastPicker;

        @Nullable
        final Status shutdownStatus;

        private PickerState(LoadBalancer.SubchannelPicker subchannelPicker, Status status) {
            this.lastPicker = subchannelPicker;
            this.shutdownStatus = status;
        }

        public PickerState withPicker(LoadBalancer.SubchannelPicker subchannelPicker) {
            return new PickerState(subchannelPicker, this.shutdownStatus);
        }

        public PickerState withShutdownStatus(Status status) {
            return new PickerState(this.lastPicker, status);
        }
    }
}
