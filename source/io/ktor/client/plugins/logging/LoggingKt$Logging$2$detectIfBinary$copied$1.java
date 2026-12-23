package io.ktor.client.plugins.logging;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$detectIfBinary$copied$1", f = "Logging.kt", i = {2}, l = {180, 181, 182}, m = "invokeSuspend", n = {"copied"}, s = {"J$0"})
final class LoggingKt$Logging$2$detectIfBinary$copied$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    final /* synthetic */ ByteReadChannel $body;
    final /* synthetic */ ByteChannel $channel;
    final /* synthetic */ byte[] $firstChunk;
    final /* synthetic */ int $firstReadSize;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoggingKt$Logging$2$detectIfBinary$copied$1(ByteChannel byteChannel, byte[] bArr, int i, ByteReadChannel byteReadChannel, Continuation<? super LoggingKt$Logging$2$detectIfBinary$copied$1> continuation) {
        super(2, continuation);
        this.$channel = byteChannel;
        this.$firstChunk = bArr;
        this.$firstReadSize = i;
        this.$body = byteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoggingKt$Logging$2$detectIfBinary$copied$1(this.$channel, this.$firstChunk, this.$firstReadSize, this.$body, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
        return ((LoggingKt$Logging$2$detectIfBinary$copied$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        long jLongValue;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (ByteWriteChannelOperationsKt.writeFully(this.$channel, this.$firstChunk, 0, this.$firstReadSize, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                jLongValue = ((Number) obj).longValue();
                this.J$0 = jLongValue;
                this.label = 3;
                if (this.$channel.flushAndClose(this) != coroutine_suspended) {
                    j = jLongValue;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxLong(j);
        this.label = 2;
        obj = ByteReadChannelOperationsKt.copyTo(this.$body, this.$channel, this);
        if (obj != coroutine_suspended) {
            jLongValue = ((Number) obj).longValue();
            this.J$0 = jLongValue;
            this.label = 3;
            if (this.$channel.flushAndClose(this) != coroutine_suspended) {
                j = jLongValue;
                return Boxing.boxLong(j);
            }
        }
        return coroutine_suspended;
    }
}
