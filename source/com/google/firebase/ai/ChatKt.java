package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.TextPart;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Chat.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"hasContent", "", "Lcom/google/firebase/ai/type/TextPart;", "com.google.firebase-ai-logic-firebase-ai"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ChatKt {
    private static final boolean hasContent(TextPart textPart) {
        if (textPart.getText().length() > 0) {
            return true;
        }
        String thoughtSignature = textPart.getThoughtSignature();
        return !(thoughtSignature == null || StringsKt.isBlank(thoughtSignature));
    }
}
