package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B+\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/google/firebase/ai/type/PromptBlockedException;", "Lcom/google/firebase/ai/type/FirebaseAIException;", "response", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "cause", "", ContentType.Message.TYPE, "", "<init>", "(Lcom/google/firebase/ai/type/GenerateContentResponse;Ljava/lang/Throwable;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getResponse", "()Lcom/google/firebase/ai/type/GenerateContentResponse;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class PromptBlockedException extends FirebaseAIException {
    private final GenerateContentResponse response;

    public /* synthetic */ PromptBlockedException(GenerateContentResponse generateContentResponse, Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(generateContentResponse, (i & 2) != 0 ? null : th, (i & 4) != 0 ? null : str);
    }

    public final GenerateContentResponse getResponse() {
        return this.response;
    }

    public PromptBlockedException(GenerateContentResponse generateContentResponse, Throwable th, String str) {
        PromptFeedback promptFeedback;
        BlockReason blockReason;
        String name;
        StringBuilder sb = new StringBuilder("Prompt was blocked: ");
        if (generateContentResponse != null && (promptFeedback = generateContentResponse.getPromptFeedback()) != null && (blockReason = promptFeedback.getBlockReason()) != null && (name = blockReason.getName()) != null) {
            str = name;
        }
        super(sb.append(str).toString(), th);
        this.response = generateContentResponse;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PromptBlockedException(String message, Throwable th) {
        this(null, th, message);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public /* synthetic */ PromptBlockedException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }
}
