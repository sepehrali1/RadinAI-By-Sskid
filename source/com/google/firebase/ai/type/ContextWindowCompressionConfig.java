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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ContextWindowCompressionConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/google/firebase/ai/type/ContextWindowCompressionConfig;", "", "triggerTokens", "", "slidingWindow", "Lcom/google/firebase/ai/type/SlidingWindow;", "<init>", "(Ljava/lang/Integer;Lcom/google/firebase/ai/type/SlidingWindow;)V", "getTriggerTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSlidingWindow", "()Lcom/google/firebase/ai/type/SlidingWindow;", "toInternal", "Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ContextWindowCompressionConfig {
    private final SlidingWindow slidingWindow;
    private final Integer triggerTokens;

    /* JADX WARN: Multi-variable type inference failed */
    public ContextWindowCompressionConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ContextWindowCompressionConfig(Integer num, SlidingWindow slidingWindow) {
        this.triggerTokens = num;
        this.slidingWindow = slidingWindow;
    }

    public /* synthetic */ ContextWindowCompressionConfig(Integer num, SlidingWindow slidingWindow, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : slidingWindow);
    }

    public final Integer getTriggerTokens() {
        return this.triggerTokens;
    }

    public final SlidingWindow getSlidingWindow() {
        return this.slidingWindow;
    }

    /* JADX INFO: compiled from: ContextWindowCompressionConfig.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006%"}, d2 = {"Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;", "", "triggerTokens", "", "slidingWindow", "Lcom/google/firebase/ai/type/SlidingWindow$Internal;", "<init>", "(Ljava/lang/Integer;Lcom/google/firebase/ai/type/SlidingWindow$Internal;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;Lcom/google/firebase/ai/type/SlidingWindow$Internal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTriggerTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSlidingWindow", "()Lcom/google/firebase/ai/type/SlidingWindow$Internal;", "component1", "component2", "copy", "(Ljava/lang/Integer;Lcom/google/firebase/ai/type/SlidingWindow$Internal;)Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SlidingWindow.Internal slidingWindow;
        private final Integer triggerTokens;

        /* JADX WARN: Multi-variable type inference failed */
        public Internal() {
            this((Integer) null, (SlidingWindow.Internal) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        public static /* synthetic */ Internal copy$default(Internal internal, Integer num, SlidingWindow.Internal internal2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = internal.triggerTokens;
            }
            if ((i & 2) != 0) {
                internal2 = internal.slidingWindow;
            }
            return internal.copy(num, internal2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getTriggerTokens() {
            return this.triggerTokens;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SlidingWindow.Internal getSlidingWindow() {
            return this.slidingWindow;
        }

        public final Internal copy(Integer triggerTokens, SlidingWindow.Internal slidingWindow) {
            return new Internal(triggerTokens, slidingWindow);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.triggerTokens, internal.triggerTokens) && Intrinsics.areEqual(this.slidingWindow, internal.slidingWindow);
        }

        public int hashCode() {
            Integer num = this.triggerTokens;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            SlidingWindow.Internal internal = this.slidingWindow;
            return iHashCode + (internal != null ? internal.hashCode() : 0);
        }

        public String toString() {
            return "Internal(triggerTokens=" + this.triggerTokens + ", slidingWindow=" + this.slidingWindow + ')';
        }

        /* JADX INFO: compiled from: ContextWindowCompressionConfig.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return ContextWindowCompressionConfig$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, Integer num, SlidingWindow.Internal internal, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.triggerTokens = null;
            } else {
                this.triggerTokens = num;
            }
            if ((i & 2) == 0) {
                this.slidingWindow = null;
            } else {
                this.slidingWindow = internal;
            }
        }

        public Internal(Integer num, SlidingWindow.Internal internal) {
            this.triggerTokens = num;
            this.slidingWindow = internal;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.triggerTokens != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, IntSerializer.INSTANCE, self.triggerTokens);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.slidingWindow == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 1, SlidingWindow$Internal$$serializer.INSTANCE, self.slidingWindow);
        }

        public /* synthetic */ Internal(Integer num, SlidingWindow.Internal internal, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : internal);
        }

        public final Integer getTriggerTokens() {
            return this.triggerTokens;
        }

        public final SlidingWindow.Internal getSlidingWindow() {
            return this.slidingWindow;
        }
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        Integer num = this.triggerTokens;
        SlidingWindow slidingWindow = this.slidingWindow;
        return new Internal(num, slidingWindow != null ? slidingWindow.toInternal$com_google_firebase_ai_logic_firebase_ai() : null);
    }
}
