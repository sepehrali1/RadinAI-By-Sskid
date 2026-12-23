package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateTool.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u0019*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002:\u0001\u0019BW\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\u0012$\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R1\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/google/firebase/ai/type/TemplateAutoFunctionDeclaration;", "I", "", "O", "name", "", "inputSchema", "Lcom/google/firebase/ai/type/JsonSchema;", "outputSchema", "functionReference", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "<init>", "(Ljava/lang/String;Lcom/google/firebase/ai/type/JsonSchema;Lcom/google/firebase/ai/type/JsonSchema;Lkotlin/jvm/functions/Function2;)V", "getName", "()Ljava/lang/String;", "getInputSchema", "()Lcom/google/firebase/ai/type/JsonSchema;", "getOutputSchema", "getFunctionReference", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "toInternal", "Lcom/google/firebase/ai/type/TemplateFunctionDeclaration$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TemplateAutoFunctionDeclaration<I, O> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function2<I, Continuation<? super O>, Object> functionReference;
    private final JsonSchema<I> inputSchema;
    private final String name;
    private final JsonSchema<O> outputSchema;

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateAutoFunctionDeclaration(String name, JsonSchema<I> inputSchema, JsonSchema<O> jsonSchema, Function2<? super I, ? super Continuation<? super O>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(inputSchema, "inputSchema");
        this.name = name;
        this.inputSchema = inputSchema;
        this.outputSchema = jsonSchema;
        this.functionReference = function2;
    }

    public /* synthetic */ TemplateAutoFunctionDeclaration(String str, JsonSchema jsonSchema, JsonSchema jsonSchema2, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jsonSchema, (i & 4) != 0 ? null : jsonSchema2, function2);
    }

    public final String getName() {
        return this.name;
    }

    public final JsonSchema<I> getInputSchema() {
        return this.inputSchema;
    }

    public final JsonSchema<O> getOutputSchema() {
        return this.outputSchema;
    }

    public final Function2<I, Continuation<? super O>, Object> getFunctionReference() {
        return this.functionReference;
    }

    public final TemplateFunctionDeclaration.Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        String str = this.name;
        Schema.InternalJson internalJson$com_google_firebase_ai_logic_firebase_ai = this.inputSchema.toInternalJson$com_google_firebase_ai_logic_firebase_ai();
        JsonSchema<O> jsonSchema = this.outputSchema;
        return new TemplateFunctionDeclaration.Internal(str, internalJson$com_google_firebase_ai_logic_firebase_ai, jsonSchema != null ? jsonSchema.toInternalJson$com_google_firebase_ai_logic_firebase_ai() : null);
    }

    /* JADX INFO: compiled from: TemplateTool.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jw\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\b\b\u0002\u0010\u0006*\u00020\u0001\"\b\b\u0003\u0010\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00060\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00070\u000b2&\b\u0002\u0010\r\u001a \b\u0001\u0012\u0004\u0012\u0002H\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000e¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/google/firebase/ai/type/TemplateAutoFunctionDeclaration$Companion;", "", "<init>", "()V", "create", "Lcom/google/firebase/ai/type/TemplateAutoFunctionDeclaration;", "I", "O", "functionName", "", "inputSchema", "Lcom/google/firebase/ai/type/JsonSchema;", "outputSchema", "functionReference", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lcom/google/firebase/ai/type/JsonSchema;Lcom/google/firebase/ai/type/JsonSchema;Lkotlin/jvm/functions/Function2;)Lcom/google/firebase/ai/type/TemplateAutoFunctionDeclaration;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TemplateAutoFunctionDeclaration create$default(Companion companion, String str, JsonSchema jsonSchema, JsonSchema jsonSchema2, Function2 function2, int i, Object obj) {
            if ((i & 8) != 0) {
                function2 = null;
            }
            return companion.create(str, jsonSchema, jsonSchema2, function2);
        }

        public final <I, O> TemplateAutoFunctionDeclaration<I, O> create(String functionName, JsonSchema<I> inputSchema, JsonSchema<O> outputSchema, Function2<? super I, ? super Continuation<? super O>, ? extends Object> functionReference) {
            Intrinsics.checkNotNullParameter(functionName, "functionName");
            Intrinsics.checkNotNullParameter(inputSchema, "inputSchema");
            Intrinsics.checkNotNullParameter(outputSchema, "outputSchema");
            return new TemplateAutoFunctionDeclaration<>(functionName, inputSchema, outputSchema, functionReference);
        }
    }
}
