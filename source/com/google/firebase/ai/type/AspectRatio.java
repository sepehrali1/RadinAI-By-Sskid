package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import kotlin.Metadata;

/* JADX INFO: compiled from: AspectRatio.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/google/firebase/ai/type/AspectRatio;", "", Values.VECTOR_MAP_VECTORS_KEY, "", "<init>", "(Ljava/lang/String;)V", "getValue$com_google_firebase_ai_logic_firebase_ai", "()Ljava/lang/String;", "toInternal", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AspectRatio {
    private final String value;
    public static final AspectRatio SQUARE_1x1 = new AspectRatio("1:1");
    public static final AspectRatio PORTRAIT_2x3 = new AspectRatio("2:3");
    public static final AspectRatio LANDSCAPE_3x2 = new AspectRatio("3:2");
    public static final AspectRatio PORTRAIT_3x4 = new AspectRatio("3:4");
    public static final AspectRatio LANDSCAPE_4x3 = new AspectRatio("4:3");
    public static final AspectRatio PORTRAIT_4x5 = new AspectRatio("4:5");
    public static final AspectRatio LANDSCAPE_5x4 = new AspectRatio("5:4");
    public static final AspectRatio PORTRAIT_9x16 = new AspectRatio("9:16");
    public static final AspectRatio LANDSCAPE_16x9 = new AspectRatio("16:9");
    public static final AspectRatio LANDSCAPE_21x9 = new AspectRatio("21:9");

    private AspectRatio(String str) {
        this.value = str;
    }

    /* JADX INFO: renamed from: getValue$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final String toInternal$com_google_firebase_ai_logic_firebase_ai() {
        return this.value;
    }
}
