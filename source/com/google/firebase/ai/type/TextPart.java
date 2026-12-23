package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Part.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B/\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/ai/type/TextPart;", "Lcom/google/firebase/ai/type/Part;", ContentType.Text.TYPE, "", "isThought", "", "thoughtSignature", "speechMetadata", "Lcom/google/firebase/ai/type/SpeechMetadata;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lcom/google/firebase/ai/type/SpeechMetadata;)V", "(Ljava/lang/String;)V", "(Ljava/lang/String;Lcom/google/firebase/ai/type/SpeechMetadata;)V", "getText", "()Ljava/lang/String;", "()Z", "getThoughtSignature", "getSpeechMetadata$annotations", "()V", "getSpeechMetadata", "()Lcom/google/firebase/ai/type/SpeechMetadata;", "Companion", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TextPart implements Part {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isThought;
    private final SpeechMetadata speechMetadata;
    private final String text;
    private final String thoughtSignature;

    @JvmStatic
    public static final TextPart createWithThinking(String str, boolean z, String str2) {
        return INSTANCE.createWithThinking(str, z, str2);
    }

    public static /* synthetic */ void getSpeechMetadata$annotations() {
    }

    public TextPart(String text, boolean z, String str, SpeechMetadata speechMetadata) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.isThought = z;
        this.thoughtSignature = str;
        this.speechMetadata = speechMetadata;
    }

    public /* synthetic */ TextPart(String str, boolean z, String str2, SpeechMetadata speechMetadata, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, (i & 8) != 0 ? null : speechMetadata);
    }

    public final String getText() {
        return this.text;
    }

    @Override // com.google.firebase.ai.type.Part
    /* JADX INFO: renamed from: isThought, reason: from getter */
    public boolean getIsThought() {
        return this.isThought;
    }

    public final String getThoughtSignature() {
        return this.thoughtSignature;
    }

    public final SpeechMetadata getSpeechMetadata() {
        return this.speechMetadata;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextPart(String text) {
        this(text, false, null, null, 8, null);
        Intrinsics.checkNotNullParameter(text, "text");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextPart(String text, SpeechMetadata speechMetadata) {
        this(text, false, null, speechMetadata);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speechMetadata, "speechMetadata");
    }

    /* JADX INFO: compiled from: Part.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\u000b"}, d2 = {"Lcom/google/firebase/ai/type/TextPart$Companion;", "", "<init>", "()V", "createWithThinking", "Lcom/google/firebase/ai/type/TextPart;", ContentType.Text.TYPE, "", "isThought", "", "thoughtSignature", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TextPart createWithThinking(String text, boolean isThought, String thoughtSignature) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new TextPart(text, isThought, thoughtSignature, null, 8, null);
        }
    }

    /* JADX INFO: compiled from: Part.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J<\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006-"}, d2 = {"Lcom/google/firebase/ai/type/TextPart$Internal;", "Lcom/google/firebase/ai/type/InternalPart;", ContentType.Text.TYPE, "", "thought", "", "thoughtSignature", "speechMetadata", "Lcom/google/firebase/ai/type/SpeechMetadataInternal;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/google/firebase/ai/type/SpeechMetadataInternal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/google/firebase/ai/type/SpeechMetadataInternal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getText", "()Ljava/lang/String;", "getThought", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getThoughtSignature", "getSpeechMetadata", "()Lcom/google/firebase/ai/type/SpeechMetadataInternal;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/google/firebase/ai/type/SpeechMetadataInternal;)Lcom/google/firebase/ai/type/TextPart$Internal;", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal implements InternalPart {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SpeechMetadataInternal speechMetadata;
        private final String text;
        private final Boolean thought;
        private final String thoughtSignature;

        public static /* synthetic */ Internal copy$default(Internal internal, String str, Boolean bool, String str2, SpeechMetadataInternal speechMetadataInternal, int i, Object obj) {
            if ((i & 1) != 0) {
                str = internal.text;
            }
            if ((i & 2) != 0) {
                bool = internal.thought;
            }
            if ((i & 4) != 0) {
                str2 = internal.thoughtSignature;
            }
            if ((i & 8) != 0) {
                speechMetadataInternal = internal.speechMetadata;
            }
            return internal.copy(str, bool, str2, speechMetadataInternal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getThought() {
            return this.thought;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getThoughtSignature() {
            return this.thoughtSignature;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final SpeechMetadataInternal getSpeechMetadata() {
            return this.speechMetadata;
        }

        public final Internal copy(String text, Boolean thought, String thoughtSignature, SpeechMetadataInternal speechMetadata) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Internal(text, thought, thoughtSignature, speechMetadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.text, internal.text) && Intrinsics.areEqual(this.thought, internal.thought) && Intrinsics.areEqual(this.thoughtSignature, internal.thoughtSignature) && Intrinsics.areEqual(this.speechMetadata, internal.speechMetadata);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            Boolean bool = this.thought;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            String str = this.thoughtSignature;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            SpeechMetadataInternal speechMetadataInternal = this.speechMetadata;
            return iHashCode3 + (speechMetadataInternal != null ? speechMetadataInternal.hashCode() : 0);
        }

        public String toString() {
            return "Internal(text=" + this.text + ", thought=" + this.thought + ", thoughtSignature=" + this.thoughtSignature + ", speechMetadata=" + this.speechMetadata + ')';
        }

        /* JADX INFO: compiled from: Part.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/TextPart$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/TextPart$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return TextPart$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, String str, Boolean bool, String str2, SpeechMetadataInternal speechMetadataInternal, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, TextPart$Internal$$serializer.INSTANCE.getDescriptor());
            }
            this.text = str;
            if ((i & 2) == 0) {
                this.thought = null;
            } else {
                this.thought = bool;
            }
            if ((i & 4) == 0) {
                this.thoughtSignature = null;
            } else {
                this.thoughtSignature = str2;
            }
            if ((i & 8) == 0) {
                this.speechMetadata = null;
            } else {
                this.speechMetadata = speechMetadataInternal;
            }
        }

        public Internal(String text, Boolean bool, String str, SpeechMetadataInternal speechMetadataInternal) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.thought = bool;
            this.thoughtSignature = str;
            this.speechMetadata = speechMetadataInternal;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.text);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.thought != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, BooleanSerializer.INSTANCE, self.thought);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.thoughtSignature != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.thoughtSignature);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.speechMetadata == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 3, SpeechMetadataInternal$$serializer.INSTANCE, self.speechMetadata);
        }

        public /* synthetic */ Internal(String str, Boolean bool, String str2, SpeechMetadataInternal speechMetadataInternal, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : speechMetadataInternal);
        }

        public final String getText() {
            return this.text;
        }

        public final Boolean getThought() {
            return this.thought;
        }

        public final String getThoughtSignature() {
            return this.thoughtSignature;
        }

        public final SpeechMetadataInternal getSpeechMetadata() {
            return this.speechMetadata;
        }
    }
}
