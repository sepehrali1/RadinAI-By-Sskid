package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.ondevice.interop.GenerationConfig;
import com.google.firebase.ai.ondevice.interop.ModelConfig;
import com.google.firebase.ai.ondevice.interop.ModelPreference;
import com.google.firebase.ai.ondevice.interop.ModelReleaseStage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnDeviceConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toInterop", "Lcom/google/firebase/ai/ondevice/interop/GenerationConfig;", "Lcom/google/firebase/ai/OnDeviceModelOption;", "com.google.firebase-ai-logic-firebase-ai"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class OnDeviceConfigKt {
    public static final GenerationConfig toInterop(OnDeviceModelOption onDeviceModelOption) {
        Intrinsics.checkNotNullParameter(onDeviceModelOption, "<this>");
        if (Intrinsics.areEqual(onDeviceModelOption, OnDeviceModelOption.STABLE)) {
            return new GenerationConfig(new ModelConfig(ModelReleaseStage.STABLE, ModelPreference.FULL));
        }
        if (Intrinsics.areEqual(onDeviceModelOption, OnDeviceModelOption.PREVIEW)) {
            return new GenerationConfig(new ModelConfig(ModelReleaseStage.PREVIEW, ModelPreference.FULL));
        }
        if (Intrinsics.areEqual(onDeviceModelOption, OnDeviceModelOption.PREVIEW_FAST)) {
            return new GenerationConfig(new ModelConfig(ModelReleaseStage.PREVIEW, ModelPreference.FAST));
        }
        throw new IllegalArgumentException("Unknown option");
    }
}
