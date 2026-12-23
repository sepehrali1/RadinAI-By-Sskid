package com.google.firebase.ai.java;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.GenerateContentResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TemplateGenerativeModelFutures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.java.TemplateGenerativeModelFutures$FuturesImpl$generateContent$1", f = "TemplateGenerativeModelFutures.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class TemplateGenerativeModelFutures$FuturesImpl$generateContent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GenerateContentResponse>, Object> {
    final /* synthetic */ Map<String, Object> $inputs;
    final /* synthetic */ String $templateId;
    int label;
    final /* synthetic */ TemplateGenerativeModelFutures.FuturesImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TemplateGenerativeModelFutures$FuturesImpl$generateContent$1(TemplateGenerativeModelFutures.FuturesImpl futuresImpl, String str, Map<String, ? extends Object> map, Continuation<? super TemplateGenerativeModelFutures$FuturesImpl$generateContent$1> continuation) {
        super(2, continuation);
        this.this$0 = futuresImpl;
        this.$templateId = str;
        this.$inputs = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateGenerativeModelFutures$FuturesImpl$generateContent$1(this.this$0, this.$templateId, this.$inputs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GenerateContentResponse> continuation) {
        return ((TemplateGenerativeModelFutures$FuturesImpl$generateContent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        Object objGenerateContent = this.this$0.model.generateContent(this.$templateId, this.$inputs, this);
        return objGenerateContent == coroutine_suspended ? coroutine_suspended : objGenerateContent;
    }
}
