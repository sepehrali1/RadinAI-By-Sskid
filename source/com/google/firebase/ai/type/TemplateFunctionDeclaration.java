package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TemplateTool.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0011B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/google/firebase/ai/type/TemplateFunctionDeclaration;", "", "name", "", "inputSchema", "Lcom/google/firebase/ai/type/JsonSchema;", "outputSchema", "<init>", "(Ljava/lang/String;Lcom/google/firebase/ai/type/JsonSchema;Lcom/google/firebase/ai/type/JsonSchema;)V", "getName", "()Ljava/lang/String;", "getInputSchema", "()Lcom/google/firebase/ai/type/JsonSchema;", "getOutputSchema", "toInternal", "Lcom/google/firebase/ai/type/TemplateFunctionDeclaration$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public class TemplateFunctionDeclaration {
    private final JsonSchema<? extends Object> inputSchema;
    private final String name;
    private final JsonSchema<? extends Object> outputSchema;

    public TemplateFunctionDeclaration(String name, JsonSchema<? extends Object> jsonSchema, JsonSchema<? extends Object> jsonSchema2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.inputSchema = jsonSchema;
        this.outputSchema = jsonSchema2;
    }

    public /* synthetic */ TemplateFunctionDeclaration(String str, JsonSchema jsonSchema, JsonSchema jsonSchema2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : jsonSchema, (i & 4) != 0 ? null : jsonSchema2);
    }

    public final String getName() {
        return this.name;
    }

    public final JsonSchema<? extends Object> getInputSchema() {
        return this.inputSchema;
    }

    public final JsonSchema<? extends Object> getOutputSchema() {
        return this.outputSchema;
    }

    /* JADX INFO: compiled from: TemplateTool.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 %2\u00020\u0001:\u0002$%B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006&"}, d2 = {"Lcom/google/firebase/ai/type/TemplateFunctionDeclaration$Internal;", "", "name", "", "inputSchema", "Lcom/google/firebase/ai/type/Schema$InternalJson;", "outputSchema", "<init>", "(Ljava/lang/String;Lcom/google/firebase/ai/type/Schema$InternalJson;Lcom/google/firebase/ai/type/Schema$InternalJson;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/google/firebase/ai/type/Schema$InternalJson;Lcom/google/firebase/ai/type/Schema$InternalJson;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getInputSchema", "()Lcom/google/firebase/ai/type/Schema$InternalJson;", "getOutputSchema", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {
        private final Schema.InternalJson inputSchema;
        private final String name;
        private final Schema.InternalJson outputSchema;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.TemplateFunctionDeclaration$Internal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateFunctionDeclaration.Internal._childSerializers$_anonymous_();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.TemplateFunctionDeclaration$Internal$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateFunctionDeclaration.Internal._childSerializers$_anonymous_$0();
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return Schema.InternalJson.INSTANCE.serializer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return Schema.InternalJson.INSTANCE.serializer();
        }

        public static /* synthetic */ Internal copy$default(Internal internal, String str, Schema.InternalJson internalJson, Schema.InternalJson internalJson2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = internal.name;
            }
            if ((i & 2) != 0) {
                internalJson = internal.inputSchema;
            }
            if ((i & 4) != 0) {
                internalJson2 = internal.outputSchema;
            }
            return internal.copy(str, internalJson, internalJson2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Schema.InternalJson getInputSchema() {
            return this.inputSchema;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Schema.InternalJson getOutputSchema() {
            return this.outputSchema;
        }

        public final Internal copy(String name, Schema.InternalJson inputSchema, Schema.InternalJson outputSchema) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Internal(name, inputSchema, outputSchema);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.name, internal.name) && Intrinsics.areEqual(this.inputSchema, internal.inputSchema) && Intrinsics.areEqual(this.outputSchema, internal.outputSchema);
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Schema.InternalJson internalJson = this.inputSchema;
            int iHashCode2 = (iHashCode + (internalJson == null ? 0 : internalJson.hashCode())) * 31;
            Schema.InternalJson internalJson2 = this.outputSchema;
            return iHashCode2 + (internalJson2 != null ? internalJson2.hashCode() : 0);
        }

        public String toString() {
            return "Internal(name=" + this.name + ", inputSchema=" + this.inputSchema + ", outputSchema=" + this.outputSchema + ')';
        }

        /* JADX INFO: compiled from: TemplateTool.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/TemplateFunctionDeclaration$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/TemplateFunctionDeclaration$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return TemplateFunctionDeclaration$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, String str, Schema.InternalJson internalJson, Schema.InternalJson internalJson2, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, TemplateFunctionDeclaration$Internal$$serializer.INSTANCE.getDescriptor());
            }
            this.name = str;
            if ((i & 2) == 0) {
                this.inputSchema = null;
            } else {
                this.inputSchema = internalJson;
            }
            if ((i & 4) == 0) {
                this.outputSchema = null;
            } else {
                this.outputSchema = internalJson2;
            }
        }

        public Internal(String name, Schema.InternalJson internalJson, Schema.InternalJson internalJson2) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.inputSchema = internalJson;
            this.outputSchema = internalJson2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.name);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.inputSchema != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.inputSchema);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.outputSchema == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.outputSchema);
        }

        public /* synthetic */ Internal(String str, Schema.InternalJson internalJson, Schema.InternalJson internalJson2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : internalJson, (i & 4) != 0 ? null : internalJson2);
        }

        public final String getName() {
            return this.name;
        }

        public final Schema.InternalJson getInputSchema() {
            return this.inputSchema;
        }

        public final Schema.InternalJson getOutputSchema() {
            return this.outputSchema;
        }
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        String str = this.name;
        JsonSchema<? extends Object> jsonSchema = this.inputSchema;
        Schema.InternalJson internalJson$com_google_firebase_ai_logic_firebase_ai = jsonSchema != null ? jsonSchema.toInternalJson$com_google_firebase_ai_logic_firebase_ai() : null;
        JsonSchema<? extends Object> jsonSchema2 = this.outputSchema;
        return new Internal(str, internalJson$com_google_firebase_ai_logic_firebase_ai, jsonSchema2 != null ? jsonSchema2.toInternalJson$com_google_firebase_ai_logic_firebase_ai() : null);
    }
}
