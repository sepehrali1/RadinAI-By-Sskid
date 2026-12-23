package com.google.firebase.ai.ondevice.interop;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: FirebaseAIOnDeviceGenerativeModelFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceGenerativeModelFactory;", "", "newGenerativeModel", "Lcom/google/firebase/ai/ondevice/interop/GenerativeModel;", "generationConfig", "Lcom/google/firebase/ai/ondevice/interop/GenerationConfig;", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public interface FirebaseAIOnDeviceGenerativeModelFactory {
    @Deprecated(message = "Use newGenerativeModel(GenerationConfig?) instead", replaceWith = @ReplaceWith(expression = "newGenerativeModel(null)", imports = {}))
    GenerativeModel newGenerativeModel();

    GenerativeModel newGenerativeModel(GenerationConfig generationConfig);
}
