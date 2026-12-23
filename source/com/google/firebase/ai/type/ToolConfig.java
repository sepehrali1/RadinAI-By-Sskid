package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ToolConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000fB!\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/google/firebase/ai/type/ToolConfig;", "", "functionCallingConfig", "Lcom/google/firebase/ai/type/FunctionCallingConfig;", "retrievalConfig", "Lcom/google/firebase/ai/type/RetrievalConfig;", "<init>", "(Lcom/google/firebase/ai/type/FunctionCallingConfig;Lcom/google/firebase/ai/type/RetrievalConfig;)V", "getFunctionCallingConfig$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/FunctionCallingConfig;", "getRetrievalConfig$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/RetrievalConfig;", "toInternal", "Lcom/google/firebase/ai/type/ToolConfig$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ToolConfig {
    private final FunctionCallingConfig functionCallingConfig;
    private final RetrievalConfig retrievalConfig;

    /* JADX INFO: compiled from: ToolConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FunctionCallingConfig.Mode.values().length];
            try {
                iArr[FunctionCallingConfig.Mode.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FunctionCallingConfig.Mode.AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FunctionCallingConfig.Mode.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ToolConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ToolConfig(FunctionCallingConfig functionCallingConfig) {
        this(functionCallingConfig, null, 2, 0 == true ? 1 : 0);
    }

    public ToolConfig(FunctionCallingConfig functionCallingConfig, RetrievalConfig retrievalConfig) {
        this.functionCallingConfig = functionCallingConfig;
        this.retrievalConfig = retrievalConfig;
    }

    public /* synthetic */ ToolConfig(FunctionCallingConfig functionCallingConfig, RetrievalConfig retrievalConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : functionCallingConfig, (i & 2) != 0 ? null : retrievalConfig);
    }

    /* JADX INFO: renamed from: getFunctionCallingConfig$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final FunctionCallingConfig getFunctionCallingConfig() {
        return this.functionCallingConfig;
    }

    /* JADX INFO: renamed from: getRetrievalConfig$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final RetrievalConfig getRetrievalConfig() {
        return this.retrievalConfig;
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        FunctionCallingConfig.Internal internal;
        FunctionCallingConfig.Internal.Mode mode;
        FunctionCallingConfig functionCallingConfig = this.functionCallingConfig;
        if (functionCallingConfig != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[functionCallingConfig.getMode().ordinal()];
            if (i == 1) {
                mode = FunctionCallingConfig.Internal.Mode.ANY;
            } else if (i == 2) {
                mode = FunctionCallingConfig.Internal.Mode.AUTO;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                mode = FunctionCallingConfig.Internal.Mode.NONE;
            }
            internal = new FunctionCallingConfig.Internal(mode, functionCallingConfig.getAllowedFunctionNames$com_google_firebase_ai_logic_firebase_ai());
        } else {
            internal = null;
        }
        RetrievalConfig retrievalConfig = this.retrievalConfig;
        return new Internal(internal, retrievalConfig != null ? retrievalConfig.toInternal$com_google_firebase_ai_logic_firebase_ai() : null);
    }

    /* JADX INFO: compiled from: ToolConfig.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/google/firebase/ai/type/ToolConfig$Internal;", "", "functionCallingConfig", "Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal;", "retrievalConfig", "Lcom/google/firebase/ai/type/RetrievalConfig$Internal;", "<init>", "(Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal;Lcom/google/firebase/ai/type/RetrievalConfig$Internal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/FunctionCallingConfig$Internal;Lcom/google/firebase/ai/type/RetrievalConfig$Internal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFunctionCallingConfig", "()Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal;", "getRetrievalConfig", "()Lcom/google/firebase/ai/type/RetrievalConfig$Internal;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final FunctionCallingConfig.Internal functionCallingConfig;
        private final RetrievalConfig.Internal retrievalConfig;

        public static /* synthetic */ Internal copy$default(Internal internal, FunctionCallingConfig.Internal internal2, RetrievalConfig.Internal internal3, int i, Object obj) {
            if ((i & 1) != 0) {
                internal2 = internal.functionCallingConfig;
            }
            if ((i & 2) != 0) {
                internal3 = internal.retrievalConfig;
            }
            return internal.copy(internal2, internal3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FunctionCallingConfig.Internal getFunctionCallingConfig() {
            return this.functionCallingConfig;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RetrievalConfig.Internal getRetrievalConfig() {
            return this.retrievalConfig;
        }

        public final Internal copy(FunctionCallingConfig.Internal functionCallingConfig, RetrievalConfig.Internal retrievalConfig) {
            return new Internal(functionCallingConfig, retrievalConfig);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.functionCallingConfig, internal.functionCallingConfig) && Intrinsics.areEqual(this.retrievalConfig, internal.retrievalConfig);
        }

        public int hashCode() {
            FunctionCallingConfig.Internal internal = this.functionCallingConfig;
            int iHashCode = (internal == null ? 0 : internal.hashCode()) * 31;
            RetrievalConfig.Internal internal2 = this.retrievalConfig;
            return iHashCode + (internal2 != null ? internal2.hashCode() : 0);
        }

        public String toString() {
            return "Internal(functionCallingConfig=" + this.functionCallingConfig + ", retrievalConfig=" + this.retrievalConfig + ')';
        }

        /* JADX INFO: compiled from: ToolConfig.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/ToolConfig$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/ToolConfig$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return ToolConfig$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, FunctionCallingConfig.Internal internal, RetrievalConfig.Internal internal2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, ToolConfig$Internal$$serializer.INSTANCE.getDescriptor());
            }
            this.functionCallingConfig = internal;
            this.retrievalConfig = internal2;
        }

        public Internal(FunctionCallingConfig.Internal internal, RetrievalConfig.Internal internal2) {
            this.functionCallingConfig = internal;
            this.retrievalConfig = internal2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeNullableSerializableElement(serialDesc, 0, FunctionCallingConfig$Internal$$serializer.INSTANCE, self.functionCallingConfig);
            output.encodeNullableSerializableElement(serialDesc, 1, RetrievalConfig$Internal$$serializer.INSTANCE, self.retrievalConfig);
        }

        public final FunctionCallingConfig.Internal getFunctionCallingConfig() {
            return this.functionCallingConfig;
        }

        public final RetrievalConfig.Internal getRetrievalConfig() {
            return this.retrievalConfig;
        }
    }
}
