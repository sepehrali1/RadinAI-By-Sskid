package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import com.google.firebase.FirebaseApp;
import com.google.firebase.ai.common.APIController;
import com.google.firebase.ai.common.APIControllerKt;
import com.google.firebase.ai.common.AppCheckHeaderProvider;
import com.google.firebase.ai.common.TemplateGenerateContentRequest;
import com.google.firebase.ai.type.Candidate;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.FinishReason;
import com.google.firebase.ai.type.FirebaseAIException;
import com.google.firebase.ai.type.FirebaseAutoFunctionException;
import com.google.firebase.ai.type.FunctionCallPart;
import com.google.firebase.ai.type.FunctionResponsePart;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.JsonSchema;
import com.google.firebase.ai.type.PromptBlockedException;
import com.google.firebase.ai.type.PromptFeedback;
import com.google.firebase.ai.type.RequestOptions;
import com.google.firebase.ai.type.ResponseStoppedException;
import com.google.firebase.ai.type.SerializationException;
import com.google.firebase.ai.type.TemplateAutoFunctionDeclaration;
import com.google.firebase.ai.type.TemplateTool;
import com.google.firebase.ai.type.TemplateToolConfig;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.json.JSONObject;

/* JADX INFO: compiled from: TemplateGenerativeModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBi\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u000b\u0010\u0018J*\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00032\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ<\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00032\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u001d2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0007H\u0081@¢\u0006\u0004\b\"\u0010#J(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0%2\u0006\u0010\u001b\u001a\u00020\u00032\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u001dJ?\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0%2\u0006\u0010\u001b\u001a\u00020\u00032\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u001d2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0007H\u0001¢\u0006\u0002\b'J4\u0010(\u001a\u00020)2\u0006\u0010\u001b\u001a\u00020\u00032\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u001d2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0007H\u0007J\u0015\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,H\u0000¢\u0006\u0002\b-J\u0018\u0010.\u001a\u00020/2\u0006\u0010+\u001a\u00020,H\u0080@¢\u0006\u0004\b0\u00101JH\u0010.\u001a\u00020/\"\b\b\u0000\u00102*\u00020\u0001\"\b\b\u0001\u00103*\u00020\u00012\u0006\u00104\u001a\u00020,2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u0002H2\u0012\u0004\u0012\u0002H3062\u0006\u00107\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b0\u00108J3\u00109\u001a\u00020:2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u001d2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0007H\u0000¢\u0006\u0002\b;J\f\u0010<\u001a\u00020\u001a*\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/google/firebase/ai/TemplateGenerativeModel;", "", "templateUri", "", "controller", "Lcom/google/firebase/ai/common/APIController;", "tools", "", "Lcom/google/firebase/ai/type/TemplateTool;", "toolConfig", "Lcom/google/firebase/ai/type/TemplateToolConfig;", "<init>", "(Ljava/lang/String;Lcom/google/firebase/ai/common/APIController;Ljava/util/List;Lcom/google/firebase/ai/type/TemplateToolConfig;)V", "apiKey", "firebaseApp", "Lcom/google/firebase/FirebaseApp;", "useLimitedUseAppCheckTokens", "", "requestOptions", "Lcom/google/firebase/ai/type/RequestOptions;", "appCheckTokenProvider", "Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;", "internalAuthProvider", "Lcom/google/firebase/auth/internal/InternalAuthProvider;", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/FirebaseApp;ZLcom/google/firebase/ai/type/RequestOptions;Ljava/util/List;Lcom/google/firebase/ai/type/TemplateToolConfig;Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;Lcom/google/firebase/auth/internal/InternalAuthProvider;)V", "generateContent", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "templateId", "inputs", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateContentWithHistory", "history", "Lcom/google/firebase/ai/type/Content;", "generateContentWithHistory$com_google_firebase_ai_logic_firebase_ai", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateContentStream", "Lkotlinx/coroutines/flow/Flow;", "generateContentWithHistoryStream", "generateContentWithHistoryStream$com_google_firebase_ai_logic_firebase_ai", "startChat", "Lcom/google/firebase/ai/TemplateChat;", "hasFunction", NotificationCompat.CATEGORY_CALL, "Lcom/google/firebase/ai/type/FunctionCallPart;", "hasFunction$com_google_firebase_ai_logic_firebase_ai", "executeFunction", "Lcom/google/firebase/ai/type/FunctionResponsePart;", "executeFunction$com_google_firebase_ai_logic_firebase_ai", "(Lcom/google/firebase/ai/type/FunctionCallPart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "O", "functionCall", "functionDeclaration", "Lcom/google/firebase/ai/type/TemplateAutoFunctionDeclaration;", "parameter", "(Lcom/google/firebase/ai/type/FunctionCallPart;Lcom/google/firebase/ai/type/TemplateAutoFunctionDeclaration;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "constructRequest", "Lcom/google/firebase/ai/common/TemplateGenerateContentRequest;", "constructRequest$com_google_firebase_ai_logic_firebase_ai", "validate", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TemplateGenerativeModel {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "TemplateGenerativeModel";
    private final APIController controller;
    private final String templateUri;
    private final TemplateToolConfig toolConfig;
    private final List<TemplateTool> tools;

    public TemplateGenerativeModel(String templateUri, APIController controller, List<TemplateTool> list, TemplateToolConfig templateToolConfig) {
        Intrinsics.checkNotNullParameter(templateUri, "templateUri");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.templateUri = templateUri;
        this.controller = controller;
        this.tools = list;
        this.toolConfig = templateToolConfig;
    }

    public /* synthetic */ TemplateGenerativeModel(String str, APIController aPIController, List list, TemplateToolConfig templateToolConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, aPIController, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : templateToolConfig);
    }

    public /* synthetic */ TemplateGenerativeModel(String str, String str2, FirebaseApp firebaseApp, boolean z, RequestOptions requestOptions, List list, TemplateToolConfig templateToolConfig, InteropAppCheckTokenProvider interopAppCheckTokenProvider, InternalAuthProvider internalAuthProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, firebaseApp, z, (i & 16) != 0 ? new RequestOptions(0L, 0, 3, null) : requestOptions, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : templateToolConfig, (i & 128) != 0 ? null : interopAppCheckTokenProvider, (i & 256) != 0 ? null : internalAuthProvider);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TemplateGenerativeModel(String templateUri, String apiKey, FirebaseApp firebaseApp, boolean z, RequestOptions requestOptions, List<TemplateTool> list, TemplateToolConfig templateToolConfig, InteropAppCheckTokenProvider interopAppCheckTokenProvider, InternalAuthProvider internalAuthProvider) {
        Intrinsics.checkNotNullParameter(templateUri, "templateUri");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        String str = "gl-kotlin/" + KotlinVersion.CURRENT + "-ai fire/18.1.0";
        String customApiClientHeader = requestOptions.getCustomApiClientHeader();
        if (customApiClientHeader != null && customApiClientHeader.length() != 0) {
            str = str + ' ' + requestOptions.getCustomApiClientHeader();
        }
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        this(templateUri, new APIController(apiKey, "", requestOptions, str, firebaseApp, new AppCheckHeaderProvider(TAG2, z, interopAppCheckTokenProvider, internalAuthProvider), null, 64, null), list, templateToolConfig);
    }

    public final Object generateContent(String str, Map<String, ? extends Object> map, Continuation<? super GenerateContentResponse> continuation) {
        return generateContentWithHistory$com_google_firebase_ai_logic_firebase_ai(str, map, null, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object generateContentWithHistory$com_google_firebase_ai_logic_firebase_ai(String str, Map<String, ? extends Object> map, List<Content> list, Continuation<? super GenerateContentResponse> continuation) {
        TemplateGenerativeModel$generateContentWithHistory$1 templateGenerativeModel$generateContentWithHistory$1;
        if (continuation instanceof TemplateGenerativeModel$generateContentWithHistory$1) {
            templateGenerativeModel$generateContentWithHistory$1 = (TemplateGenerativeModel$generateContentWithHistory$1) continuation;
            if ((templateGenerativeModel$generateContentWithHistory$1.label & Integer.MIN_VALUE) != 0) {
                templateGenerativeModel$generateContentWithHistory$1.label -= Integer.MIN_VALUE;
            } else {
                templateGenerativeModel$generateContentWithHistory$1 = new TemplateGenerativeModel$generateContentWithHistory$1(this, continuation);
            }
        } else {
            templateGenerativeModel$generateContentWithHistory$1 = new TemplateGenerativeModel$generateContentWithHistory$1(this, continuation);
        }
        Object objTemplateGenerateContent = templateGenerativeModel$generateContentWithHistory$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = templateGenerativeModel$generateContentWithHistory$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objTemplateGenerateContent);
                APIController aPIController = this.controller;
                String str2 = this.templateUri + str;
                TemplateGenerateContentRequest templateGenerateContentRequestConstructRequest$com_google_firebase_ai_logic_firebase_ai = constructRequest$com_google_firebase_ai_logic_firebase_ai(map, list);
                templateGenerativeModel$generateContentWithHistory$1.L$0 = this;
                templateGenerativeModel$generateContentWithHistory$1.label = 1;
                objTemplateGenerateContent = aPIController.templateGenerateContent(str2, templateGenerateContentRequestConstructRequest$com_google_firebase_ai_logic_firebase_ai, templateGenerativeModel$generateContentWithHistory$1);
                if (objTemplateGenerateContent == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (TemplateGenerativeModel) templateGenerativeModel$generateContentWithHistory$1.L$0;
                ResultKt.throwOnFailure(objTemplateGenerateContent);
            }
            return this.validate(((GenerateContentResponse.Internal) objTemplateGenerateContent).toPublic$com_google_firebase_ai_logic_firebase_ai());
        } catch (Throwable th) {
            throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(th);
        }
    }

    public final Flow<GenerateContentResponse> generateContentStream(String templateId, Map<String, ? extends Object> inputs) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        return generateContentWithHistoryStream$com_google_firebase_ai_logic_firebase_ai(templateId, inputs, null);
    }

    public final Flow<GenerateContentResponse> generateContentWithHistoryStream$com_google_firebase_ai_logic_firebase_ai(String templateId, Map<String, ? extends Object> inputs, List<Content> history) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        final Flow flowM10944catch = FlowKt.m10944catch(this.controller.templateGenerateContentStream(this.templateUri + templateId, constructRequest$com_google_firebase_ai_logic_firebase_ai(inputs, history)), new TemplateGenerativeModel$generateContentWithHistoryStream$1(null));
        return new Flow<GenerateContentResponse>() { // from class: com.google.firebase.ai.TemplateGenerativeModel$generateContentWithHistoryStream$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super GenerateContentResponse> flowCollector, Continuation continuation) {
                Object objCollect = flowM10944catch.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.google.firebase.ai.TemplateGenerativeModel$generateContentWithHistoryStream$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ TemplateGenerativeModel this$0;

                /* JADX INFO: renamed from: com.google.firebase.ai.TemplateGenerativeModel$generateContentWithHistoryStream$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                @DebugMetadata(c = "com.google.firebase.ai.TemplateGenerativeModel$generateContentWithHistoryStream$$inlined$map$1$2", f = "TemplateGenerativeModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, TemplateGenerativeModel templateGenerativeModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = templateGenerativeModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        GenerateContentResponse generateContentResponseValidate = this.this$0.validate(((GenerateContentResponse.Internal) obj).toPublic$com_google_firebase_ai_logic_firebase_ai());
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(generateContentResponseValidate, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateChat startChat$default(TemplateGenerativeModel templateGenerativeModel, String str, Map map, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return templateGenerativeModel.startChat(str, map, list);
    }

    public final TemplateChat startChat(String templateId, Map<String, ? extends Object> inputs, List<Content> history) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Intrinsics.checkNotNullParameter(history, "history");
        return new TemplateChat(this, templateId, inputs, CollectionsKt.toMutableList((Collection) history));
    }

    public final boolean hasFunction$com_google_firebase_ai_logic_firebase_ai(FunctionCallPart call) {
        Intrinsics.checkNotNullParameter(call, "call");
        List<TemplateTool> list = this.tools;
        Object obj = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<TemplateAutoFunctionDeclaration<?, ?>> autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai = ((TemplateTool) it.next()).getAutoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai();
                if (autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai == null) {
                    autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList, autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai);
            }
            for (Object obj2 : arrayList) {
                TemplateAutoFunctionDeclaration templateAutoFunctionDeclaration = (TemplateAutoFunctionDeclaration) obj2;
                if (Intrinsics.areEqual(templateAutoFunctionDeclaration.getName(), call.getName()) && templateAutoFunctionDeclaration.getFunctionReference() != null) {
                    obj = obj2;
                    break;
                }
            }
            obj = (TemplateAutoFunctionDeclaration) obj;
        }
        return obj != null;
    }

    public final Object executeFunction$com_google_firebase_ai_logic_firebase_ai(FunctionCallPart functionCallPart, Continuation<? super FunctionResponsePart> continuation) {
        Object next;
        List<TemplateTool> list = this.tools;
        if (list == null || list.isEmpty()) {
            throw new RuntimeException("No registered tools");
        }
        List<TemplateTool> list2 = this.tools;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List<TemplateAutoFunctionDeclaration<?, ?>> autoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai = ((TemplateTool) it.next()).getAutoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai();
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
        } while (!Intrinsics.areEqual(((TemplateAutoFunctionDeclaration) next).getName(), functionCallPart.getName()));
        TemplateAutoFunctionDeclaration templateAutoFunctionDeclaration = (TemplateAutoFunctionDeclaration) next;
        if (templateAutoFunctionDeclaration == null) {
            throw new RuntimeException("No registered function named " + functionCallPart.getName());
        }
        return executeFunction$com_google_firebase_ai_logic_firebase_ai(functionCallPart, templateAutoFunctionDeclaration, new JsonObject(functionCallPart.getArgs()).toString(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <I, O> Object executeFunction$com_google_firebase_ai_logic_firebase_ai(FunctionCallPart functionCallPart, TemplateAutoFunctionDeclaration<I, O> templateAutoFunctionDeclaration, String str, Continuation<? super FunctionResponsePart> continuation) {
        TemplateGenerativeModel$executeFunction$2 templateGenerativeModel$executeFunction$2;
        if (continuation instanceof TemplateGenerativeModel$executeFunction$2) {
            templateGenerativeModel$executeFunction$2 = (TemplateGenerativeModel$executeFunction$2) continuation;
            if ((templateGenerativeModel$executeFunction$2.label & Integer.MIN_VALUE) != 0) {
                templateGenerativeModel$executeFunction$2.label -= Integer.MIN_VALUE;
            } else {
                templateGenerativeModel$executeFunction$2 = new TemplateGenerativeModel$executeFunction$2(this, continuation);
            }
        } else {
            templateGenerativeModel$executeFunction$2 = new TemplateGenerativeModel$executeFunction$2(this, continuation);
        }
        Object objInvoke = templateGenerativeModel$executeFunction$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = templateGenerativeModel$executeFunction$2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Object objDecodeFromString = APIControllerKt.getJSON().decodeFromString(templateAutoFunctionDeclaration.getInputSchema().getSerializer(), str);
                Function2<I, Continuation<? super O>, Object> functionReference = templateAutoFunctionDeclaration.getFunctionReference();
                if (functionReference == null) {
                    throw new RuntimeException("Function reference for " + templateAutoFunctionDeclaration.getName() + " is missing");
                }
                templateGenerativeModel$executeFunction$2.L$0 = functionCallPart;
                templateGenerativeModel$executeFunction$2.L$1 = templateAutoFunctionDeclaration;
                templateGenerativeModel$executeFunction$2.label = 1;
                objInvoke = functionReference.invoke(objDecodeFromString, templateGenerativeModel$executeFunction$2);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                templateAutoFunctionDeclaration = (TemplateAutoFunctionDeclaration) templateGenerativeModel$executeFunction$2.L$1;
                functionCallPart = (FunctionCallPart) templateGenerativeModel$executeFunction$2.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            JsonSchema<O> outputSchema = templateAutoFunctionDeclaration.getOutputSchema();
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateGenerateContentRequest constructRequest$com_google_firebase_ai_logic_firebase_ai$default(TemplateGenerativeModel templateGenerativeModel, Map map, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        return templateGenerativeModel.constructRequest$com_google_firebase_ai_logic_firebase_ai(map, list);
    }

    public final TemplateGenerateContentRequest constructRequest$com_google_firebase_ai_logic_firebase_ai(Map<String, ? extends Object> inputs, List<Content> history) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Json.Companion companion = Json.INSTANCE;
        String string = new JSONObject(inputs).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        JsonObject jsonObject = JsonElementKt.getJsonObject(companion.parseToJsonElement(string));
        if (history != null) {
            List<Content> list = history;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(((Content) it.next()).toTemplateInternal$com_google_firebase_ai_logic_firebase_ai());
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        List<TemplateTool> list2 = this.tools;
        if (list2 != null) {
            List<TemplateTool> list3 = list2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((TemplateTool) it2.next()).toInternal$com_google_firebase_ai_logic_firebase_ai());
            }
            arrayList2 = arrayList4;
        } else {
            arrayList2 = null;
        }
        TemplateToolConfig templateToolConfig = this.toolConfig;
        return new TemplateGenerateContentRequest(jsonObject, arrayList, arrayList2, templateToolConfig != null ? templateToolConfig.toInternal$com_google_firebase_ai_logic_firebase_ai() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final GenerateContentResponse validate(GenerateContentResponse generateContentResponse) {
        Object next;
        int i = 2;
        Throwable th = null;
        Object[] objArr = 0;
        if (generateContentResponse.getCandidates().isEmpty() && generateContentResponse.getPromptFeedback() == null) {
            throw new SerializationException("Error deserializing response, found no valid fields", null, 2, null);
        }
        PromptFeedback promptFeedback = generateContentResponse.getPromptFeedback();
        if (promptFeedback != null && promptFeedback.getBlockReason() != null) {
            throw new PromptBlockedException(generateContentResponse, null, null, 6, null);
        }
        List<Candidate> candidates = generateContentResponse.getCandidates();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = candidates.iterator();
        while (it.hasNext()) {
            FinishReason finishReason = ((Candidate) it.next()).getFinishReason();
            if (finishReason != null) {
                arrayList.add(finishReason);
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (Intrinsics.areEqual((FinishReason) next, FinishReason.STOP));
        if (((FinishReason) next) == null) {
            return generateContentResponse;
        }
        throw new ResponseStoppedException(generateContentResponse, th, i, objArr == true ? 1 : 0);
    }

    /* JADX INFO: compiled from: TemplateGenerativeModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/TemplateGenerativeModel$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
