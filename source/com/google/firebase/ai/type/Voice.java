package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Voice.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/google/firebase/ai/type/Voice;", "", "voiceName", "", "<init>", "(Ljava/lang/String;)V", "getVoiceName", "()Ljava/lang/String;", "toInternal", "Lcom/google/firebase/ai/type/PrebuiltVoiceInternal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class Voice {
    private final String voiceName;

    public Voice(String voiceName) {
        Intrinsics.checkNotNullParameter(voiceName, "voiceName");
        this.voiceName = voiceName;
    }

    public final String getVoiceName() {
        return this.voiceName;
    }

    public final PrebuiltVoiceInternal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        return new PrebuiltVoiceInternal(this.voiceName);
    }
}
