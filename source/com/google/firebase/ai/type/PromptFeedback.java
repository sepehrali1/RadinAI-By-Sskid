package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PromptFeedback.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0011B+\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/google/firebase/ai/type/PromptFeedback;", "", "blockReason", "Lcom/google/firebase/ai/type/BlockReason;", "safetyRatings", "", "Lcom/google/firebase/ai/type/SafetyRating;", "blockReasonMessage", "", "<init>", "(Lcom/google/firebase/ai/type/BlockReason;Ljava/util/List;Ljava/lang/String;)V", "getBlockReason", "()Lcom/google/firebase/ai/type/BlockReason;", "getSafetyRatings", "()Ljava/util/List;", "getBlockReasonMessage", "()Ljava/lang/String;", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class PromptFeedback {
    private final BlockReason blockReason;
    private final String blockReasonMessage;
    private final List<SafetyRating> safetyRatings;

    public PromptFeedback(BlockReason blockReason, List<SafetyRating> safetyRatings, String str) {
        Intrinsics.checkNotNullParameter(safetyRatings, "safetyRatings");
        this.blockReason = blockReason;
        this.safetyRatings = safetyRatings;
        this.blockReasonMessage = str;
    }

    public final BlockReason getBlockReason() {
        return this.blockReason;
    }

    public final List<SafetyRating> getSafetyRatings() {
        return this.safetyRatings;
    }

    public final String getBlockReasonMessage() {
        return this.blockReasonMessage;
    }

    /* JADX INFO: compiled from: PromptFeedback.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 +2\u00020\u0001:\u0002*+B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\r\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\fHÖ\u0081\u0004J\n\u0010!\u001a\u00020\bHÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006,"}, d2 = {"Lcom/google/firebase/ai/type/PromptFeedback$Internal;", "", "blockReason", "Lcom/google/firebase/ai/type/BlockReason$Internal;", "safetyRatings", "", "Lcom/google/firebase/ai/type/SafetyRating$Internal;", "blockReasonMessage", "", "<init>", "(Lcom/google/firebase/ai/type/BlockReason$Internal;Ljava/util/List;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/BlockReason$Internal;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBlockReason", "()Lcom/google/firebase/ai/type/BlockReason$Internal;", "getSafetyRatings", "()Ljava/util/List;", "getBlockReasonMessage", "()Ljava/lang/String;", "toPublic", "Lcom/google/firebase/ai/type/PromptFeedback;", "toPublic$com_google_firebase_ai_logic_firebase_ai", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {
        private final BlockReason.Internal blockReason;
        private final String blockReasonMessage;
        private final List<SafetyRating.Internal> safetyRatings;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.PromptFeedback$Internal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PromptFeedback.Internal._childSerializers$_anonymous_();
            }
        }), null};

        public Internal() {
            this((BlockReason.Internal) null, (List) null, (String) null, 7, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(SafetyRating$Internal$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Internal copy$default(Internal internal, BlockReason.Internal internal2, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                internal2 = internal.blockReason;
            }
            if ((i & 2) != 0) {
                list = internal.safetyRatings;
            }
            if ((i & 4) != 0) {
                str = internal.blockReasonMessage;
            }
            return internal.copy(internal2, list, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BlockReason.Internal getBlockReason() {
            return this.blockReason;
        }

        public final List<SafetyRating.Internal> component2() {
            return this.safetyRatings;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBlockReasonMessage() {
            return this.blockReasonMessage;
        }

        public final Internal copy(BlockReason.Internal blockReason, List<SafetyRating.Internal> safetyRatings, String blockReasonMessage) {
            return new Internal(blockReason, safetyRatings, blockReasonMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return this.blockReason == internal.blockReason && Intrinsics.areEqual(this.safetyRatings, internal.safetyRatings) && Intrinsics.areEqual(this.blockReasonMessage, internal.blockReasonMessage);
        }

        public int hashCode() {
            BlockReason.Internal internal = this.blockReason;
            int iHashCode = (internal == null ? 0 : internal.hashCode()) * 31;
            List<SafetyRating.Internal> list = this.safetyRatings;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.blockReasonMessage;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Internal(blockReason=" + this.blockReason + ", safetyRatings=" + this.safetyRatings + ", blockReasonMessage=" + this.blockReasonMessage + ')';
        }

        /* JADX INFO: compiled from: PromptFeedback.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/PromptFeedback$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/PromptFeedback$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return PromptFeedback$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, BlockReason.Internal internal, List list, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.blockReason = null;
            } else {
                this.blockReason = internal;
            }
            if ((i & 2) == 0) {
                this.safetyRatings = null;
            } else {
                this.safetyRatings = list;
            }
            if ((i & 4) == 0) {
                this.blockReasonMessage = null;
            } else {
                this.blockReasonMessage = str;
            }
        }

        public Internal(BlockReason.Internal internal, List<SafetyRating.Internal> list, String str) {
            this.blockReason = internal;
            this.safetyRatings = list;
            this.blockReasonMessage = str;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.blockReason != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, BlockReason.Internal.Serializer.INSTANCE, self.blockReason);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.safetyRatings != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.safetyRatings);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.blockReasonMessage == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.blockReasonMessage);
        }

        public /* synthetic */ Internal(BlockReason.Internal internal, List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : internal, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str);
        }

        public final BlockReason.Internal getBlockReason() {
            return this.blockReason;
        }

        public final List<SafetyRating.Internal> getSafetyRatings() {
            return this.safetyRatings;
        }

        public final String getBlockReasonMessage() {
            return this.blockReasonMessage;
        }

        public final PromptFeedback toPublic$com_google_firebase_ai_logic_firebase_ai() {
            ArrayList arrayListEmptyList;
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
            BlockReason.Internal internal = this.blockReason;
            return new PromptFeedback(internal != null ? internal.toPublic$com_google_firebase_ai_logic_firebase_ai() : null, arrayListEmptyList, this.blockReasonMessage);
        }
    }
}
