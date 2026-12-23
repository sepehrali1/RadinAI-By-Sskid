package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnDeviceConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/InferenceMode;", "", Values.VECTOR_MAP_VECTORS_KEY, "", "<init>", "(Ljava/lang/String;)V", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class InferenceMode {
    private final String value;
    public static final InferenceMode PREFER_ON_DEVICE = new InferenceMode("prefer on device");
    public static final InferenceMode PREFER_IN_CLOUD = new InferenceMode("prefer in cloud");
    public static final InferenceMode ONLY_ON_DEVICE = new InferenceMode("only on device");
    public static final InferenceMode ONLY_IN_CLOUD = new InferenceMode("only in cloud");

    private InferenceMode(String str) {
        this.value = str;
    }
}
