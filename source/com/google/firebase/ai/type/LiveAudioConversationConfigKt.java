package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveAudioConversationConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"liveAudioConversationConfig", "Lcom/google/firebase/ai/type/LiveAudioConversationConfig;", "init", "Lkotlin/Function1;", "Lcom/google/firebase/ai/type/LiveAudioConversationConfig$Builder;", "", "Lkotlin/ExtensionFunctionType;", "com.google.firebase-ai-logic-firebase-ai"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LiveAudioConversationConfigKt {
    public static final LiveAudioConversationConfig liveAudioConversationConfig(Function1<? super LiveAudioConversationConfig.Builder, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        LiveAudioConversationConfig.Builder builder = LiveAudioConversationConfig.INSTANCE.builder();
        init.invoke(builder);
        return builder.build();
    }
}
