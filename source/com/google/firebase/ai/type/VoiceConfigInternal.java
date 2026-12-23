package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: Voice.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/google/firebase/ai/type/VoiceConfigInternal;", "", "prebuiltVoiceConfig", "Lcom/google/firebase/ai/type/PrebuiltVoiceInternal;", "<init>", "(Lcom/google/firebase/ai/type/PrebuiltVoiceInternal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/PrebuiltVoiceInternal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPrebuiltVoiceConfig", "()Lcom/google/firebase/ai/type/PrebuiltVoiceInternal;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Serializable
public final /* data */ class VoiceConfigInternal {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PrebuiltVoiceInternal prebuiltVoiceConfig;

    public static /* synthetic */ VoiceConfigInternal copy$default(VoiceConfigInternal voiceConfigInternal, PrebuiltVoiceInternal prebuiltVoiceInternal, int i, Object obj) {
        if ((i & 1) != 0) {
            prebuiltVoiceInternal = voiceConfigInternal.prebuiltVoiceConfig;
        }
        return voiceConfigInternal.copy(prebuiltVoiceInternal);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PrebuiltVoiceInternal getPrebuiltVoiceConfig() {
        return this.prebuiltVoiceConfig;
    }

    public final VoiceConfigInternal copy(PrebuiltVoiceInternal prebuiltVoiceConfig) {
        Intrinsics.checkNotNullParameter(prebuiltVoiceConfig, "prebuiltVoiceConfig");
        return new VoiceConfigInternal(prebuiltVoiceConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VoiceConfigInternal) && Intrinsics.areEqual(this.prebuiltVoiceConfig, ((VoiceConfigInternal) other).prebuiltVoiceConfig);
    }

    public int hashCode() {
        return this.prebuiltVoiceConfig.hashCode();
    }

    public String toString() {
        return "VoiceConfigInternal(prebuiltVoiceConfig=" + this.prebuiltVoiceConfig + ')';
    }

    /* JADX INFO: compiled from: Voice.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/VoiceConfigInternal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/VoiceConfigInternal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<VoiceConfigInternal> serializer() {
            return VoiceConfigInternal$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ VoiceConfigInternal(int i, PrebuiltVoiceInternal prebuiltVoiceInternal, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, VoiceConfigInternal$$serializer.INSTANCE.getDescriptor());
        }
        this.prebuiltVoiceConfig = prebuiltVoiceInternal;
    }

    public VoiceConfigInternal(PrebuiltVoiceInternal prebuiltVoiceConfig) {
        Intrinsics.checkNotNullParameter(prebuiltVoiceConfig, "prebuiltVoiceConfig");
        this.prebuiltVoiceConfig = prebuiltVoiceConfig;
    }

    public final PrebuiltVoiceInternal getPrebuiltVoiceConfig() {
        return this.prebuiltVoiceConfig;
    }
}
