package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.FirebaseAIException;
import com.google.firebase.ai.type.GenerateContentResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: TemplateGenerativeModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/google/firebase/ai/type/GenerateContentResponse$Internal;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.TemplateGenerativeModel$generateContentWithHistoryStream$1", f = "TemplateGenerativeModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class TemplateGenerativeModel$generateContentWithHistoryStream$1 extends SuspendLambda implements Function3<FlowCollector<? super GenerateContentResponse.Internal>, Throwable, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;

    TemplateGenerativeModel$generateContentWithHistoryStream$1(Continuation<? super TemplateGenerativeModel$generateContentWithHistoryStream$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super GenerateContentResponse.Internal> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        TemplateGenerativeModel$generateContentWithHistoryStream$1 templateGenerativeModel$generateContentWithHistoryStream$1 = new TemplateGenerativeModel$generateContentWithHistoryStream$1(continuation);
        templateGenerativeModel$generateContentWithHistoryStream$1.L$0 = th;
        return templateGenerativeModel$generateContentWithHistoryStream$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai((Throwable) this.L$0);
    }
}
