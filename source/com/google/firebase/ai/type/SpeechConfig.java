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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SpeechConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B-\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\nB\u001d\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/google/firebase/ai/type/SpeechConfig;", "", "voice", "Lcom/google/firebase/ai/type/Voice;", "multiSpeakerVoiceConfig", "Lcom/google/firebase/ai/type/MultiSpeakerVoiceConfig;", "languageCode", "", "<init>", "(Lcom/google/firebase/ai/type/Voice;Lcom/google/firebase/ai/type/MultiSpeakerVoiceConfig;Ljava/lang/String;)V", "(Lcom/google/firebase/ai/type/Voice;Ljava/lang/String;)V", "(Lcom/google/firebase/ai/type/MultiSpeakerVoiceConfig;Ljava/lang/String;)V", "getVoice", "()Lcom/google/firebase/ai/type/Voice;", "getMultiSpeakerVoiceConfig", "()Lcom/google/firebase/ai/type/MultiSpeakerVoiceConfig;", "getLanguageCode", "()Ljava/lang/String;", "toInternal", "Lcom/google/firebase/ai/type/SpeechConfig$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class SpeechConfig {
    private final String languageCode;
    private final MultiSpeakerVoiceConfig multiSpeakerVoiceConfig;
    private final Voice voice;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SpeechConfig(MultiSpeakerVoiceConfig multiSpeakerVoiceConfig) {
        this(multiSpeakerVoiceConfig, (String) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        Intrinsics.checkNotNullParameter(multiSpeakerVoiceConfig, "multiSpeakerVoiceConfig");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SpeechConfig(Voice voice) {
        this(voice, (String) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        Intrinsics.checkNotNullParameter(voice, "voice");
    }

    private SpeechConfig(Voice voice, MultiSpeakerVoiceConfig multiSpeakerVoiceConfig, String str) {
        this.voice = voice;
        this.multiSpeakerVoiceConfig = multiSpeakerVoiceConfig;
        this.languageCode = str;
    }

    /* synthetic */ SpeechConfig(Voice voice, MultiSpeakerVoiceConfig multiSpeakerVoiceConfig, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : voice, (i & 2) != 0 ? null : multiSpeakerVoiceConfig, (i & 4) != 0 ? null : str);
    }

    public final Voice getVoice() {
        return this.voice;
    }

    public final MultiSpeakerVoiceConfig getMultiSpeakerVoiceConfig() {
        return this.multiSpeakerVoiceConfig;
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public /* synthetic */ SpeechConfig(Voice voice, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voice, (i & 2) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpeechConfig(Voice voice, String str) {
        this(voice, null, str);
        Intrinsics.checkNotNullParameter(voice, "voice");
    }

    public /* synthetic */ SpeechConfig(MultiSpeakerVoiceConfig multiSpeakerVoiceConfig, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(multiSpeakerVoiceConfig, (i & 2) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpeechConfig(MultiSpeakerVoiceConfig multiSpeakerVoiceConfig, String str) {
        this(null, multiSpeakerVoiceConfig, str);
        Intrinsics.checkNotNullParameter(multiSpeakerVoiceConfig, "multiSpeakerVoiceConfig");
    }

    /* JADX INFO: compiled from: SpeechConfig.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0002&'B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/google/firebase/ai/type/SpeechConfig$Internal;", "", "voiceConfig", "Lcom/google/firebase/ai/type/VoiceConfigInternal;", "multiSpeakerVoiceConfig", "Lcom/google/firebase/ai/type/MultiSpeakerVoiceConfig$Internal;", "languageCode", "", "<init>", "(Lcom/google/firebase/ai/type/VoiceConfigInternal;Lcom/google/firebase/ai/type/MultiSpeakerVoiceConfig$Internal;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/VoiceConfigInternal;Lcom/google/firebase/ai/type/MultiSpeakerVoiceConfig$Internal;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVoiceConfig", "()Lcom/google/firebase/ai/type/VoiceConfigInternal;", "getMultiSpeakerVoiceConfig", "()Lcom/google/firebase/ai/type/MultiSpeakerVoiceConfig$Internal;", "getLanguageCode", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String languageCode;
        private final MultiSpeakerVoiceConfig.Internal multiSpeakerVoiceConfig;
        private final VoiceConfigInternal voiceConfig;

        public Internal() {
            this((VoiceConfigInternal) null, (MultiSpeakerVoiceConfig.Internal) null, (String) null, 7, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ Internal copy$default(Internal internal, VoiceConfigInternal voiceConfigInternal, MultiSpeakerVoiceConfig.Internal internal2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                voiceConfigInternal = internal.voiceConfig;
            }
            if ((i & 2) != 0) {
                internal2 = internal.multiSpeakerVoiceConfig;
            }
            if ((i & 4) != 0) {
                str = internal.languageCode;
            }
            return internal.copy(voiceConfigInternal, internal2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VoiceConfigInternal getVoiceConfig() {
            return this.voiceConfig;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MultiSpeakerVoiceConfig.Internal getMultiSpeakerVoiceConfig() {
            return this.multiSpeakerVoiceConfig;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLanguageCode() {
            return this.languageCode;
        }

        public final Internal copy(VoiceConfigInternal voiceConfig, MultiSpeakerVoiceConfig.Internal multiSpeakerVoiceConfig, String languageCode) {
            return new Internal(voiceConfig, multiSpeakerVoiceConfig, languageCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.voiceConfig, internal.voiceConfig) && Intrinsics.areEqual(this.multiSpeakerVoiceConfig, internal.multiSpeakerVoiceConfig) && Intrinsics.areEqual(this.languageCode, internal.languageCode);
        }

        public int hashCode() {
            VoiceConfigInternal voiceConfigInternal = this.voiceConfig;
            int iHashCode = (voiceConfigInternal == null ? 0 : voiceConfigInternal.hashCode()) * 31;
            MultiSpeakerVoiceConfig.Internal internal = this.multiSpeakerVoiceConfig;
            int iHashCode2 = (iHashCode + (internal == null ? 0 : internal.hashCode())) * 31;
            String str = this.languageCode;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Internal(voiceConfig=" + this.voiceConfig + ", multiSpeakerVoiceConfig=" + this.multiSpeakerVoiceConfig + ", languageCode=" + this.languageCode + ')';
        }

        /* JADX INFO: compiled from: SpeechConfig.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/SpeechConfig$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/SpeechConfig$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return SpeechConfig$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, VoiceConfigInternal voiceConfigInternal, MultiSpeakerVoiceConfig.Internal internal, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.voiceConfig = null;
            } else {
                this.voiceConfig = voiceConfigInternal;
            }
            if ((i & 2) == 0) {
                this.multiSpeakerVoiceConfig = null;
            } else {
                this.multiSpeakerVoiceConfig = internal;
            }
            if ((i & 4) == 0) {
                this.languageCode = null;
            } else {
                this.languageCode = str;
            }
        }

        public Internal(VoiceConfigInternal voiceConfigInternal, MultiSpeakerVoiceConfig.Internal internal, String str) {
            this.voiceConfig = voiceConfigInternal;
            this.multiSpeakerVoiceConfig = internal;
            this.languageCode = str;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.voiceConfig != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, VoiceConfigInternal$$serializer.INSTANCE, self.voiceConfig);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.multiSpeakerVoiceConfig != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, MultiSpeakerVoiceConfig$Internal$$serializer.INSTANCE, self.multiSpeakerVoiceConfig);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.languageCode == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.languageCode);
        }

        public /* synthetic */ Internal(VoiceConfigInternal voiceConfigInternal, MultiSpeakerVoiceConfig.Internal internal, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : voiceConfigInternal, (i & 2) != 0 ? null : internal, (i & 4) != 0 ? null : str);
        }

        public final VoiceConfigInternal getVoiceConfig() {
            return this.voiceConfig;
        }

        public final MultiSpeakerVoiceConfig.Internal getMultiSpeakerVoiceConfig() {
            return this.multiSpeakerVoiceConfig;
        }

        public final String getLanguageCode() {
            return this.languageCode;
        }
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        PrebuiltVoiceInternal internal$com_google_firebase_ai_logic_firebase_ai;
        Voice voice = this.voice;
        VoiceConfigInternal voiceConfigInternal = (voice == null || (internal$com_google_firebase_ai_logic_firebase_ai = voice.toInternal$com_google_firebase_ai_logic_firebase_ai()) == null) ? null : new VoiceConfigInternal(internal$com_google_firebase_ai_logic_firebase_ai);
        MultiSpeakerVoiceConfig multiSpeakerVoiceConfig = this.multiSpeakerVoiceConfig;
        return new Internal(voiceConfigInternal, multiSpeakerVoiceConfig != null ? multiSpeakerVoiceConfig.toInternal$com_google_firebase_ai_logic_firebase_ai() : null, this.languageCode);
    }
}
