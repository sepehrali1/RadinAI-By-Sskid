package com.google.firebase.ai.java;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.FunctionCallPart;
import com.google.firebase.ai.type.FunctionResponsePart;
import com.google.firebase.ai.type.Transcription;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LiveSessionFutures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.java.LiveSessionFutures$FuturesImpl$startAudioConversation$7", f = "LiveSessionFutures.kt", i = {}, l = {365}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class LiveSessionFutures$FuturesImpl$startAudioConversation$7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $enableInterruptions;
    final /* synthetic */ Function1<FunctionCallPart, FunctionResponsePart> $functionCallHandler;
    final /* synthetic */ Function2<Transcription, Transcription, Unit> $transcriptHandler;
    int label;
    final /* synthetic */ LiveSessionFutures.FuturesImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LiveSessionFutures$FuturesImpl$startAudioConversation$7(LiveSessionFutures.FuturesImpl futuresImpl, Function1<? super FunctionCallPart, FunctionResponsePart> function1, Function2<? super Transcription, ? super Transcription, Unit> function2, boolean z, Continuation<? super LiveSessionFutures$FuturesImpl$startAudioConversation$7> continuation) {
        super(2, continuation);
        this.this$0 = futuresImpl;
        this.$functionCallHandler = function1;
        this.$transcriptHandler = function2;
        this.$enableInterruptions = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveSessionFutures$FuturesImpl$startAudioConversation$7(this.this$0, this.$functionCallHandler, this.$transcriptHandler, this.$enableInterruptions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LiveSessionFutures$FuturesImpl$startAudioConversation$7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.this$0.session.startAudioConversation(this.$functionCallHandler, this.$transcriptHandler, this.$enableInterruptions, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
