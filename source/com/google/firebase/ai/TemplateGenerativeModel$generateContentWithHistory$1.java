package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TemplateGenerativeModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.TemplateGenerativeModel", f = "TemplateGenerativeModel.kt", i = {}, l = {129}, m = "generateContentWithHistory$com_google_firebase_ai_logic_firebase_ai", n = {}, s = {}, v = 1)
final class TemplateGenerativeModel$generateContentWithHistory$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateGenerativeModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TemplateGenerativeModel$generateContentWithHistory$1(TemplateGenerativeModel templateGenerativeModel, Continuation<? super TemplateGenerativeModel$generateContentWithHistory$1> continuation) {
        super(continuation);
        this.this$0 = templateGenerativeModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.generateContentWithHistory$com_google_firebase_ai_logic_firebase_ai(null, null, null, this);
    }
}
