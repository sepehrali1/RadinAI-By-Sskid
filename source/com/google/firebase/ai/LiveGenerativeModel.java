package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import com.google.firebase.FirebaseApp;
import com.google.firebase.ai.common.APIController;
import com.google.firebase.ai.common.APIControllerKt;
import com.google.firebase.ai.common.AppCheckHeaderProvider;
import com.google.firebase.ai.type.AutoFunctionDeclaration;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.FirebaseAutoFunctionException;
import com.google.firebase.ai.type.FunctionCallPart;
import com.google.firebase.ai.type.FunctionResponsePart;
import com.google.firebase.ai.type.GenerativeBackend;
import com.google.firebase.ai.type.JsonSchema;
import com.google.firebase.ai.type.LiveGenerationConfig;
import com.google.firebase.ai.type.LiveSession;
import com.google.firebase.ai.type.RequestOptions;
import com.google.firebase.ai.type.SessionResumptionConfig;
import com.google.firebase.ai.type.Tool;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: LiveGenerativeModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B[\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013B\u008d\u0001\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e¢\u0006\u0004\b\u0012\u0010\u001fJ\u001a\u0010 \u001a\u00020!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#H\u0087@¢\u0006\u0002\u0010$J\u0015\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'H\u0000¢\u0006\u0002\b(J\u0018\u0010)\u001a\u00020*2\u0006\u0010&\u001a\u00020'H\u0080@¢\u0006\u0004\b+\u0010,JH\u0010)\u001a\u00020*\"\b\b\u0000\u0010-*\u00020\u0001\"\b\b\u0001\u0010.*\u00020\u00012\u0006\u0010/\u001a\u00020'2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u0002H-\u0012\u0004\u0012\u0002H.012\u0006\u00102\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b+\u00103R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/google/firebase/ai/LiveGenerativeModel;", "", "modelName", "", "blockingDispatcher", "Lkotlin/coroutines/CoroutineContext;", "config", "Lcom/google/firebase/ai/type/LiveGenerationConfig;", "tools", "", "Lcom/google/firebase/ai/type/Tool;", "systemInstruction", "Lcom/google/firebase/ai/type/Content;", "location", "firebaseApp", "Lcom/google/firebase/FirebaseApp;", "controller", "Lcom/google/firebase/ai/common/APIController;", "<init>", "(Ljava/lang/String;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/ai/type/LiveGenerationConfig;Ljava/util/List;Lcom/google/firebase/ai/type/Content;Ljava/lang/String;Lcom/google/firebase/FirebaseApp;Lcom/google/firebase/ai/common/APIController;)V", "apiKey", "requestOptions", "Lcom/google/firebase/ai/type/RequestOptions;", "appCheckTokenProvider", "Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;", "internalAuthProvider", "Lcom/google/firebase/auth/internal/InternalAuthProvider;", "generativeBackend", "Lcom/google/firebase/ai/type/GenerativeBackend;", "useLimitedUseAppCheckTokens", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/FirebaseApp;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/ai/type/LiveGenerationConfig;Ljava/util/List;Lcom/google/firebase/ai/type/Content;Ljava/lang/String;Lcom/google/firebase/ai/type/RequestOptions;Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;Lcom/google/firebase/auth/internal/InternalAuthProvider;Lcom/google/firebase/ai/type/GenerativeBackend;Z)V", "connect", "Lcom/google/firebase/ai/type/LiveSession;", "sessionResumption", "Lcom/google/firebase/ai/type/SessionResumptionConfig;", "(Lcom/google/firebase/ai/type/SessionResumptionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasFunction", NotificationCompat.CATEGORY_CALL, "Lcom/google/firebase/ai/type/FunctionCallPart;", "hasFunction$com_google_firebase_ai_logic_firebase_ai", "executeFunction", "Lcom/google/firebase/ai/type/FunctionResponsePart;", "executeFunction$com_google_firebase_ai_logic_firebase_ai", "(Lcom/google/firebase/ai/type/FunctionCallPart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "O", "functionCall", "functionDeclaration", "Lcom/google/firebase/ai/type/AutoFunctionDeclaration;", "parameter", "(Lcom/google/firebase/ai/type/FunctionCallPart;Lcom/google/firebase/ai/type/AutoFunctionDeclaration;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LiveGenerativeModel {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "LiveGenerativeModel";
    private final CoroutineContext blockingDispatcher;
    private final LiveGenerationConfig config;
    private final APIController controller;
    private final FirebaseApp firebaseApp;
    private final String location;
    private final String modelName;
    private final Content systemInstruction;
    private final List<Tool> tools;

    /* JADX INFO: renamed from: com.google.firebase.ai.LiveGenerativeModel$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: LiveGenerativeModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.LiveGenerativeModel", f = "LiveGenerativeModel.kt", i = {0, 1}, l = {149, 159}, m = "connect", n = {"connectFactory", "e"}, s = {"L$0", "L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LiveGenerativeModel.this.connect(null, this);
        }
    }

    public final Object connect(Continuation<? super LiveSession> continuation) {
        return connect$default(this, null, continuation, 1, null);
    }

    public LiveGenerativeModel(String modelName, @Blocking CoroutineContext blockingDispatcher, LiveGenerationConfig liveGenerationConfig, List<Tool> tools, Content content, String location, FirebaseApp firebaseApp, APIController controller) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.modelName = modelName;
        this.blockingDispatcher = blockingDispatcher;
        this.config = liveGenerationConfig;
        this.tools = tools;
        this.systemInstruction = content;
        this.location = location;
        this.firebaseApp = firebaseApp;
        this.controller = controller;
    }

    public /* synthetic */ LiveGenerativeModel(String str, CoroutineContext coroutineContext, LiveGenerationConfig liveGenerationConfig, List list, Content content, String str2, FirebaseApp firebaseApp, APIController aPIController, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, coroutineContext, (i & 4) != 0 ? null : liveGenerationConfig, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? null : content, str2, firebaseApp, aPIController);
    }

    public /* synthetic */ LiveGenerativeModel(String str, String str2, FirebaseApp firebaseApp, CoroutineContext coroutineContext, LiveGenerationConfig liveGenerationConfig, List list, Content content, String str3, RequestOptions requestOptions, InteropAppCheckTokenProvider interopAppCheckTokenProvider, InternalAuthProvider internalAuthProvider, GenerativeBackend generativeBackend, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, firebaseApp, coroutineContext, (i & 16) != 0 ? null : liveGenerationConfig, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? null : content, (i & 128) != 0 ? "us-central1" : str3, (i & 256) != 0 ? new RequestOptions(0L, 0, 3, null) : requestOptions, (i & 512) != 0 ? null : interopAppCheckTokenProvider, (i & 1024) != 0 ? null : internalAuthProvider, generativeBackend, z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveGenerativeModel(String modelName, String apiKey, FirebaseApp firebaseApp, CoroutineContext blockingDispatcher, LiveGenerationConfig liveGenerationConfig, List<Tool> tools, Content content, String location, RequestOptions requestOptions, InteropAppCheckTokenProvider interopAppCheckTokenProvider, InternalAuthProvider internalAuthProvider, GenerativeBackend generativeBackend, boolean z) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        Intrinsics.checkNotNullParameter(generativeBackend, "generativeBackend");
        String str = "gl-kotlin/" + KotlinVersion.CURRENT + "-ai fire/18.1.0";
        String customApiClientHeader = requestOptions.getCustomApiClientHeader();
        if (customApiClientHeader != null && customApiClientHeader.length() != 0) {
            str = str + ' ' + requestOptions.getCustomApiClientHeader();
        }
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        this(modelName, blockingDispatcher, liveGenerationConfig, tools, content, location, firebaseApp, new APIController(apiKey, modelName, requestOptions, str, firebaseApp, new AppCheckHeaderProvider(TAG2, z, interopAppCheckTokenProvider, internalAuthProvider), generativeBackend));
    }

    public static /* synthetic */ Object connect$default(LiveGenerativeModel liveGenerativeModel, SessionResumptionConfig sessionResumptionConfig, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            sessionResumptionConfig = null;
        }
        return liveGenerativeModel.connect(sessionResumptionConfig, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
    
        if (r1 == r3) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object connect(com.google.firebase.ai.type.SessionResumptionConfig r19, kotlin.coroutines.Continuation<? super com.google.firebase.ai.type.LiveSession> r20) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.LiveGenerativeModel.connect(com.google.firebase.ai.type.SessionResumptionConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.LiveGenerativeModel$connect$2, reason: invalid class name */
    /* JADX INFO: compiled from: LiveGenerativeModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<FunctionCallPart, Boolean> {
        AnonymousClass2(Object obj) {
            super(1, obj, LiveGenerativeModel.class, "hasFunction", "hasFunction$com_google_firebase_ai_logic_firebase_ai(Lcom/google/firebase/ai/type/FunctionCallPart;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(FunctionCallPart p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(((LiveGenerativeModel) this.receiver).hasFunction$com_google_firebase_ai_logic_firebase_ai(p0));
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.LiveGenerativeModel$connect$3, reason: invalid class name */
    /* JADX INFO: compiled from: LiveGenerativeModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<FunctionCallPart, Continuation<? super FunctionResponsePart>, Object>, SuspendFunction {
        AnonymousClass3(Object obj) {
            super(2, obj, LiveGenerativeModel.class, "executeFunction", "executeFunction$com_google_firebase_ai_logic_firebase_ai(Lcom/google/firebase/ai/type/FunctionCallPart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FunctionCallPart functionCallPart, Continuation<? super FunctionResponsePart> continuation) {
            return ((LiveGenerativeModel) this.receiver).executeFunction$com_google_firebase_ai_logic_firebase_ai(functionCallPart, continuation);
        }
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
        LiveGenerativeModel$executeFunction$2 liveGenerativeModel$executeFunction$2;
        if (continuation instanceof LiveGenerativeModel$executeFunction$2) {
            liveGenerativeModel$executeFunction$2 = (LiveGenerativeModel$executeFunction$2) continuation;
            if ((liveGenerativeModel$executeFunction$2.label & Integer.MIN_VALUE) != 0) {
                liveGenerativeModel$executeFunction$2.label -= Integer.MIN_VALUE;
            } else {
                liveGenerativeModel$executeFunction$2 = new LiveGenerativeModel$executeFunction$2(this, continuation);
            }
        } else {
            liveGenerativeModel$executeFunction$2 = new LiveGenerativeModel$executeFunction$2(this, continuation);
        }
        Object objInvoke = liveGenerativeModel$executeFunction$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = liveGenerativeModel$executeFunction$2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Object objDecodeFromString = APIControllerKt.getJSON().decodeFromString(autoFunctionDeclaration.getInputSchema().getSerializer(), str);
                Function2<I, Continuation<? super O>, Object> functionReference = autoFunctionDeclaration.getFunctionReference();
                if (functionReference == null) {
                    throw new RuntimeException("Function reference for " + autoFunctionDeclaration.getName() + " is missing");
                }
                liveGenerativeModel$executeFunction$2.L$0 = functionCallPart;
                liveGenerativeModel$executeFunction$2.L$1 = autoFunctionDeclaration;
                liveGenerativeModel$executeFunction$2.label = 1;
                objInvoke = functionReference.invoke(objDecodeFromString, liveGenerativeModel$executeFunction$2);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                autoFunctionDeclaration = (AutoFunctionDeclaration) liveGenerativeModel$executeFunction$2.L$1;
                functionCallPart = (FunctionCallPart) liveGenerativeModel$executeFunction$2.L$0;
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

    /* JADX INFO: compiled from: LiveGenerativeModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/LiveGenerativeModel$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
