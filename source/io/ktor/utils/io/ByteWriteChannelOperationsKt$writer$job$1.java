package io.ktor.utils.io;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: ByteWriteChannelOperations.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "io.ktor.utils.io.ByteWriteChannelOperationsKt$writer$job$1", f = "ByteWriteChannelOperations.kt", i = {0, 0, 1, 3, 5}, l = {179, 189, 190, 189, 190, 189, 190}, m = "invokeSuspend", n = {"$this$launch", "nested", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$1", "L$0", "L$0", "L$0"})
final class ByteWriteChannelOperationsKt$writer$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<WriterScope, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ ByteChannel $channel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ByteWriteChannelOperationsKt$writer$job$1(Function2<? super WriterScope, ? super Continuation<? super Unit>, ? extends Object> function2, ByteChannel byteChannel, Continuation<? super ByteWriteChannelOperationsKt$writer$job$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$channel = byteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ByteWriteChannelOperationsKt$writer$job$1 byteWriteChannelOperationsKt$writer$job$1 = new ByteWriteChannelOperationsKt$writer$job$1(this.$block, this.$channel, continuation);
        byteWriteChannelOperationsKt$writer$job$1.L$0 = obj;
        return byteWriteChannelOperationsKt$writer$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ByteWriteChannelOperationsKt$writer$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009e A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #0 {all -> 0x00e4, blocks: (B:19:0x0050, B:25:0x008d, B:27:0x009e, B:22:0x0068), top: B:68:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:48:0x0112  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.CompletableJob] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlinx.coroutines.CompletableJob] */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ByteChannel byteChannel;
        Unit unit;
        ByteChannel byteChannel2;
        Throwable th;
        Throwable th2;
        CoroutineScope coroutineScope;
        ByteChannel byteChannel3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        try {
            try {
                switch (r1) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        coroutineScope = (CoroutineScope) this.L$0;
                        CompletableJob completableJobJob = JobKt.Job(JobKt.getJob(coroutineScope.getCoroutineContext()));
                        Function2<WriterScope, Continuation<? super Unit>, Object> function2 = this.$block;
                        WriterScope writerScope = new WriterScope(this.$channel, coroutineScope.getCoroutineContext().plus(completableJobJob));
                        this.L$0 = coroutineScope;
                        this.L$1 = completableJobJob;
                        this.label = 1;
                        r1 = completableJobJob;
                        if (function2.invoke(writerScope, this) != coroutine_suspended) {
                            r1.complete();
                            if (JobKt.getJob(coroutineScope.getCoroutineContext()).isCancelled()) {
                                this.$channel.cancel(JobKt.getJob(coroutineScope.getCoroutineContext()).getCancellationException());
                            }
                            this.L$0 = coroutineScope;
                            this.L$1 = null;
                            this.label = 2;
                            if (r1.join(this) != coroutine_suspended) {
                                byteChannel3 = this.$channel;
                                Result.Companion companion = Result.INSTANCE;
                                this.L$0 = null;
                                this.label = 3;
                                if (byteChannel3.flushAndClose(this) == coroutine_suspended) {
                                }
                                unit = Unit.INSTANCE;
                                Result.m9345constructorimpl(unit);
                                return Unit.INSTANCE;
                            }
                            break;
                        }
                        return coroutine_suspended;
                    case 1:
                        CompletableJob completableJob = (CompletableJob) this.L$1;
                        coroutineScope = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r1 = completableJob;
                        r1.complete();
                        if (JobKt.getJob(coroutineScope.getCoroutineContext()).isCancelled()) {
                            this.$channel.cancel(JobKt.getJob(coroutineScope.getCoroutineContext()).getCancellationException());
                            break;
                        }
                        this.L$0 = coroutineScope;
                        this.L$1 = null;
                        this.label = 2;
                        if (r1.join(this) != coroutine_suspended) {
                            byteChannel3 = this.$channel;
                            Result.Companion companion2 = Result.INSTANCE;
                            this.L$0 = null;
                            this.label = 3;
                            if (byteChannel3.flushAndClose(this) == coroutine_suspended) {
                            }
                            unit = Unit.INSTANCE;
                            Result.m9345constructorimpl(unit);
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 2:
                        ResultKt.throwOnFailure(obj);
                        byteChannel3 = this.$channel;
                        Result.Companion companion3 = Result.INSTANCE;
                        this.L$0 = null;
                        this.label = 3;
                        if (byteChannel3.flushAndClose(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        unit = Unit.INSTANCE;
                        Result.m9345constructorimpl(unit);
                        return Unit.INSTANCE;
                    case 3:
                        ResultKt.throwOnFailure(obj);
                        unit = Unit.INSTANCE;
                        Result.m9345constructorimpl(unit);
                        return Unit.INSTANCE;
                    case 4:
                        ResultKt.throwOnFailure(obj);
                        byteChannel = this.$channel;
                        Result.Companion companion4 = Result.INSTANCE;
                        this.L$0 = null;
                        this.label = 5;
                        if (byteChannel.flushAndClose(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        unit = Unit.INSTANCE;
                        Result.m9345constructorimpl(unit);
                        return Unit.INSTANCE;
                    case 5:
                        ResultKt.throwOnFailure(obj);
                        unit = Unit.INSTANCE;
                        Result.m9345constructorimpl(unit);
                        return Unit.INSTANCE;
                    case 6:
                        Throwable th3 = (Throwable) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        th = th3;
                        byteChannel2 = this.$channel;
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            this.L$0 = th;
                            this.L$1 = null;
                            this.label = 7;
                            if (byteChannel2.flushAndClose(this) != coroutine_suspended) {
                                th2 = th;
                                Result.m9345constructorimpl(Unit.INSTANCE);
                                throw th2;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th4) {
                            Throwable th5 = th;
                            th = th4;
                            th2 = th5;
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m9345constructorimpl(ResultKt.createFailure(th));
                            throw th2;
                        }
                    case 7:
                        th2 = (Throwable) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Result.m9345constructorimpl(Unit.INSTANCE);
                            throw th2;
                        } catch (Throwable th6) {
                            th = th6;
                            Result.Companion companion7 = Result.INSTANCE;
                            Result.m9345constructorimpl(ResultKt.createFailure(th));
                            throw th2;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th7) {
                try {
                    JobKt.cancel((Job) r1, "Exception thrown while writing to channel", th7);
                    this.$channel.cancel(th7);
                    this.L$0 = coroutineScope;
                    this.L$1 = null;
                    this.label = 4;
                    if (r1.join(this) != coroutine_suspended) {
                        byteChannel = this.$channel;
                        Result.Companion companion8 = Result.INSTANCE;
                        this.L$0 = null;
                        this.label = 5;
                        if (byteChannel.flushAndClose(this) == coroutine_suspended) {
                        }
                        unit = Unit.INSTANCE;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    this.L$0 = coroutineScope;
                    this.L$1 = th;
                    this.label = 6;
                    if (r1.join(this) != coroutine_suspended) {
                        byteChannel2 = this.$channel;
                        Result.Companion companion9 = Result.INSTANCE;
                        this.L$0 = th;
                        this.L$1 = null;
                        this.label = 7;
                        if (byteChannel2.flushAndClose(this) != coroutine_suspended) {
                            th2 = th;
                            Result.m9345constructorimpl(Unit.INSTANCE);
                            throw th2;
                        }
                    }
                }
                return coroutine_suspended;
            }
        } catch (Throwable th9) {
            Result.Companion companion10 = Result.INSTANCE;
            Result.m9345constructorimpl(ResultKt.createFailure(th9));
        }
    }
}
