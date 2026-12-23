package com.google.firebase.ai;

import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.Firebase;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseKt;
import com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceGenerativeModelFactory;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.GenerationConfig;
import com.google.firebase.ai.type.GenerativeBackend;
import com.google.firebase.ai.type.GenerativeBackendEnum;
import com.google.firebase.ai.type.LiveGenerationConfig;
import com.google.firebase.ai.type.RequestOptions;
import com.google.firebase.ai.type.SafetySetting;
import com.google.firebase.ai.type.TemplateTool;
import com.google.firebase.ai.type.TemplateToolConfig;
import com.google.firebase.ai.type.Tool;
import com.google.firebase.ai.type.ToolConfig;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.inject.Provider;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: FirebaseAI.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 .2\u00020\u0001:\u0001.BU\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012Jb\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020#H\u0007Jj\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0007J0\u0010&\u001a\u00020'2\b\b\u0002\u0010\"\u001a\u00020#2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010)H\u0007JD\u0010*\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010,2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020#H\u0007J\u0010\u0010-\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/google/firebase/ai/FirebaseAI;", "", "firebaseApp", "Lcom/google/firebase/FirebaseApp;", "backend", "Lcom/google/firebase/ai/type/GenerativeBackend;", "blockingDispatcher", "Lkotlin/coroutines/CoroutineContext;", "appCheckProvider", "Lcom/google/firebase/inject/Provider;", "Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;", "internalAuthProvider", "Lcom/google/firebase/auth/internal/InternalAuthProvider;", "onDeviceFactoryProvider", "Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceGenerativeModelFactory;", "useLimitedUseAppCheckTokens", "", "<init>", "(Lcom/google/firebase/FirebaseApp;Lcom/google/firebase/ai/type/GenerativeBackend;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/inject/Provider;Lcom/google/firebase/inject/Provider;Lcom/google/firebase/inject/Provider;Z)V", "generativeModel", "Lcom/google/firebase/ai/GenerativeModel;", "modelName", "", "generationConfig", "Lcom/google/firebase/ai/type/GenerationConfig;", "safetySettings", "", "Lcom/google/firebase/ai/type/SafetySetting;", "tools", "Lcom/google/firebase/ai/type/Tool;", "toolConfig", "Lcom/google/firebase/ai/type/ToolConfig;", "systemInstruction", "Lcom/google/firebase/ai/type/Content;", "requestOptions", "Lcom/google/firebase/ai/type/RequestOptions;", "onDeviceConfig", "Lcom/google/firebase/ai/OnDeviceConfig;", "templateGenerativeModel", "Lcom/google/firebase/ai/TemplateGenerativeModel;", "Lcom/google/firebase/ai/type/TemplateTool;", "Lcom/google/firebase/ai/type/TemplateToolConfig;", "liveModel", "Lcom/google/firebase/ai/LiveGenerativeModel;", "Lcom/google/firebase/ai/type/LiveGenerationConfig;", "getTemplateUri", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class FirebaseAI {
    private static final String GEMINI_MODEL_NAME_PREFIX = "gemini-";
    private final Provider<InteropAppCheckTokenProvider> appCheckProvider;
    private final GenerativeBackend backend;
    private final CoroutineContext blockingDispatcher;
    private final FirebaseApp firebaseApp;
    private final Provider<InternalAuthProvider> internalAuthProvider;
    private final Provider<FirebaseAIOnDeviceGenerativeModelFactory> onDeviceFactoryProvider;
    private final boolean useLimitedUseAppCheckTokens;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "FirebaseAI";

    /* JADX INFO: compiled from: FirebaseAI.kt */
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

    public static final FirebaseAI getInstance() {
        return INSTANCE.getInstance();
    }

    @JvmStatic
    public static final FirebaseAI getInstance(FirebaseApp firebaseApp) {
        return INSTANCE.getInstance(firebaseApp);
    }

    @JvmStatic
    public static final FirebaseAI getInstance(FirebaseApp firebaseApp, GenerativeBackend generativeBackend) {
        return INSTANCE.getInstance(firebaseApp, generativeBackend);
    }

    @JvmStatic
    public static final FirebaseAI getInstance(FirebaseApp firebaseApp, GenerativeBackend generativeBackend, boolean z) {
        return INSTANCE.getInstance(firebaseApp, generativeBackend, z);
    }

    @JvmStatic
    public static final FirebaseAI getInstance(GenerativeBackend generativeBackend) {
        return INSTANCE.getInstance(generativeBackend);
    }

    @JvmStatic
    public static final FirebaseAI getInstance(GenerativeBackend generativeBackend, boolean z) {
        return INSTANCE.getInstance(generativeBackend, z);
    }

    public final GenerativeModel generativeModel(String modelName) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return generativeModel$default(this, modelName, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    public final GenerativeModel generativeModel(String modelName, GenerationConfig generationConfig) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return generativeModel$default(this, modelName, generationConfig, null, null, null, null, null, 124, null);
    }

    public final GenerativeModel generativeModel(String modelName, GenerationConfig generationConfig, List<SafetySetting> list) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return generativeModel$default(this, modelName, generationConfig, list, null, null, null, null, 120, null);
    }

    public final GenerativeModel generativeModel(String modelName, GenerationConfig generationConfig, List<SafetySetting> list, List<Tool> list2) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return generativeModel$default(this, modelName, generationConfig, list, list2, null, null, null, 112, null);
    }

    public final GenerativeModel generativeModel(String modelName, GenerationConfig generationConfig, List<SafetySetting> list, List<Tool> list2, ToolConfig toolConfig) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return generativeModel$default(this, modelName, generationConfig, list, list2, toolConfig, null, null, 96, null);
    }

    public final GenerativeModel generativeModel(String modelName, GenerationConfig generationConfig, List<SafetySetting> list, List<Tool> list2, ToolConfig toolConfig, Content content) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return generativeModel$default(this, modelName, generationConfig, list, list2, toolConfig, content, null, 64, null);
    }

    public final LiveGenerativeModel liveModel(String modelName) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return liveModel$default(this, modelName, null, null, null, null, 30, null);
    }

    public final LiveGenerativeModel liveModel(String modelName, LiveGenerationConfig liveGenerationConfig) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return liveModel$default(this, modelName, liveGenerationConfig, null, null, null, 28, null);
    }

    public final LiveGenerativeModel liveModel(String modelName, LiveGenerationConfig liveGenerationConfig, List<Tool> list) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return liveModel$default(this, modelName, liveGenerationConfig, list, null, null, 24, null);
    }

    public final LiveGenerativeModel liveModel(String modelName, LiveGenerationConfig liveGenerationConfig, List<Tool> list, Content content) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return liveModel$default(this, modelName, liveGenerationConfig, list, content, null, 16, null);
    }

    public final TemplateGenerativeModel templateGenerativeModel() {
        return templateGenerativeModel$default(this, null, null, null, 7, null);
    }

    public final TemplateGenerativeModel templateGenerativeModel(RequestOptions requestOptions) {
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        return templateGenerativeModel$default(this, requestOptions, null, null, 6, null);
    }

    public final TemplateGenerativeModel templateGenerativeModel(RequestOptions requestOptions, List<TemplateTool> list) {
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        return templateGenerativeModel$default(this, requestOptions, list, null, 4, null);
    }

    public FirebaseAI(FirebaseApp firebaseApp, GenerativeBackend backend, @Blocking CoroutineContext blockingDispatcher, Provider<InteropAppCheckTokenProvider> appCheckProvider, Provider<InternalAuthProvider> internalAuthProvider, Provider<FirebaseAIOnDeviceGenerativeModelFactory> onDeviceFactoryProvider, boolean z) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(appCheckProvider, "appCheckProvider");
        Intrinsics.checkNotNullParameter(internalAuthProvider, "internalAuthProvider");
        Intrinsics.checkNotNullParameter(onDeviceFactoryProvider, "onDeviceFactoryProvider");
        this.firebaseApp = firebaseApp;
        this.backend = backend;
        this.blockingDispatcher = blockingDispatcher;
        this.appCheckProvider = appCheckProvider;
        this.internalAuthProvider = internalAuthProvider;
        this.onDeviceFactoryProvider = onDeviceFactoryProvider;
        this.useLimitedUseAppCheckTokens = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenerativeModel generativeModel$default(FirebaseAI firebaseAI, String str, GenerationConfig generationConfig, List list, List list2, ToolConfig toolConfig, Content content, RequestOptions requestOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            generationConfig = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            list2 = null;
        }
        if ((i & 16) != 0) {
            toolConfig = null;
        }
        if ((i & 32) != 0) {
            content = null;
        }
        if ((i & 64) != 0) {
            requestOptions = new RequestOptions(0L, 0, 3, null);
        }
        return firebaseAI.generativeModel(str, generationConfig, list, list2, toolConfig, content, requestOptions);
    }

    public final GenerativeModel generativeModel(String modelName, GenerationConfig generationConfig, List<SafetySetting> safetySettings, List<Tool> tools, ToolConfig toolConfig, Content systemInstruction, RequestOptions requestOptions) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        return generativeModel(modelName, generationConfig, safetySettings, tools, toolConfig, systemInstruction, requestOptions, OnDeviceConfig.IN_CLOUD);
    }

    public final GenerativeModel generativeModel(String modelName, GenerationConfig generationConfig, List<SafetySetting> safetySettings, List<Tool> tools, ToolConfig toolConfig, Content systemInstruction, RequestOptions requestOptions, OnDeviceConfig onDeviceConfig) {
        String str;
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        Intrinsics.checkNotNullParameter(onDeviceConfig, "onDeviceConfig");
        int i = WhenMappings.$EnumSwitchMapping$0[this.backend.getBackend().ordinal()];
        if (i == 1) {
            str = "projects/" + this.firebaseApp.getOptions().getProjectId() + "/locations/" + this.backend.getLocation() + "/publishers/google/models/" + modelName;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "projects/" + this.firebaseApp.getOptions().getProjectId() + "/models/" + modelName;
        }
        String str2 = str;
        if (!StringsKt.startsWith$default(modelName, GEMINI_MODEL_NAME_PREFIX, false, 2, (Object) null)) {
            Log.w(TAG, StringsKt.trimIndent("Unsupported Gemini model \"" + modelName + "\"; see\n      https://firebase.google.com/docs/ai-logic/models for a list supported Gemini model names.\n      "));
        }
        String apiKey = this.firebaseApp.getOptions().getApiKey();
        Intrinsics.checkNotNullExpressionValue(apiKey, "getApiKey(...)");
        GenerativeModel.Builder builder = new GenerativeModel.Builder(str2, apiKey, this.firebaseApp, this.useLimitedUseAppCheckTokens, this.backend);
        builder.setGenerationConfig(generationConfig);
        builder.setSafetySettings(safetySettings);
        builder.setTools(tools == null ? CollectionsKt.emptyList() : tools);
        builder.setToolConfig(toolConfig);
        builder.setSystemInstruction(systemInstruction);
        builder.setRequestOptions(requestOptions);
        builder.setOnDeviceConfig(onDeviceConfig);
        builder.setOnDeviceFactoryProvider(this.onDeviceFactoryProvider.get());
        builder.setInternalAuthProvider(this.internalAuthProvider.get());
        builder.setAppCheckTokenProvider(this.appCheckProvider.get());
        return builder.build$com_google_firebase_ai_logic_firebase_ai();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateGenerativeModel templateGenerativeModel$default(FirebaseAI firebaseAI, RequestOptions requestOptions, List list, TemplateToolConfig templateToolConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            requestOptions = new RequestOptions(0L, 0, 3, null);
        }
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            templateToolConfig = null;
        }
        return firebaseAI.templateGenerativeModel(requestOptions, list, templateToolConfig);
    }

    public final TemplateGenerativeModel templateGenerativeModel(RequestOptions requestOptions, List<TemplateTool> tools, TemplateToolConfig toolConfig) {
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        String templateUri = getTemplateUri(this.backend);
        String apiKey = this.firebaseApp.getOptions().getApiKey();
        Intrinsics.checkNotNullExpressionValue(apiKey, "getApiKey(...)");
        return new TemplateGenerativeModel(templateUri, apiKey, this.firebaseApp, this.useLimitedUseAppCheckTokens, requestOptions, tools, toolConfig, this.appCheckProvider.get(), this.internalAuthProvider.get());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LiveGenerativeModel liveModel$default(FirebaseAI firebaseAI, String str, LiveGenerationConfig liveGenerationConfig, List list, Content content, RequestOptions requestOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            liveGenerationConfig = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            content = null;
        }
        if ((i & 16) != 0) {
            requestOptions = new RequestOptions(0L, 0, 3, null);
        }
        return firebaseAI.liveModel(str, liveGenerationConfig, list, content, requestOptions);
    }

    public final LiveGenerativeModel liveModel(String modelName, LiveGenerationConfig generationConfig, List<Tool> tools, Content systemInstruction, RequestOptions requestOptions) {
        String str;
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        if (!StringsKt.startsWith$default(modelName, GEMINI_MODEL_NAME_PREFIX, false, 2, (Object) null)) {
            Log.w(TAG, StringsKt.trimIndent("Unsupported Gemini model \"" + modelName + "\"; see\n      https://firebase.google.com/docs/ai-logic/models for a list supported Gemini model names.\n      "));
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.backend.getBackend().ordinal()];
        if (i == 1) {
            str = "projects/" + this.firebaseApp.getOptions().getProjectId() + "/locations/" + this.backend.getLocation() + "/publishers/google/models/" + modelName;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "projects/" + this.firebaseApp.getOptions().getProjectId() + "/models/" + modelName;
        }
        String str2 = str;
        String apiKey = this.firebaseApp.getOptions().getApiKey();
        Intrinsics.checkNotNullExpressionValue(apiKey, "getApiKey(...)");
        return new LiveGenerativeModel(str2, apiKey, this.firebaseApp, this.blockingDispatcher, generationConfig, tools == null ? CollectionsKt.emptyList() : tools, systemInstruction, this.backend.getLocation(), requestOptions, this.appCheckProvider.get(), this.internalAuthProvider.get(), this.backend, this.useLimitedUseAppCheckTokens);
    }

    /* JADX INFO: compiled from: FirebaseAI.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\"\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007R\u001a\u0010\u0004\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0012*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/google/firebase/ai/FirebaseAI$Companion;", "", "<init>", "()V", "instance", "Lcom/google/firebase/ai/FirebaseAI;", "getInstance$annotations", "getInstance", "()Lcom/google/firebase/ai/FirebaseAI;", "app", "Lcom/google/firebase/FirebaseApp;", "backend", "Lcom/google/firebase/ai/type/GenerativeBackend;", "useLimitedUseAppCheckTokens", "", "GEMINI_MODEL_NAME_PREFIX", "", "TAG", "kotlin.jvm.PlatformType", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        @JvmStatic
        public final FirebaseAI getInstance(GenerativeBackend backend) {
            Intrinsics.checkNotNullParameter(backend, "backend");
            return getInstance$default(this, null, backend, 1, null);
        }

        @JvmStatic
        public final FirebaseAI getInstance(GenerativeBackend backend, boolean z) {
            Intrinsics.checkNotNullParameter(backend, "backend");
            return getInstance$default(this, null, backend, z, 1, null);
        }

        private Companion() {
        }

        public final FirebaseAI getInstance() {
            return getInstance$default(this, null, GenerativeBackend.INSTANCE.googleAI(), 1, null);
        }

        public static /* synthetic */ FirebaseAI getInstance$default(Companion companion, FirebaseApp firebaseApp, GenerativeBackend generativeBackend, int i, Object obj) {
            if ((i & 1) != 0) {
                firebaseApp = FirebaseKt.getApp(Firebase.INSTANCE);
            }
            return companion.getInstance(firebaseApp, generativeBackend);
        }

        @JvmStatic
        public final FirebaseAI getInstance(FirebaseApp app, GenerativeBackend backend) {
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(backend, "backend");
            return getInstance(app, backend, false);
        }

        public static /* synthetic */ FirebaseAI getInstance$default(Companion companion, FirebaseApp firebaseApp, GenerativeBackend generativeBackend, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                firebaseApp = FirebaseKt.getApp(Firebase.INSTANCE);
            }
            return companion.getInstance(firebaseApp, generativeBackend, z);
        }

        @JvmStatic
        public final FirebaseAI getInstance(FirebaseApp app, GenerativeBackend backend, boolean useLimitedUseAppCheckTokens) {
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(backend, "backend");
            return ((FirebaseAIMultiResourceComponent) app.get(FirebaseAIMultiResourceComponent.class)).get(new InstanceKey(backend, useLimitedUseAppCheckTokens));
        }

        @JvmStatic
        public final FirebaseAI getInstance(FirebaseApp app) {
            Intrinsics.checkNotNullParameter(app, "app");
            return getInstance(app, GenerativeBackend.INSTANCE.googleAI());
        }
    }

    private final String getTemplateUri(GenerativeBackend backend) {
        int i = WhenMappings.$EnumSwitchMapping$0[backend.getBackend().ordinal()];
        if (i == 1) {
            return "projects/" + this.firebaseApp.getOptions().getProjectId() + "/locations/" + backend.getLocation() + "/templates/";
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "projects/" + this.firebaseApp.getOptions().getProjectId() + "/templates/";
    }
}
