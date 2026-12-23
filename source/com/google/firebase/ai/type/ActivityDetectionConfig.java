package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ActivityDetectionConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0004\u0019\u001a\u001b\u001cB;\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/google/firebase/ai/type/ActivityDetectionConfig;", "", "startSensitivity", "Lcom/google/firebase/ai/type/ActivityDetectionConfig$Sensitivity;", "endSensitivity", "prefixPaddingMs", "", "silenceDurationMs", "disabled", "", "<init>", "(Lcom/google/firebase/ai/type/ActivityDetectionConfig$Sensitivity;Lcom/google/firebase/ai/type/ActivityDetectionConfig$Sensitivity;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getStartSensitivity$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/ActivityDetectionConfig$Sensitivity;", "getEndSensitivity$com_google_firebase_ai_logic_firebase_ai", "getPrefixPaddingMs$com_google_firebase_ai_logic_firebase_ai", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSilenceDurationMs$com_google_firebase_ai_logic_firebase_ai", "getDisabled$com_google_firebase_ai_logic_firebase_ai", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "toInternal", "Lcom/google/firebase/ai/type/ActivityDetectionConfig$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Sensitivity", "Builder", "Internal", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ActivityDetectionConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean disabled;
    private final Sensitivity endSensitivity;
    private final Integer prefixPaddingMs;
    private final Integer silenceDurationMs;
    private final Sensitivity startSensitivity;

    public /* synthetic */ ActivityDetectionConfig(Sensitivity sensitivity, Sensitivity sensitivity2, Integer num, Integer num2, Boolean bool, DefaultConstructorMarker defaultConstructorMarker) {
        this(sensitivity, sensitivity2, num, num2, bool);
    }

    @JvmStatic
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    @JvmStatic
    public static final ActivityDetectionConfig disabled() {
        return INSTANCE.disabled();
    }

    private ActivityDetectionConfig(Sensitivity sensitivity, Sensitivity sensitivity2, Integer num, Integer num2, Boolean bool) {
        this.startSensitivity = sensitivity;
        this.endSensitivity = sensitivity2;
        this.prefixPaddingMs = num;
        this.silenceDurationMs = num2;
        this.disabled = bool;
    }

    /* JADX INFO: renamed from: getStartSensitivity$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final Sensitivity getStartSensitivity() {
        return this.startSensitivity;
    }

    /* JADX INFO: renamed from: getEndSensitivity$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final Sensitivity getEndSensitivity() {
        return this.endSensitivity;
    }

    /* JADX INFO: renamed from: getPrefixPaddingMs$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final Integer getPrefixPaddingMs() {
        return this.prefixPaddingMs;
    }

    /* JADX INFO: renamed from: getSilenceDurationMs$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final Integer getSilenceDurationMs() {
        return this.silenceDurationMs;
    }

    /* JADX INFO: renamed from: getDisabled$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final Boolean getDisabled() {
        return this.disabled;
    }

    /* JADX INFO: compiled from: ActivityDetectionConfig.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/google/firebase/ai/type/ActivityDetectionConfig$Sensitivity;", "", Values.VECTOR_MAP_VECTORS_KEY, "", "<init>", "(Ljava/lang/String;)V", "getValue$com_google_firebase_ai_logic_firebase_ai", "()Ljava/lang/String;", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Sensitivity {
        private final String value;
        public static final Sensitivity LOW = new Sensitivity("LOW");
        public static final Sensitivity HIGH = new Sensitivity("HIGH");

        private Sensitivity(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: getValue$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ActivityDetectionConfig.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/google/firebase/ai/type/ActivityDetectionConfig$Builder;", "", "<init>", "()V", "startSensitivity", "Lcom/google/firebase/ai/type/ActivityDetectionConfig$Sensitivity;", "endSensitivity", "prefixPaddingMs", "", "Ljava/lang/Integer;", "silenceDurationMs", "setStartSensitivity", "sensitivity", "setEndSensitivity", "setPrefixPaddingMs", "paddingMs", "setSilenceDurationMs", "durationMs", "build", "Lcom/google/firebase/ai/type/ActivityDetectionConfig;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Builder {
        public Sensitivity endSensitivity;
        public Integer prefixPaddingMs;
        public Integer silenceDurationMs;
        public Sensitivity startSensitivity;

        public final Builder setStartSensitivity(Sensitivity sensitivity) {
            Intrinsics.checkNotNullParameter(sensitivity, "sensitivity");
            this.startSensitivity = sensitivity;
            return this;
        }

        public final Builder setEndSensitivity(Sensitivity sensitivity) {
            Intrinsics.checkNotNullParameter(sensitivity, "sensitivity");
            this.endSensitivity = sensitivity;
            return this;
        }

        public final Builder setPrefixPaddingMs(int paddingMs) {
            this.prefixPaddingMs = Integer.valueOf(paddingMs);
            return this;
        }

        public final Builder setSilenceDurationMs(int durationMs) {
            this.silenceDurationMs = Integer.valueOf(durationMs);
            return this;
        }

        public final ActivityDetectionConfig build() {
            return new ActivityDetectionConfig(this.startSensitivity, this.endSensitivity, this.prefixPaddingMs, this.silenceDurationMs, null, null);
        }
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        Sensitivity sensitivity = this.startSensitivity;
        String str = sensitivity != null ? "START_SENSITIVITY_" + sensitivity.getValue() : null;
        Sensitivity sensitivity2 = this.endSensitivity;
        return new Internal(str, sensitivity2 != null ? "END_SENSITIVITY_" + sensitivity2.getValue() : null, this.prefixPaddingMs, this.silenceDurationMs, this.disabled);
    }

    /* JADX INFO: compiled from: ActivityDetectionConfig.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 12\u00020\u0001:\u000201BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJJ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010#J\u0014\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u00062"}, d2 = {"Lcom/google/firebase/ai/type/ActivityDetectionConfig$Internal;", "", "startSensitivity", "", "endSensitivity", "prefixPaddingMs", "", "silenceDurationMs", "disabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStartSensitivity$annotations", "()V", "getStartSensitivity", "()Ljava/lang/String;", "getEndSensitivity$annotations", "getEndSensitivity", "getPrefixPaddingMs", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSilenceDurationMs", "getDisabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/google/firebase/ai/type/ActivityDetectionConfig$Internal;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Boolean disabled;
        private final String endSensitivity;
        private final Integer prefixPaddingMs;
        private final Integer silenceDurationMs;
        private final String startSensitivity;

        public Internal() {
            this((String) null, (String) null, (Integer) null, (Integer) null, (Boolean) null, 31, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ Internal copy$default(Internal internal, String str, String str2, Integer num, Integer num2, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = internal.startSensitivity;
            }
            if ((i & 2) != 0) {
                str2 = internal.endSensitivity;
            }
            if ((i & 4) != 0) {
                num = internal.prefixPaddingMs;
            }
            if ((i & 8) != 0) {
                num2 = internal.silenceDurationMs;
            }
            if ((i & 16) != 0) {
                bool = internal.disabled;
            }
            Boolean bool2 = bool;
            Integer num3 = num;
            return internal.copy(str, str2, num3, num2, bool2);
        }

        @SerialName("endOfSpeechSensitivity")
        public static /* synthetic */ void getEndSensitivity$annotations() {
        }

        @SerialName("startOfSpeechSensitivity")
        public static /* synthetic */ void getStartSensitivity$annotations() {
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStartSensitivity() {
            return this.startSensitivity;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEndSensitivity() {
            return this.endSensitivity;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getPrefixPaddingMs() {
            return this.prefixPaddingMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getSilenceDurationMs() {
            return this.silenceDurationMs;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Boolean getDisabled() {
            return this.disabled;
        }

        public final Internal copy(String startSensitivity, String endSensitivity, Integer prefixPaddingMs, Integer silenceDurationMs, Boolean disabled) {
            return new Internal(startSensitivity, endSensitivity, prefixPaddingMs, silenceDurationMs, disabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.startSensitivity, internal.startSensitivity) && Intrinsics.areEqual(this.endSensitivity, internal.endSensitivity) && Intrinsics.areEqual(this.prefixPaddingMs, internal.prefixPaddingMs) && Intrinsics.areEqual(this.silenceDurationMs, internal.silenceDurationMs) && Intrinsics.areEqual(this.disabled, internal.disabled);
        }

        public int hashCode() {
            String str = this.startSensitivity;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.endSensitivity;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.prefixPaddingMs;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.silenceDurationMs;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Boolean bool = this.disabled;
            return iHashCode4 + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            return "Internal(startSensitivity=" + this.startSensitivity + ", endSensitivity=" + this.endSensitivity + ", prefixPaddingMs=" + this.prefixPaddingMs + ", silenceDurationMs=" + this.silenceDurationMs + ", disabled=" + this.disabled + ')';
        }

        /* JADX INFO: compiled from: ActivityDetectionConfig.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/ActivityDetectionConfig$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/ActivityDetectionConfig$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return ActivityDetectionConfig$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, String str, String str2, Integer num, Integer num2, Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.startSensitivity = null;
            } else {
                this.startSensitivity = str;
            }
            if ((i & 2) == 0) {
                this.endSensitivity = null;
            } else {
                this.endSensitivity = str2;
            }
            if ((i & 4) == 0) {
                this.prefixPaddingMs = null;
            } else {
                this.prefixPaddingMs = num;
            }
            if ((i & 8) == 0) {
                this.silenceDurationMs = null;
            } else {
                this.silenceDurationMs = num2;
            }
            if ((i & 16) == 0) {
                this.disabled = null;
            } else {
                this.disabled = bool;
            }
        }

        public Internal(String str, String str2, Integer num, Integer num2, Boolean bool) {
            this.startSensitivity = str;
            this.endSensitivity = str2;
            this.prefixPaddingMs = num;
            this.silenceDurationMs = num2;
            this.disabled = bool;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.startSensitivity != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.startSensitivity);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.endSensitivity != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.endSensitivity);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.prefixPaddingMs != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.prefixPaddingMs);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.silenceDurationMs != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.silenceDurationMs);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.disabled == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 4, BooleanSerializer.INSTANCE, self.disabled);
        }

        public /* synthetic */ Internal(String str, String str2, Integer num, Integer num2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : bool);
        }

        public final String getStartSensitivity() {
            return this.startSensitivity;
        }

        public final String getEndSensitivity() {
            return this.endSensitivity;
        }

        public final Integer getPrefixPaddingMs() {
            return this.prefixPaddingMs;
        }

        public final Integer getSilenceDurationMs() {
            return this.silenceDurationMs;
        }

        public final Boolean getDisabled() {
            return this.disabled;
        }
    }

    /* JADX INFO: compiled from: ActivityDetectionConfig.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ai/type/ActivityDetectionConfig$Companion;", "", "<init>", "()V", "builder", "Lcom/google/firebase/ai/type/ActivityDetectionConfig$Builder;", "disabled", "Lcom/google/firebase/ai/type/ActivityDetectionConfig;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Builder builder() {
            return new Builder();
        }

        @JvmStatic
        public final ActivityDetectionConfig disabled() {
            return new ActivityDetectionConfig(null, null, null, null, true, null);
        }
    }
}
