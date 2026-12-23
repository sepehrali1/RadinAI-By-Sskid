package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Candidate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 \"2\u00020\u0001:\u0002!\"BQ\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/google/firebase/ai/type/Candidate;", "", "content", "Lcom/google/firebase/ai/type/Content;", "safetyRatings", "", "Lcom/google/firebase/ai/type/SafetyRating;", "citationMetadata", "Lcom/google/firebase/ai/type/CitationMetadata;", "finishReason", "Lcom/google/firebase/ai/type/FinishReason;", "finishMessage", "", "groundingMetadata", "Lcom/google/firebase/ai/type/GroundingMetadata;", "urlContextMetadata", "Lcom/google/firebase/ai/type/UrlContextMetadata;", "<init>", "(Lcom/google/firebase/ai/type/Content;Ljava/util/List;Lcom/google/firebase/ai/type/CitationMetadata;Lcom/google/firebase/ai/type/FinishReason;Ljava/lang/String;Lcom/google/firebase/ai/type/GroundingMetadata;Lcom/google/firebase/ai/type/UrlContextMetadata;)V", "getContent", "()Lcom/google/firebase/ai/type/Content;", "getSafetyRatings", "()Ljava/util/List;", "getCitationMetadata", "()Lcom/google/firebase/ai/type/CitationMetadata;", "getFinishReason", "()Lcom/google/firebase/ai/type/FinishReason;", "getFinishMessage", "()Ljava/lang/String;", "getGroundingMetadata", "()Lcom/google/firebase/ai/type/GroundingMetadata;", "getUrlContextMetadata", "()Lcom/google/firebase/ai/type/UrlContextMetadata;", "Internal", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class Candidate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CitationMetadata citationMetadata;
    private final Content content;
    private final String finishMessage;
    private final FinishReason finishReason;
    private final GroundingMetadata groundingMetadata;
    private final List<SafetyRating> safetyRatings;
    private final UrlContextMetadata urlContextMetadata;

    public Candidate(Content content, List<SafetyRating> safetyRatings, CitationMetadata citationMetadata, FinishReason finishReason, String str, GroundingMetadata groundingMetadata, UrlContextMetadata urlContextMetadata) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(safetyRatings, "safetyRatings");
        this.content = content;
        this.safetyRatings = safetyRatings;
        this.citationMetadata = citationMetadata;
        this.finishReason = finishReason;
        this.finishMessage = str;
        this.groundingMetadata = groundingMetadata;
        this.urlContextMetadata = urlContextMetadata;
    }

    public final Content getContent() {
        return this.content;
    }

    public final List<SafetyRating> getSafetyRatings() {
        return this.safetyRatings;
    }

    public final CitationMetadata getCitationMetadata() {
        return this.citationMetadata;
    }

    public final FinishReason getFinishReason() {
        return this.finishReason;
    }

    public final String getFinishMessage() {
        return this.finishMessage;
    }

    public final GroundingMetadata getGroundingMetadata() {
        return this.groundingMetadata;
    }

    public final UrlContextMetadata getUrlContextMetadata() {
        return this.urlContextMetadata;
    }

    /* JADX INFO: compiled from: Candidate.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 ?2\u00020\u0001:\u0002>?Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012Bg\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\r\u0010&\u001a\u00020'H\u0000¢\u0006\u0002\b(J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jc\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00104\u001a\u00020\u0014HÖ\u0081\u0004J\n\u00105\u001a\u00020\u0007HÖ\u0081\u0004J%\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0001¢\u0006\u0002\b=R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006@"}, d2 = {"Lcom/google/firebase/ai/type/Candidate$Internal;", "", "content", "Lcom/google/firebase/ai/type/Content$Internal;", "finishReason", "Lcom/google/firebase/ai/type/FinishReason$Internal;", "finishMessage", "", "safetyRatings", "", "Lcom/google/firebase/ai/type/SafetyRating$Internal;", "citationMetadata", "Lcom/google/firebase/ai/type/CitationMetadata$Internal;", "groundingMetadata", "Lcom/google/firebase/ai/type/GroundingMetadata$Internal;", "urlContextMetadata", "Lcom/google/firebase/ai/type/UrlContextMetadata$Internal;", "<init>", "(Lcom/google/firebase/ai/type/Content$Internal;Lcom/google/firebase/ai/type/FinishReason$Internal;Ljava/lang/String;Ljava/util/List;Lcom/google/firebase/ai/type/CitationMetadata$Internal;Lcom/google/firebase/ai/type/GroundingMetadata$Internal;Lcom/google/firebase/ai/type/UrlContextMetadata$Internal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/Content$Internal;Lcom/google/firebase/ai/type/FinishReason$Internal;Ljava/lang/String;Ljava/util/List;Lcom/google/firebase/ai/type/CitationMetadata$Internal;Lcom/google/firebase/ai/type/GroundingMetadata$Internal;Lcom/google/firebase/ai/type/UrlContextMetadata$Internal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContent", "()Lcom/google/firebase/ai/type/Content$Internal;", "getFinishReason", "()Lcom/google/firebase/ai/type/FinishReason$Internal;", "getFinishMessage", "()Ljava/lang/String;", "getSafetyRatings", "()Ljava/util/List;", "getCitationMetadata", "()Lcom/google/firebase/ai/type/CitationMetadata$Internal;", "getGroundingMetadata", "()Lcom/google/firebase/ai/type/GroundingMetadata$Internal;", "getUrlContextMetadata", "()Lcom/google/firebase/ai/type/UrlContextMetadata$Internal;", "toPublic", "Lcom/google/firebase/ai/type/Candidate;", "toPublic$com_google_firebase_ai_logic_firebase_ai", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {
        private final CitationMetadata.Internal citationMetadata;
        private final Content.Internal content;
        private final String finishMessage;
        private final FinishReason.Internal finishReason;
        private final GroundingMetadata.Internal groundingMetadata;
        private final List<SafetyRating.Internal> safetyRatings;
        private final UrlContextMetadata.Internal urlContextMetadata;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Candidate$Internal$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Candidate.Internal._childSerializers$_anonymous_();
            }
        }), null, null, null};

        public Internal() {
            this((Content.Internal) null, (FinishReason.Internal) null, (String) null, (List) null, (CitationMetadata.Internal) null, (GroundingMetadata.Internal) null, (UrlContextMetadata.Internal) null, 127, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(SafetyRating$Internal$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Internal copy$default(Internal internal, Content.Internal internal2, FinishReason.Internal internal3, String str, List list, CitationMetadata.Internal internal4, GroundingMetadata.Internal internal5, UrlContextMetadata.Internal internal6, int i, Object obj) {
            if ((i & 1) != 0) {
                internal2 = internal.content;
            }
            if ((i & 2) != 0) {
                internal3 = internal.finishReason;
            }
            if ((i & 4) != 0) {
                str = internal.finishMessage;
            }
            if ((i & 8) != 0) {
                list = internal.safetyRatings;
            }
            if ((i & 16) != 0) {
                internal4 = internal.citationMetadata;
            }
            if ((i & 32) != 0) {
                internal5 = internal.groundingMetadata;
            }
            if ((i & 64) != 0) {
                internal6 = internal.urlContextMetadata;
            }
            GroundingMetadata.Internal internal7 = internal5;
            UrlContextMetadata.Internal internal8 = internal6;
            CitationMetadata.Internal internal9 = internal4;
            String str2 = str;
            return internal.copy(internal2, internal3, str2, list, internal9, internal7, internal8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Content.Internal getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final FinishReason.Internal getFinishReason() {
            return this.finishReason;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFinishMessage() {
            return this.finishMessage;
        }

        public final List<SafetyRating.Internal> component4() {
            return this.safetyRatings;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final CitationMetadata.Internal getCitationMetadata() {
            return this.citationMetadata;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final GroundingMetadata.Internal getGroundingMetadata() {
            return this.groundingMetadata;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final UrlContextMetadata.Internal getUrlContextMetadata() {
            return this.urlContextMetadata;
        }

        public final Internal copy(Content.Internal content, FinishReason.Internal finishReason, String finishMessage, List<SafetyRating.Internal> safetyRatings, CitationMetadata.Internal citationMetadata, GroundingMetadata.Internal groundingMetadata, UrlContextMetadata.Internal urlContextMetadata) {
            return new Internal(content, finishReason, finishMessage, safetyRatings, citationMetadata, groundingMetadata, urlContextMetadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.content, internal.content) && this.finishReason == internal.finishReason && Intrinsics.areEqual(this.finishMessage, internal.finishMessage) && Intrinsics.areEqual(this.safetyRatings, internal.safetyRatings) && Intrinsics.areEqual(this.citationMetadata, internal.citationMetadata) && Intrinsics.areEqual(this.groundingMetadata, internal.groundingMetadata) && Intrinsics.areEqual(this.urlContextMetadata, internal.urlContextMetadata);
        }

        public int hashCode() {
            Content.Internal internal = this.content;
            int iHashCode = (internal == null ? 0 : internal.hashCode()) * 31;
            FinishReason.Internal internal2 = this.finishReason;
            int iHashCode2 = (iHashCode + (internal2 == null ? 0 : internal2.hashCode())) * 31;
            String str = this.finishMessage;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            List<SafetyRating.Internal> list = this.safetyRatings;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            CitationMetadata.Internal internal3 = this.citationMetadata;
            int iHashCode5 = (iHashCode4 + (internal3 == null ? 0 : internal3.hashCode())) * 31;
            GroundingMetadata.Internal internal4 = this.groundingMetadata;
            int iHashCode6 = (iHashCode5 + (internal4 == null ? 0 : internal4.hashCode())) * 31;
            UrlContextMetadata.Internal internal5 = this.urlContextMetadata;
            return iHashCode6 + (internal5 != null ? internal5.hashCode() : 0);
        }

        public String toString() {
            return "Internal(content=" + this.content + ", finishReason=" + this.finishReason + ", finishMessage=" + this.finishMessage + ", safetyRatings=" + this.safetyRatings + ", citationMetadata=" + this.citationMetadata + ", groundingMetadata=" + this.groundingMetadata + ", urlContextMetadata=" + this.urlContextMetadata + ')';
        }

        /* JADX INFO: compiled from: Candidate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/Candidate$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/Candidate$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return Candidate$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, Content.Internal internal, FinishReason.Internal internal2, String str, List list, CitationMetadata.Internal internal3, GroundingMetadata.Internal internal4, UrlContextMetadata.Internal internal5, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.content = null;
            } else {
                this.content = internal;
            }
            if ((i & 2) == 0) {
                this.finishReason = null;
            } else {
                this.finishReason = internal2;
            }
            if ((i & 4) == 0) {
                this.finishMessage = null;
            } else {
                this.finishMessage = str;
            }
            if ((i & 8) == 0) {
                this.safetyRatings = null;
            } else {
                this.safetyRatings = list;
            }
            if ((i & 16) == 0) {
                this.citationMetadata = null;
            } else {
                this.citationMetadata = internal3;
            }
            if ((i & 32) == 0) {
                this.groundingMetadata = null;
            } else {
                this.groundingMetadata = internal4;
            }
            if ((i & 64) == 0) {
                this.urlContextMetadata = null;
            } else {
                this.urlContextMetadata = internal5;
            }
        }

        public Internal(Content.Internal internal, FinishReason.Internal internal2, String str, List<SafetyRating.Internal> list, CitationMetadata.Internal internal3, GroundingMetadata.Internal internal4, UrlContextMetadata.Internal internal5) {
            this.content = internal;
            this.finishReason = internal2;
            this.finishMessage = str;
            this.safetyRatings = list;
            this.citationMetadata = internal3;
            this.groundingMetadata = internal4;
            this.urlContextMetadata = internal5;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.content != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, Content$Internal$$serializer.INSTANCE, self.content);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.finishReason != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, FinishReason.Internal.Serializer.INSTANCE, self.finishReason);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.finishMessage != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.finishMessage);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.safetyRatings != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.safetyRatings);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.citationMetadata != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, CitationMetadata$Internal$$serializer.INSTANCE, self.citationMetadata);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.groundingMetadata != null) {
                output.encodeNullableSerializableElement(serialDesc, 5, GroundingMetadata$Internal$$serializer.INSTANCE, self.groundingMetadata);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.urlContextMetadata == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 6, UrlContextMetadata$Internal$$serializer.INSTANCE, self.urlContextMetadata);
        }

        public /* synthetic */ Internal(Content.Internal internal, FinishReason.Internal internal2, String str, List list, CitationMetadata.Internal internal3, GroundingMetadata.Internal internal4, UrlContextMetadata.Internal internal5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : internal, (i & 2) != 0 ? null : internal2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : internal3, (i & 32) != 0 ? null : internal4, (i & 64) != 0 ? null : internal5);
        }

        public final Content.Internal getContent() {
            return this.content;
        }

        public final FinishReason.Internal getFinishReason() {
            return this.finishReason;
        }

        public final String getFinishMessage() {
            return this.finishMessage;
        }

        public final List<SafetyRating.Internal> getSafetyRatings() {
            return this.safetyRatings;
        }

        public final CitationMetadata.Internal getCitationMetadata() {
            return this.citationMetadata;
        }

        public final GroundingMetadata.Internal getGroundingMetadata() {
            return this.groundingMetadata;
        }

        public final UrlContextMetadata.Internal getUrlContextMetadata() {
            return this.urlContextMetadata;
        }

        static final Unit toPublic$lambda$0(Content.Builder content) {
            Intrinsics.checkNotNullParameter(content, "$this$content");
            return Unit.INSTANCE;
        }

        public final Candidate toPublic$com_google_firebase_ai_logic_firebase_ai() {
            Content content;
            ArrayList arrayListEmptyList;
            Content.Internal internal = this.content;
            if (internal == null || (content = internal.toPublic$com_google_firebase_ai_logic_firebase_ai()) == null) {
                content = ContentKt.content("model", new Function1() { // from class: com.google.firebase.ai.type.Candidate$Internal$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Candidate.Internal.toPublic$lambda$0((Content.Builder) obj);
                    }
                });
            }
            Content content2 = content;
            List<SafetyRating.Internal> list = this.safetyRatings;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    SafetyRating public$com_google_firebase_ai_logic_firebase_ai = ((SafetyRating.Internal) it.next()).toPublic$com_google_firebase_ai_logic_firebase_ai();
                    if (public$com_google_firebase_ai_logic_firebase_ai != null) {
                        arrayList.add(public$com_google_firebase_ai_logic_firebase_ai);
                    }
                }
                arrayListEmptyList = arrayList;
            } else {
                arrayListEmptyList = null;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            CitationMetadata.Internal internal2 = this.citationMetadata;
            CitationMetadata public$com_google_firebase_ai_logic_firebase_ai2 = internal2 != null ? internal2.toPublic$com_google_firebase_ai_logic_firebase_ai(content2) : null;
            FinishReason.Internal internal3 = this.finishReason;
            FinishReason public$com_google_firebase_ai_logic_firebase_ai3 = internal3 != null ? internal3.toPublic$com_google_firebase_ai_logic_firebase_ai() : null;
            GroundingMetadata.Internal internal4 = this.groundingMetadata;
            GroundingMetadata public$com_google_firebase_ai_logic_firebase_ai4 = internal4 != null ? internal4.toPublic$com_google_firebase_ai_logic_firebase_ai(content2) : null;
            UrlContextMetadata.Internal internal5 = this.urlContextMetadata;
            return new Candidate(content2, arrayListEmptyList, public$com_google_firebase_ai_logic_firebase_ai2, public$com_google_firebase_ai_logic_firebase_ai3, this.finishMessage, public$com_google_firebase_ai_logic_firebase_ai4, internal5 != null ? internal5.toPublic$com_google_firebase_ai_logic_firebase_ai() : null);
        }
    }

    /* JADX INFO: compiled from: Candidate.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ\u0014\u0010\n\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¨\u0006\u000b"}, d2 = {"Lcom/google/firebase/ai/type/Candidate$Companion;", "", "<init>", "()V", "fromInterop", "Lcom/google/firebase/ai/type/Candidate;", "candidate", "Lcom/google/firebase/ai/ondevice/interop/Candidate;", "thoughts", "", "fromInteropThought", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Candidate fromInterop$default(Companion companion, com.google.firebase.ai.ondevice.interop.Candidate candidate, List list, int i, Object obj) {
            if ((i & 2) != 0) {
                list = CollectionsKt.emptyList();
            }
            return companion.fromInterop(candidate, list);
        }

        public final Candidate fromInterop(final com.google.firebase.ai.ondevice.interop.Candidate candidate, final List<com.google.firebase.ai.ondevice.interop.Candidate> thoughts) {
            Intrinsics.checkNotNullParameter(candidate, "candidate");
            Intrinsics.checkNotNullParameter(thoughts, "thoughts");
            return new Candidate(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.type.Candidate$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Candidate.Companion.fromInterop$lambda$0(thoughts, candidate, (Content.Builder) obj);
                }
            }, 1, null), CollectionsKt.emptyList(), null, FinishReason.INSTANCE.fromInterop$com_google_firebase_ai_logic_firebase_ai(candidate.getFinishReason()), null, null, null);
        }

        static final Unit fromInterop$lambda$0(List list, com.google.firebase.ai.ondevice.interop.Candidate candidate, Content.Builder content) {
            Intrinsics.checkNotNullParameter(content, "$this$content");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((com.google.firebase.ai.ondevice.interop.Candidate) obj).getText().length() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                content.addPart(new TextPart(((com.google.firebase.ai.ondevice.interop.Candidate) it.next()).getText(), true, null, null, 8, null));
            }
            if (candidate.getText().length() > 0 || arrayList2.isEmpty()) {
                content.addText(candidate.getText());
            }
            return Unit.INSTANCE;
        }

        public final Candidate fromInteropThought(final List<com.google.firebase.ai.ondevice.interop.Candidate> thoughts) {
            Intrinsics.checkNotNullParameter(thoughts, "thoughts");
            Content contentContent$default = ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.type.Candidate$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Candidate.Companion.fromInteropThought$lambda$0(thoughts, (Content.Builder) obj);
                }
            }, 1, null);
            List listEmptyList = CollectionsKt.emptyList();
            com.google.firebase.ai.ondevice.interop.Candidate candidate = (com.google.firebase.ai.ondevice.interop.Candidate) CollectionsKt.lastOrNull((List) thoughts);
            return new Candidate(contentContent$default, listEmptyList, null, candidate != null ? FinishReason.INSTANCE.fromInterop$com_google_firebase_ai_logic_firebase_ai(candidate.getFinishReason()) : null, null, null, null);
        }

        static final Unit fromInteropThought$lambda$0(List list, Content.Builder content) {
            Intrinsics.checkNotNullParameter(content, "$this$content");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((com.google.firebase.ai.ondevice.interop.Candidate) obj).getText().length() > 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                content.addPart(new TextPart(((com.google.firebase.ai.ondevice.interop.Candidate) it.next()).getText(), true, null, null, 8, null));
            }
            return Unit.INSTANCE;
        }
    }
}
