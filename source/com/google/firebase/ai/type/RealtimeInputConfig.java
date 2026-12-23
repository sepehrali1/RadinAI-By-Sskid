package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import io.ktor.http.ContentDisposition;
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

/* JADX INFO: compiled from: RealtimeInputConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0005\u0013\u0014\u0015\u0016\u0017B'\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/ai/type/RealtimeInputConfig;", "", "automaticActivityDetection", "Lcom/google/firebase/ai/type/ActivityDetectionConfig;", "activityHandling", "Lcom/google/firebase/ai/type/RealtimeInputConfig$ActivityHandling;", "turnCoverage", "Lcom/google/firebase/ai/type/RealtimeInputConfig$TurnCoverage;", "<init>", "(Lcom/google/firebase/ai/type/ActivityDetectionConfig;Lcom/google/firebase/ai/type/RealtimeInputConfig$ActivityHandling;Lcom/google/firebase/ai/type/RealtimeInputConfig$TurnCoverage;)V", "getAutomaticActivityDetection$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/ActivityDetectionConfig;", "getActivityHandling$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/RealtimeInputConfig$ActivityHandling;", "getTurnCoverage$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/RealtimeInputConfig$TurnCoverage;", "toInternal", "Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "ActivityHandling", "TurnCoverage", "Builder", "Internal", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RealtimeInputConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ActivityHandling activityHandling;
    private final ActivityDetectionConfig automaticActivityDetection;
    private final TurnCoverage turnCoverage;

    public /* synthetic */ RealtimeInputConfig(ActivityDetectionConfig activityDetectionConfig, ActivityHandling activityHandling, TurnCoverage turnCoverage, DefaultConstructorMarker defaultConstructorMarker) {
        this(activityDetectionConfig, activityHandling, turnCoverage);
    }

    @JvmStatic
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    private RealtimeInputConfig(ActivityDetectionConfig activityDetectionConfig, ActivityHandling activityHandling, TurnCoverage turnCoverage) {
        this.automaticActivityDetection = activityDetectionConfig;
        this.activityHandling = activityHandling;
        this.turnCoverage = turnCoverage;
    }

    /* JADX INFO: renamed from: getAutomaticActivityDetection$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final ActivityDetectionConfig getAutomaticActivityDetection() {
        return this.automaticActivityDetection;
    }

    /* JADX INFO: renamed from: getActivityHandling$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final ActivityHandling getActivityHandling() {
        return this.activityHandling;
    }

    /* JADX INFO: renamed from: getTurnCoverage$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final TurnCoverage getTurnCoverage() {
        return this.turnCoverage;
    }

    /* JADX INFO: compiled from: RealtimeInputConfig.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/google/firebase/ai/type/RealtimeInputConfig$ActivityHandling;", "", Values.VECTOR_MAP_VECTORS_KEY, "", "<init>", "(Ljava/lang/String;)V", "getValue$com_google_firebase_ai_logic_firebase_ai", "()Ljava/lang/String;", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class ActivityHandling {
        public static final ActivityHandling INTERRUPT = new ActivityHandling("START_OF_ACTIVITY_INTERRUPTS");
        public static final ActivityHandling NO_INTERRUPT = new ActivityHandling("NO_INTERRUPTION");
        private final String value;

        private ActivityHandling(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: getValue$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RealtimeInputConfig.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/google/firebase/ai/type/RealtimeInputConfig$TurnCoverage;", "", Values.VECTOR_MAP_VECTORS_KEY, "", "<init>", "(Ljava/lang/String;)V", "getValue$com_google_firebase_ai_logic_firebase_ai", "()Ljava/lang/String;", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class TurnCoverage {
        private final String value;
        public static final TurnCoverage ONLY_ACTIVITY = new TurnCoverage("TURN_INCLUDES_ONLY_ACTIVITY");
        public static final TurnCoverage ALL_INPUT = new TurnCoverage("TURN_INCLUDES_ALL_INPUT");

        private TurnCoverage(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: getValue$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RealtimeInputConfig.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\tJ\u0006\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/google/firebase/ai/type/RealtimeInputConfig$Builder;", "", "<init>", "()V", "automaticActivityDetection", "Lcom/google/firebase/ai/type/ActivityDetectionConfig;", "activityHandling", "Lcom/google/firebase/ai/type/RealtimeInputConfig$ActivityHandling;", "turnCoverage", "Lcom/google/firebase/ai/type/RealtimeInputConfig$TurnCoverage;", "setAutomaticActivityDetection", "config", "setActivityHandling", ContentDisposition.Parameters.Handling, "setTurnCoverage", "coverage", "build", "Lcom/google/firebase/ai/type/RealtimeInputConfig;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Builder {
        public ActivityHandling activityHandling;
        public ActivityDetectionConfig automaticActivityDetection;
        public TurnCoverage turnCoverage;

        public final Builder setAutomaticActivityDetection(ActivityDetectionConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.automaticActivityDetection = config;
            return this;
        }

        public final Builder setActivityHandling(ActivityHandling handling) {
            Intrinsics.checkNotNullParameter(handling, "handling");
            this.activityHandling = handling;
            return this;
        }

        public final Builder setTurnCoverage(TurnCoverage coverage) {
            Intrinsics.checkNotNullParameter(coverage, "coverage");
            this.turnCoverage = coverage;
            return this;
        }

        public final RealtimeInputConfig build() {
            return new RealtimeInputConfig(this.automaticActivityDetection, this.activityHandling, this.turnCoverage, null);
        }
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        ActivityDetectionConfig activityDetectionConfig = this.automaticActivityDetection;
        ActivityDetectionConfig.Internal internal$com_google_firebase_ai_logic_firebase_ai = activityDetectionConfig != null ? activityDetectionConfig.toInternal$com_google_firebase_ai_logic_firebase_ai() : null;
        ActivityHandling activityHandling = this.activityHandling;
        String value = activityHandling != null ? activityHandling.getValue() : null;
        TurnCoverage turnCoverage = this.turnCoverage;
        return new Internal(internal$com_google_firebase_ai_logic_firebase_ai, value, turnCoverage != null ? turnCoverage.getValue() : null);
    }

    /* JADX INFO: compiled from: RealtimeInputConfig.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 %2\u00020\u0001:\u0002$%B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006&"}, d2 = {"Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal;", "", "automaticActivityDetection", "Lcom/google/firebase/ai/type/ActivityDetectionConfig$Internal;", "activityHandling", "", "turnCoverage", "<init>", "(Lcom/google/firebase/ai/type/ActivityDetectionConfig$Internal;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/ActivityDetectionConfig$Internal;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAutomaticActivityDetection", "()Lcom/google/firebase/ai/type/ActivityDetectionConfig$Internal;", "getActivityHandling", "()Ljava/lang/String;", "getTurnCoverage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String activityHandling;
        private final ActivityDetectionConfig.Internal automaticActivityDetection;
        private final String turnCoverage;

        public Internal() {
            this((ActivityDetectionConfig.Internal) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ Internal copy$default(Internal internal, ActivityDetectionConfig.Internal internal2, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                internal2 = internal.automaticActivityDetection;
            }
            if ((i & 2) != 0) {
                str = internal.activityHandling;
            }
            if ((i & 4) != 0) {
                str2 = internal.turnCoverage;
            }
            return internal.copy(internal2, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ActivityDetectionConfig.Internal getAutomaticActivityDetection() {
            return this.automaticActivityDetection;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getActivityHandling() {
            return this.activityHandling;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTurnCoverage() {
            return this.turnCoverage;
        }

        public final Internal copy(ActivityDetectionConfig.Internal automaticActivityDetection, String activityHandling, String turnCoverage) {
            return new Internal(automaticActivityDetection, activityHandling, turnCoverage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.automaticActivityDetection, internal.automaticActivityDetection) && Intrinsics.areEqual(this.activityHandling, internal.activityHandling) && Intrinsics.areEqual(this.turnCoverage, internal.turnCoverage);
        }

        public int hashCode() {
            ActivityDetectionConfig.Internal internal = this.automaticActivityDetection;
            int iHashCode = (internal == null ? 0 : internal.hashCode()) * 31;
            String str = this.activityHandling;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.turnCoverage;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Internal(automaticActivityDetection=" + this.automaticActivityDetection + ", activityHandling=" + this.activityHandling + ", turnCoverage=" + this.turnCoverage + ')';
        }

        /* JADX INFO: compiled from: RealtimeInputConfig.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return RealtimeInputConfig$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, ActivityDetectionConfig.Internal internal, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.automaticActivityDetection = null;
            } else {
                this.automaticActivityDetection = internal;
            }
            if ((i & 2) == 0) {
                this.activityHandling = null;
            } else {
                this.activityHandling = str;
            }
            if ((i & 4) == 0) {
                this.turnCoverage = null;
            } else {
                this.turnCoverage = str2;
            }
        }

        public Internal(ActivityDetectionConfig.Internal internal, String str, String str2) {
            this.automaticActivityDetection = internal;
            this.activityHandling = str;
            this.turnCoverage = str2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.automaticActivityDetection != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, ActivityDetectionConfig$Internal$$serializer.INSTANCE, self.automaticActivityDetection);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.activityHandling != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.activityHandling);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.turnCoverage == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.turnCoverage);
        }

        public /* synthetic */ Internal(ActivityDetectionConfig.Internal internal, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : internal, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
        }

        public final ActivityDetectionConfig.Internal getAutomaticActivityDetection() {
            return this.automaticActivityDetection;
        }

        public final String getActivityHandling() {
            return this.activityHandling;
        }

        public final String getTurnCoverage() {
            return this.turnCoverage;
        }
    }

    /* JADX INFO: compiled from: RealtimeInputConfig.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/google/firebase/ai/type/RealtimeInputConfig$Companion;", "", "<init>", "()V", "builder", "Lcom/google/firebase/ai/type/RealtimeInputConfig$Builder;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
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
    }
}
