package com.google.firebase.ai.ondevice.interop;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenerationConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/ModelConfig;", "", "releaseStage", "Lcom/google/firebase/ai/ondevice/interop/ModelReleaseStage;", "preference", "Lcom/google/firebase/ai/ondevice/interop/ModelPreference;", "<init>", "(Lcom/google/firebase/ai/ondevice/interop/ModelReleaseStage;Lcom/google/firebase/ai/ondevice/interop/ModelPreference;)V", "getReleaseStage", "()Lcom/google/firebase/ai/ondevice/interop/ModelReleaseStage;", "getPreference", "()Lcom/google/firebase/ai/ondevice/interop/ModelPreference;", "equals", "", "other", "hashCode", "", "toString", "", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ModelConfig {
    private final ModelPreference preference;
    private final ModelReleaseStage releaseStage;

    /* JADX WARN: Multi-variable type inference failed */
    public ModelConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ModelConfig(ModelReleaseStage releaseStage, ModelPreference preference) {
        Intrinsics.checkNotNullParameter(releaseStage, "releaseStage");
        Intrinsics.checkNotNullParameter(preference, "preference");
        this.releaseStage = releaseStage;
        this.preference = preference;
    }

    public /* synthetic */ ModelConfig(ModelReleaseStage modelReleaseStage, ModelPreference modelPreference, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ModelReleaseStage.STABLE : modelReleaseStage, (i & 2) != 0 ? ModelPreference.FULL : modelPreference);
    }

    public final ModelReleaseStage getReleaseStage() {
        return this.releaseStage;
    }

    public final ModelPreference getPreference() {
        return this.preference;
    }

    public boolean equals(Object other) {
        if (!(other instanceof ModelConfig)) {
            return false;
        }
        ModelConfig modelConfig = (ModelConfig) other;
        return this.releaseStage == modelConfig.releaseStage && this.preference == modelConfig.preference;
    }

    public int hashCode() {
        return (this.releaseStage.hashCode() * 31) + this.preference.hashCode();
    }

    public String toString() {
        return "ModelConfig(releaseStage=" + this.releaseStage + ", preference=" + this.preference + ')';
    }
}
