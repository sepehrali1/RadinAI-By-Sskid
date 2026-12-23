package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: RetrievalConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0003\u000f\u0010\u0011B!\b\u0000\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/google/firebase/ai/type/RetrievalConfig;", "", "latLng", "Lcom/google/firebase/ai/type/LatLng;", "languageCode", "", "<init>", "(Lcom/google/firebase/ai/type/LatLng;Ljava/lang/String;)V", "getLatLng$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/LatLng;", "getLanguageCode$com_google_firebase_ai_logic_firebase_ai", "()Ljava/lang/String;", "toInternal", "Lcom/google/firebase/ai/type/RetrievalConfig$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Builder", "Internal", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RetrievalConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String languageCode;
    private final LatLng latLng;

    /* JADX WARN: Multi-variable type inference failed */
    public RetrievalConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @JvmStatic
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    public RetrievalConfig(LatLng latLng, String str) {
        this.latLng = latLng;
        this.languageCode = str;
    }

    public /* synthetic */ RetrievalConfig(LatLng latLng, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : latLng, (i & 2) != 0 ? null : str);
    }

    /* JADX INFO: renamed from: getLatLng$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final LatLng getLatLng() {
        return this.latLng;
    }

    /* JADX INFO: renamed from: getLanguageCode$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        LatLng latLng = this.latLng;
        return new Internal(latLng != null ? latLng.toInternal$com_google_firebase_ai_logic_firebase_ai() : null, this.languageCode);
    }

    /* JADX INFO: compiled from: RetrievalConfig.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\n\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/google/firebase/ai/type/RetrievalConfig$Builder;", "", "<init>", "()V", "latLng", "Lcom/google/firebase/ai/type/LatLng;", "languageCode", "", "setLatLng", "setLanguageCode", "build", "Lcom/google/firebase/ai/type/RetrievalConfig;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Builder {
        public String languageCode;
        public LatLng latLng;

        public final Builder setLatLng(LatLng latLng) {
            this.latLng = latLng;
            return this;
        }

        public final Builder setLanguageCode(String languageCode) {
            this.languageCode = languageCode;
            return this;
        }

        public final RetrievalConfig build() {
            return new RetrievalConfig(this.latLng, this.languageCode);
        }
    }

    /* JADX INFO: compiled from: RetrievalConfig.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ%\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0002\b\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/google/firebase/ai/type/RetrievalConfig$Internal;", "", "latLng", "Lcom/google/firebase/ai/type/LatLng$Internal;", "languageCode", "", "<init>", "(Lcom/google/firebase/ai/type/LatLng$Internal;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/LatLng$Internal;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLatLng", "()Lcom/google/firebase/ai/type/LatLng$Internal;", "getLanguageCode", "()Ljava/lang/String;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final class Internal {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String languageCode;
        private final LatLng.Internal latLng;

        /* JADX WARN: Multi-variable type inference failed */
        public Internal() {
            this((LatLng.Internal) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        /* JADX INFO: compiled from: RetrievalConfig.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/RetrievalConfig$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/RetrievalConfig$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return RetrievalConfig$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, LatLng.Internal internal, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.latLng = null;
            } else {
                this.latLng = internal;
            }
            if ((i & 2) == 0) {
                this.languageCode = null;
            } else {
                this.languageCode = str;
            }
        }

        public Internal(LatLng.Internal internal, String str) {
            this.latLng = internal;
            this.languageCode = str;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.latLng != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, LatLng$Internal$$serializer.INSTANCE, self.latLng);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.languageCode == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.languageCode);
        }

        public /* synthetic */ Internal(LatLng.Internal internal, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : internal, (i & 2) != 0 ? null : str);
        }

        public final String getLanguageCode() {
            return this.languageCode;
        }

        public final LatLng.Internal getLatLng() {
            return this.latLng;
        }
    }

    /* JADX INFO: compiled from: RetrievalConfig.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/google/firebase/ai/type/RetrievalConfig$Companion;", "", "<init>", "()V", "builder", "Lcom/google/firebase/ai/type/RetrievalConfig$Builder;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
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
