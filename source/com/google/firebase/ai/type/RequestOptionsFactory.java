package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestOptionsFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/google/firebase/ai/type/RequestOptionsFactory;", "", "<init>", "()V", "createWithCustomHeader", "Lcom/google/firebase/ai/type/RequestOptions;", "baseOptions", "customApiClientHeader", "", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RequestOptionsFactory {
    public static final RequestOptionsFactory INSTANCE = new RequestOptionsFactory();

    private RequestOptionsFactory() {
    }

    public final RequestOptions createWithCustomHeader(RequestOptions baseOptions, String customApiClientHeader) {
        Intrinsics.checkNotNullParameter(baseOptions, "baseOptions");
        Intrinsics.checkNotNullParameter(customApiClientHeader, "customApiClientHeader");
        return new RequestOptions(baseOptions.getTimeout(), baseOptions.getEndpoint(), baseOptions.getApiVersion(), baseOptions.getAutoFunctionCallingTurnLimit(), customApiClientHeader, null);
    }
}
