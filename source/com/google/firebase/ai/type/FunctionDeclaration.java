package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import java.util.Map;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: FunctionDeclaration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0019B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/google/firebase/ai/type/FunctionDeclaration;", "", "name", "", "description", "parameters", "", "Lcom/google/firebase/ai/type/Schema;", "optionalParameters", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "getName$com_google_firebase_ai_logic_firebase_ai", "()Ljava/lang/String;", "getDescription$com_google_firebase_ai_logic_firebase_ai", "getParameters$com_google_firebase_ai_logic_firebase_ai", "()Ljava/util/Map;", "getOptionalParameters$com_google_firebase_ai_logic_firebase_ai", "()Ljava/util/List;", "schema", "getSchema$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/Schema;", "toInternal", "Lcom/google/firebase/ai/type/FunctionDeclaration$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class FunctionDeclaration {
    private final String description;
    private final String name;
    private final List<String> optionalParameters;
    private final Map<String, Schema> parameters;
    private final Schema schema;

    public FunctionDeclaration(String name, String description, Map<String, Schema> parameters, List<String> optionalParameters) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(optionalParameters, "optionalParameters");
        this.name = name;
        this.description = description;
        this.parameters = parameters;
        this.optionalParameters = optionalParameters;
        this.schema = Schema.Companion.obj$default(Schema.INSTANCE, parameters, optionalParameters, null, false, null, 20, null);
    }

    /* JADX INFO: renamed from: getName$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: getDescription$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final Map<String, Schema> getParameters$com_google_firebase_ai_logic_firebase_ai() {
        return this.parameters;
    }

    public /* synthetic */ FunctionDeclaration(String str, String str2, Map map, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<String> getOptionalParameters$com_google_firebase_ai_logic_firebase_ai() {
        return this.optionalParameters;
    }

    /* JADX INFO: renamed from: getSchema$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final Schema getSchema() {
        return this.schema;
    }

    /* JADX INFO: compiled from: FunctionDeclaration.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 -2\u00020\u0001:\u0002,-B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003JA\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\rHÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006."}, d2 = {"Lcom/google/firebase/ai/type/FunctionDeclaration$Internal;", "", "name", "", "description", "parameters", "Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;", "parametersJsonSchema", "Lcom/google/firebase/ai/type/Schema$InternalJson;", "responseJsonSchema", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;Lcom/google/firebase/ai/type/Schema$InternalJson;Lcom/google/firebase/ai/type/Schema$InternalJson;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;Lcom/google/firebase/ai/type/Schema$InternalJson;Lcom/google/firebase/ai/type/Schema$InternalJson;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getDescription", "getParameters", "()Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;", "getParametersJsonSchema", "()Lcom/google/firebase/ai/type/Schema$InternalJson;", "getResponseJsonSchema", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {
        private final String description;
        private final String name;
        private final Schema.InternalOpenAPI parameters;
        private final Schema.InternalJson parametersJsonSchema;
        private final Schema.InternalJson responseJsonSchema;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.FunctionDeclaration$Internal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FunctionDeclaration.Internal._childSerializers$_anonymous_();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.FunctionDeclaration$Internal$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FunctionDeclaration.Internal._childSerializers$_anonymous_$0();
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

        public static /* synthetic */ Internal copy$default(Internal internal, String str, String str2, Schema.InternalOpenAPI internalOpenAPI, Schema.InternalJson internalJson, Schema.InternalJson internalJson2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = internal.name;
            }
            if ((i & 2) != 0) {
                str2 = internal.description;
            }
            if ((i & 4) != 0) {
                internalOpenAPI = internal.parameters;
            }
            if ((i & 8) != 0) {
                internalJson = internal.parametersJsonSchema;
            }
            if ((i & 16) != 0) {
                internalJson2 = internal.responseJsonSchema;
            }
            Schema.InternalJson internalJson3 = internalJson2;
            Schema.InternalOpenAPI internalOpenAPI2 = internalOpenAPI;
            return internal.copy(str, str2, internalOpenAPI2, internalJson, internalJson3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Schema.InternalOpenAPI getParameters() {
            return this.parameters;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Schema.InternalJson getParametersJsonSchema() {
            return this.parametersJsonSchema;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Schema.InternalJson getResponseJsonSchema() {
            return this.responseJsonSchema;
        }

        public final Internal copy(String name, String description, Schema.InternalOpenAPI parameters, Schema.InternalJson parametersJsonSchema, Schema.InternalJson responseJsonSchema) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            return new Internal(name, description, parameters, parametersJsonSchema, responseJsonSchema);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.name, internal.name) && Intrinsics.areEqual(this.description, internal.description) && Intrinsics.areEqual(this.parameters, internal.parameters) && Intrinsics.areEqual(this.parametersJsonSchema, internal.parametersJsonSchema) && Intrinsics.areEqual(this.responseJsonSchema, internal.responseJsonSchema);
        }

        public int hashCode() {
            int iHashCode = ((this.name.hashCode() * 31) + this.description.hashCode()) * 31;
            Schema.InternalOpenAPI internalOpenAPI = this.parameters;
            int iHashCode2 = (iHashCode + (internalOpenAPI == null ? 0 : internalOpenAPI.hashCode())) * 31;
            Schema.InternalJson internalJson = this.parametersJsonSchema;
            int iHashCode3 = (iHashCode2 + (internalJson == null ? 0 : internalJson.hashCode())) * 31;
            Schema.InternalJson internalJson2 = this.responseJsonSchema;
            return iHashCode3 + (internalJson2 != null ? internalJson2.hashCode() : 0);
        }

        public String toString() {
            return "Internal(name=" + this.name + ", description=" + this.description + ", parameters=" + this.parameters + ", parametersJsonSchema=" + this.parametersJsonSchema + ", responseJsonSchema=" + this.responseJsonSchema + ')';
        }

        /* JADX INFO: compiled from: FunctionDeclaration.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/FunctionDeclaration$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/FunctionDeclaration$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return FunctionDeclaration$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, String str, String str2, Schema.InternalOpenAPI internalOpenAPI, Schema.InternalJson internalJson, Schema.InternalJson internalJson2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, FunctionDeclaration$Internal$$serializer.INSTANCE.getDescriptor());
            }
            this.name = str;
            this.description = str2;
            if ((i & 4) == 0) {
                this.parameters = null;
            } else {
                this.parameters = internalOpenAPI;
            }
            if ((i & 8) == 0) {
                this.parametersJsonSchema = null;
            } else {
                this.parametersJsonSchema = internalJson;
            }
            if ((i & 16) == 0) {
                this.responseJsonSchema = null;
            } else {
                this.responseJsonSchema = internalJson2;
            }
        }

        public Internal(String name, String description, Schema.InternalOpenAPI internalOpenAPI, Schema.InternalJson internalJson, Schema.InternalJson internalJson2) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            this.name = name;
            this.description = description;
            this.parameters = internalOpenAPI;
            this.parametersJsonSchema = internalJson;
            this.responseJsonSchema = internalJson2;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.name);
            output.encodeStringElement(serialDesc, 1, self.description);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.parameters != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, Schema$InternalOpenAPI$$serializer.INSTANCE, self.parameters);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.parametersJsonSchema != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.parametersJsonSchema);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.responseJsonSchema == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.responseJsonSchema);
        }

        public /* synthetic */ Internal(String str, String str2, Schema.InternalOpenAPI internalOpenAPI, Schema.InternalJson internalJson, Schema.InternalJson internalJson2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : internalOpenAPI, (i & 8) != 0 ? null : internalJson, (i & 16) != 0 ? null : internalJson2);
        }

        public final String getName() {
            return this.name;
        }

        public final String getDescription() {
            return this.description;
        }

        public final Schema.InternalOpenAPI getParameters() {
            return this.parameters;
        }

        public final Schema.InternalJson getParametersJsonSchema() {
            return this.parametersJsonSchema;
        }

        public final Schema.InternalJson getResponseJsonSchema() {
            return this.responseJsonSchema;
        }
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        return new Internal(this.name, this.description, this.schema.toInternalOpenApi$com_google_firebase_ai_logic_firebase_ai(), null, null);
    }
}
