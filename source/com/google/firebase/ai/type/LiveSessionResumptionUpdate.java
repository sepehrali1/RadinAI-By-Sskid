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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: LiveServerMessage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B-\b\u0000\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate;", "Lcom/google/firebase/ai/type/LiveServerMessage;", "newHandle", "", "resumable", "", "lastConsumedClientMessageIndex", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getNewHandle", "()Ljava/lang/String;", "getResumable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLastConsumedClientMessageIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Internal", "InternalWrapper", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LiveSessionResumptionUpdate implements LiveServerMessage {
    private final Integer lastConsumedClientMessageIndex;
    private final String newHandle;
    private final Boolean resumable;

    public LiveSessionResumptionUpdate() {
        this(null, null, null, 7, null);
    }

    public LiveSessionResumptionUpdate(String str, Boolean bool, Integer num) {
        this.newHandle = str;
        this.resumable = bool;
        this.lastConsumedClientMessageIndex = num;
    }

    public /* synthetic */ LiveSessionResumptionUpdate(String str, Boolean bool, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : num);
    }

    public final String getNewHandle() {
        return this.newHandle;
    }

    public final Boolean getResumable() {
        return this.resumable;
    }

    /* JADX INFO: compiled from: LiveServerMessage.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 (2\u00020\u0001:\u0002'(B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J2\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate$Internal;", "", "newHandle", "", "resumable", "", "lastConsumedClientMessageIndex", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNewHandle", "()Ljava/lang/String;", "getResumable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLastConsumedClientMessageIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate$Internal;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Integer lastConsumedClientMessageIndex;
        private final String newHandle;
        private final Boolean resumable;

        public Internal() {
            this((String) null, (Boolean) null, (Integer) null, 7, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ Internal copy$default(Internal internal, String str, Boolean bool, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = internal.newHandle;
            }
            if ((i & 2) != 0) {
                bool = internal.resumable;
            }
            if ((i & 4) != 0) {
                num = internal.lastConsumedClientMessageIndex;
            }
            return internal.copy(str, bool, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNewHandle() {
            return this.newHandle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getResumable() {
            return this.resumable;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getLastConsumedClientMessageIndex() {
            return this.lastConsumedClientMessageIndex;
        }

        public final Internal copy(String newHandle, Boolean resumable, Integer lastConsumedClientMessageIndex) {
            return new Internal(newHandle, resumable, lastConsumedClientMessageIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.newHandle, internal.newHandle) && Intrinsics.areEqual(this.resumable, internal.resumable) && Intrinsics.areEqual(this.lastConsumedClientMessageIndex, internal.lastConsumedClientMessageIndex);
        }

        public int hashCode() {
            String str = this.newHandle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Boolean bool = this.resumable;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Integer num = this.lastConsumedClientMessageIndex;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Internal(newHandle=" + this.newHandle + ", resumable=" + this.resumable + ", lastConsumedClientMessageIndex=" + this.lastConsumedClientMessageIndex + ')';
        }

        /* JADX INFO: compiled from: LiveServerMessage.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return LiveSessionResumptionUpdate$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, String str, Boolean bool, Integer num, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.newHandle = null;
            } else {
                this.newHandle = str;
            }
            if ((i & 2) == 0) {
                this.resumable = null;
            } else {
                this.resumable = bool;
            }
            if ((i & 4) == 0) {
                this.lastConsumedClientMessageIndex = null;
            } else {
                this.lastConsumedClientMessageIndex = num;
            }
        }

        public Internal(String str, Boolean bool, Integer num) {
            this.newHandle = str;
            this.resumable = bool;
            this.lastConsumedClientMessageIndex = num;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.newHandle != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.newHandle);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.resumable != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, BooleanSerializer.INSTANCE, self.resumable);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.lastConsumedClientMessageIndex == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.lastConsumedClientMessageIndex);
        }

        public /* synthetic */ Internal(String str, Boolean bool, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : num);
        }

        public final String getNewHandle() {
            return this.newHandle;
        }

        public final Boolean getResumable() {
            return this.resumable;
        }

        public final Integer getLastConsumedClientMessageIndex() {
            return this.lastConsumedClientMessageIndex;
        }
    }

    public final Integer getLastConsumedClientMessageIndex() {
        return this.lastConsumedClientMessageIndex;
    }

    /* JADX INFO: compiled from: LiveServerMessage.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0016J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J%\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\b\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\""}, d2 = {"Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate$InternalWrapper;", "Lcom/google/firebase/ai/type/InternalLiveServerMessage;", "sessionResumptionUpdate", "Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate$Internal;", "<init>", "(Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate$Internal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/LiveSessionResumptionUpdate$Internal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSessionResumptionUpdate", "()Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate$Internal;", "toPublic", "Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class InternalWrapper implements InternalLiveServerMessage {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Internal sessionResumptionUpdate;

        public static /* synthetic */ InternalWrapper copy$default(InternalWrapper internalWrapper, Internal internal, int i, Object obj) {
            if ((i & 1) != 0) {
                internal = internalWrapper.sessionResumptionUpdate;
            }
            return internalWrapper.copy(internal);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Internal getSessionResumptionUpdate() {
            return this.sessionResumptionUpdate;
        }

        public final InternalWrapper copy(Internal sessionResumptionUpdate) {
            Intrinsics.checkNotNullParameter(sessionResumptionUpdate, "sessionResumptionUpdate");
            return new InternalWrapper(sessionResumptionUpdate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InternalWrapper) && Intrinsics.areEqual(this.sessionResumptionUpdate, ((InternalWrapper) other).sessionResumptionUpdate);
        }

        public int hashCode() {
            return this.sessionResumptionUpdate.hashCode();
        }

        public String toString() {
            return "InternalWrapper(sessionResumptionUpdate=" + this.sessionResumptionUpdate + ')';
        }

        /* JADX INFO: compiled from: LiveServerMessage.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate$InternalWrapper$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveSessionResumptionUpdate$InternalWrapper;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<InternalWrapper> serializer() {
                return LiveSessionResumptionUpdate$InternalWrapper$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InternalWrapper(int i, Internal internal, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, LiveSessionResumptionUpdate$InternalWrapper$$serializer.INSTANCE.getDescriptor());
            }
            this.sessionResumptionUpdate = internal;
        }

        public InternalWrapper(Internal sessionResumptionUpdate) {
            Intrinsics.checkNotNullParameter(sessionResumptionUpdate, "sessionResumptionUpdate");
            this.sessionResumptionUpdate = sessionResumptionUpdate;
        }

        public final Internal getSessionResumptionUpdate() {
            return this.sessionResumptionUpdate;
        }

        @Override // com.google.firebase.ai.type.InternalLiveServerMessage
        public LiveSessionResumptionUpdate toPublic() {
            return new LiveSessionResumptionUpdate(this.sessionResumptionUpdate.getNewHandle(), this.sessionResumptionUpdate.getResumable(), this.sessionResumptionUpdate.getLastConsumedClientMessageIndex());
        }
    }
}
