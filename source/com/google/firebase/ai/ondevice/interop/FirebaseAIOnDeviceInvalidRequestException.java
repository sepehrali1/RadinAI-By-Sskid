package com.google.firebase.ai.ondevice.interop;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FirebaseAIOnDeviceException.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceInvalidRequestException;", "Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceException;", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class FirebaseAIOnDeviceInvalidRequestException extends FirebaseAIOnDeviceException {
    /* JADX WARN: Multi-variable type inference failed */
    public FirebaseAIOnDeviceInvalidRequestException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ FirebaseAIOnDeviceInvalidRequestException(Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : exc);
    }

    public FirebaseAIOnDeviceInvalidRequestException(Exception exc) {
        super("Invalid on-device request", exc);
    }
}
