package com.google.firebase.ai.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.view.InputDeviceCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.FirebaseApp;
import com.google.firebase.ai.common.util.UtilKt;
import com.google.firebase.ai.type.FirebaseAIException;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.GenerativeBackend;
import com.google.firebase.ai.type.GenerativeBackendEnum;
import com.google.firebase.ai.type.RequestOptions;
import com.google.firebase.ai.type.Response;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineFactory;
import io.ktor.client.engine.okhttp.OkHttp;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationConfig;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiationKt;
import io.ktor.client.plugins.logging.LogLevel;
import io.ktor.client.plugins.logging.LoggingConfig;
import io.ktor.client.plugins.websocket.BuildersKt;
import io.ktor.client.plugins.websocket.DefaultClientWebSocketSession;
import io.ktor.client.plugins.websocket.WebSockets;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import io.ktor.util.reflect.TypeInfo;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.io.files.FileSystemKt;

/* JADX INFO: compiled from: APIController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 K2\u00020\u0001:\u0001KBa\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014BI\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0015J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&J\u001e\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u00032\u0006\u0010$\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020#0,2\u0006\u0010(\u001a\u00020\u00032\u0006\u0010$\u001a\u00020)J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003H\u0002J\u0016\u0010/\u001a\u0002002\u0006\u0010.\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u00101J\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020#0,2\u0006\u0010$\u001a\u00020%J\u0016\u00103\u001a\u0002042\u0006\u0010$\u001a\u000205H\u0086@¢\u0006\u0002\u00106J\f\u00107\u001a\u000208*\u000209H\u0002J\u0014\u0010:\u001a\u000208*\u0002092\u0006\u0010$\u001a\u00020;H\u0002J\u0012\u0010<\u001a\u000208*\u000209H\u0082@¢\u0006\u0002\u0010=J$\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030?2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0002\u0010@JB\u0010A\u001a\b\u0012\u0004\u0012\u0002HB0,\"\n\b\u0000\u0010B\u0018\u0001*\u00020C*\u00020!2\u0006\u0010D\u001a\u00020\u00032\u0019\b\u0006\u0010E\u001a\u0013\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u0002080F¢\u0006\u0002\bGH\u0082\bJ\n\u0010H\u001a\u0004\u0018\u00010\u0003H\u0002J\n\u0010I\u001a\u0004\u0018\u00010JH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0018\u001a\n \u0019*\u0004\u0018\u00010\u00030\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u0017R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\u0017R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/google/firebase/ai/common/APIController;", "", "key", "", "model", "requestOptions", "Lcom/google/firebase/ai/type/RequestOptions;", "httpEngine", "Lio/ktor/client/engine/HttpClientEngine;", "apiClient", "firebaseApp", "Lcom/google/firebase/FirebaseApp;", "appVersion", "", "googleAppId", "headerProvider", "Lcom/google/firebase/ai/common/HeaderProvider;", "backend", "Lcom/google/firebase/ai/type/GenerativeBackend;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/ai/type/RequestOptions;Lio/ktor/client/engine/HttpClientEngine;Ljava/lang/String;Lcom/google/firebase/FirebaseApp;ILjava/lang/String;Lcom/google/firebase/ai/common/HeaderProvider;Lcom/google/firebase/ai/type/GenerativeBackend;)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/ai/type/RequestOptions;Ljava/lang/String;Lcom/google/firebase/FirebaseApp;Lcom/google/firebase/ai/common/HeaderProvider;Lcom/google/firebase/ai/type/GenerativeBackend;)V", "getApiClient$com_google_firebase_ai_logic_firebase_ai", "()Ljava/lang/String;", "appPackageName", "kotlin.jvm.PlatformType", "getAppPackageName", "appPackageName$delegate", "Lkotlin/Lazy;", "appSigningCertFingerprint", "getAppSigningCertFingerprint", "appSigningCertFingerprint$delegate", "client", "Lio/ktor/client/HttpClient;", "generateContent", "Lcom/google/firebase/ai/type/GenerateContentResponse$Internal;", "request", "Lcom/google/firebase/ai/common/GenerateContentRequest;", "(Lcom/google/firebase/ai/common/GenerateContentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "templateGenerateContent", "templateId", "Lcom/google/firebase/ai/common/TemplateGenerateContentRequest;", "(Ljava/lang/String;Lcom/google/firebase/ai/common/TemplateGenerateContentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "templateGenerateContentStream", "Lkotlinx/coroutines/flow/Flow;", "getLiveEndpoint", "location", "getWebSocketSession", "Lio/ktor/client/plugins/websocket/DefaultClientWebSocketSession;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateContentStream", "countTokens", "Lcom/google/firebase/ai/type/CountTokensResponse$Internal;", "Lcom/google/firebase/ai/common/CountTokensRequest;", "(Lcom/google/firebase/ai/common/CountTokensRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyCommonHeaders", "", "Lio/ktor/client/request/HttpRequestBuilder;", "applyCommonConfiguration", "Lcom/google/firebase/ai/common/Request;", "applyHeaderProvider", "(Lio/ktor/client/request/HttpRequestBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractHeaders", "", "(Lcom/google/firebase/ai/common/HeaderProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postStream", "R", "Lcom/google/firebase/ai/type/Response;", ImagesContract.URL, "config", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "getSigningCertFingerprint", "getCurrentSignature", "Landroid/content/pm/Signature;", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class APIController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "APIController";
    private final String apiClient;

    /* JADX INFO: renamed from: appPackageName$delegate, reason: from kotlin metadata */
    private final Lazy appPackageName;

    /* JADX INFO: renamed from: appSigningCertFingerprint$delegate, reason: from kotlin metadata */
    private final Lazy appSigningCertFingerprint;
    private final int appVersion;
    private final GenerativeBackend backend;
    private final HttpClient client;
    private final FirebaseApp firebaseApp;
    private final String googleAppId;
    private final HeaderProvider headerProvider;
    private final String key;
    private final String model;
    private final RequestOptions requestOptions;

    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GenerativeBackendEnum.values().length];
            try {
                iArr[GenerativeBackendEnum.AGENT_PLATFORM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GenerativeBackendEnum.GOOGLE_AI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$applyHeaderProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController", f = "APIController.kt", i = {0}, l = {286}, m = "applyHeaderProvider", n = {"$this$applyHeaderProvider"}, s = {"L$0"}, v = 1)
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
            return APIController.this.applyHeaderProvider(null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$countTokens$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController", f = "APIController.kt", i = {0, 0}, l = {InputDeviceCompat.SOURCE_KEYBOARD, 514, 259, 516}, m = "countTokens", n = {"$this$post$iv$iv", "builder$iv$iv"}, s = {"L$0", "L$1"}, v = 1)
    static final class C05551 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05551(Continuation<? super C05551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return APIController.this.countTokens(null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$extractHeaders$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController", f = "APIController.kt", i = {}, l = {294}, m = "extractHeaders", n = {}, s = {}, v = 1)
    static final class C05561 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05561(Continuation<? super C05561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return APIController.this.extractHeaders(null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$generateContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController", f = "APIController.kt", i = {0, 0}, l = {176, 514, 178, 516}, m = "generateContent", n = {"$this$post$iv$iv", "builder$iv$iv"}, s = {"L$0", "L$1"}, v = 1)
    static final class C05571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05571(Continuation<? super C05571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return APIController.this.generateContent(null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$getWebSocketSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController", f = "APIController.kt", i = {0}, l = {231, 232}, m = "getWebSocketSession", n = {"location"}, s = {"L$0"}, v = 1)
    static final class C05581 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05581(Continuation<? super C05581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return APIController.this.getWebSocketSession(null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$templateGenerateContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController", f = "APIController.kt", i = {0, 0}, l = {195, 514, 197, 516}, m = "templateGenerateContent", n = {"$this$post$iv$iv", "builder$iv$iv"}, s = {"L$0", "L$1"}, v = 1)
    static final class C05611 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05611(Continuation<? super C05611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return APIController.this.templateGenerateContent(null, null, this);
        }
    }

    public APIController(String key, String model, RequestOptions requestOptions, HttpClientEngine httpEngine, String apiClient, FirebaseApp firebaseApp, int i, String googleAppId, HeaderProvider headerProvider, GenerativeBackend generativeBackend) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        Intrinsics.checkNotNullParameter(httpEngine, "httpEngine");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(googleAppId, "googleAppId");
        this.key = key;
        this.requestOptions = requestOptions;
        this.apiClient = apiClient;
        this.firebaseApp = firebaseApp;
        this.appVersion = i;
        this.googleAppId = googleAppId;
        this.headerProvider = headerProvider;
        this.backend = generativeBackend;
        this.model = UtilKt.fullModelName(model);
        this.appPackageName = LazyKt.lazy(new Function0() { // from class: com.google.firebase.ai.common.APIController$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.firebaseApp.getApplicationContext().getPackageName();
            }
        });
        this.appSigningCertFingerprint = LazyKt.lazy(new Function0() { // from class: com.google.firebase.ai.common.APIController$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getSigningCertFingerprint();
            }
        });
        this.client = HttpClientKt.HttpClient(httpEngine, (Function1<? super HttpClientConfig<?>, Unit>) new Function1() { // from class: com.google.firebase.ai.common.APIController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return APIController.client$lambda$0(this.f$0, (HttpClientConfig) obj);
            }
        });
    }

    public /* synthetic */ APIController(String str, String str2, RequestOptions requestOptions, HttpClientEngine httpClientEngine, String str3, FirebaseApp firebaseApp, int i, String str4, HeaderProvider headerProvider, GenerativeBackend generativeBackend, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, requestOptions, httpClientEngine, str3, firebaseApp, (i2 & 64) != 0 ? 0 : i, str4, headerProvider, (i2 & 512) != 0 ? null : generativeBackend);
    }

    /* JADX INFO: renamed from: getApiClient$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final String getApiClient() {
        return this.apiClient;
    }

    public /* synthetic */ APIController(String str, String str2, RequestOptions requestOptions, String str3, FirebaseApp firebaseApp, HeaderProvider headerProvider, GenerativeBackend generativeBackend, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, requestOptions, str3, firebaseApp, (i & 32) != 0 ? null : headerProvider, (i & 64) != 0 ? null : generativeBackend);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public APIController(String key, String model, RequestOptions requestOptions, String apiClient, FirebaseApp firebaseApp, HeaderProvider headerProvider, GenerativeBackend generativeBackend) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        HttpClientEngine httpClientEngineCreate$default = HttpClientEngineFactory.DefaultImpls.create$default(OkHttp.INSTANCE, null, 1, null);
        int versionNumber = INSTANCE.getVersionNumber(firebaseApp);
        String applicationId = firebaseApp.getOptions().getApplicationId();
        Intrinsics.checkNotNullExpressionValue(applicationId, "getApplicationId(...)");
        this(key, model, requestOptions, httpClientEngineCreate$default, apiClient, firebaseApp, versionNumber, applicationId, headerProvider, generativeBackend);
    }

    private final String getAppPackageName() {
        return (String) this.appPackageName.getValue();
    }

    private final String getAppSigningCertFingerprint() {
        return (String) this.appSigningCertFingerprint.getValue();
    }

    static final Unit client$lambda$0(final APIController aPIController, HttpClientConfig HttpClient) {
        Intrinsics.checkNotNullParameter(HttpClient, "$this$HttpClient");
        HttpClient.install(HttpTimeoutKt.getHttpTimeout(), new Function1() { // from class: com.google.firebase.ai.common.APIController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return APIController.client$lambda$0$0(this.f$0, (HttpTimeoutConfig) obj);
            }
        });
        HttpClientConfig.install$default(HttpClient, WebSockets.INSTANCE, null, 2, null);
        HttpClient.install(ContentNegotiationKt.getContentNegotiation(), new Function1() { // from class: com.google.firebase.ai.common.APIController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return APIController.client$lambda$0$1((ContentNegotiationConfig) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$0$0(APIController aPIController, HttpTimeoutConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        install.setRequestTimeoutMillis(Long.valueOf(Duration.m10765getInWholeMillisecondsimpl(aPIController.requestOptions.getTimeout())));
        Duration.Companion companion = Duration.INSTANCE;
        install.setSocketTimeoutMillis(Long.valueOf(Math.max(Duration.m10765getInWholeMillisecondsimpl(DurationKt.toDuration(180, DurationUnit.SECONDS)), Duration.m10765getInWholeMillisecondsimpl(aPIController.requestOptions.getTimeout()))));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$0$1(ContentNegotiationConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        JsonSupportKt.json$default(install, APIControllerKt.getJSON(), null, 2, null);
        return Unit.INSTANCE;
    }

    private static final Unit client$lambda$0$2(LoggingConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        LoggingConfig.sanitizeHeader$default(install, null, new Function1() { // from class: com.google.firebase.ai.common.APIController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APIController.client$lambda$0$2$0((String) obj));
            }
        }, 1, null);
        install.setLevel(LogLevel.ALL);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean client$lambda$0$2$0(String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        return StringsKt.equals(header, "X-Android-Cert", true) || StringsKt.equals(header, "x-goog-api-key", true);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00da  */
    /* JADX WARN: Code duplicated, block: B:36:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fd, code lost:
    
        if (r12 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object generateContent(com.google.firebase.ai.common.GenerateContentRequest r11, kotlin.coroutines.Continuation<? super com.google.firebase.ai.type.GenerateContentResponse.Internal> r12) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.common.APIController.generateContent(com.google.firebase.ai.common.GenerateContentRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fb, code lost:
    
        if (r13 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object templateGenerateContent(java.lang.String r11, com.google.firebase.ai.common.TemplateGenerateContentRequest r12, kotlin.coroutines.Continuation<? super com.google.firebase.ai.type.GenerateContentResponse.Internal> r13) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.common.APIController.templateGenerateContent(java.lang.String, com.google.firebase.ai.common.TemplateGenerateContentRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Flow<GenerateContentResponse.Internal> templateGenerateContentStream(String templateId, TemplateGenerateContentRequest request) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(request, "request");
        final Flow flowChannelFlow = FlowKt.channelFlow(new APIController$templateGenerateContentStream$$inlined$postStream$1(this.client, this.requestOptions.getEndpoint() + FileSystemKt.UnixPathSeparator + this.requestOptions.getApiVersion() + FileSystemKt.UnixPathSeparator + templateId + ":templateStreamGenerateContent?alt=sse", this, null, this, request));
        return FlowKt.m10944catch(new Flow<GenerateContentResponse.Internal>() { // from class: com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super GenerateContentResponse.Internal> flowCollector, Continuation continuation) {
                Object objCollect = flowChannelFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                @DebugMetadata(c = "com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$map$1$2", f = "APIController.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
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

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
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
                        GenerateContentResponse.Internal internalValidate = APIControllerKt.validate((GenerateContentResponse.Internal) obj);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(internalValidate, anonymousClass1) == coroutine_suspended) {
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
        }, new C05623(null));
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$templateGenerateContentStream$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/google/firebase/ai/type/GenerateContentResponse$Internal;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController$templateGenerateContentStream$3", f = "APIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C05623 extends SuspendLambda implements Function3<FlowCollector<? super GenerateContentResponse.Internal>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05623(Continuation<? super C05623> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super GenerateContentResponse.Internal> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C05623 c05623 = new C05623(continuation);
            c05623.L$0 = th;
            return c05623.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai((Throwable) this.L$0);
        }
    }

    private final String getLiveEndpoint(String location) {
        GenerativeBackend generativeBackend = this.backend;
        GenerativeBackendEnum backend = generativeBackend != null ? generativeBackend.getBackend() : null;
        int i = backend == null ? -1 : WhenMappings.$EnumSwitchMapping$0[backend.ordinal()];
        if (i == -1 || i == 1) {
            return "wss://firebasevertexai.googleapis.com/ws/google.firebase.vertexai.v1beta.LlmBidiService/BidiGenerateContent/locations/" + location + "?key=" + this.key;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "wss://firebasevertexai.googleapis.com/ws/google.firebase.vertexai.v1beta.GenerativeService/BidiGenerateContent?key=" + this.key;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getWebSocketSession(String str, Continuation<? super DefaultClientWebSocketSession> continuation) {
        C05581 c05581;
        if (continuation instanceof C05581) {
            c05581 = (C05581) continuation;
            if ((c05581.label & Integer.MIN_VALUE) != 0) {
                c05581.label -= Integer.MIN_VALUE;
            } else {
                c05581 = new C05581(continuation);
            }
        } else {
            c05581 = new C05581(continuation);
        }
        Object objExtractHeaders = c05581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05581.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objExtractHeaders);
            HeaderProvider headerProvider = this.headerProvider;
            c05581.L$0 = str;
            c05581.label = 1;
            objExtractHeaders = extractHeaders(headerProvider, c05581);
            if (objExtractHeaders != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objExtractHeaders);
            return objExtractHeaders;
        }
        str = (String) c05581.L$0;
        ResultKt.throwOnFailure(objExtractHeaders);
        final Map map = (Map) objExtractHeaders;
        HttpClient httpClient = this.client;
        String liveEndpoint = getLiveEndpoint(str);
        Function1 function1 = new Function1() { // from class: com.google.firebase.ai.common.APIController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return APIController.getWebSocketSession$lambda$0(this.f$0, map, (HttpRequestBuilder) obj);
            }
        };
        c05581.L$0 = null;
        c05581.label = 2;
        Object objWebSocketSession = BuildersKt.webSocketSession(httpClient, liveEndpoint, function1, c05581);
        return objWebSocketSession == coroutine_suspended ? coroutine_suspended : objWebSocketSession;
    }

    static final Unit getWebSocketSession$lambda$0(APIController aPIController, Map map, HttpRequestBuilder webSocketSession) {
        Intrinsics.checkNotNullParameter(webSocketSession, "$this$webSocketSession");
        aPIController.applyCommonHeaders(webSocketSession);
        for (Map.Entry entry : map.entrySet()) {
            UtilsKt.header(webSocketSession, (String) entry.getKey(), (String) entry.getValue());
        }
        return Unit.INSTANCE;
    }

    public final Flow<GenerateContentResponse.Internal> generateContentStream(GenerateContentRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        final Flow flowChannelFlow = FlowKt.channelFlow(new APIController$generateContentStream$$inlined$postStream$1(this.client, this.requestOptions.getEndpoint() + FileSystemKt.UnixPathSeparator + this.requestOptions.getApiVersion() + FileSystemKt.UnixPathSeparator + this.model + ":streamGenerateContent?alt=sse", this, null, this, request));
        return FlowKt.m10944catch(new Flow<GenerateContentResponse.Internal>() { // from class: com.google.firebase.ai.common.APIController$generateContentStream$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super GenerateContentResponse.Internal> flowCollector, Continuation continuation) {
                Object objCollect = flowChannelFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$generateContentStream$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$generateContentStream$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                @DebugMetadata(c = "com.google.firebase.ai.common.APIController$generateContentStream$$inlined$map$1$2", f = "APIController.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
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

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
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
                        GenerateContentResponse.Internal internalValidate = APIControllerKt.validate((GenerateContentResponse.Internal) obj);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(internalValidate, anonymousClass1) == coroutine_suspended) {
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
        }, new AnonymousClass3(null));
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$generateContentStream$3, reason: invalid class name */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/google/firebase/ai/type/GenerateContentResponse$Internal;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController$generateContentStream$3", f = "APIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super GenerateContentResponse.Internal>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super GenerateContentResponse.Internal> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai((Throwable) this.L$0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00da  */
    /* JADX WARN: Code duplicated, block: B:36:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fd, code lost:
    
        if (r12 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object countTokens(com.google.firebase.ai.common.CountTokensRequest r11, kotlin.coroutines.Continuation<? super com.google.firebase.ai.type.CountTokensResponse.Internal> r12) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.common.APIController.countTokens(com.google.firebase.ai.common.CountTokensRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void applyCommonHeaders(HttpRequestBuilder httpRequestBuilder) {
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder;
        HttpMessagePropertiesKt.contentType(httpRequestBuilder2, ContentType.Application.INSTANCE.getJson());
        UtilsKt.header(httpRequestBuilder2, "x-goog-api-key", this.key);
        UtilsKt.header(httpRequestBuilder2, "x-goog-api-client", this.apiClient);
        UtilsKt.header(httpRequestBuilder2, "X-Android-Package", getAppPackageName());
        String appSigningCertFingerprint = getAppSigningCertFingerprint();
        if (appSigningCertFingerprint == null) {
            appSigningCertFingerprint = "";
        }
        UtilsKt.header(httpRequestBuilder2, "X-Android-Cert", appSigningCertFingerprint);
        if (this.firebaseApp.isDataCollectionDefaultEnabled()) {
            UtilsKt.header(httpRequestBuilder2, "X-Firebase-AppId", this.googleAppId);
            UtilsKt.header(httpRequestBuilder2, "X-Firebase-AppVersion", Integer.valueOf(this.appVersion));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyCommonConfiguration(HttpRequestBuilder httpRequestBuilder, Request request) {
        KType kTypeTypeOf = null;
        if (request instanceof GenerateContentRequest) {
            if (request == null) {
                httpRequestBuilder.setBody(NullBody.INSTANCE);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GenerateContentRequest.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(GenerateContentRequest.class);
                } catch (Throwable unused) {
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kTypeTypeOf));
            } else if (request instanceof OutgoingContent) {
                httpRequestBuilder.setBody(request);
                httpRequestBuilder.setBodyType(null);
            } else {
                httpRequestBuilder.setBody(request);
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(GenerateContentRequest.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(GenerateContentRequest.class);
                } catch (Throwable unused2) {
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kTypeTypeOf));
            }
        } else if (request instanceof CountTokensRequest) {
            if (request == null) {
                httpRequestBuilder.setBody(NullBody.INSTANCE);
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(CountTokensRequest.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(CountTokensRequest.class);
                } catch (Throwable unused3) {
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass3, kTypeTypeOf));
            } else if (request instanceof OutgoingContent) {
                httpRequestBuilder.setBody(request);
                httpRequestBuilder.setBodyType(null);
            } else {
                httpRequestBuilder.setBody(request);
                KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(CountTokensRequest.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(CountTokensRequest.class);
                } catch (Throwable unused4) {
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass4, kTypeTypeOf));
            }
        } else if (request instanceof TemplateGenerateContentRequest) {
            if (request == null) {
                httpRequestBuilder.setBody(NullBody.INSTANCE);
                KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(TemplateGenerateContentRequest.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(TemplateGenerateContentRequest.class);
                } catch (Throwable unused5) {
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass5, kTypeTypeOf));
            } else if (request instanceof OutgoingContent) {
                httpRequestBuilder.setBody(request);
                httpRequestBuilder.setBodyType(null);
            } else {
                httpRequestBuilder.setBody(request);
                KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(TemplateGenerateContentRequest.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(TemplateGenerateContentRequest.class);
                } catch (Throwable unused6) {
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass6, kTypeTypeOf));
            }
        }
        applyCommonHeaders(httpRequestBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object applyHeaderProvider(HttpRequestBuilder httpRequestBuilder, Continuation<? super Unit> continuation) {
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
        Object objExtractHeaders = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objExtractHeaders);
            HeaderProvider headerProvider = this.headerProvider;
            anonymousClass1.L$0 = httpRequestBuilder;
            anonymousClass1.label = 1;
            objExtractHeaders = extractHeaders(headerProvider, anonymousClass1);
            if (objExtractHeaders == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpRequestBuilder = (HttpRequestBuilder) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objExtractHeaders);
        }
        for (Map.Entry entry : ((Map) objExtractHeaders).entrySet()) {
            UtilsKt.header(httpRequestBuilder, (String) entry.getKey(), (String) entry.getValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object extractHeaders(HeaderProvider headerProvider, Continuation<? super Map<String, String>> continuation) {
        C05561 c05561;
        if (continuation instanceof C05561) {
            c05561 = (C05561) continuation;
            if ((c05561.label & Integer.MIN_VALUE) != 0) {
                c05561.label -= Integer.MIN_VALUE;
            } else {
                c05561 = new C05561(continuation);
            }
        } else {
            c05561 = new C05561(continuation);
        }
        Object objM10909withTimeoutKLykuaI = c05561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05561.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objM10909withTimeoutKLykuaI);
                if (headerProvider == null) {
                    return MapsKt.emptyMap();
                }
                long jMo8974getTimeoutUwyO8pc = headerProvider.mo8974getTimeoutUwyO8pc();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(headerProvider, null);
                c05561.label = 1;
                objM10909withTimeoutKLykuaI = TimeoutKt.m10909withTimeoutKLykuaI(jMo8974getTimeoutUwyO8pc, anonymousClass2, c05561);
                if (objM10909withTimeoutKLykuaI == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objM10909withTimeoutKLykuaI);
            }
            return (Map) objM10909withTimeoutKLykuaI;
        } catch (TimeoutCancellationException e) {
            Log.w(TAG, "HeaderProvided timed out without generating headers, ignoring", e);
            return MapsKt.emptyMap();
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$extractHeaders$2, reason: invalid class name */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController$extractHeaders$2", f = "APIController.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends String>>, Object> {
        final /* synthetic */ HeaderProvider $headerProvider;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HeaderProvider headerProvider, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$headerProvider = headerProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$headerProvider, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Map<String, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, String>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objGenerateHeaders = this.$headerProvider.generateHeaders(this);
            return objGenerateHeaders == coroutine_suspended ? coroutine_suspended : objGenerateHeaders;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$postStream$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "R", "Lcom/google/firebase/ai/type/Response;", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController$postStream$2", f = "APIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C05602<R> extends SuspendLambda implements Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<HttpRequestBuilder, Unit> $config;
        final /* synthetic */ HttpClient $this_postStream;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ APIController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C05602(HttpClient httpClient, String str, APIController aPIController, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super C05602> continuation) {
            super(2, continuation);
            this.$this_postStream = httpClient;
            this.$url = str;
            this.this$0 = aPIController;
            this.$config = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.needClassReification();
            C05602 c05602 = new C05602(this.$this_postStream, this.$url, this.this$0, this.$config, continuation);
            c05602.L$0 = obj;
            return c05602;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super R> producerScope, Continuation<? super Unit> continuation) {
            return ((C05602) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$postStream$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: APIController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @DebugMetadata(c = "com.google.firebase.ai.common.APIController$postStream$2$1", f = "APIController.kt", i = {0}, l = {334, 337}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240"}, s = {"L$3"}, v = 1)
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ProducerScope<R> $$this$channelFlow;
            final /* synthetic */ Function1<HttpRequestBuilder, Unit> $config;
            final /* synthetic */ HttpClient $this_postStream;
            final /* synthetic */ String $url;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ APIController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(HttpClient httpClient, String str, APIController aPIController, Function1<? super HttpRequestBuilder, Unit> function1, ProducerScope<? super R> producerScope, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_postStream = httpClient;
                this.$url = str;
                this.this$0 = aPIController;
                this.$config = function1;
                this.$$this$channelFlow = producerScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_postStream, this.$url, this.this$0, this.$config, this.$$this$channelFlow, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x0084, code lost:
            
                if (r9.execute(new com.google.firebase.ai.common.APIController.C05602.AnonymousClass1.C01112(r8.$$this$channelFlow, null), r8) == r0) goto L16;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r8.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L2f
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L87
                L13:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L1b:
                    java.lang.Object r1 = r8.L$3
                    io.ktor.client.request.HttpRequestBuilder r1 = (io.ktor.client.request.HttpRequestBuilder) r1
                    java.lang.Object r3 = r8.L$2
                    io.ktor.client.request.HttpRequestBuilder r3 = (io.ktor.client.request.HttpRequestBuilder) r3
                    java.lang.Object r4 = r8.L$1
                    io.ktor.client.HttpClient r4 = (io.ktor.client.HttpClient) r4
                    java.lang.Object r5 = r8.L$0
                    kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L5e
                L2f:
                    kotlin.ResultKt.throwOnFailure(r9)
                    io.ktor.client.HttpClient r4 = r8.$this_postStream
                    java.lang.String r9 = r8.$url
                    com.google.firebase.ai.common.APIController r1 = r8.this$0
                    kotlin.jvm.functions.Function1<io.ktor.client.request.HttpRequestBuilder, kotlin.Unit> r5 = r8.$config
                    io.ktor.client.request.HttpRequestBuilder r6 = new io.ktor.client.request.HttpRequestBuilder
                    r6.<init>()
                    io.ktor.http.HttpMethod$Companion r7 = io.ktor.http.HttpMethod.INSTANCE
                    io.ktor.http.HttpMethod r7 = r7.getPost()
                    r6.setMethod(r7)
                    io.ktor.client.request.HttpRequestKt.url(r6, r9)
                    r8.L$0 = r5
                    r8.L$1 = r4
                    r8.L$2 = r6
                    r8.L$3 = r6
                    r8.label = r3
                    java.lang.Object r9 = com.google.firebase.ai.common.APIController.access$applyHeaderProvider(r1, r6, r8)
                    if (r9 != r0) goto L5c
                    goto L86
                L5c:
                    r1 = r6
                    r3 = r1
                L5e:
                    r5.invoke(r1)
                    io.ktor.client.statement.HttpStatement r9 = new io.ktor.client.statement.HttpStatement
                    r9.<init>(r3, r4)
                    kotlin.jvm.internal.Intrinsics.needClassReification()
                    com.google.firebase.ai.common.APIController$postStream$2$1$2 r1 = new com.google.firebase.ai.common.APIController$postStream$2$1$2
                    kotlinx.coroutines.channels.ProducerScope<R> r3 = r8.$$this$channelFlow
                    r4 = 0
                    r1.<init>(r3, r4)
                    kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                    r3 = r8
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    r8.L$0 = r4
                    r8.L$1 = r4
                    r8.L$2 = r4
                    r8.L$3 = r4
                    r8.label = r2
                    java.lang.Object r8 = r9.execute(r1, r3)
                    if (r8 != r0) goto L87
                L86:
                    return r0
                L87:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.common.APIController.C05602.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invokeSuspend$$forInline(Object obj) {
                HttpClient httpClient = this.$this_postStream;
                String str = this.$url;
                APIController aPIController = this.this$0;
                Function1<HttpRequestBuilder, Unit> function1 = this.$config;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
                HttpRequestKt.url(httpRequestBuilder, str);
                aPIController.applyHeaderProvider(httpRequestBuilder, null);
                function1.invoke(httpRequestBuilder);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                Intrinsics.needClassReification();
                httpStatement.execute(new C01112(this.$$this$channelFlow, null), this);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$postStream$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: APIController.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            @DebugMetadata(c = "com.google.firebase.ai.common.APIController$postStream$2$1$2", f = "APIController.kt", i = {0}, l = {338, 340, 343}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
            public static final class C01112 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
                final /* synthetic */ ProducerScope<R> $$this$channelFlow;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C01112(ProducerScope<? super R> producerScope, Continuation<? super C01112> continuation) {
                    super(2, continuation);
                    this.$$this$channelFlow = producerScope;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C01112 c01112 = new C01112(this.$$this$channelFlow, continuation);
                    c01112.L$0 = obj;
                    return c01112;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
                    return ((C01112) create(httpResponse, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
                
                    if (r7.collect(new com.google.firebase.ai.common.APIController.C05602.AnonymousClass1.C01112.C01121(), r6) == r0) goto L20;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    /*
                        r6 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r6.label
                        r2 = 0
                        r3 = 3
                        r4 = 2
                        r5 = 1
                        if (r1 == 0) goto L2a
                        if (r1 == r5) goto L22
                        if (r1 == r4) goto L1e
                        if (r1 != r3) goto L16
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L77
                    L16:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L1e:
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L4e
                    L22:
                        java.lang.Object r1 = r6.L$0
                        io.ktor.client.statement.HttpResponse r1 = (io.ktor.client.statement.HttpResponse) r1
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L40
                    L2a:
                        kotlin.ResultKt.throwOnFailure(r7)
                        java.lang.Object r7 = r6.L$0
                        r1 = r7
                        io.ktor.client.statement.HttpResponse r1 = (io.ktor.client.statement.HttpResponse) r1
                        r7 = r6
                        kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                        r6.L$0 = r1
                        r6.label = r5
                        java.lang.Object r7 = com.google.firebase.ai.common.APIControllerKt.access$validateResponse(r1, r7)
                        if (r7 != r0) goto L40
                        goto L76
                    L40:
                        r7 = r6
                        kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                        r6.L$0 = r2
                        r6.label = r4
                        java.lang.Object r7 = io.ktor.client.statement.HttpResponseKt.bodyAsChannel(r1, r7)
                        if (r7 != r0) goto L4e
                        goto L76
                    L4e:
                        io.ktor.utils.io.ByteReadChannel r7 = (io.ktor.utils.io.ByteReadChannel) r7
                        kotlinx.serialization.json.Json r1 = com.google.firebase.ai.common.APIControllerKt.getJSON()
                        kotlin.jvm.internal.Intrinsics.needClassReification()
                        com.google.firebase.ai.common.APIController$postStream$2$1$2$invokeSuspend$$inlined$decodeToFlow$1 r4 = new com.google.firebase.ai.common.APIController$postStream$2$1$2$invokeSuspend$$inlined$decodeToFlow$1
                        r4.<init>(r7, r1, r2)
                        kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
                        kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.channelFlow(r4)
                        com.google.firebase.ai.common.APIController$postStream$2$1$2$1 r1 = new com.google.firebase.ai.common.APIController$postStream$2$1$2$1
                        kotlinx.coroutines.channels.ProducerScope<R> r2 = r6.$$this$channelFlow
                        r1.<init>()
                        kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                        r2 = r6
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r6.label = r3
                        java.lang.Object r6 = r7.collect(r1, r2)
                        if (r6 != r0) goto L77
                    L76:
                        return r0
                    L77:
                        kotlin.Unit r6 = kotlin.Unit.INSTANCE
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.common.APIController.C05602.AnonymousClass1.C01112.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = (ProducerScope) this.L$0;
                CoroutineName coroutineName = new CoroutineName("postStream");
                Intrinsics.needClassReification();
                BuildersKt__Builders_commonKt.launch$default(producerScope, coroutineName, null, new AnonymousClass1(this.$this_postStream, this.$url, this.this$0, this.$config, producerScope, null), 2, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineName coroutineName = new CoroutineName("postStream");
            Intrinsics.needClassReification();
            BuildersKt__Builders_commonKt.launch$default(producerScope, coroutineName, null, new AnonymousClass1(this.$this_postStream, this.$url, this.this$0, this.$config, producerScope, null), 2, null);
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Flow postStream$default(APIController aPIController, HttpClient httpClient, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1<HttpRequestBuilder, Unit>() { // from class: com.google.firebase.ai.common.APIController.postStream.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
                    Intrinsics.checkNotNullParameter(httpRequestBuilder, "<this>");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
                    invoke2(httpRequestBuilder);
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.needClassReification();
        return FlowKt.channelFlow(new C05602(httpClient, str, aPIController, function1, null));
    }

    private final /* synthetic */ <R extends Response> Flow<R> postStream(HttpClient httpClient, String str, Function1<? super HttpRequestBuilder, Unit> function1) {
        Intrinsics.needClassReification();
        return FlowKt.channelFlow(new C05602(httpClient, str, this, function1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSigningCertFingerprint() {
        Signature currentSignature = getCurrentSignature();
        if (currentSignature == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-1").digest(currentSignature.toByteArray());
            Intrinsics.checkNotNull(bArrDigest);
            return HexExtensionsKt.toHexString(bArrDigest, HexFormat.INSTANCE.getUpperCase());
        } catch (NoSuchAlgorithmException e) {
            Log.w(TAG, "No support for SHA-1 algorithm found.", e);
            return null;
        }
    }

    private final Signature getCurrentSignature() {
        SigningInfo signingInfo;
        Signature[] signatureArr;
        String packageName = this.firebaseApp.getApplicationContext().getPackageName();
        int i = Build.VERSION.SDK_INT;
        FirebaseApp firebaseApp = this.firebaseApp;
        if (i < 28) {
            try {
                PackageInfo packageInfo = firebaseApp.getApplicationContext().getPackageManager().getPackageInfo(packageName, 64);
                if (packageInfo == null || (signatureArr = packageInfo.signatures) == null) {
                    return null;
                }
                if (signatureArr.length > 1) {
                    Log.d(TAG, "Multiple certificates found. On Android < P, certificate order is non-deterministic; an rotated/old cert may be used.");
                }
                return (Signature) ArraysKt.firstOrNull(signatureArr);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d(TAG, "PackageManager couldn't find the package \"" + packageName + '\"');
                return null;
            }
        }
        try {
            PackageInfo packageInfo2 = firebaseApp.getApplicationContext().getPackageManager().getPackageInfo(packageName, GroupFlagsKt.HasRecompositionRequiredFlag);
            if (packageInfo2 == null || (signingInfo = packageInfo2.signingInfo) == null) {
                return null;
            }
            if (signingInfo.hasMultipleSigners()) {
                Log.d(TAG, "App has been signed with multiple certificates. Defaulting to the first one");
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "getApkContentsSigners(...)");
                return (Signature) ArraysKt.first(apkContentsSigners);
            }
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            Intrinsics.checkNotNullExpressionValue(signingCertificateHistory, "getSigningCertificateHistory(...)");
            return (Signature) ArraysKt.lastOrNull(signingCertificateHistory);
        } catch (PackageManager.NameNotFoundException unused2) {
            Log.d(TAG, "PackageManager couldn't find the package \"" + packageName + '\"');
            return null;
        }
    }

    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/google/firebase/ai/common/APIController$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getVersionNumber", "", "app", "Lcom/google/firebase/FirebaseApp;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getVersionNumber(FirebaseApp app) {
            try {
                Context applicationContext = app.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionCode;
            } catch (Exception e) {
                Log.d(APIController.TAG, "Error while getting app version: " + e.getMessage());
                return 0;
            }
        }
    }
}
