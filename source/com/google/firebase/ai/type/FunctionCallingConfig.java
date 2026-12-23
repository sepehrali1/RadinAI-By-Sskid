package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FunctionCallingConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0003\r\u000e\u000fB#\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/google/firebase/ai/type/FunctionCallingConfig;", "", "mode", "Lcom/google/firebase/ai/type/FunctionCallingConfig$Mode;", "allowedFunctionNames", "", "", "<init>", "(Lcom/google/firebase/ai/type/FunctionCallingConfig$Mode;Ljava/util/List;)V", "getMode$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/FunctionCallingConfig$Mode;", "getAllowedFunctionNames$com_google_firebase_ai_logic_firebase_ai", "()Ljava/util/List;", "Mode", "Internal", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class FunctionCallingConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<String> allowedFunctionNames;
    private final Mode mode;

    /* JADX INFO: compiled from: FunctionCallingConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/FunctionCallingConfig$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "ANY", "NONE", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public enum Mode {
        AUTO,
        ANY,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    @JvmStatic
    public static final FunctionCallingConfig any() {
        return INSTANCE.any();
    }

    @JvmStatic
    public static final FunctionCallingConfig any(List<String> list) {
        return INSTANCE.any(list);
    }

    @JvmStatic
    public static final FunctionCallingConfig auto() {
        return INSTANCE.auto();
    }

    @JvmStatic
    public static final FunctionCallingConfig none() {
        return INSTANCE.none();
    }

    public FunctionCallingConfig(Mode mode, List<String> list) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.mode = mode;
        this.allowedFunctionNames = list;
    }

    public /* synthetic */ FunctionCallingConfig(Mode mode, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mode, (i & 2) != 0 ? null : list);
    }

    /* JADX INFO: renamed from: getMode$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final Mode getMode() {
        return this.mode;
    }

    public final List<String> getAllowedFunctionNames$com_google_firebase_ai_logic_firebase_ai() {
        return this.allowedFunctionNames;
    }

    /* JADX INFO: compiled from: FunctionCallingConfig.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0081\b\u0018\u0000 $2\u00020\u0001:\u0003\"#$B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0006HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal;", "", "mode", "Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal$Mode;", "allowedFunctionNames", "", "", "<init>", "(Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal$Mode;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/FunctionCallingConfig$Internal$Mode;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMode", "()Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal$Mode;", "getAllowedFunctionNames", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "Mode", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {
        private final List<String> allowedFunctionNames;
        private final Mode mode;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.FunctionCallingConfig$Internal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FunctionCallingConfig.Internal._childSerializers$_anonymous_();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.FunctionCallingConfig$Internal$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FunctionCallingConfig.Internal._childSerializers$_anonymous_$0();
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return Mode.INSTANCE.serializer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Internal copy$default(Internal internal, Mode mode, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                mode = internal.mode;
            }
            if ((i & 2) != 0) {
                list = internal.allowedFunctionNames;
            }
            return internal.copy(mode, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Mode getMode() {
            return this.mode;
        }

        public final List<String> component2() {
            return this.allowedFunctionNames;
        }

        public final Internal copy(Mode mode, List<String> allowedFunctionNames) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new Internal(mode, allowedFunctionNames);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return this.mode == internal.mode && Intrinsics.areEqual(this.allowedFunctionNames, internal.allowedFunctionNames);
        }

        public int hashCode() {
            int iHashCode = this.mode.hashCode() * 31;
            List<String> list = this.allowedFunctionNames;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "Internal(mode=" + this.mode + ", allowedFunctionNames=" + this.allowedFunctionNames + ')';
        }

        /* JADX INFO: compiled from: FunctionCallingConfig.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return FunctionCallingConfig$Internal$$serializer.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: FunctionCallingConfig.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "UNSPECIFIED", "AUTO", "ANY", "NONE", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @Serializable
        public enum Mode {
            UNSPECIFIED,
            AUTO,
            ANY,
            NONE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.FunctionCallingConfig$Internal$Mode$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FunctionCallingConfig.Internal.Mode._init_$_anonymous_();
                }
            });

            public static EnumEntries<Mode> getEntries() {
                return $ENTRIES;
            }

            /* JADX INFO: compiled from: FunctionCallingConfig.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal$Mode$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/FunctionCallingConfig$Internal$Mode;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                private final /* synthetic */ KSerializer get$cachedSerializer() {
                    return (KSerializer) Mode.$cachedSerializer$delegate.getValue();
                }

                public final KSerializer<Mode> serializer() {
                    return get$cachedSerializer();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _init_$_anonymous_() {
                return EnumsKt.createAnnotatedEnumSerializer("com.google.firebase.ai.type.FunctionCallingConfig.Internal.Mode", values(), new String[]{"MODE_UNSPECIFIED", null, null, null}, new Annotation[][]{null, null, null, null}, null);
            }
        }

        public /* synthetic */ Internal(int i, Mode mode, List list, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, FunctionCallingConfig$Internal$$serializer.INSTANCE.getDescriptor());
            }
            this.mode = mode;
            if ((i & 2) == 0) {
                this.allowedFunctionNames = null;
            } else {
                this.allowedFunctionNames = list;
            }
        }

        public Internal(Mode mode, List<String> list) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.mode = mode;
            this.allowedFunctionNames = list;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.mode);
            if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.allowedFunctionNames == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.allowedFunctionNames);
        }

        public /* synthetic */ Internal(Mode mode, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mode, (i & 2) != 0 ? null : list);
        }

        public final List<String> getAllowedFunctionNames() {
            return this.allowedFunctionNames;
        }

        public final Mode getMode() {
            return this.mode;
        }
    }

    /* JADX INFO: compiled from: FunctionCallingConfig.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u001a\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007J\b\u0010\n\u001a\u00020\u0005H\u0007¨\u0006\u000b"}, d2 = {"Lcom/google/firebase/ai/type/FunctionCallingConfig$Companion;", "", "<init>", "()V", DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "Lcom/google/firebase/ai/type/FunctionCallingConfig;", "any", "allowedFunctionNames", "", "", DevicePublicKeyStringDef.NONE, "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final FunctionCallingConfig any() {
            return any$default(this, null, 1, null);
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        public final FunctionCallingConfig auto() {
            return new FunctionCallingConfig(Mode.AUTO, null, 2, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FunctionCallingConfig any$default(Companion companion, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = null;
            }
            return companion.any(list);
        }

        @JvmStatic
        public final FunctionCallingConfig any(List<String> allowedFunctionNames) {
            return new FunctionCallingConfig(Mode.ANY, allowedFunctionNames);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        public final FunctionCallingConfig none() {
            return new FunctionCallingConfig(Mode.NONE, null, 2, 0 == true ? 1 : 0);
        }
    }
}
