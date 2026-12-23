package com.google.firebase.ai.generativemodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.ai.common.APIController;
import com.google.firebase.ai.common.CountTokensRequest;
import com.google.firebase.ai.common.GenerateContentRequest;
import com.google.firebase.ai.type.Candidate;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.CountTokensResponse;
import com.google.firebase.ai.type.FinishReason;
import com.google.firebase.ai.type.FirebaseAIException;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.GenerateObjectResponse;
import com.google.firebase.ai.type.GenerationConfig;
import com.google.firebase.ai.type.GenerativeBackend;
import com.google.firebase.ai.type.GenerativeBackendEnum;
import com.google.firebase.ai.type.InvalidStateException;
import com.google.firebase.ai.type.JsonSchema;
import com.google.firebase.ai.type.PromptBlockedException;
import com.google.firebase.ai.type.PromptFeedback;
import com.google.firebase.ai.type.ResponseStoppedException;
import com.google.firebase.ai.type.SafetySetting;
import com.google.firebase.ai.type.SerializationException;
import com.google.firebase.ai.type.Tool;
import com.google.firebase.ai.type.ToolConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: CloudGenerativeModelProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0096@¢\u0006\u0002\u0010\u001aJ\u001c\u0010\u001b\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0096@¢\u0006\u0002\u0010\u001aJ\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0016J:\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H!0 \"\b\b\u0000\u0010!*\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H!0$2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0096@¢\u0006\u0002\u0010%J\u000e\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(J2\u0010)\u001a\u0002H!\"\u0004\b\u0000\u0010!2\u001c\u0010*\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H!0,\u0012\u0006\u0012\u0004\u0018\u00010\"0+H\u0082@¢\u0006\u0002\u0010-J\"\u0010.\u001a\u00020/2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0005H\u0002J\u0016\u00101\u001a\u0002022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0002J\f\u00103\u001a\u00020\u0018*\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u00064"}, d2 = {"Lcom/google/firebase/ai/generativemodel/CloudGenerativeModelProvider;", "Lcom/google/firebase/ai/generativemodel/GenerativeModelProvider;", "modelName", "", "generationConfig", "Lcom/google/firebase/ai/type/GenerationConfig;", "safetySettings", "", "Lcom/google/firebase/ai/type/SafetySetting;", "tools", "Lcom/google/firebase/ai/type/Tool;", "toolConfig", "Lcom/google/firebase/ai/type/ToolConfig;", "systemInstruction", "Lcom/google/firebase/ai/type/Content;", "generativeBackend", "Lcom/google/firebase/ai/type/GenerativeBackend;", "controller", "Lcom/google/firebase/ai/common/APIController;", "<init>", "(Ljava/lang/String;Lcom/google/firebase/ai/type/GenerationConfig;Ljava/util/List;Ljava/util/List;Lcom/google/firebase/ai/type/ToolConfig;Lcom/google/firebase/ai/type/Content;Lcom/google/firebase/ai/type/GenerativeBackend;Lcom/google/firebase/ai/common/APIController;)V", "getController$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/common/APIController;", "generateContent", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countTokens", "Lcom/google/firebase/ai/type/CountTokensResponse;", "generateContentStream", "Lkotlinx/coroutines/flow/Flow;", "generateObject", "Lcom/google/firebase/ai/type/GenerateObjectResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "jsonSchema", "Lcom/google/firebase/ai/type/JsonSchema;", "(Lcom/google/firebase/ai/type/JsonSchema;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "warmUp", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withFirebaseAIExceptionHandling", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildGenerateContentRequest", "Lcom/google/firebase/ai/common/GenerateContentRequest;", "overrideConfig", "buildCountTokensRequest", "Lcom/google/firebase/ai/common/CountTokensRequest;", "validate", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class CloudGenerativeModelProvider implements GenerativeModelProvider {
    private final APIController controller;
    private final GenerationConfig generationConfig;
    private final GenerativeBackend generativeBackend;
    private final String modelName;
    private final List<SafetySetting> safetySettings;
    private final Content systemInstruction;
    private final ToolConfig toolConfig;
    private final List<Tool> tools;

    /* JADX INFO: compiled from: CloudGenerativeModelProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GenerativeBackendEnum.values().length];
            try {
                iArr[GenerativeBackendEnum.GOOGLE_AI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GenerativeBackendEnum.AGENT_PLATFORM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$withFirebaseAIExceptionHandling$1, reason: invalid class name */
    /* JADX INFO: compiled from: CloudGenerativeModelProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider", f = "CloudGenerativeModelProvider.kt", i = {}, l = {89}, m = "withFirebaseAIExceptionHandling", n = {}, s = {}, v = 1)
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CloudGenerativeModelProvider.this.withFirebaseAIExceptionHandling(null, this);
        }
    }

    public CloudGenerativeModelProvider(String modelName, GenerationConfig generationConfig, List<SafetySetting> list, List<Tool> list2, ToolConfig toolConfig, Content content, GenerativeBackend generativeBackend, APIController controller) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(generativeBackend, "generativeBackend");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.modelName = modelName;
        this.generationConfig = generationConfig;
        this.safetySettings = list;
        this.tools = list2;
        this.toolConfig = toolConfig;
        this.systemInstruction = content;
        this.generativeBackend = generativeBackend;
        this.controller = controller;
    }

    public /* synthetic */ CloudGenerativeModelProvider(String str, GenerationConfig generationConfig, List list, List list2, ToolConfig toolConfig, Content content, GenerativeBackend generativeBackend, APIController aPIController, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : generationConfig, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? null : toolConfig, (i & 32) != 0 ? null : content, (i & 64) != 0 ? GenerativeBackend.INSTANCE.googleAI() : generativeBackend, aPIController);
    }

    /* JADX INFO: renamed from: getController$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final APIController getController() {
        return this.controller;
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$generateContent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CloudGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/google/firebase/ai/type/GenerateContentResponse;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$generateContent$2", f = "CloudGenerativeModelProvider.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C05652 extends SuspendLambda implements Function1<Continuation<? super GenerateContentResponse>, Object> {
        final /* synthetic */ List<Content> $prompt;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05652(List<Content> list, Continuation<? super C05652> continuation) {
            super(1, continuation);
            this.$prompt = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CloudGenerativeModelProvider.this.new C05652(this.$prompt, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super GenerateContentResponse> continuation) {
            return ((C05652) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CloudGenerativeModelProvider cloudGenerativeModelProvider;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CloudGenerativeModelProvider cloudGenerativeModelProvider2 = CloudGenerativeModelProvider.this;
                this.L$0 = cloudGenerativeModelProvider2;
                this.label = 1;
                Object objGenerateContent = cloudGenerativeModelProvider2.getController().generateContent(CloudGenerativeModelProvider.buildGenerateContentRequest$default(CloudGenerativeModelProvider.this, this.$prompt, null, 2, null), this);
                if (objGenerateContent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objGenerateContent;
                cloudGenerativeModelProvider = cloudGenerativeModelProvider2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cloudGenerativeModelProvider = (CloudGenerativeModelProvider) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return cloudGenerativeModelProvider.validate(((GenerateContentResponse.Internal) obj).toPublic$com_google_firebase_ai_logic_firebase_ai());
        }
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Object generateContent(List<Content> list, Continuation<? super GenerateContentResponse> continuation) {
        return withFirebaseAIExceptionHandling(new C05652(list, null), continuation);
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$countTokens$2, reason: invalid class name */
    /* JADX INFO: compiled from: CloudGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/google/firebase/ai/type/CountTokensResponse;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$countTokens$2", f = "CloudGenerativeModelProvider.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super CountTokensResponse>, Object> {
        final /* synthetic */ List<Content> $prompt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<Content> list, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$prompt = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CloudGenerativeModelProvider.this.new AnonymousClass2(this.$prompt, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CountTokensResponse> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = CloudGenerativeModelProvider.this.getController().countTokens(CloudGenerativeModelProvider.this.buildCountTokensRequest(this.$prompt), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return ((CountTokensResponse.Internal) obj).toPublic$com_google_firebase_ai_logic_firebase_ai();
        }
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Object countTokens(List<Content> list, Continuation<? super CountTokensResponse> continuation) {
        return withFirebaseAIExceptionHandling(new AnonymousClass2(list, null), continuation);
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Flow<GenerateContentResponse> generateContentStream(List<Content> prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        final Flow<GenerateContentResponse.Internal> flowGenerateContentStream = this.controller.generateContentStream(buildGenerateContentRequest$default(this, prompt, null, 2, null));
        return FlowKt.m10944catch(new Flow<GenerateContentResponse>() { // from class: com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$generateContentStream$$inlined$map$1

            /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$generateContentStream$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ CloudGenerativeModelProvider this$0;

                /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$generateContentStream$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                @DebugMetadata(c = "com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$generateContentStream$$inlined$map$1$2", f = "CloudGenerativeModelProvider.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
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

                public AnonymousClass2(FlowCollector flowCollector, CloudGenerativeModelProvider cloudGenerativeModelProvider) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = cloudGenerativeModelProvider;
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super GenerateContentResponse> flowCollector, Continuation continuation) {
                Object objCollect = flowGenerateContentStream.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new C05662(null));
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$generateContentStream$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CloudGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$generateContentStream$2", f = "CloudGenerativeModelProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C05662 extends SuspendLambda implements Function3<FlowCollector<? super GenerateContentResponse>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05662(Continuation<? super C05662> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super GenerateContentResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C05662 c05662 = new C05662(continuation);
            c05662.L$0 = th;
            return c05662.invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$generateObject$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CloudGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/google/firebase/ai/type/GenerateObjectResponse;", ExifInterface.GPS_DIRECTION_TRUE, ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.CloudGenerativeModelProvider$generateObject$2", f = "CloudGenerativeModelProvider.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C05672<T> extends SuspendLambda implements Function1<Continuation<? super GenerateObjectResponse<T>>, Object> {
        final /* synthetic */ JsonSchema<T> $jsonSchema;
        final /* synthetic */ List<Content> $prompt;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05672(JsonSchema<T> jsonSchema, List<Content> list, Continuation<? super C05672> continuation) {
            super(1, continuation);
            this.$jsonSchema = jsonSchema;
            this.$prompt = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CloudGenerativeModelProvider.this.new C05672(this.$jsonSchema, this.$prompt, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super GenerateObjectResponse<T>> continuation) {
            return ((C05672) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GenerationConfig.Builder builder;
            CloudGenerativeModelProvider cloudGenerativeModelProvider;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GenerationConfig generationConfig = CloudGenerativeModelProvider.this.generationConfig;
                if (generationConfig == null || (builder = generationConfig.toBuilder()) == null) {
                    builder = GenerationConfig.INSTANCE.builder();
                }
                GenerateContentRequest generateContentRequestBuildGenerateContentRequest = CloudGenerativeModelProvider.this.buildGenerateContentRequest(this.$prompt, builder.setResponseSchemaJson(this.$jsonSchema).setResponseMimeType("application/json").build());
                CloudGenerativeModelProvider cloudGenerativeModelProvider2 = CloudGenerativeModelProvider.this;
                this.L$0 = cloudGenerativeModelProvider2;
                this.label = 1;
                obj = cloudGenerativeModelProvider2.getController().generateContent(generateContentRequestBuildGenerateContentRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cloudGenerativeModelProvider = cloudGenerativeModelProvider2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cloudGenerativeModelProvider = (CloudGenerativeModelProvider) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return new GenerateObjectResponse(cloudGenerativeModelProvider.validate(((GenerateContentResponse.Internal) obj).toPublic$com_google_firebase_ai_logic_firebase_ai()), this.$jsonSchema, null, 4, null);
        }
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public <T> Object generateObject(JsonSchema<T> jsonSchema, List<Content> list, Continuation<? super GenerateObjectResponse<T>> continuation) {
        return withFirebaseAIExceptionHandling(new C05672(jsonSchema, list, null), continuation);
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Object warmUp(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object withFirebaseAIExceptionHandling(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            anonymousClass1.label = 1;
            Object objInvoke = function1.invoke(anonymousClass1);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        } catch (Throwable th) {
            throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(th);
        }
    }

    static /* synthetic */ GenerateContentRequest buildGenerateContentRequest$default(CloudGenerativeModelProvider cloudGenerativeModelProvider, List list, GenerationConfig generationConfig, int i, Object obj) {
        if ((i & 2) != 0) {
            generationConfig = null;
        }
        return cloudGenerativeModelProvider.buildGenerateContentRequest(list, generationConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GenerateContentRequest buildGenerateContentRequest(List<Content> prompt, GenerationConfig overrideConfig) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Content contentCopy$default;
        String str = this.modelName;
        List<Content> list = prompt;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Content) it.next()).toInternal$com_google_firebase_ai_logic_firebase_ai());
        }
        ArrayList arrayList4 = arrayList3;
        List<SafetySetting> list2 = this.safetySettings;
        Content.Internal internal$com_google_firebase_ai_logic_firebase_ai = null;
        if (list2 != null) {
            if (this.generativeBackend.getBackend() == GenerativeBackendEnum.GOOGLE_AI) {
                List<SafetySetting> list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it2 = list3.iterator();
                    while (it2.hasNext()) {
                        if (((SafetySetting) it2.next()).getMethod() != null) {
                            throw new InvalidStateException("HarmBlockMethod is unsupported by the Google Developer API", null, 2, null);
                        }
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            List<SafetySetting> list4 = list2;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList5.add(((SafetySetting) it3.next()).toInternal$com_google_firebase_ai_logic_firebase_ai());
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        if (overrideConfig == null) {
            overrideConfig = this.generationConfig;
        }
        GenerationConfig.Internal internal$com_google_firebase_ai_logic_firebase_ai2 = overrideConfig != null ? overrideConfig.toInternal$com_google_firebase_ai_logic_firebase_ai() : null;
        List<Tool> list5 = this.tools;
        if (list5 != null) {
            List<Tool> list6 = list5;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            Iterator<T> it4 = list6.iterator();
            while (it4.hasNext()) {
                arrayList6.add(((Tool) it4.next()).toInternal$com_google_firebase_ai_logic_firebase_ai());
            }
            arrayList2 = arrayList6;
        } else {
            arrayList2 = null;
        }
        ToolConfig toolConfig = this.toolConfig;
        ToolConfig.Internal internal$com_google_firebase_ai_logic_firebase_ai3 = toolConfig != null ? toolConfig.toInternal$com_google_firebase_ai_logic_firebase_ai() : null;
        Content content = this.systemInstruction;
        if (content != null && (contentCopy$default = Content.copy$default(content, "system", null, 2, null)) != null) {
            internal$com_google_firebase_ai_logic_firebase_ai = contentCopy$default.toInternal$com_google_firebase_ai_logic_firebase_ai();
        }
        return new GenerateContentRequest(str, arrayList4, arrayList, internal$com_google_firebase_ai_logic_firebase_ai2, arrayList2, internal$com_google_firebase_ai_logic_firebase_ai3, internal$com_google_firebase_ai_logic_firebase_ai);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CountTokensRequest buildCountTokensRequest(List<Content> prompt) {
        int i = WhenMappings.$EnumSwitchMapping$0[this.generativeBackend.getBackend().ordinal()];
        if (i == 1) {
            return CountTokensRequest.INSTANCE.forGoogleAI(buildGenerateContentRequest$default(this, prompt, null, 2, null));
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return CountTokensRequest.INSTANCE.forVertexAI(buildGenerateContentRequest$default(this, prompt, null, 2, null));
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
}
