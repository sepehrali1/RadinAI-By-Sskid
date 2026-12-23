package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;

/* JADX INFO: compiled from: TemplateTool.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\r\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\tR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/google/firebase/ai/type/TemplateToolConfig;", "", "retrievalConfig", "Lcom/google/firebase/ai/type/RetrievalConfig;", "<init>", "(Lcom/google/firebase/ai/type/RetrievalConfig;)V", "()V", "toInternal", "Lcom/google/firebase/ai/type/ToolConfig$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TemplateToolConfig {
    private final RetrievalConfig retrievalConfig;

    public TemplateToolConfig(RetrievalConfig retrievalConfig) {
        this.retrievalConfig = retrievalConfig;
    }

    public TemplateToolConfig() {
        this(null);
    }

    public final ToolConfig.Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        RetrievalConfig retrievalConfig = this.retrievalConfig;
        return new ToolConfig.Internal(null, retrievalConfig != null ? retrievalConfig.toInternal$com_google_firebase_ai_logic_firebase_ai() : null);
    }
}
