package com.google.firebase.ai.common;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.Content$Internal$$serializer;
import com.google.firebase.ai.type.TemplateTool;
import com.google.firebase.ai.type.TemplateTool$Internal$$serializer;
import com.google.firebase.ai.type.ToolConfig;
import com.google.firebase.ai.type.ToolConfig$Internal$$serializer;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

/* JADX INFO: compiled from: Request.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 .2\u00020\u0001:\u0002-.B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBO\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006/"}, d2 = {"Lcom/google/firebase/ai/common/TemplateGenerateContentRequest;", "Lcom/google/firebase/ai/common/Request;", "inputs", "Lkotlinx/serialization/json/JsonObject;", "history", "", "Lcom/google/firebase/ai/type/Content$Internal;", "tools", "Lcom/google/firebase/ai/type/TemplateTool$Internal;", "toolConfig", "Lcom/google/firebase/ai/type/ToolConfig$Internal;", "<init>", "(Lkotlinx/serialization/json/JsonObject;Ljava/util/List;Ljava/util/List;Lcom/google/firebase/ai/type/ToolConfig$Internal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILkotlinx/serialization/json/JsonObject;Ljava/util/List;Ljava/util/List;Lcom/google/firebase/ai/type/ToolConfig$Internal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInputs", "()Lkotlinx/serialization/json/JsonObject;", "getHistory", "()Ljava/util/List;", "getTools", "getToolConfig", "()Lcom/google/firebase/ai/type/ToolConfig$Internal;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Serializable
public final /* data */ class TemplateGenerateContentRequest implements Request {
    private final List<Content.Internal> history;
    private final JsonObject inputs;
    private final ToolConfig.Internal toolConfig;
    private final List<TemplateTool.Internal> tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.common.TemplateGenerateContentRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TemplateGenerateContentRequest._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.common.TemplateGenerateContentRequest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TemplateGenerateContentRequest._childSerializers$_anonymous_$0();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(Content$Internal$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(TemplateTool$Internal$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateGenerateContentRequest copy$default(TemplateGenerateContentRequest templateGenerateContentRequest, JsonObject jsonObject, List list, List list2, ToolConfig.Internal internal, int i, Object obj) {
        if ((i & 1) != 0) {
            jsonObject = templateGenerateContentRequest.inputs;
        }
        if ((i & 2) != 0) {
            list = templateGenerateContentRequest.history;
        }
        if ((i & 4) != 0) {
            list2 = templateGenerateContentRequest.tools;
        }
        if ((i & 8) != 0) {
            internal = templateGenerateContentRequest.toolConfig;
        }
        return templateGenerateContentRequest.copy(jsonObject, list, list2, internal);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonObject getInputs() {
        return this.inputs;
    }

    public final List<Content.Internal> component2() {
        return this.history;
    }

    public final List<TemplateTool.Internal> component3() {
        return this.tools;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ToolConfig.Internal getToolConfig() {
        return this.toolConfig;
    }

    public final TemplateGenerateContentRequest copy(JsonObject inputs, List<Content.Internal> history, List<TemplateTool.Internal> tools, ToolConfig.Internal toolConfig) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        return new TemplateGenerateContentRequest(inputs, history, tools, toolConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateGenerateContentRequest)) {
            return false;
        }
        TemplateGenerateContentRequest templateGenerateContentRequest = (TemplateGenerateContentRequest) other;
        return Intrinsics.areEqual(this.inputs, templateGenerateContentRequest.inputs) && Intrinsics.areEqual(this.history, templateGenerateContentRequest.history) && Intrinsics.areEqual(this.tools, templateGenerateContentRequest.tools) && Intrinsics.areEqual(this.toolConfig, templateGenerateContentRequest.toolConfig);
    }

    public int hashCode() {
        int iHashCode = this.inputs.hashCode() * 31;
        List<Content.Internal> list = this.history;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<TemplateTool.Internal> list2 = this.tools;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ToolConfig.Internal internal = this.toolConfig;
        return iHashCode3 + (internal != null ? internal.hashCode() : 0);
    }

    public String toString() {
        return "TemplateGenerateContentRequest(inputs=" + this.inputs + ", history=" + this.history + ", tools=" + this.tools + ", toolConfig=" + this.toolConfig + ')';
    }

    /* JADX INFO: compiled from: Request.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/common/TemplateGenerateContentRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/common/TemplateGenerateContentRequest;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TemplateGenerateContentRequest> serializer() {
            return TemplateGenerateContentRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TemplateGenerateContentRequest(int i, JsonObject jsonObject, List list, List list2, ToolConfig.Internal internal, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, TemplateGenerateContentRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.inputs = jsonObject;
        this.history = list;
        if ((i & 4) == 0) {
            this.tools = null;
        } else {
            this.tools = list2;
        }
        if ((i & 8) == 0) {
            this.toolConfig = null;
        } else {
            this.toolConfig = internal;
        }
    }

    public TemplateGenerateContentRequest(JsonObject inputs, List<Content.Internal> list, List<TemplateTool.Internal> list2, ToolConfig.Internal internal) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        this.inputs = inputs;
        this.history = list;
        this.tools = list2;
        this.toolConfig = internal;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(TemplateGenerateContentRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, JsonObjectSerializer.INSTANCE, self.inputs);
        output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.history);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.tools != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.tools);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.toolConfig == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, ToolConfig$Internal$$serializer.INSTANCE, self.toolConfig);
    }

    public /* synthetic */ TemplateGenerateContentRequest(JsonObject jsonObject, List list, List list2, ToolConfig.Internal internal, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonObject, list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : internal);
    }

    public final JsonObject getInputs() {
        return this.inputs;
    }

    public final List<Content.Internal> getHistory() {
        return this.history;
    }

    public final List<TemplateTool.Internal> getTools() {
        return this.tools;
    }

    public final ToolConfig.Internal getToolConfig() {
        return this.toolConfig;
    }
}
