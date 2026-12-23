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

/* JADX INFO: compiled from: Candidate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\fB!\b\u0000\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/google/firebase/ai/type/GroundingChunk;", "", "web", "Lcom/google/firebase/ai/type/WebGroundingChunk;", "maps", "Lcom/google/firebase/ai/type/GoogleMapsGroundingChunk;", "<init>", "(Lcom/google/firebase/ai/type/WebGroundingChunk;Lcom/google/firebase/ai/type/GoogleMapsGroundingChunk;)V", "getWeb", "()Lcom/google/firebase/ai/type/WebGroundingChunk;", "getMaps", "()Lcom/google/firebase/ai/type/GoogleMapsGroundingChunk;", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GroundingChunk {
    private final GoogleMapsGroundingChunk maps;
    private final WebGroundingChunk web;

    /* JADX WARN: Multi-variable type inference failed */
    public GroundingChunk() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public GroundingChunk(WebGroundingChunk webGroundingChunk, GoogleMapsGroundingChunk googleMapsGroundingChunk) {
        this.web = webGroundingChunk;
        this.maps = googleMapsGroundingChunk;
    }

    public /* synthetic */ GroundingChunk(WebGroundingChunk webGroundingChunk, GoogleMapsGroundingChunk googleMapsGroundingChunk, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : webGroundingChunk, (i & 2) != 0 ? null : googleMapsGroundingChunk);
    }

    public final WebGroundingChunk getWeb() {
        return this.web;
    }

    public final GoogleMapsGroundingChunk getMaps() {
        return this.maps;
    }

    /* JADX INFO: compiled from: Candidate.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\r\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006'"}, d2 = {"Lcom/google/firebase/ai/type/GroundingChunk$Internal;", "", "web", "Lcom/google/firebase/ai/type/WebGroundingChunk$Internal;", "maps", "Lcom/google/firebase/ai/type/GoogleMapsGroundingChunk$Internal;", "<init>", "(Lcom/google/firebase/ai/type/WebGroundingChunk$Internal;Lcom/google/firebase/ai/type/GoogleMapsGroundingChunk$Internal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/WebGroundingChunk$Internal;Lcom/google/firebase/ai/type/GoogleMapsGroundingChunk$Internal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getWeb", "()Lcom/google/firebase/ai/type/WebGroundingChunk$Internal;", "getMaps", "()Lcom/google/firebase/ai/type/GoogleMapsGroundingChunk$Internal;", "toPublic", "Lcom/google/firebase/ai/type/GroundingChunk;", "toPublic$com_google_firebase_ai_logic_firebase_ai", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final GoogleMapsGroundingChunk.Internal maps;
        private final WebGroundingChunk.Internal web;

        public static /* synthetic */ Internal copy$default(Internal internal, WebGroundingChunk.Internal internal2, GoogleMapsGroundingChunk.Internal internal3, int i, Object obj) {
            if ((i & 1) != 0) {
                internal2 = internal.web;
            }
            if ((i & 2) != 0) {
                internal3 = internal.maps;
            }
            return internal.copy(internal2, internal3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WebGroundingChunk.Internal getWeb() {
            return this.web;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GoogleMapsGroundingChunk.Internal getMaps() {
            return this.maps;
        }

        public final Internal copy(WebGroundingChunk.Internal web, GoogleMapsGroundingChunk.Internal maps) {
            return new Internal(web, maps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.web, internal.web) && Intrinsics.areEqual(this.maps, internal.maps);
        }

        public int hashCode() {
            WebGroundingChunk.Internal internal = this.web;
            int iHashCode = (internal == null ? 0 : internal.hashCode()) * 31;
            GoogleMapsGroundingChunk.Internal internal2 = this.maps;
            return iHashCode + (internal2 != null ? internal2.hashCode() : 0);
        }

        public String toString() {
            return "Internal(web=" + this.web + ", maps=" + this.maps + ')';
        }

        /* JADX INFO: compiled from: Candidate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/GroundingChunk$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/GroundingChunk$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return GroundingChunk$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, WebGroundingChunk.Internal internal, GoogleMapsGroundingChunk.Internal internal2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, GroundingChunk$Internal$$serializer.INSTANCE.getDescriptor());
            }
            this.web = internal;
            this.maps = internal2;
        }

        public Internal(WebGroundingChunk.Internal internal, GoogleMapsGroundingChunk.Internal internal2) {
            this.web = internal;
            this.maps = internal2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeNullableSerializableElement(serialDesc, 0, WebGroundingChunk$Internal$$serializer.INSTANCE, self.web);
            output.encodeNullableSerializableElement(serialDesc, 1, GoogleMapsGroundingChunk$Internal$$serializer.INSTANCE, self.maps);
        }

        public final WebGroundingChunk.Internal getWeb() {
            return this.web;
        }

        public final GoogleMapsGroundingChunk.Internal getMaps() {
            return this.maps;
        }

        public final GroundingChunk toPublic$com_google_firebase_ai_logic_firebase_ai() {
            WebGroundingChunk.Internal internal = this.web;
            WebGroundingChunk public$com_google_firebase_ai_logic_firebase_ai = internal != null ? internal.toPublic$com_google_firebase_ai_logic_firebase_ai() : null;
            GoogleMapsGroundingChunk.Internal internal2 = this.maps;
            return new GroundingChunk(public$com_google_firebase_ai_logic_firebase_ai, internal2 != null ? internal2.toPublic() : null);
        }
    }
}
