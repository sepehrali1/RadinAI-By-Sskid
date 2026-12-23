package com.google.firebase.ai;

import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.FirebaseApp;
import com.google.firebase.ai.common.APIController;
import com.google.firebase.ai.common.APIControllerKt;
import com.google.firebase.ai.common.AppCheckHeaderProvider;
import com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider;
import com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider;
import com.google.firebase.ai.generativemodel.GenerativeModelProvider;
import com.google.firebase.ai.generativemodel.MissingOnDeviceGenerativeModelProvider;
import com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider;
import com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceGenerativeModelFactory;
import com.google.firebase.ai.type.AutoFunctionDeclaration;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.ContentKt;
import com.google.firebase.ai.type.CountTokensResponse;
import com.google.firebase.ai.type.FirebaseAutoFunctionException;
import com.google.firebase.ai.type.FunctionCallPart;
import com.google.firebase.ai.type.FunctionResponsePart;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.GenerateObjectResponse;
import com.google.firebase.ai.type.GenerationConfig;
import com.google.firebase.ai.type.GenerativeBackend;
import com.google.firebase.ai.type.InvalidStateException;
import com.google.firebase.ai.type.JsonSchema;
import com.google.firebase.ai.type.RequestOptions;
import com.google.firebase.ai.type.ResponseModality;
import com.google.firebase.ai.type.SafetySetting;
import com.google.firebase.ai.type.Tool;
import com.google.firebase.ai.type.ToolConfig;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: GenerativeModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ?2\u00020\u0001:\u0002>?B5\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007H\u0086@¢\u0006\u0002\u0010\u0017J*\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0019\"\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140 2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007J-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140 2\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0019\"\u00020\u0016¢\u0006\u0002\u0010!J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140 2\u0006\u0010\u0015\u001a\u00020\u001bJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140 2\u0006\u0010\u0015\u001a\u00020\u001dJH\u0010\"\u001a\b\u0012\u0004\u0012\u0002H$0#\"\b\b\u0000\u0010$*\u00020\u00012\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H$0&2\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0019\"\u00020\u0016H\u0086@¢\u0006\u0002\u0010'J4\u0010\"\u001a\b\u0012\u0004\u0012\u0002H$0#\"\b\b\u0000\u0010$*\u00020\u00012\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H$0&2\u0006\u0010\u0015\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020*2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007J\u001c\u0010,\u001a\u00020-2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007H\u0086@¢\u0006\u0002\u0010\u0017J*\u0010,\u001a\u00020-2\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0019\"\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001aJ\u0016\u0010,\u001a\u00020-2\u0006\u0010\u0015\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010,\u001a\u00020-2\u0006\u0010\u0015\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u0015\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0000¢\u0006\u0002\b2J\u0018\u00103\u001a\u0002042\u0006\u00100\u001a\u000201H\u0080@¢\u0006\u0004\b5\u00106JH\u00103\u001a\u000204\"\b\b\u0000\u00107*\u00020\u0001\"\b\b\u0001\u00108*\u00020\u00012\u0006\u00109\u001a\u0002012\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u0002H7\u0012\u0004\u0012\u0002H80;2\u0006\u0010<\u001a\u00020\u001bH\u0080@¢\u0006\u0004\b5\u0010=R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006@"}, d2 = {"Lcom/google/firebase/ai/GenerativeModel;", "", "actualModel", "Lcom/google/firebase/ai/generativemodel/GenerativeModelProvider;", "requestOptions", "Lcom/google/firebase/ai/type/RequestOptions;", "tools", "", "Lcom/google/firebase/ai/type/Tool;", "onDeviceExtension", "Lcom/google/firebase/ai/OnDeviceExtension;", "<init>", "(Lcom/google/firebase/ai/generativemodel/GenerativeModelProvider;Lcom/google/firebase/ai/type/RequestOptions;Ljava/util/List;Lcom/google/firebase/ai/OnDeviceExtension;)V", "getRequestOptions$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/RequestOptions;", "getOnDeviceExtension$annotations", "()V", "getOnDeviceExtension", "()Lcom/google/firebase/ai/OnDeviceExtension;", "generateContent", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "Lcom/google/firebase/ai/type/Content;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prompts", "", "(Lcom/google/firebase/ai/type/Content;[Lcom/google/firebase/ai/type/Content;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateContentStream", "Lkotlinx/coroutines/flow/Flow;", "(Lcom/google/firebase/ai/type/Content;[Lcom/google/firebase/ai/type/Content;)Lkotlinx/coroutines/flow/Flow;", "generateObject", "Lcom/google/firebase/ai/type/GenerateObjectResponse;", ExifInterface.GPS_DIRECTION_TRUE, "jsonSchema", "Lcom/google/firebase/ai/type/JsonSchema;", "(Lcom/google/firebase/ai/type/JsonSchema;Lcom/google/firebase/ai/type/Content;[Lcom/google/firebase/ai/type/Content;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/google/firebase/ai/type/JsonSchema;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startChat", "Lcom/google/firebase/ai/Chat;", "history", "countTokens", "Lcom/google/firebase/ai/type/CountTokensResponse;", "hasFunction", "", NotificationCompat.CATEGORY_CALL, "Lcom/google/firebase/ai/type/FunctionCallPart;", "hasFunction$com_google_firebase_ai_logic_firebase_ai", "executeFunction", "Lcom/google/firebase/ai/type/FunctionResponsePart;", "executeFunction$com_google_firebase_ai_logic_firebase_ai", "(Lcom/google/firebase/ai/type/FunctionCallPart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "O", "functionCall", "functionDeclaration", "Lcom/google/firebase/ai/type/AutoFunctionDeclaration;", "parameter", "(Lcom/google/firebase/ai/type/FunctionCallPart;Lcom/google/firebase/ai/type/AutoFunctionDeclaration;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Builder", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GenerativeModel {
    private static final String TAG = "GenerativeModel";
    private final GenerativeModelProvider actualModel;
    private final OnDeviceExtension onDeviceExtension;
    private final RequestOptions requestOptions;
    private final List<Tool> tools;

    public static /* synthetic */ void getOnDeviceExtension$annotations() {
    }

    public GenerativeModel(GenerativeModelProvider actualModel, RequestOptions requestOptions, List<Tool> tools, OnDeviceExtension onDeviceExtension) {
        Intrinsics.checkNotNullParameter(actualModel, "actualModel");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.actualModel = actualModel;
        this.requestOptions = requestOptions;
        this.tools = tools;
        this.onDeviceExtension = onDeviceExtension;
    }

    /* JADX INFO: renamed from: getRequestOptions$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final RequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    public /* synthetic */ GenerativeModel(GenerativeModelProvider generativeModelProvider, RequestOptions requestOptions, List list, OnDeviceExtension onDeviceExtension, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(generativeModelProvider, requestOptions, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : onDeviceExtension);
    }

    public final OnDeviceExtension getOnDeviceExtension() {
        return this.onDeviceExtension;
    }

    public final Object generateContent(List<Content> list, Continuation<? super GenerateContentResponse> continuation) {
        return this.actualModel.generateContent(list, continuation);
    }

    public final Object generateContent(Content content, Content[] contentArr, Continuation<? super GenerateContentResponse> continuation) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(content);
        spreadBuilder.addSpread(contentArr);
        return generateContent(CollectionsKt.listOf(spreadBuilder.toArray(new Content[spreadBuilder.size()])), continuation);
    }

    static final Unit generateContent$lambda$0(String str, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addText(str);
        return Unit.INSTANCE;
    }

    public final Object generateContent(final String str, Continuation<? super GenerateContentResponse> continuation) {
        return generateContent(CollectionsKt.listOf(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.GenerativeModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GenerativeModel.generateContent$lambda$0(str, (Content.Builder) obj);
            }
        }, 1, null)), continuation);
    }

    static final Unit generateContent$lambda$1(Bitmap bitmap, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addImage(bitmap);
        return Unit.INSTANCE;
    }

    public final Object generateContent(final Bitmap bitmap, Continuation<? super GenerateContentResponse> continuation) {
        return generateContent(CollectionsKt.listOf(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.GenerativeModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GenerativeModel.generateContent$lambda$1(bitmap, (Content.Builder) obj);
            }
        }, 1, null)), continuation);
    }

    public final Flow<GenerateContentResponse> generateContentStream(List<Content> prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return this.actualModel.generateContentStream(prompt);
    }

    public final Flow<GenerateContentResponse> generateContentStream(Content prompt, Content... prompts) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(prompts, "prompts");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(prompt);
        spreadBuilder.addSpread(prompts);
        return generateContentStream(CollectionsKt.listOf(spreadBuilder.toArray(new Content[spreadBuilder.size()])));
    }

    static final Unit generateContentStream$lambda$0(String str, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addText(str);
        return Unit.INSTANCE;
    }

    public final Flow<GenerateContentResponse> generateContentStream(final String prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return generateContentStream(CollectionsKt.listOf(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.GenerativeModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GenerativeModel.generateContentStream$lambda$0(prompt, (Content.Builder) obj);
            }
        }, 1, null)));
    }

    static final Unit generateContentStream$lambda$1(Bitmap bitmap, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addImage(bitmap);
        return Unit.INSTANCE;
    }

    public final Flow<GenerateContentResponse> generateContentStream(final Bitmap prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return generateContentStream(CollectionsKt.listOf(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.GenerativeModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GenerativeModel.generateContentStream$lambda$1(prompt, (Content.Builder) obj);
            }
        }, 1, null)));
    }

    public final <T> Object generateObject(JsonSchema<T> jsonSchema, Content content, Content[] contentArr, Continuation<? super GenerateObjectResponse<T>> continuation) {
        GenerativeModelProvider generativeModelProvider = this.actualModel;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(content);
        spreadBuilder.addSpread(contentArr);
        return generativeModelProvider.generateObject(jsonSchema, CollectionsKt.listOf(spreadBuilder.toArray(new Content[spreadBuilder.size()])), continuation);
    }

    static final Unit generateObject$lambda$0(String str, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addText(str);
        return Unit.INSTANCE;
    }

    public final <T> Object generateObject(JsonSchema<T> jsonSchema, final String str, Continuation<? super GenerateObjectResponse<T>> continuation) {
        return generateObject(jsonSchema, ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.GenerativeModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GenerativeModel.generateObject$lambda$0(str, (Content.Builder) obj);
            }
        }, 1, null), new Content[0], continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Chat startChat$default(GenerativeModel generativeModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return generativeModel.startChat(list);
    }

    public final Chat startChat(List<Content> history) {
        Intrinsics.checkNotNullParameter(history, "history");
        return new Chat(this, CollectionsKt.toMutableList((Collection) history));
    }

    public final Object countTokens(List<Content> list, Continuation<? super CountTokensResponse> continuation) {
        return this.actualModel.countTokens(list, continuation);
    }

    public final Object countTokens(Content content, Content[] contentArr, Continuation<? super CountTokensResponse> continuation) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(content);
        spreadBuilder.addSpread(contentArr);
        return countTokens(CollectionsKt.listOf(spreadBuilder.toArray(new Content[spreadBuilder.size()])), continuation);
    }

    static final Unit countTokens$lambda$0(String str, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addText(str);
        return Unit.INSTANCE;
    }

    public final Object countTokens(final String str, Continuation<? super CountTokensResponse> continuation) {
        return countTokens(CollectionsKt.listOf(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.GenerativeModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GenerativeModel.countTokens$lambda$0(str, (Content.Builder) obj);
            }
        }, 1, null)), continuation);
    }

    static final Unit countTokens$lambda$1(Bitmap bitmap, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addImage(bitmap);
        return Unit.INSTANCE;
    }

    public final Object countTokens(final Bitmap bitmap, Continuation<? super CountTokensResponse> continuation) {
        return countTokens(CollectionsKt.listOf(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.GenerativeModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GenerativeModel.countTokens$lambda$1(bitmap, (Content.Builder) obj);
            }
        }, 1, null)), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f A[RETURN] */
    public final boolean hasFunction$com_google_firebase_ai_logic_firebase_ai(FunctionCallPart call) {
        Intrinsics.checkNotNullParameter(call, "call");
        List<Tool> list = this.tools;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<AutoFunctionDeclaration<?, ?>> autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai = ((Tool) it.next()).getAutoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai();
            if (autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai == null) {
                autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList, autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai);
        }
        for (Object obj : arrayList) {
            AutoFunctionDeclaration autoFunctionDeclaration = (AutoFunctionDeclaration) obj;
            if (Intrinsics.areEqual(autoFunctionDeclaration.getName(), call.getName()) && autoFunctionDeclaration.getFunctionReference() != null) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final Object executeFunction$com_google_firebase_ai_logic_firebase_ai(FunctionCallPart functionCallPart, Continuation<? super FunctionResponsePart> continuation) {
        Object next;
        if (this.tools.isEmpty()) {
            throw new RuntimeException("No registered tools");
        }
        List<Tool> list = this.tools;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<AutoFunctionDeclaration<?, ?>> autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai = ((Tool) it.next()).getAutoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai();
            if (autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai == null) {
                autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList, autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai);
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((AutoFunctionDeclaration) next).getName(), functionCallPart.getName()));
        AutoFunctionDeclaration autoFunctionDeclaration = (AutoFunctionDeclaration) next;
        if (autoFunctionDeclaration == null) {
            throw new RuntimeException("No registered function named " + functionCallPart.getName());
        }
        return executeFunction$com_google_firebase_ai_logic_firebase_ai(functionCallPart, autoFunctionDeclaration, new JsonObject(functionCallPart.getArgs()).toString(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <I, O> Object executeFunction$com_google_firebase_ai_logic_firebase_ai(FunctionCallPart functionCallPart, AutoFunctionDeclaration<I, O> autoFunctionDeclaration, String str, Continuation<? super FunctionResponsePart> continuation) {
        GenerativeModel$executeFunction$2 generativeModel$executeFunction$2;
        if (continuation instanceof GenerativeModel$executeFunction$2) {
            generativeModel$executeFunction$2 = (GenerativeModel$executeFunction$2) continuation;
            if ((generativeModel$executeFunction$2.label & Integer.MIN_VALUE) != 0) {
                generativeModel$executeFunction$2.label -= Integer.MIN_VALUE;
            } else {
                generativeModel$executeFunction$2 = new GenerativeModel$executeFunction$2(this, continuation);
            }
        } else {
            generativeModel$executeFunction$2 = new GenerativeModel$executeFunction$2(this, continuation);
        }
        Object objInvoke = generativeModel$executeFunction$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = generativeModel$executeFunction$2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Object objDecodeFromString = APIControllerKt.getJSON().decodeFromString(autoFunctionDeclaration.getInputSchema().getSerializer(), str);
                Function2<I, Continuation<? super O>, Object> functionReference = autoFunctionDeclaration.getFunctionReference();
                if (functionReference == null) {
                    throw new RuntimeException("Function reference for " + autoFunctionDeclaration.getName() + " is missing");
                }
                generativeModel$executeFunction$2.L$0 = functionCallPart;
                generativeModel$executeFunction$2.L$1 = autoFunctionDeclaration;
                generativeModel$executeFunction$2.label = 1;
                objInvoke = functionReference.invoke(objDecodeFromString, generativeModel$executeFunction$2);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                autoFunctionDeclaration = (AutoFunctionDeclaration) generativeModel$executeFunction$2.L$1;
                functionCallPart = (FunctionCallPart) generativeModel$executeFunction$2.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            JsonSchema<O> outputSchema = autoFunctionDeclaration.getOutputSchema();
            KSerializer<O> serializer = outputSchema != null ? outputSchema.getSerializer() : null;
            if (serializer != null) {
                return FunctionResponsePart.Companion.from$default(FunctionResponsePart.INSTANCE, JsonElementKt.getJsonObject(APIControllerKt.getJSON().encodeToJsonElement(serializer, objInvoke)), null, 2, null).normalizeAgainstCall$com_google_firebase_ai_logic_firebase_ai(functionCallPart);
            }
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.google.firebase.ai.type.FunctionResponsePart");
            return ((FunctionResponsePart) objInvoke).normalizeAgainstCall$com_google_firebase_ai_logic_firebase_ai(functionCallPart);
        } catch (FirebaseAutoFunctionException e) {
            return FunctionResponsePart.Companion.from$default(FunctionResponsePart.INSTANCE, new JsonObject(MapsKt.mapOf(TuplesKt.to("error", JsonElementKt.JsonPrimitive(e.getMessage())))), null, 2, null).normalizeAgainstCall$com_google_firebase_ai_logic_firebase_ai(functionCallPart);
        }
    }

    /* JADX INFO: compiled from: GenerativeModel.kt */
    @Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010O\u001a\u00020P2\b\b\u0002\u0010Q\u001a\u00020\bH\u0000¢\u0006\u0002\bRJ\u0017\u0010S\u001a\u00020P2\b\u0010T\u001a\u0004\u0018\u00010UH\u0000¢\u0006\u0002\bVJ\r\u0010W\u001a\u00020PH\u0001¢\u0006\u0002\bXJ\r\u0010Y\u001a\u00020ZH\u0000¢\u0006\u0002\b[R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u00105\u001a\u0002068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010=\u001a\u0004\u0018\u00010>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010C\u001a\u0004\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001c\u0010I\u001a\u0004\u0018\u00010JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N¨\u0006\\"}, d2 = {"Lcom/google/firebase/ai/GenerativeModel$Builder;", "", "modelName", "", "apiKey", "firebaseApp", "Lcom/google/firebase/FirebaseApp;", "useLimitedUseAppCheckTokens", "", "generativeBackend", "Lcom/google/firebase/ai/type/GenerativeBackend;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/FirebaseApp;ZLcom/google/firebase/ai/type/GenerativeBackend;)V", "generationConfig", "Lcom/google/firebase/ai/type/GenerationConfig;", "getGenerationConfig", "()Lcom/google/firebase/ai/type/GenerationConfig;", "setGenerationConfig", "(Lcom/google/firebase/ai/type/GenerationConfig;)V", "safetySettings", "", "Lcom/google/firebase/ai/type/SafetySetting;", "getSafetySettings", "()Ljava/util/List;", "setSafetySettings", "(Ljava/util/List;)V", "tools", "Lcom/google/firebase/ai/type/Tool;", "getTools", "setTools", "toolConfig", "Lcom/google/firebase/ai/type/ToolConfig;", "getToolConfig", "()Lcom/google/firebase/ai/type/ToolConfig;", "setToolConfig", "(Lcom/google/firebase/ai/type/ToolConfig;)V", "systemInstruction", "Lcom/google/firebase/ai/type/Content;", "getSystemInstruction", "()Lcom/google/firebase/ai/type/Content;", "setSystemInstruction", "(Lcom/google/firebase/ai/type/Content;)V", "requestOptions", "Lcom/google/firebase/ai/type/RequestOptions;", "getRequestOptions", "()Lcom/google/firebase/ai/type/RequestOptions;", "setRequestOptions", "(Lcom/google/firebase/ai/type/RequestOptions;)V", "apiClient", "getApiClient", "()Ljava/lang/String;", "setApiClient", "(Ljava/lang/String;)V", "onDeviceConfig", "Lcom/google/firebase/ai/OnDeviceConfig;", "getOnDeviceConfig$annotations", "()V", "getOnDeviceConfig", "()Lcom/google/firebase/ai/OnDeviceConfig;", "setOnDeviceConfig", "(Lcom/google/firebase/ai/OnDeviceConfig;)V", "appCheckTokenProvider", "Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;", "getAppCheckTokenProvider", "()Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;", "setAppCheckTokenProvider", "(Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;)V", "internalAuthProvider", "Lcom/google/firebase/auth/internal/InternalAuthProvider;", "getInternalAuthProvider", "()Lcom/google/firebase/auth/internal/InternalAuthProvider;", "setInternalAuthProvider", "(Lcom/google/firebase/auth/internal/InternalAuthProvider;)V", "onDeviceFactoryProvider", "Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceGenerativeModelFactory;", "getOnDeviceFactoryProvider", "()Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceGenerativeModelFactory;", "setOnDeviceFactoryProvider", "(Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceGenerativeModelFactory;)V", "buildCloudModelProvider", "Lcom/google/firebase/ai/generativemodel/GenerativeModelProvider;", "isHybrid", "buildCloudModelProvider$com_google_firebase_ai_logic_firebase_ai", "buildOnDeviceModelProvider", "modelOption", "Lcom/google/firebase/ai/OnDeviceModelOption;", "buildOnDeviceModelProvider$com_google_firebase_ai_logic_firebase_ai", "getModelProvider", "getModelProvider$com_google_firebase_ai_logic_firebase_ai", "build", "Lcom/google/firebase/ai/GenerativeModel;", "build$com_google_firebase_ai_logic_firebase_ai", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Builder {
        private String apiClient;
        private final String apiKey;
        private InteropAppCheckTokenProvider appCheckTokenProvider;
        private final FirebaseApp firebaseApp;
        private GenerationConfig generationConfig;
        private final GenerativeBackend generativeBackend;
        private InternalAuthProvider internalAuthProvider;
        private final String modelName;
        private OnDeviceConfig onDeviceConfig;
        private FirebaseAIOnDeviceGenerativeModelFactory onDeviceFactoryProvider;
        private RequestOptions requestOptions;
        private List<SafetySetting> safetySettings;
        private Content systemInstruction;
        private ToolConfig toolConfig;
        private List<Tool> tools;
        private final boolean useLimitedUseAppCheckTokens;

        public static /* synthetic */ void getOnDeviceConfig$annotations() {
        }

        public Builder(String modelName, String apiKey, FirebaseApp firebaseApp, boolean z, GenerativeBackend generativeBackend) {
            Intrinsics.checkNotNullParameter(modelName, "modelName");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
            Intrinsics.checkNotNullParameter(generativeBackend, "generativeBackend");
            this.modelName = modelName;
            this.apiKey = apiKey;
            this.firebaseApp = firebaseApp;
            this.useLimitedUseAppCheckTokens = z;
            this.generativeBackend = generativeBackend;
            this.tools = new ArrayList();
            this.requestOptions = new RequestOptions(0L, 0, 3, null);
            this.apiClient = "gl-kotlin/" + KotlinVersion.CURRENT + "-ai fire/18.1.0";
            this.onDeviceConfig = OnDeviceConfig.IN_CLOUD;
        }

        public final GenerationConfig getGenerationConfig() {
            return this.generationConfig;
        }

        public final void setGenerationConfig(GenerationConfig generationConfig) {
            this.generationConfig = generationConfig;
        }

        public final List<SafetySetting> getSafetySettings() {
            return this.safetySettings;
        }

        public final void setSafetySettings(List<SafetySetting> list) {
            this.safetySettings = list;
        }

        public final List<Tool> getTools() {
            return this.tools;
        }

        public final void setTools(List<Tool> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.tools = list;
        }

        public final ToolConfig getToolConfig() {
            return this.toolConfig;
        }

        public final void setToolConfig(ToolConfig toolConfig) {
            this.toolConfig = toolConfig;
        }

        public final Content getSystemInstruction() {
            return this.systemInstruction;
        }

        public final void setSystemInstruction(Content content) {
            this.systemInstruction = content;
        }

        public final RequestOptions getRequestOptions() {
            return this.requestOptions;
        }

        public final void setRequestOptions(RequestOptions requestOptions) {
            Intrinsics.checkNotNullParameter(requestOptions, "<set-?>");
            this.requestOptions = requestOptions;
        }

        public final String getApiClient() {
            return this.apiClient;
        }

        public final void setApiClient(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.apiClient = str;
        }

        public final OnDeviceConfig getOnDeviceConfig() {
            return this.onDeviceConfig;
        }

        public final void setOnDeviceConfig(OnDeviceConfig onDeviceConfig) {
            Intrinsics.checkNotNullParameter(onDeviceConfig, "<set-?>");
            this.onDeviceConfig = onDeviceConfig;
        }

        public final InteropAppCheckTokenProvider getAppCheckTokenProvider() {
            return this.appCheckTokenProvider;
        }

        public final void setAppCheckTokenProvider(InteropAppCheckTokenProvider interopAppCheckTokenProvider) {
            this.appCheckTokenProvider = interopAppCheckTokenProvider;
        }

        public final InternalAuthProvider getInternalAuthProvider() {
            return this.internalAuthProvider;
        }

        public final void setInternalAuthProvider(InternalAuthProvider internalAuthProvider) {
            this.internalAuthProvider = internalAuthProvider;
        }

        public final FirebaseAIOnDeviceGenerativeModelFactory getOnDeviceFactoryProvider() {
            return this.onDeviceFactoryProvider;
        }

        public final void setOnDeviceFactoryProvider(FirebaseAIOnDeviceGenerativeModelFactory firebaseAIOnDeviceGenerativeModelFactory) {
            this.onDeviceFactoryProvider = firebaseAIOnDeviceGenerativeModelFactory;
        }

        public static /* synthetic */ GenerativeModelProvider buildCloudModelProvider$com_google_firebase_ai_logic_firebase_ai$default(Builder builder, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return builder.buildCloudModelProvider$com_google_firebase_ai_logic_firebase_ai(z);
        }

        public final GenerativeModelProvider buildCloudModelProvider$com_google_firebase_ai_logic_firebase_ai(boolean isHybrid) {
            String str = this.apiClient;
            String customApiClientHeader = this.requestOptions.getCustomApiClientHeader();
            if (customApiClientHeader != null && customApiClientHeader.length() != 0) {
                str = str + ' ' + this.requestOptions.getCustomApiClientHeader();
            }
            if (isHybrid) {
                str = str + " hybrid";
            }
            String str2 = this.modelName;
            GenerationConfig generationConfig = this.generationConfig;
            List<SafetySetting> list = this.safetySettings;
            List<Tool> list2 = this.tools;
            ToolConfig toolConfig = this.toolConfig;
            Content content = this.systemInstruction;
            GenerativeBackend generativeBackend = this.generativeBackend;
            String str3 = this.apiKey;
            String str4 = this.modelName;
            RequestOptions requestOptions = this.requestOptions;
            FirebaseApp firebaseApp = this.firebaseApp;
            String str5 = GenerativeModel.TAG;
            Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$cp(...)");
            return new CloudGenerativeModelProvider(str2, generationConfig, list, list2, toolConfig, content, generativeBackend, new APIController(str3, str4, requestOptions, str, firebaseApp, new AppCheckHeaderProvider(str5, this.useLimitedUseAppCheckTokens, this.appCheckTokenProvider, this.internalAuthProvider), null, 64, null));
        }

        public final GenerativeModelProvider buildOnDeviceModelProvider$com_google_firebase_ai_logic_firebase_ai(OnDeviceModelOption modelOption) {
            FirebaseAIOnDeviceGenerativeModelFactory firebaseAIOnDeviceGenerativeModelFactory = this.onDeviceFactoryProvider;
            if (firebaseAIOnDeviceGenerativeModelFactory != null) {
                return new OnDeviceGenerativeModelProvider(firebaseAIOnDeviceGenerativeModelFactory.newGenerativeModel(modelOption != null ? OnDeviceConfigKt.toInterop(modelOption) : null), this.onDeviceConfig, this.systemInstruction);
            }
            return new MissingOnDeviceGenerativeModelProvider();
        }

        public final GenerativeModelProvider getModelProvider$com_google_firebase_ai_logic_firebase_ai() {
            List<ResponseModality> responseModalities$com_google_firebase_ai_logic_firebase_ai;
            InferenceMode mode = this.onDeviceConfig.getMode();
            if (Intrinsics.areEqual(mode, InferenceMode.ONLY_IN_CLOUD)) {
                return buildCloudModelProvider$com_google_firebase_ai_logic_firebase_ai$default(this, false, 1, null);
            }
            if (Intrinsics.areEqual(mode, InferenceMode.ONLY_ON_DEVICE)) {
                return buildOnDeviceModelProvider$com_google_firebase_ai_logic_firebase_ai(this.onDeviceConfig.getModelOption());
            }
            if (Intrinsics.areEqual(mode, InferenceMode.PREFER_ON_DEVICE)) {
                GenerationConfig generationConfig = this.generationConfig;
                if (generationConfig != null && (responseModalities$com_google_firebase_ai_logic_firebase_ai = generationConfig.getResponseModalities$com_google_firebase_ai_logic_firebase_ai()) != null) {
                    List<ResponseModality> list = responseModalities$com_google_firebase_ai_logic_firebase_ai;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual((ResponseModality) it.next(), ResponseModality.TEXT)) {
                                Log.w(GenerativeModel.TAG, "On Device model doesn't support non-text response modalities, falling back to cloud");
                                return buildCloudModelProvider$com_google_firebase_ai_logic_firebase_ai$default(this, false, 1, null);
                            }
                        }
                    }
                }
                return new FallbackGenerativeModelProvider(buildOnDeviceModelProvider$com_google_firebase_ai_logic_firebase_ai(this.onDeviceConfig.getModelOption()), buildCloudModelProvider$com_google_firebase_ai_logic_firebase_ai(true), null, true, 4, null);
            }
            if (Intrinsics.areEqual(mode, InferenceMode.PREFER_IN_CLOUD)) {
                GenerativeModelProvider generativeModelProviderBuildCloudModelProvider$com_google_firebase_ai_logic_firebase_ai = buildCloudModelProvider$com_google_firebase_ai_logic_firebase_ai(true);
                GenerativeModelProvider generativeModelProviderBuildOnDeviceModelProvider$com_google_firebase_ai_logic_firebase_ai = buildOnDeviceModelProvider$com_google_firebase_ai_logic_firebase_ai(this.onDeviceConfig.getModelOption());
                Object systemService = this.firebaseApp.getApplicationContext().getSystemService("connectivity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                return new FallbackGenerativeModelProvider(generativeModelProviderBuildCloudModelProvider$com_google_firebase_ai_logic_firebase_ai, generativeModelProviderBuildOnDeviceModelProvider$com_google_firebase_ai_logic_firebase_ai, new GenerativeModel$Builder$getModelProvider$1(new NetworkStatusChecker((ConnectivityManager) systemService)), false);
            }
            throw new InvalidStateException("Invalid inference mode", null, 2, null);
        }

        public final GenerativeModel build$com_google_firebase_ai_logic_firebase_ai() {
            FirebaseAIOnDeviceGenerativeModelFactory firebaseAIOnDeviceGenerativeModelFactory;
            OnDeviceExtension onDeviceExtension = null;
            if (this.onDeviceFactoryProvider != null && !Intrinsics.areEqual(this.onDeviceConfig.getMode(), InferenceMode.ONLY_IN_CLOUD) && (firebaseAIOnDeviceGenerativeModelFactory = this.onDeviceFactoryProvider) != null) {
                OnDeviceModelOption modelOption = this.onDeviceConfig.getModelOption();
                com.google.firebase.ai.ondevice.interop.GenerativeModel generativeModelNewGenerativeModel = firebaseAIOnDeviceGenerativeModelFactory.newGenerativeModel(modelOption != null ? OnDeviceConfigKt.toInterop(modelOption) : null);
                if (generativeModelNewGenerativeModel != null) {
                    onDeviceExtension = new OnDeviceExtension(generativeModelNewGenerativeModel);
                }
            }
            return new GenerativeModel(getModelProvider$com_google_firebase_ai_logic_firebase_ai(), this.requestOptions, this.tools, onDeviceExtension);
        }
    }
}
