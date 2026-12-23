package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.api.Publishing;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TemplateChat.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.TemplateChat", f = "TemplateChat.kt", i = {0, 1, 1, 1}, l = {Publishing.REST_REFERENCE_DOCUMENTATION_URI_FIELD_NUMBER, 116, 117}, m = "sendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai", n = {"tempHistory", "tempHistory", "response", "destination$iv$iv"}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 1)
final class TemplateChat$sendMessageWithFunctionHandling$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateChat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TemplateChat$sendMessageWithFunctionHandling$1(TemplateChat templateChat, Continuation<? super TemplateChat$sendMessageWithFunctionHandling$1> continuation) {
        super(continuation);
        this.this$0 = templateChat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.sendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai(null, this);
    }
}
