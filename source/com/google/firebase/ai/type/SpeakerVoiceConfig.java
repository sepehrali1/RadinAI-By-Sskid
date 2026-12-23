package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: SpeechConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/google/firebase/ai/type/SpeakerVoiceConfig;", "", "speaker", "", "voice", "Lcom/google/firebase/ai/type/Voice;", "<init>", "(Ljava/lang/String;Lcom/google/firebase/ai/type/Voice;)V", "getSpeaker", "()Ljava/lang/String;", "getVoice", "()Lcom/google/firebase/ai/type/Voice;", "toInternal", "Lcom/google/firebase/ai/type/SpeakerVoiceConfig$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class SpeakerVoiceConfig {
    private final String speaker;
    private final Voice voice;

    public SpeakerVoiceConfig(String speaker, Voice voice) {
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        Intrinsics.checkNotNullParameter(voice, "voice");
        this.speaker = speaker;
        this.voice = voice;
    }

    public final String getSpeaker() {
        return this.speaker;
    }

    public final Voice getVoice() {
        return this.voice;
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        return new Internal(this.speaker, new VoiceConfigInternal(this.voice.toInternal$com_google_firebase_ai_logic_firebase_ai()));
    }

    /* JADX INFO: compiled from: SpeechConfig.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lcom/google/firebase/ai/type/SpeakerVoiceConfig$Internal;", "", "speaker", "", "voiceConfig", "Lcom/google/firebase/ai/type/VoiceConfigInternal;", "<init>", "(Ljava/lang/String;Lcom/google/firebase/ai/type/VoiceConfigInternal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/google/firebase/ai/type/VoiceConfigInternal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSpeaker", "()Ljava/lang/String;", "getVoiceConfig", "()Lcom/google/firebase/ai/type/VoiceConfigInternal;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String speaker;
        private final VoiceConfigInternal voiceConfig;

        public static /* synthetic */ Internal copy$default(Internal internal, String str, VoiceConfigInternal voiceConfigInternal, int i, Object obj) {
            if ((i & 1) != 0) {
                str = internal.speaker;
            }
            if ((i & 2) != 0) {
                voiceConfigInternal = internal.voiceConfig;
            }
            return internal.copy(str, voiceConfigInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSpeaker() {
            return this.speaker;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VoiceConfigInternal getVoiceConfig() {
            return this.voiceConfig;
        }

        public final Internal copy(String speaker, VoiceConfigInternal voiceConfig) {
            Intrinsics.checkNotNullParameter(speaker, "speaker");
            Intrinsics.checkNotNullParameter(voiceConfig, "voiceConfig");
            return new Internal(speaker, voiceConfig);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.speaker, internal.speaker) && Intrinsics.areEqual(this.voiceConfig, internal.voiceConfig);
        }

        public int hashCode() {
            return (this.speaker.hashCode() * 31) + this.voiceConfig.hashCode();
        }

        public String toString() {
            return "Internal(speaker=" + this.speaker + ", voiceConfig=" + this.voiceConfig + ')';
        }

        /* JADX INFO: compiled from: SpeechConfig.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/SpeakerVoiceConfig$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/SpeakerVoiceConfig$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return SpeakerVoiceConfig$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, String str, VoiceConfigInternal voiceConfigInternal, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, SpeakerVoiceConfig$Internal$$serializer.INSTANCE.getDescriptor());
            }
            this.speaker = str;
            this.voiceConfig = voiceConfigInternal;
        }

        public Internal(String speaker, VoiceConfigInternal voiceConfig) {
            Intrinsics.checkNotNullParameter(speaker, "speaker");
            Intrinsics.checkNotNullParameter(voiceConfig, "voiceConfig");
            this.speaker = speaker;
            this.voiceConfig = voiceConfig;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.speaker);
            output.encodeSerializableElement(serialDesc, 1, VoiceConfigInternal$$serializer.INSTANCE, self.voiceConfig);
        }

        public final String getSpeaker() {
            return this.speaker;
        }

        public final VoiceConfigInternal getVoiceConfig() {
            return this.voiceConfig;
        }
    }
}
