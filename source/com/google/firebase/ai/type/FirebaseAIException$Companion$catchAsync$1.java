package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.type.FirebaseAIException$Companion", f = "Exceptions.kt", i = {}, l = {63}, m = "catchAsync$com_google_firebase_ai_logic_firebase_ai", n = {}, s = {}, v = 1)
final class FirebaseAIException$Companion$catchAsync$1<T> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FirebaseAIException.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FirebaseAIException$Companion$catchAsync$1(FirebaseAIException.Companion companion, Continuation<? super FirebaseAIException$Companion$catchAsync$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.catchAsync$com_google_firebase_ai_logic_firebase_ai(null, this);
    }
}
