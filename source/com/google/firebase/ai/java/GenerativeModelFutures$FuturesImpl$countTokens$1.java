package com.google.firebase.ai.java;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.api.Publishing;
import com.google.firebase.ai.GenerativeModel;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.CountTokensResponse;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GenerativeModelFutures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/firebase/ai/type/CountTokensResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.java.GenerativeModelFutures$FuturesImpl$countTokens$1", f = "GenerativeModelFutures.kt", i = {}, l = {Publishing.DOC_TAG_PREFIX_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class GenerativeModelFutures$FuturesImpl$countTokens$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CountTokensResponse>, Object> {
    final /* synthetic */ Content $prompt;
    final /* synthetic */ Content[] $prompts;
    int label;
    final /* synthetic */ GenerativeModelFutures.FuturesImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GenerativeModelFutures$FuturesImpl$countTokens$1(GenerativeModelFutures.FuturesImpl futuresImpl, Content content, Content[] contentArr, Continuation<? super GenerativeModelFutures$FuturesImpl$countTokens$1> continuation) {
        super(2, continuation);
        this.this$0 = futuresImpl;
        this.$prompt = content;
        this.$prompts = contentArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenerativeModelFutures$FuturesImpl$countTokens$1(this.this$0, this.$prompt, this.$prompts, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CountTokensResponse> continuation) {
        return ((GenerativeModelFutures$FuturesImpl$countTokens$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        GenerativeModel generativeModel = this.this$0.model;
        Content content = this.$prompt;
        Content[] contentArr = this.$prompts;
        this.label = 1;
        Object objCountTokens = generativeModel.countTokens(content, (Content[]) Arrays.copyOf(contentArr, contentArr.length), this);
        return objCountTokens == coroutine_suspended ? coroutine_suspended : objCountTokens;
    }
}
