package com.google.firebase.ai.generativemodel;

import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceException;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.FirebaseAIException;
import com.google.firebase.ai.type.GenerateContentResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: FallbackGenerativeModelProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B1\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0096@¢\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0096@¢\u0006\u0002\u0010\u0012J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J:\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0018\"\b\b\u0000\u0010\u0019*\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00190\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0096@¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J5\u0010!\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u00192\u0006\u0010\"\u001a\u00020#2\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002H\u00190%¢\u0006\u0002\b&H\u0082\b¢\u0006\u0002\u0010'J>\u0010(\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0016\"\u0004\b\u0000\u0010\u00192\u0006\u0010\"\u001a\u00020#2\u001f\b\u0004\u0010$\u001a\u0019\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00190\u00160%¢\u0006\u0002\b&H\u0082\bR\u0014\u0010\u0002\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/google/firebase/ai/generativemodel/FallbackGenerativeModelProvider;", "Lcom/google/firebase/ai/generativemodel/GenerativeModelProvider;", "defaultModel", "fallbackModel", "precondition", "Lkotlin/Function0;", "", "shouldFallbackInException", "<init>", "(Lcom/google/firebase/ai/generativemodel/GenerativeModelProvider;Lcom/google/firebase/ai/generativemodel/GenerativeModelProvider;Lkotlin/jvm/functions/Function0;Z)V", "getDefaultModel$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/generativemodel/GenerativeModelProvider;", "getFallbackModel$com_google_firebase_ai_logic_firebase_ai", "generateContent", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "", "Lcom/google/firebase/ai/type/Content;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countTokens", "Lcom/google/firebase/ai/type/CountTokensResponse;", "generateContentStream", "Lkotlinx/coroutines/flow/Flow;", "generateObject", "Lcom/google/firebase/ai/type/GenerateObjectResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "jsonSchema", "Lcom/google/firebase/ai/type/JsonSchema;", "(Lcom/google/firebase/ai/type/JsonSchema;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "warmUp", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withFallback", "methodName", "", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "withFlowFallback", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class FallbackGenerativeModelProvider implements GenerativeModelProvider {
    private static final String TAG = "FallbackGenerativeModelProvider";
    private final GenerativeModelProvider defaultModel;
    private final GenerativeModelProvider fallbackModel;
    private final Function0<Boolean> precondition;
    private final boolean shouldFallbackInException;

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$countTokens$1, reason: invalid class name */
    /* JADX INFO: compiled from: FallbackGenerativeModelProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider", f = "FallbackGenerativeModelProvider.kt", i = {1, 1, 1}, l = {61, 61, 61}, m = "countTokens", n = {"prompt", "this_$iv", "methodName$iv"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FallbackGenerativeModelProvider.this.countTokens(null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$generateContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FallbackGenerativeModelProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider", f = "FallbackGenerativeModelProvider.kt", i = {1, 1, 1}, l = {57, 57, 57}, m = "generateContent", n = {"prompt", "this_$iv", "methodName$iv"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class C05681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05681(Continuation<? super C05681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FallbackGenerativeModelProvider.this.generateContent(null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$generateObject$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FallbackGenerativeModelProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider", f = "FallbackGenerativeModelProvider.kt", i = {1, 1, 1, 1}, l = {72, 72, 72}, m = "generateObject", n = {"jsonSchema", "prompt", "this_$iv", "methodName$iv"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C05691<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C05691(Continuation<? super C05691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FallbackGenerativeModelProvider.this.generateObject(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$warmUp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FallbackGenerativeModelProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider", f = "FallbackGenerativeModelProvider.kt", i = {}, l = {78, 79}, m = "warmUp", n = {}, s = {}, v = 1)
    static final class C05701 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05701(Continuation<? super C05701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FallbackGenerativeModelProvider.this.warmUp(this);
        }
    }

    static final boolean _init_$lambda$0() {
        return true;
    }

    public FallbackGenerativeModelProvider(GenerativeModelProvider defaultModel, GenerativeModelProvider fallbackModel, Function0<Boolean> precondition, boolean z) {
        Intrinsics.checkNotNullParameter(defaultModel, "defaultModel");
        Intrinsics.checkNotNullParameter(fallbackModel, "fallbackModel");
        Intrinsics.checkNotNullParameter(precondition, "precondition");
        this.defaultModel = defaultModel;
        this.fallbackModel = fallbackModel;
        this.precondition = precondition;
        this.shouldFallbackInException = z;
    }

    /* JADX INFO: renamed from: getDefaultModel$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final GenerativeModelProvider getDefaultModel() {
        return this.defaultModel;
    }

    /* JADX INFO: renamed from: getFallbackModel$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final GenerativeModelProvider getFallbackModel() {
        return this.fallbackModel;
    }

    public /* synthetic */ FallbackGenerativeModelProvider(GenerativeModelProvider generativeModelProvider, GenerativeModelProvider generativeModelProvider2, Function0 function0, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(generativeModelProvider, generativeModelProvider2, (i & 4) != 0 ? new Function0() { // from class: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FallbackGenerativeModelProvider._init_$lambda$0());
            }
        } : function0, (i & 8) != 0 ? true : z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
    
        if (r11 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0111, code lost:
    
        if (r11 == r1) goto L43;
     */
    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object generateContent(java.util.List<com.google.firebase.ai.type.Content> r10, kotlin.coroutines.Continuation<? super com.google.firebase.ai.type.GenerateContentResponse> r11) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider.generateContent(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
    
        if (r11 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0111, code lost:
    
        if (r11 == r1) goto L43;
     */
    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object countTokens(java.util.List<com.google.firebase.ai.type.Content> r10, kotlin.coroutines.Continuation<? super com.google.firebase.ai.type.CountTokensResponse> r11) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider.countTokens(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009c, code lost:
    
        if (r12 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0119, code lost:
    
        if (r12 == r1) goto L43;
     */
    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> java.lang.Object generateObject(com.google.firebase.ai.type.JsonSchema<T> r10, java.util.List<com.google.firebase.ai.type.Content> r11, kotlin.coroutines.Continuation<? super com.google.firebase.ai.type.GenerateObjectResponse<T>> r12) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider.generateObject(com.google.firebase.ai.type.JsonSchema, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r5.warmUp(r0) == r1) goto L21;
     */
    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object warmUp(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider.C05701
            if (r0 == 0) goto L14
            r0 = r6
            com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$warmUp$1 r0 = (com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider.C05701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$warmUp$1 r0 = new com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$warmUp$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L52
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            com.google.firebase.ai.generativemodel.GenerativeModelProvider r6 = r5.defaultModel
            r0.label = r4
            java.lang.Object r6 = r6.warmUp(r0)
            if (r6 != r1) goto L47
            goto L51
        L47:
            com.google.firebase.ai.generativemodel.GenerativeModelProvider r5 = r5.fallbackModel
            r0.label = r3
            java.lang.Object r5 = r5.warmUp(r0)
            if (r5 != r1) goto L52
        L51:
            return r1
        L52:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider.warmUp(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final <T> T withFallback(String methodName, Function1<? super GenerativeModelProvider, ? extends T> block) throws Exception {
        if (!this.precondition.invoke().booleanValue()) {
            Log.w(TAG, "Precondition was not met, switching to fallback model `" + this.fallbackModel.getClass().getSimpleName() + '`');
            return block.invoke(this.fallbackModel);
        }
        try {
            return block.invoke(this.defaultModel);
        } catch (Exception e) {
            if (this.shouldFallbackInException && ((e instanceof FirebaseAIException) || (e instanceof FirebaseAIOnDeviceException))) {
                Log.w(TAG, "Error running `" + methodName + "` on `" + this.defaultModel.getClass().getSimpleName() + "`. Falling back to `" + this.fallbackModel.getClass().getSimpleName() + '`', e);
                return block.invoke(this.fallbackModel);
            }
            throw e;
        }
    }

    private final <T> Flow<T> withFlowFallback(String methodName, Function1<? super GenerativeModelProvider, ? extends Flow<? extends T>> block) {
        if (!this.precondition.invoke().booleanValue()) {
            Log.w(TAG, "Precondition was not met, switching to fallback model `" + this.fallbackModel.getClass().getSimpleName() + '`');
            return block.invoke(this.fallbackModel);
        }
        return FlowKt.flow(new C05711(block, this, methodName, null));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$withFlowFallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FallbackGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$withFlowFallback$1", f = "FallbackGenerativeModelProvider.kt", i = {0, 0}, l = {133, 145}, m = "invokeSuspend", n = {"$this$flow", "hasEmitted"}, s = {"L$0", "L$1"}, v = 1)
    public static final class C05711<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<GenerativeModelProvider, Flow<T>> $block;
        final /* synthetic */ String $methodName;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ FallbackGenerativeModelProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C05711(Function1<? super GenerativeModelProvider, ? extends Flow<? extends T>> function1, FallbackGenerativeModelProvider fallbackGenerativeModelProvider, String str, Continuation<? super C05711> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.this$0 = fallbackGenerativeModelProvider;
            this.$methodName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05711 c05711 = new C05711(this.$block, this.this$0, this.$methodName, continuation);
            c05711.L$0 = obj;
            return c05711;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return ((C05711) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r9, r5, r8) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00e4, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r3, r8.$block.invoke(r8.this$0.getFallbackModel()), r8) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00e6, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 235
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider.C05711.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invokeSuspend$$forInline(Object obj) throws Exception {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            try {
                FlowKt.emitAll(flowCollector, FlowKt.onEach(this.$block.invoke(this.this$0.getDefaultModel()), new FallbackGenerativeModelProvider$withFlowFallback$1$defaultFlow$1(booleanRef, null)), this);
            } catch (Exception e) {
                if (!booleanRef.element && this.this$0.shouldFallbackInException && ((e instanceof FirebaseAIException) || (e instanceof FirebaseAIOnDeviceException))) {
                    Log.w(FallbackGenerativeModelProvider.TAG, "Error running `" + this.$methodName + "` on `" + this.this$0.getDefaultModel().getClass().getSimpleName() + "`. Falling back to `" + this.this$0.getFallbackModel().getClass().getSimpleName() + '`', e);
                    FlowKt.emitAll(flowCollector, this.$block.invoke(this.this$0.getFallbackModel()), this);
                } else {
                    throw e;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Flow<GenerateContentResponse> generateContentStream(List<Content> prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        if (!this.precondition.invoke().booleanValue()) {
            Log.w(TAG, "Precondition was not met, switching to fallback model `" + this.fallbackModel.getClass().getSimpleName() + '`');
            return this.fallbackModel.generateContentStream(prompt);
        }
        return FlowKt.flow(new FallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1(this, "generateContentStream", null, prompt));
    }
}
