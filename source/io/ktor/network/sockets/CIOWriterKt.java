package io.ktor.network.sockets;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.network.util.Timeout;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ReaderJob;
import io.ktor.utils.io.ReaderScope;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CIOWriter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteChannel;", "channel", "Ljava/nio/channels/WritableByteChannel;", "nioChannel", "Lio/ktor/network/selector/Selectable;", "selectable", "Lio/ktor/network/selector/SelectorManager;", "selector", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "socketOptions", "Lio/ktor/utils/io/ReaderJob;", "attachForWritingDirectImpl", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/WritableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/ReaderJob;", "ktor-network"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class CIOWriterKt {
    public static /* synthetic */ ReaderJob attachForWritingDirectImpl$default(CoroutineScope coroutineScope, ByteChannel byteChannel, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 16) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForWritingDirectImpl(coroutineScope, byteChannel, writableByteChannel, selectable, selectorManager, tCPClientSocketOptions);
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: CIOWriter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1", f = "CIOWriter.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3}, l = {33, 75, 79, 50}, m = "invokeSuspend", n = {"timeout", "timeout", "rc", "$this$read_u24default$iv", "consumer$iv", "min$iv", "timeout", "rc", "$this$read_u24default$iv", "consumer$iv", "timeout"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ WritableByteChannel $nioChannel;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Selectable selectable, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, SelectorManager selectorManager, WritableByteChannel writableByteChannel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$selectable = selectable;
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$selector = selectorManager;
            this.$nioChannel = writableByteChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectable, this.$socketOptions, this.$channel, this.$selector, this.$nioChannel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00b7 A[Catch: all -> 0x0192, TryCatch #0 {all -> 0x0192, blocks: (B:10:0x001c, B:32:0x00af, B:34:0x00b7, B:36:0x00c1, B:39:0x00d9, B:43:0x0103, B:45:0x010b, B:46:0x0114, B:48:0x0118, B:51:0x0139, B:52:0x0165, B:54:0x0168, B:15:0x0039, B:17:0x0046, B:20:0x0062, B:24:0x007f, B:26:0x0083, B:29:0x008f), top: B:75:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00c1 A[Catch: all -> 0x0192, TryCatch #0 {all -> 0x0192, blocks: (B:10:0x001c, B:32:0x00af, B:34:0x00b7, B:36:0x00c1, B:39:0x00d9, B:43:0x0103, B:45:0x010b, B:46:0x0114, B:48:0x0118, B:51:0x0139, B:52:0x0165, B:54:0x0168, B:15:0x0039, B:17:0x0046, B:20:0x0062, B:24:0x007f, B:26:0x0083, B:29:0x008f), top: B:75:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00ff A[EDGE_INSN: B:41:0x00ff->B:50:0x0138 BREAK  A[LOOP:0: B:32:0x00af->B:86:?]] */
        /* JADX WARN: Code duplicated, block: B:42:0x0100  */
        /* JADX WARN: Code duplicated, block: B:45:0x010b A[Catch: all -> 0x0192, TryCatch #0 {all -> 0x0192, blocks: (B:10:0x001c, B:32:0x00af, B:34:0x00b7, B:36:0x00c1, B:39:0x00d9, B:43:0x0103, B:45:0x010b, B:46:0x0114, B:48:0x0118, B:51:0x0139, B:52:0x0165, B:54:0x0168, B:15:0x0039, B:17:0x0046, B:20:0x0062, B:24:0x007f, B:26:0x0083, B:29:0x008f), top: B:75:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0118 A[Catch: all -> 0x0192, TryCatch #0 {all -> 0x0192, blocks: (B:10:0x001c, B:32:0x00af, B:34:0x00b7, B:36:0x00c1, B:39:0x00d9, B:43:0x0103, B:45:0x010b, B:46:0x0114, B:48:0x0118, B:51:0x0139, B:52:0x0165, B:54:0x0168, B:15:0x0039, B:17:0x0046, B:20:0x0062, B:24:0x007f, B:26:0x0083, B:29:0x008f), top: B:75:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0168 A[Catch: all -> 0x0192, TRY_LEAVE, TryCatch #0 {all -> 0x0192, blocks: (B:10:0x001c, B:32:0x00af, B:34:0x00b7, B:36:0x00c1, B:39:0x00d9, B:43:0x0103, B:45:0x010b, B:46:0x0114, B:48:0x0118, B:51:0x0139, B:52:0x0165, B:54:0x0168, B:15:0x0039, B:17:0x0046, B:20:0x0062, B:24:0x007f, B:26:0x0083, B:29:0x008f), top: B:75:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0180 A[Catch: ClosedChannelException -> 0x018f, TRY_ENTER, TryCatch #2 {ClosedChannelException -> 0x018f, blocks: (B:57:0x0178, B:60:0x0180, B:61:0x0186), top: B:80:0x0178 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x0186 A[Catch: ClosedChannelException -> 0x018f, TRY_LEAVE, TryCatch #2 {ClosedChannelException -> 0x018f, blocks: (B:57:0x0178, B:60:0x0180, B:61:0x0186), top: B:80:0x0178 }] */
        /* JADX WARN: Code duplicated, block: B:80:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x0166 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x00d9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:85:? A[PHI: r11
  PHI (r11v4 io.ktor.network.util.Timeout) = (r11v1 io.ktor.network.util.Timeout), (r11v1 io.ktor.network.util.Timeout), (r11v6 io.ktor.network.util.Timeout) binds: [B:47:0x0116, B:49:0x0136, B:31:0x00ae] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0116 -> B:32:0x00af). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0136 -> B:32:0x00af). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 440
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOWriterKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final Unit invokeSuspend$lambda$1(Timeout timeout, Ref.IntRef intRef, WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) {
            while (byteBuffer.hasRemaining()) {
                if (timeout == null) {
                    do {
                        intRef.element = writableByteChannel.write(byteBuffer);
                        if (!byteBuffer.hasRemaining()) {
                            break;
                        }
                    } while (intRef.element > 0);
                } else {
                    timeout.start();
                    do {
                        try {
                            intRef.element = writableByteChannel.write(byteBuffer);
                            if (!byteBuffer.hasRemaining()) {
                                break;
                            }
                        } catch (Throwable th) {
                            timeout.stop();
                            throw th;
                        }
                    } while (intRef.element > 0);
                    Unit unit = Unit.INSTANCE;
                    timeout.stop();
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static final ReaderJob attachForWritingDirectImpl(CoroutineScope coroutineScope, ByteChannel channel, WritableByteChannel nioChannel, Selectable selectable, SelectorManager selector, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(nioChannel, "nioChannel");
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        Intrinsics.checkNotNullParameter(selector, "selector");
        return ByteReadChannelOperationsKt.reader(coroutineScope, Dispatchers.getIO().plus(new CoroutineName("cio-to-nio-writer")), channel, new AnonymousClass1(selectable, tCPClientSocketOptions, channel, selector, nioChannel, null));
    }
}
