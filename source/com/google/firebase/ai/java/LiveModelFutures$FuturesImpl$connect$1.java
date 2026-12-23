package com.google.firebase.ai.java;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.LiveGenerativeModel;
import com.google.firebase.ai.type.LiveSession;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LiveModelFutures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/firebase/ai/java/LiveSessionFutures;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.java.LiveModelFutures$FuturesImpl$connect$1", f = "LiveModelFutures.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class LiveModelFutures$FuturesImpl$connect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveSessionFutures>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ LiveModelFutures.FuturesImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LiveModelFutures$FuturesImpl$connect$1(LiveModelFutures.FuturesImpl futuresImpl, Continuation<? super LiveModelFutures$FuturesImpl$connect$1> continuation) {
        super(2, continuation);
        this.this$0 = futuresImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveModelFutures$FuturesImpl$connect$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveSessionFutures> continuation) {
        return ((LiveModelFutures$FuturesImpl$connect$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LiveSessionFutures.Companion companion;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LiveSessionFutures.Companion companion2 = LiveSessionFutures.INSTANCE;
            this.L$0 = companion2;
            this.label = 1;
            Object objConnect$default = LiveGenerativeModel.connect$default(this.this$0.model, null, this, 1, null);
            if (objConnect$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objConnect$default;
            companion = companion2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (LiveSessionFutures.Companion) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return companion.from((LiveSession) obj);
    }
}
