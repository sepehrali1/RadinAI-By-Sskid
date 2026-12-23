package io.ktor.network.sockets;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.foundation.style.ResolvedStyleKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.api.Publishing;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CIOReader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aM\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001c\u0010\u0015\u001a\u00020\u0014*\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016\u001a \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteChannel;", "channel", "Ljava/nio/channels/ReadableByteChannel;", "nioChannel", "Lio/ktor/network/selector/Selectable;", "selectable", "Lio/ktor/network/selector/SelectorManager;", "selector", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "socketOptions", "Lio/ktor/utils/io/WriterJob;", "attachForReadingImpl", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/ReadableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/utils/io/pool/ObjectPool;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/WriterJob;", "attachForReadingDirectImpl", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/ReadableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ByteWriteChannel;", "", "readFrom", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/channels/ReadableByteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "selectForRead", "(Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-network"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class CIOReaderKt {

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$readFrom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CIOReader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "io.ktor.network.sockets.CIOReaderKt", f = "CIOReader.kt", i = {0}, l = {133}, m = "readFrom", n = {"count"}, s = {"L$0"})
    static final class C06771 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06771(Continuation<? super C06771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOReaderKt.readFrom(null, null, this);
        }
    }

    public static /* synthetic */ WriterJob attachForReadingImpl$default(CoroutineScope coroutineScope, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, ObjectPool objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 32) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForReadingImpl(coroutineScope, byteChannel, readableByteChannel, selectable, selectorManager, objectPool, tCPClientSocketOptions);
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CIOReader.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1", f = "CIOReader.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 4}, l = {42, 44, 42, 44, FirestoreIndexValueWriter.INDEX_TYPE_MAP}, m = "invokeSuspend", n = {"timeout", "rc", "timeout", "rc", "timeout", "rc", "$this$withTimeout$iv", "timeout", "rc", "$this$withTimeout$iv", "timeout"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"})
    static final class C06761 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteBuffer $buffer;
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ ReadableByteChannel $nioChannel;
        final /* synthetic */ ObjectPool<ByteBuffer> $pool;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06761(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, Selectable selectable, ByteBuffer byteBuffer, ObjectPool<ByteBuffer> objectPool, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation<? super C06761> continuation) {
            super(2, continuation);
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$selectable = selectable;
            this.$buffer = byteBuffer;
            this.$pool = objectPool;
            this.$nioChannel = readableByteChannel;
            this.$selector = selectorManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C06761 c06761 = new C06761(this.$socketOptions, this.$channel, this.$selectable, this.$buffer, this.$pool, this.$nioChannel, this.$selector, continuation);
            c06761.L$0 = obj;
            return c06761;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C06761) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:53:0x016d A[Catch: all -> 0x0075, PHI: r2 r9 r10 r11 r12 r13 r14 r15
  0x016d: PHI (r2v15 io.ktor.network.util.Timeout) = (r2v11 io.ktor.network.util.Timeout), (r2v25 io.ktor.network.util.Timeout) binds: [B:64:0x01d2, B:52:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016d: PHI (r9v10 kotlin.jvm.internal.Ref$IntRef) = (r9v6 kotlin.jvm.internal.Ref$IntRef), (r9v22 kotlin.jvm.internal.Ref$IntRef) binds: [B:64:0x01d2, B:52:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016d: PHI (r10v6 java.nio.channels.ReadableByteChannel) = (r10v2 java.nio.channels.ReadableByteChannel), (r10v17 java.nio.channels.ReadableByteChannel) binds: [B:64:0x01d2, B:52:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016d: PHI (r11v4 java.nio.ByteBuffer) = (r11v1 java.nio.ByteBuffer), (r11v9 java.nio.ByteBuffer) binds: [B:64:0x01d2, B:52:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016d: PHI (r12v5 io.ktor.utils.io.ByteChannel) = (r12v1 io.ktor.utils.io.ByteChannel), (r12v13 io.ktor.utils.io.ByteChannel) binds: [B:64:0x01d2, B:52:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016d: PHI (r13v4 io.ktor.network.util.Timeout) = (r13v1 io.ktor.network.util.Timeout), (r13v12 io.ktor.network.util.Timeout) binds: [B:64:0x01d2, B:52:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016d: PHI (r14v5 io.ktor.network.selector.Selectable) = (r14v1 io.ktor.network.selector.Selectable), (r14v14 io.ktor.network.selector.Selectable) binds: [B:64:0x01d2, B:52:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016d: PHI (r15v6 io.ktor.network.selector.SelectorManager) = (r15v2 io.ktor.network.selector.SelectorManager), (r15v15 io.ktor.network.selector.SelectorManager) binds: [B:64:0x01d2, B:52:0x016a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x0075, blocks: (B:53:0x016d, B:55:0x0177, B:59:0x01a0, B:63:0x01d0, B:65:0x01d4, B:15:0x004b, B:18:0x0070), top: B:101:0x000e, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x0177 A[Catch: all -> 0x0075, TryCatch #1 {all -> 0x0075, blocks: (B:53:0x016d, B:55:0x0177, B:59:0x01a0, B:63:0x01d0, B:65:0x01d4, B:15:0x004b, B:18:0x0070), top: B:101:0x000e, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x018f  */
        /* JADX WARN: Code duplicated, block: B:58:0x0191  */
        /* JADX WARN: Code duplicated, block: B:61:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:62:0x01c1 A[PHI: r2 r9 r10 r11 r12 r13 r14 r15
  0x01c1: PHI (r2v12 io.ktor.network.selector.SelectorManager) = (r2v14 io.ktor.network.selector.SelectorManager), (r2v34 io.ktor.network.selector.SelectorManager) binds: [B:60:0x01bd, B:15:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x01c1: PHI (r9v7 io.ktor.network.selector.Selectable) = (r9v9 io.ktor.network.selector.Selectable), (r9v30 io.ktor.network.selector.Selectable) binds: [B:60:0x01bd, B:15:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x01c1: PHI (r10v3 io.ktor.utils.io.ByteChannel) = (r10v5 io.ktor.utils.io.ByteChannel), (r10v25 io.ktor.utils.io.ByteChannel) binds: [B:60:0x01bd, B:15:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x01c1: PHI (r11v2 java.nio.ByteBuffer) = (r11v3 java.nio.ByteBuffer), (r11v17 java.nio.ByteBuffer) binds: [B:60:0x01bd, B:15:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x01c1: PHI (r12v2 java.nio.channels.ReadableByteChannel) = (r12v4 java.nio.channels.ReadableByteChannel), (r12v21 java.nio.channels.ReadableByteChannel) binds: [B:60:0x01bd, B:15:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x01c1: PHI (r13v2 io.ktor.network.util.Timeout) = (r13v3 io.ktor.network.util.Timeout), (r13v20 io.ktor.network.util.Timeout) binds: [B:60:0x01bd, B:15:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x01c1: PHI (r14v2 kotlin.jvm.internal.Ref$IntRef) = (r14v4 kotlin.jvm.internal.Ref$IntRef), (r14v22 kotlin.jvm.internal.Ref$IntRef) binds: [B:60:0x01bd, B:15:0x004b] A[DONT_GENERATE, DONT_INLINE]
  0x01c1: PHI (r15v3 io.ktor.network.util.Timeout) = (r15v5 io.ktor.network.util.Timeout), (r15v19 io.ktor.network.util.Timeout) binds: [B:60:0x01bd, B:15:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:65:0x01d4 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #1 {all -> 0x0075, blocks: (B:53:0x016d, B:55:0x0177, B:59:0x01a0, B:63:0x01d0, B:65:0x01d4, B:15:0x004b, B:18:0x0070), top: B:101:0x000e, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x01de A[Catch: all -> 0x024a, TryCatch #2 {all -> 0x024a, blocks: (B:10:0x001e, B:84:0x023e, B:36:0x00f1, B:38:0x0102, B:40:0x010c, B:44:0x0133, B:48:0x0161, B:67:0x01d9, B:69:0x01de, B:71:0x01e5, B:81:0x020f, B:51:0x0167, B:66:0x01d6, B:85:0x0246, B:86:0x0249, B:23:0x0094, B:26:0x00b5, B:29:0x00c1, B:31:0x00c5, B:34:0x00d1, B:53:0x016d, B:55:0x0177, B:59:0x01a0, B:63:0x01d0, B:65:0x01d4, B:15:0x004b, B:18:0x0070), top: B:101:0x000e, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x01e5 A[Catch: all -> 0x024a, TRY_LEAVE, TryCatch #2 {all -> 0x024a, blocks: (B:10:0x001e, B:84:0x023e, B:36:0x00f1, B:38:0x0102, B:40:0x010c, B:44:0x0133, B:48:0x0161, B:67:0x01d9, B:69:0x01de, B:71:0x01e5, B:81:0x020f, B:51:0x0167, B:66:0x01d6, B:85:0x0246, B:86:0x0249, B:23:0x0094, B:26:0x00b5, B:29:0x00c1, B:31:0x00c5, B:34:0x00d1, B:53:0x016d, B:55:0x0177, B:59:0x01a0, B:63:0x01d0, B:65:0x01d4, B:15:0x004b, B:18:0x0070), top: B:101:0x000e, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x01fd A[Catch: ClosedChannelException -> 0x020c, TRY_ENTER, TryCatch #0 {ClosedChannelException -> 0x020c, blocks: (B:74:0x01f5, B:77:0x01fd, B:78:0x0203), top: B:99:0x01f5 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0203 A[Catch: ClosedChannelException -> 0x020c, TRY_LEAVE, TryCatch #0 {ClosedChannelException -> 0x020c, blocks: (B:74:0x01f5, B:77:0x01fd, B:78:0x0203), top: B:99:0x01f5 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x020f A[Catch: all -> 0x024a, TRY_ENTER, TryCatch #2 {all -> 0x024a, blocks: (B:10:0x001e, B:84:0x023e, B:36:0x00f1, B:38:0x0102, B:40:0x010c, B:44:0x0133, B:48:0x0161, B:67:0x01d9, B:69:0x01de, B:71:0x01e5, B:81:0x020f, B:51:0x0167, B:66:0x01d6, B:85:0x0246, B:86:0x0249, B:23:0x0094, B:26:0x00b5, B:29:0x00c1, B:31:0x00c5, B:34:0x00d1, B:53:0x016d, B:55:0x0177, B:59:0x01a0, B:63:0x01d0, B:65:0x01d4, B:15:0x004b, B:18:0x0070), top: B:101:0x000e, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:99:0x01f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0163 -> B:38:0x0102). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01d2 -> B:53:0x016d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x023b -> B:84:0x023e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 624
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt.C06761.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final WriterJob attachForReadingImpl(CoroutineScope coroutineScope, ByteChannel channel, ReadableByteChannel nioChannel, Selectable selectable, SelectorManager selector, ObjectPool<ByteBuffer> pool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(nioChannel, "nioChannel");
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(pool, "pool");
        return ByteWriteChannelOperationsKt.writer(coroutineScope, Dispatchers.getIO().plus(new CoroutineName("cio-from-nio-reader")), channel, new C06761(tCPClientSocketOptions, channel, selectable, pool.borrow(), pool, nioChannel, selector, null));
    }

    public static /* synthetic */ WriterJob attachForReadingDirectImpl$default(CoroutineScope coroutineScope, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 16) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForReadingDirectImpl(coroutineScope, byteChannel, readableByteChannel, selectable, selectorManager, tCPClientSocketOptions);
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: CIOReader.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1", f = "CIOReader.kt", i = {0, 1, 2, 3, 4, 4, 5, 5, 6, 6, 7, 7}, l = {ResolvedStyleKt.InheritedFlags, Publishing.CODEOWNER_GITHUB_TEAMS_FIELD_NUMBER, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 109, ResolvedStyleKt.InheritedFlags, Publishing.CODEOWNER_GITHUB_TEAMS_FIELD_NUMBER, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 109}, m = "invokeSuspend", n = {"timeout", "timeout", "timeout", "timeout", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ ReadableByteChannel $nioChannel;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Selectable selectable, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$selectable = selectable;
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$nioChannel = readableByteChannel;
            this.$selector = selectorManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectable, this.$socketOptions, this.$channel, this.$nioChannel, this.$selector, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:56:0x0182 A[Catch: all -> 0x0277, PHI: r1 r4 r5 r6 r7
  0x0182: PHI (r1v24 io.ktor.network.selector.SelectorManager) = 
  (r1v10 io.ktor.network.selector.SelectorManager)
  (r1v22 io.ktor.network.selector.SelectorManager)
  (r1v25 io.ktor.network.selector.SelectorManager)
 binds: [B:27:0x00d1, B:63:0x01b5, B:54:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x0182: PHI (r4v21 io.ktor.network.selector.Selectable) = 
  (r4v7 io.ktor.network.selector.Selectable)
  (r4v19 io.ktor.network.selector.Selectable)
  (r4v22 io.ktor.network.selector.Selectable)
 binds: [B:27:0x00d1, B:63:0x01b5, B:54:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x0182: PHI (r5v19 java.nio.channels.ReadableByteChannel) = 
  (r5v5 java.nio.channels.ReadableByteChannel)
  (r5v17 java.nio.channels.ReadableByteChannel)
  (r5v20 java.nio.channels.ReadableByteChannel)
 binds: [B:27:0x00d1, B:63:0x01b5, B:54:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x0182: PHI (r6v18 io.ktor.utils.io.ByteChannel) = (r6v4 io.ktor.utils.io.ByteChannel), (r6v16 io.ktor.utils.io.ByteChannel), (r6v19 io.ktor.utils.io.ByteChannel) binds: [B:27:0x00d1, B:63:0x01b5, B:54:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x0182: PHI (r7v19 io.ktor.network.util.Timeout) = (r7v5 io.ktor.network.util.Timeout), (r7v17 io.ktor.network.util.Timeout), (r7v20 io.ktor.network.util.Timeout) binds: [B:27:0x00d1, B:63:0x01b5, B:54:0x017e] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0277, blocks: (B:86:0x023a, B:41:0x012d, B:43:0x0135, B:45:0x013f, B:49:0x015f, B:51:0x0167, B:53:0x016d, B:56:0x0182, B:59:0x0197, B:62:0x01af, B:65:0x01b9, B:90:0x0246, B:91:0x0249, B:93:0x0251, B:103:0x0276, B:87:0x0240, B:88:0x0243, B:21:0x009f, B:24:0x00b8, B:27:0x00d1, B:30:0x00ea, B:33:0x00f6, B:35:0x0102, B:38:0x010e, B:7:0x002b, B:83:0x0230, B:77:0x0200, B:80:0x0216, B:85:0x0238, B:66:0x01bc, B:70:0x01dc, B:72:0x01e4, B:74:0x01ea, B:10:0x0048, B:13:0x0065, B:16:0x0082), top: B:118:0x0008, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0195  */
        /* JADX WARN: Code duplicated, block: B:59:0x0197 A[Catch: all -> 0x0277, PHI: r1 r4 r5 r6 r7
  0x0197: PHI (r1v23 io.ktor.network.selector.SelectorManager) = (r1v12 io.ktor.network.selector.SelectorManager), (r1v24 io.ktor.network.selector.SelectorManager) binds: [B:24:0x00b8, B:57:0x0193] A[DONT_GENERATE, DONT_INLINE]
  0x0197: PHI (r4v20 io.ktor.network.selector.Selectable) = (r4v9 io.ktor.network.selector.Selectable), (r4v21 io.ktor.network.selector.Selectable) binds: [B:24:0x00b8, B:57:0x0193] A[DONT_GENERATE, DONT_INLINE]
  0x0197: PHI (r5v18 java.nio.channels.ReadableByteChannel) = (r5v7 java.nio.channels.ReadableByteChannel), (r5v19 java.nio.channels.ReadableByteChannel) binds: [B:24:0x00b8, B:57:0x0193] A[DONT_GENERATE, DONT_INLINE]
  0x0197: PHI (r6v17 io.ktor.utils.io.ByteChannel) = (r6v6 io.ktor.utils.io.ByteChannel), (r6v18 io.ktor.utils.io.ByteChannel) binds: [B:24:0x00b8, B:57:0x0193] A[DONT_GENERATE, DONT_INLINE]
  0x0197: PHI (r7v18 io.ktor.network.util.Timeout) = (r7v7 io.ktor.network.util.Timeout), (r7v19 io.ktor.network.util.Timeout) binds: [B:24:0x00b8, B:57:0x0193] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0277, blocks: (B:86:0x023a, B:41:0x012d, B:43:0x0135, B:45:0x013f, B:49:0x015f, B:51:0x0167, B:53:0x016d, B:56:0x0182, B:59:0x0197, B:62:0x01af, B:65:0x01b9, B:90:0x0246, B:91:0x0249, B:93:0x0251, B:103:0x0276, B:87:0x0240, B:88:0x0243, B:21:0x009f, B:24:0x00b8, B:27:0x00d1, B:30:0x00ea, B:33:0x00f6, B:35:0x0102, B:38:0x010e, B:7:0x002b, B:83:0x0230, B:77:0x0200, B:80:0x0216, B:85:0x0238, B:66:0x01bc, B:70:0x01dc, B:72:0x01e4, B:74:0x01ea, B:10:0x0048, B:13:0x0065, B:16:0x0082), top: B:118:0x0008, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x01ad  */
        /* JADX WARN: Code duplicated, block: B:62:0x01af A[Catch: all -> 0x0277, PHI: r1 r4 r5 r6 r7 r14
  0x01af: PHI (r1v22 io.ktor.network.selector.SelectorManager) = (r1v14 io.ktor.network.selector.SelectorManager), (r1v23 io.ktor.network.selector.SelectorManager) binds: [B:21:0x009f, B:60:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r4v19 io.ktor.network.selector.Selectable) = (r4v11 io.ktor.network.selector.Selectable), (r4v20 io.ktor.network.selector.Selectable) binds: [B:21:0x009f, B:60:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r5v17 java.nio.channels.ReadableByteChannel) = (r5v9 java.nio.channels.ReadableByteChannel), (r5v18 java.nio.channels.ReadableByteChannel) binds: [B:21:0x009f, B:60:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r6v16 io.ktor.utils.io.ByteChannel) = (r6v8 io.ktor.utils.io.ByteChannel), (r6v17 io.ktor.utils.io.ByteChannel) binds: [B:21:0x009f, B:60:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r7v17 io.ktor.network.util.Timeout) = (r7v9 io.ktor.network.util.Timeout), (r7v18 io.ktor.network.util.Timeout) binds: [B:21:0x009f, B:60:0x01ab] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r14v15 java.lang.Object) = (r14v0 java.lang.Object), (r14v20 java.lang.Object) binds: [B:21:0x009f, B:60:0x01ab] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0277, blocks: (B:86:0x023a, B:41:0x012d, B:43:0x0135, B:45:0x013f, B:49:0x015f, B:51:0x0167, B:53:0x016d, B:56:0x0182, B:59:0x0197, B:62:0x01af, B:65:0x01b9, B:90:0x0246, B:91:0x0249, B:93:0x0251, B:103:0x0276, B:87:0x0240, B:88:0x0243, B:21:0x009f, B:24:0x00b8, B:27:0x00d1, B:30:0x00ea, B:33:0x00f6, B:35:0x0102, B:38:0x010e, B:7:0x002b, B:83:0x0230, B:77:0x0200, B:80:0x0216, B:85:0x0238, B:66:0x01bc, B:70:0x01dc, B:72:0x01e4, B:74:0x01ea, B:10:0x0048, B:13:0x0065, B:16:0x0082), top: B:118:0x0008, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x01b7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0167 -> B:41:0x012d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x016b -> B:41:0x012d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01b5 -> B:56:0x0182). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01b7 -> B:41:0x012d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01e4 -> B:85:0x0238). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01e8 -> B:85:0x0238). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x022d -> B:83:0x0230). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 686
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final WriterJob attachForReadingDirectImpl(CoroutineScope coroutineScope, ByteChannel channel, ReadableByteChannel nioChannel, Selectable selectable, SelectorManager selector, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(nioChannel, "nioChannel");
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        Intrinsics.checkNotNullParameter(selector, "selector");
        return ByteWriteChannelOperationsKt.writer(coroutineScope, Dispatchers.getIO().plus(new CoroutineName("cio-from-nio-reader")), channel, new AnonymousClass1(selectable, tCPClientSocketOptions, channel, nioChannel, selector, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object readFrom(ByteWriteChannel byteWriteChannel, final ReadableByteChannel readableByteChannel, Continuation<? super Integer> continuation) {
        C06771 c06771;
        Ref.IntRef intRef;
        if (continuation instanceof C06771) {
            c06771 = (C06771) continuation;
            if ((c06771.label & Integer.MIN_VALUE) != 0) {
                c06771.label -= Integer.MIN_VALUE;
            } else {
                c06771 = new C06771(continuation);
            }
        } else {
            c06771 = new C06771(continuation);
        }
        C06771 c06772 = c06771;
        Object obj = c06772.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c06772.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Ref.IntRef intRef2 = new Ref.IntRef();
            Function1 function1 = new Function1() { // from class: io.ktor.network.sockets.CIOReaderKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CIOReaderKt.readFrom$lambda$0(intRef2, readableByteChannel, (ByteBuffer) obj2);
                }
            };
            c06772.L$0 = intRef2;
            c06772.label = 1;
            if (ByteWriteChannelOperations_jvmKt.write$default(byteWriteChannel, 0, function1, c06772, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            intRef = intRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) c06772.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxInt(intRef.element);
    }

    static final Unit readFrom$lambda$0(Ref.IntRef intRef, ReadableByteChannel readableByteChannel, ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        intRef.element = readableByteChannel.read(buffer);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object selectForRead(Selectable selectable, SelectorManager selectorManager, Continuation<? super Unit> continuation) {
        selectable.interestOp(SelectInterest.READ, true);
        Object objSelect = selectorManager.select(selectable, SelectInterest.READ, continuation);
        return objSelect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSelect : Unit.INSTANCE;
    }
}
