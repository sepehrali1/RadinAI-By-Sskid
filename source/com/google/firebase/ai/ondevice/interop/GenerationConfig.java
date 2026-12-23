package com.google.firebase.ai.ondevice.interop;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenerationConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/GenerationConfig;", "", "modelConfig", "Lcom/google/firebase/ai/ondevice/interop/ModelConfig;", "<init>", "(Lcom/google/firebase/ai/ondevice/interop/ModelConfig;)V", "getModelConfig", "()Lcom/google/firebase/ai/ondevice/interop/ModelConfig;", "toString", "", "equals", "", "other", "hashCode", "", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GenerationConfig {
    private final ModelConfig modelConfig;

    public GenerationConfig(ModelConfig modelConfig) {
        Intrinsics.checkNotNullParameter(modelConfig, "modelConfig");
        this.modelConfig = modelConfig;
    }

    public final ModelConfig getModelConfig() {
        return this.modelConfig;
    }

    public String toString() {
        return "GenerationConfig(modelConfig=" + this.modelConfig + ')';
    }

    public boolean equals(Object other) {
        return (other instanceof GenerationConfig) && Intrinsics.areEqual(this.modelConfig, ((GenerationConfig) other).modelConfig);
    }

    public int hashCode() {
        return this.modelConfig.hashCode();
    }
}
