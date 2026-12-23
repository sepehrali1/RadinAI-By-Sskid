package com.google.firebase.ai.generativemodel;

import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import com.google.api.Publishing;
import com.google.firebase.ai.InferenceSource;
import com.google.firebase.ai.OnDeviceConfig;
import com.google.firebase.ai.ondevice.interop.Candidate;
import com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceInvalidRequestException;
import com.google.firebase.ai.ondevice.interop.GenerateContentRequest;
import com.google.firebase.ai.ondevice.interop.GenerativeModel;
import com.google.firebase.ai.ondevice.interop.TextPart;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.CountTokensResponse;
import com.google.firebase.ai.type.FirebaseAIException;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.GenerateObjectResponse;
import com.google.firebase.ai.type.ImagePart;
import com.google.firebase.ai.type.JsonSchema;
import com.google.firebase.ai.type.Part;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: OnDeviceGenerativeModelProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 -2\u00020\u0001:\u0001-B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0016J:\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0016\"\b\b\u0000\u0010\u0017*\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001a2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0096@¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ2\u0010\u001f\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\"\u0012\u0006\u0012\u0004\u0018\u00010\u00180!H\u0082@¢\u0006\u0002\u0010#J\u0018\u0010$\u001a\u00020\u001d2\b\b\u0002\u0010%\u001a\u00020&H\u0082@¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020*H\u0002J\u0016\u0010+\u001a\u00020,2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006."}, d2 = {"Lcom/google/firebase/ai/generativemodel/OnDeviceGenerativeModelProvider;", "Lcom/google/firebase/ai/generativemodel/GenerativeModelProvider;", "onDeviceModel", "Lcom/google/firebase/ai/ondevice/interop/GenerativeModel;", "onDeviceConfig", "Lcom/google/firebase/ai/OnDeviceConfig;", "systemInstruction", "Lcom/google/firebase/ai/type/Content;", "<init>", "(Lcom/google/firebase/ai/ondevice/interop/GenerativeModel;Lcom/google/firebase/ai/OnDeviceConfig;Lcom/google/firebase/ai/type/Content;)V", "getSystemInstruction$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/Content;", "generateContent", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countTokens", "Lcom/google/firebase/ai/type/CountTokensResponse;", "generateContentStream", "Lkotlinx/coroutines/flow/Flow;", "generateObject", "Lcom/google/firebase/ai/type/GenerateObjectResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "jsonSchema", "Lcom/google/firebase/ai/type/JsonSchema;", "(Lcom/google/firebase/ai/type/JsonSchema;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "warmUp", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withFirebaseAIExceptionHandling", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureOnDeviceModelAvailable", "checkThinkingMode", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toPublicResponse", "response", "Lcom/google/firebase/ai/ondevice/interop/GenerateContentResponse;", "buildOnDeviceGenerateContentRequest", "Lcom/google/firebase/ai/ondevice/interop/GenerateContentRequest;", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class OnDeviceGenerativeModelProvider implements GenerativeModelProvider {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "OnDeviceGenerativeModelProvider";
    private final OnDeviceConfig onDeviceConfig;
    private final GenerativeModel onDeviceModel;
    private final Content systemInstruction;

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$ensureOnDeviceModelAvailable$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnDeviceGenerativeModelProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider", f = "OnDeviceGenerativeModelProvider.kt", i = {0}, l = {176, 184}, m = "ensureOnDeviceModelAvailable", n = {"checkThinkingMode"}, s = {"Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnDeviceGenerativeModelProvider.this.ensureOnDeviceModelAvailable(false, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$withFirebaseAIExceptionHandling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnDeviceGenerativeModelProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider", f = "OnDeviceGenerativeModelProvider.kt", i = {}, l = {169}, m = "withFirebaseAIExceptionHandling", n = {}, s = {}, v = 1)
    static final class C05761<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05761(Continuation<? super C05761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnDeviceGenerativeModelProvider.this.withFirebaseAIExceptionHandling(null, this);
        }
    }

    public OnDeviceGenerativeModelProvider(GenerativeModel onDeviceModel, OnDeviceConfig onDeviceConfig, Content content) {
        Intrinsics.checkNotNullParameter(onDeviceModel, "onDeviceModel");
        Intrinsics.checkNotNullParameter(onDeviceConfig, "onDeviceConfig");
        this.onDeviceModel = onDeviceModel;
        this.onDeviceConfig = onDeviceConfig;
        this.systemInstruction = content;
    }

    public /* synthetic */ OnDeviceGenerativeModelProvider(GenerativeModel generativeModel, OnDeviceConfig onDeviceConfig, Content content, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(generativeModel, onDeviceConfig, (i & 4) != 0 ? null : content);
    }

    /* JADX INFO: renamed from: getSystemInstruction$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final Content getSystemInstruction() {
        return this.systemInstruction;
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnDeviceGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/google/firebase/ai/type/GenerateContentResponse;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContent$2", f = "OnDeviceGenerativeModelProvider.kt", i = {}, l = {72, 76}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C05722 extends SuspendLambda implements Function1<Continuation<? super GenerateContentResponse>, Object> {
        final /* synthetic */ List<Content> $prompt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05722(List<Content> list, Continuation<? super C05722> continuation) {
            super(1, continuation);
            this.$prompt = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OnDeviceGenerativeModelProvider.this.new C05722(this.$prompt, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super GenerateContentResponse> continuation) {
            return ((C05722) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
        
            if (r7 == r0) goto L15;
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
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4b
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L31
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r7 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r6.label = r3
                r4 = 0
                r5 = 0
                java.lang.Object r7 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.ensureOnDeviceModelAvailable$default(r7, r4, r1, r3, r5)
                if (r7 != r0) goto L31
                goto L4a
            L31:
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r7 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                java.util.List<com.google.firebase.ai.type.Content> r1 = r6.$prompt
                com.google.firebase.ai.ondevice.interop.GenerateContentRequest r7 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$buildOnDeviceGenerateContentRequest(r7, r1)
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r1 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                com.google.firebase.ai.ondevice.interop.GenerativeModel r1 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$getOnDeviceModel$p(r1)
                r3 = r6
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r6.label = r2
                java.lang.Object r7 = r1.generateContent(r7, r3)
                if (r7 != r0) goto L4b
            L4a:
                return r0
            L4b:
                com.google.firebase.ai.ondevice.interop.GenerateContentResponse r7 = (com.google.firebase.ai.ondevice.interop.GenerateContentResponse) r7
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r6 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                com.google.firebase.ai.type.GenerateContentResponse r6 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$toPublicResponse(r6, r7)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.C05722.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Object generateContent(List<Content> list, Continuation<? super GenerateContentResponse> continuation) {
        return withFirebaseAIExceptionHandling(new C05722(list, null), continuation);
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$countTokens$2, reason: invalid class name */
    /* JADX INFO: compiled from: OnDeviceGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/google/firebase/ai/type/CountTokensResponse;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$countTokens$2", f = "OnDeviceGenerativeModelProvider.kt", i = {}, l = {89, 93}, m = "invokeSuspend", n = {}, s = {}, v = 1)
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
            return OnDeviceGenerativeModelProvider.this.new AnonymousClass2(this.$prompt, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CountTokensResponse> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (r5 == r0) goto L15;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L4a
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r5 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                r1 = r4
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r4.label = r2
                r2 = 0
                java.lang.Object r5 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$ensureOnDeviceModelAvailable(r5, r2, r1)
                if (r5 != r0) goto L30
                goto L49
            L30:
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r5 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                java.util.List<com.google.firebase.ai.type.Content> r1 = r4.$prompt
                com.google.firebase.ai.ondevice.interop.GenerateContentRequest r5 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$buildOnDeviceGenerateContentRequest(r5, r1)
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r1 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                com.google.firebase.ai.ondevice.interop.GenerativeModel r1 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$getOnDeviceModel$p(r1)
                r2 = r4
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r4.label = r3
                java.lang.Object r5 = r1.countTokens(r5, r2)
                if (r5 != r0) goto L4a
            L49:
                return r0
            L4a:
                com.google.firebase.ai.ondevice.interop.CountTokensResponse r5 = (com.google.firebase.ai.ondevice.interop.CountTokensResponse) r5
                com.google.firebase.ai.type.CountTokensResponse r4 = new com.google.firebase.ai.type.CountTokensResponse
                int r5 = r5.getTotalTokens()
                r0 = 0
                r4.<init>(r5, r0, r3, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Object countTokens(List<Content> list, Continuation<? super CountTokensResponse> continuation) {
        return withFirebaseAIExceptionHandling(new AnonymousClass2(list, null), continuation);
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContentStream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnDeviceGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/google/firebase/ai/type/GenerateContentResponse;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContentStream$1", f = "OnDeviceGenerativeModelProvider.kt", i = {0}, l = {Publishing.DOC_TAG_PREFIX_FIELD_NUMBER, 112}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
    static final class C05731 extends SuspendLambda implements Function2<FlowCollector<? super GenerateContentResponse>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Content> $prompt;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05731(List<Content> list, Continuation<? super C05731> continuation) {
            super(2, continuation);
            this.$prompt = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05731 c05731 = OnDeviceGenerativeModelProvider.this.new C05731(this.$prompt, continuation);
            c05731.L$0 = obj;
            return c05731;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super GenerateContentResponse> flowCollector, Continuation<? super Unit> continuation) {
            return ((C05731) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r1, new com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContentStream$1$invokeSuspend$$inlined$map$1(r8, r4), r7) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r8)
                goto L70
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L73
                goto L3c
            L23:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r8 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this     // Catch: java.lang.Throwable -> L73
                r5 = r7
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Throwable -> L73
                r7.L$0 = r1     // Catch: java.lang.Throwable -> L73
                r7.label = r4     // Catch: java.lang.Throwable -> L73
                r6 = 0
                java.lang.Object r8 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.ensureOnDeviceModelAvailable$default(r8, r6, r5, r4, r3)     // Catch: java.lang.Throwable -> L73
                if (r8 != r0) goto L3c
                goto L6f
            L3c:
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r8 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this     // Catch: java.lang.Throwable -> L73
                java.util.List<com.google.firebase.ai.type.Content> r4 = r7.$prompt     // Catch: java.lang.Throwable -> L73
                com.google.firebase.ai.ondevice.interop.GenerateContentRequest r8 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$buildOnDeviceGenerateContentRequest(r8, r4)     // Catch: java.lang.Throwable -> L73
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r4 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                com.google.firebase.ai.ondevice.interop.GenerativeModel r4 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$getOnDeviceModel$p(r4)
                kotlinx.coroutines.flow.Flow r8 = r4.generateContentStream(r8)
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContentStream$1$1 r4 = new com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContentStream$1$1
                r4.<init>(r3)
                kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
                kotlinx.coroutines.flow.Flow r8 = kotlinx.coroutines.flow.FlowKt.m10944catch(r8, r4)
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r4 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContentStream$1$invokeSuspend$$inlined$map$1 r5 = new com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContentStream$1$invokeSuspend$$inlined$map$1
                r5.<init>()
                kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
                r8 = r7
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r7.L$0 = r3
                r7.label = r2
                java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.emitAll(r1, r5, r8)
                if (r7 != r0) goto L70
            L6f:
                return r0
            L70:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L73:
                r7 = move-exception
                com.google.firebase.ai.type.FirebaseAIException$Companion r8 = com.google.firebase.ai.type.FirebaseAIException.INSTANCE
                com.google.firebase.ai.type.FirebaseAIException r7 = r8.from$com_google_firebase_ai_logic_firebase_ai(r7)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.C05731.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContentStream$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: OnDeviceGenerativeModelProvider.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/google/firebase/ai/ondevice/interop/GenerateContentResponse;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @DebugMetadata(c = "com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateContentStream$1$1", f = "OnDeviceGenerativeModelProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C01171 extends SuspendLambda implements Function3<FlowCollector<? super com.google.firebase.ai.ondevice.interop.GenerateContentResponse>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C01171(Continuation<? super C01171> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super com.google.firebase.ai.ondevice.interop.GenerateContentResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C01171 c01171 = new C01171(continuation);
                c01171.L$0 = th;
                return c01171.invokeSuspend(Unit.INSTANCE);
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
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Flow<GenerateContentResponse> generateContentStream(List<Content> prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return FlowKt.flow(new C05731(prompt, null));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateObject$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnDeviceGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/google/firebase/ai/type/GenerateObjectResponse;", ExifInterface.GPS_DIRECTION_TRUE, ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateObject$2", f = "OnDeviceGenerativeModelProvider.kt", i = {}, l = {132, 135}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C05742<T> extends SuspendLambda implements Function1<Continuation<? super GenerateObjectResponse<T>>, Object> {
        final /* synthetic */ JsonSchema<T> $jsonSchema;
        final /* synthetic */ List<Content> $prompt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05742(List<Content> list, JsonSchema<T> jsonSchema, Continuation<? super C05742> continuation) {
            super(1, continuation);
            this.$prompt = list;
            this.$jsonSchema = jsonSchema;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OnDeviceGenerativeModelProvider.this.new C05742(this.$prompt, this.$jsonSchema, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super GenerateObjectResponse<T>> continuation) {
            return ((C05742) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        
            if (r14 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r14)
                goto L51
            L13:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1b:
                kotlin.ResultKt.throwOnFailure(r14)
                goto L31
            L1f:
                kotlin.ResultKt.throwOnFailure(r14)
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r14 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                r1 = r13
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r13.label = r4
                r5 = 0
                java.lang.Object r14 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.ensureOnDeviceModelAvailable$default(r14, r5, r1, r4, r3)
                if (r14 != r0) goto L31
                goto L50
            L31:
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r14 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                java.util.List<com.google.firebase.ai.type.Content> r1 = r13.$prompt
                com.google.firebase.ai.ondevice.interop.GenerateContentRequest r14 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$buildOnDeviceGenerateContentRequest(r14, r1)
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r1 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                com.google.firebase.ai.ondevice.interop.GenerativeModel r1 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$getOnDeviceModel$p(r1)
                com.google.firebase.ai.type.JsonSchema<T> r5 = r13.$jsonSchema
                kotlin.reflect.KClass r5 = r5.getClazz()
                r6 = r13
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r13.label = r2
                java.lang.Object r14 = r1.generateObject(r14, r5, r6)
                if (r14 != r0) goto L51
            L50:
                return r0
            L51:
                com.google.firebase.ai.ondevice.interop.GenerateObjectResponse r14 = (com.google.firebase.ai.ondevice.interop.GenerateObjectResponse) r14
                java.util.List r13 = r14.getInstances()
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 10
                int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r13, r1)
                r0.<init>(r1)
                java.util.Collection r0 = (java.util.Collection) r0
                java.util.Iterator r13 = r13.iterator()
            L6a:
                boolean r1 = r13.hasNext()
                if (r1 == 0) goto L8f
                r13.next()
                com.google.firebase.ai.type.Candidate r5 = new com.google.firebase.ai.type.Candidate
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateObject$2$$ExternalSyntheticLambda0 r1 = new com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$generateObject$2$$ExternalSyntheticLambda0
                r1.<init>()
                com.google.firebase.ai.type.Content r6 = com.google.firebase.ai.type.ContentKt.content$default(r3, r1, r4, r3)
                java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
                com.google.firebase.ai.type.FinishReason r9 = com.google.firebase.ai.type.FinishReason.STOP
                r11 = 0
                r12 = 0
                r8 = 0
                r10 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                r0.add(r5)
                goto L6a
            L8f:
                r7 = r0
                java.util.List r7 = (java.util.List) r7
                com.google.firebase.ai.type.GenerateObjectResponse r0 = new com.google.firebase.ai.type.GenerateObjectResponse
                com.google.firebase.ai.type.GenerateContentResponse r1 = new com.google.firebase.ai.type.GenerateContentResponse
                com.google.firebase.ai.InferenceSource r8 = com.google.firebase.ai.InferenceSource.ON_DEVICE
                r10 = 0
                java.lang.String r11 = "ondevice"
                r9 = 0
                r6 = r1
                r6.<init>(r7, r8, r9, r10, r11)
                java.util.ArrayList r13 = new java.util.ArrayList
                java.util.List r14 = r14.getInstances()
                java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.List<T of com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.generateObject?>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r14, r2)
                java.util.Collection r14 = (java.util.Collection) r14
                r13.<init>(r14)
                r3 = r13
                java.util.List r3 = (java.util.List) r3
                r4 = 2
                r5 = 0
                r2 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.C05742.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0(Content.Builder builder) {
            builder.addText("");
            return Unit.INSTANCE;
        }
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public <T> Object generateObject(JsonSchema<T> jsonSchema, List<Content> list, Continuation<? super GenerateObjectResponse<T>> continuation) {
        return withFirebaseAIExceptionHandling(new C05742(list, jsonSchema, null), continuation);
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$warmUp$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnDeviceGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$warmUp$2", f = "OnDeviceGenerativeModelProvider.kt", i = {}, l = {162, 163}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C05752 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        C05752(Continuation<? super C05752> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OnDeviceGenerativeModelProvider.this.new C05752(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C05752) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (r4.this$0.onDeviceModel.warmup(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L42
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r5 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                r1 = r4
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r4.label = r3
                r3 = 0
                java.lang.Object r5 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$ensureOnDeviceModelAvailable(r5, r3, r1)
                if (r5 != r0) goto L30
                goto L41
            L30:
                com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider r5 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.this
                com.google.firebase.ai.ondevice.interop.GenerativeModel r5 = com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.access$getOnDeviceModel$p(r5)
                r1 = r4
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r4.label = r2
                java.lang.Object r4 = r5.warmup(r1)
                if (r4 != r0) goto L42
            L41:
                return r0
            L42:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.C05752.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Object warmUp(Continuation<? super Unit> continuation) {
        Object objWithFirebaseAIExceptionHandling = withFirebaseAIExceptionHandling(new C05752(null), continuation);
        return objWithFirebaseAIExceptionHandling == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithFirebaseAIExceptionHandling : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object withFirebaseAIExceptionHandling(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C05761 c05761;
        if (continuation instanceof C05761) {
            c05761 = (C05761) continuation;
            if ((c05761.label & Integer.MIN_VALUE) != 0) {
                c05761.label -= Integer.MIN_VALUE;
            } else {
                c05761 = new C05761(continuation);
            }
        } else {
            c05761 = new C05761(continuation);
        }
        Object obj = c05761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05761.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            c05761.label = 1;
            Object objInvoke = function1.invoke(c05761);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        } catch (Throwable th) {
            throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        if (r8 == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ensureOnDeviceModelAvailable(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r8
            com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$ensureOnDeviceModelAvailable$1 r0 = (com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$ensureOnDeviceModelAvailable$1 r0 = new com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$ensureOnDeviceModelAvailable$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L3c
            if (r2 == r3) goto L36
            if (r2 != r5) goto L2e
            kotlin.ResultKt.throwOnFailure(r8)
            goto L71
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            boolean r7 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4c
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            com.google.firebase.ai.ondevice.interop.GenerativeModel r8 = r6.onDeviceModel
            r0.Z$0 = r7
            r0.label = r3
            java.lang.Object r8 = r8.isAvailable(r0)
            if (r8 != r1) goto L4c
            goto L70
        L4c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L8d
            if (r7 == 0) goto L8a
            com.google.firebase.ai.OnDeviceConfig r7 = r6.onDeviceConfig
            java.lang.Boolean r7 = r7.getEnableThinking()
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 == 0) goto L8a
            com.google.firebase.ai.ondevice.interop.GenerativeModel r6 = r6.onDeviceModel
            r0.label = r5
            java.lang.Object r8 = r6.isThinkingModeAvailable(r0)
            if (r8 != r1) goto L71
        L70:
            return r1
        L71:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r6 = r8.booleanValue()
            if (r6 == 0) goto L7a
            goto L8a
        L7a:
            com.google.firebase.ai.type.FirebaseAIException$Companion r6 = com.google.firebase.ai.type.FirebaseAIException.INSTANCE
            com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceNotAvailableException r7 = new com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceNotAvailableException
            java.lang.String r8 = "Thinking mode is not available on the on-device model"
            r7.<init>(r8, r4, r5, r4)
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            com.google.firebase.ai.type.FirebaseAIException r6 = r6.from$com_google_firebase_ai_logic_firebase_ai(r7)
            throw r6
        L8a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L8d:
            com.google.firebase.ai.type.FirebaseAIException$Companion r6 = com.google.firebase.ai.type.FirebaseAIException.INSTANCE
            com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceNotAvailableException r7 = new com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceNotAvailableException
            java.lang.String r8 = "On-device model is not available"
            r7.<init>(r8, r4, r5, r4)
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            com.google.firebase.ai.type.FirebaseAIException r6 = r6.from$com_google_firebase_ai_logic_firebase_ai(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider.ensureOnDeviceModelAvailable(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object ensureOnDeviceModelAvailable$default(OnDeviceGenerativeModelProvider onDeviceGenerativeModelProvider, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return onDeviceGenerativeModelProvider.ensureOnDeviceModelAvailable(z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GenerateContentResponse toPublicResponse(com.google.firebase.ai.ondevice.interop.GenerateContentResponse response) {
        ArrayList arrayListEmptyList;
        if (!response.getCandidates().isEmpty()) {
            List<Candidate> candidates = response.getCandidates();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(candidates, 10));
            Iterator<T> it = candidates.iterator();
            while (it.hasNext()) {
                arrayList.add(com.google.firebase.ai.type.Candidate.INSTANCE.fromInterop((Candidate) it.next(), response.getThoughtProcess()));
            }
            arrayListEmptyList = arrayList;
        } else if (!response.getThoughtProcess().isEmpty()) {
            arrayListEmptyList = CollectionsKt.listOf(com.google.firebase.ai.type.Candidate.INSTANCE.fromInteropThought(response.getThoughtProcess()));
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        return new GenerateContentResponse(arrayListEmptyList, InferenceSource.ON_DEVICE, null, null, response.getModelVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GenerateContentRequest buildOnDeviceGenerateContentRequest(List<Content> prompt) {
        ArrayList parts;
        TextPart textPart;
        if (prompt.isEmpty()) {
            throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(new FirebaseAIOnDeviceInvalidRequestException(new IllegalArgumentException("Prompt is empty")));
        }
        if (prompt.size() == 1) {
            parts = ((Content) CollectionsKt.first((List) prompt)).getParts();
        } else {
            Log.w(TAG, "On-device model does not support multiple prompts, concatenating them instead");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = prompt.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, ((Content) it.next()).getParts());
            }
            parts = arrayList;
        }
        List<Part> list = parts;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            Part part = (Part) obj;
            if (!(part instanceof com.google.firebase.ai.type.TextPart) && !(part instanceof ImagePart)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (!arrayList3.isEmpty()) {
            FirebaseAIException.Companion companion = FirebaseAIException.INSTANCE;
            StringBuilder sb = new StringBuilder("On-device model does not support part types: ");
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(((Part) it2.next()).getClass().getSimpleName());
            }
            throw companion.from$com_google_firebase_ai_logic_firebase_ai(new FirebaseAIOnDeviceInvalidRequestException(new IllegalArgumentException(sb.append(arrayList5).toString())));
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof com.google.firebase.ai.type.TextPart) {
                arrayList6.add(obj2);
            }
        }
        ArrayList arrayList7 = arrayList6;
        if (arrayList7.size() > 1) {
            Log.w(TAG, "On-device model does not support multiple text parts, concatenating them instead");
        }
        if (arrayList7.isEmpty()) {
            throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(new FirebaseAIOnDeviceInvalidRequestException(new IllegalArgumentException("On-device model requires text as part of the prompt")));
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof ImagePart) {
                arrayList8.add(obj3);
            }
        }
        ArrayList arrayList9 = arrayList8;
        if (arrayList9.size() > 1) {
            throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(new FirebaseAIOnDeviceInvalidRequestException(new IllegalArgumentException("On-device model does not support multiple image parts")));
        }
        Content content = this.systemInstruction;
        if (content != null) {
            List<Part> parts2 = content.getParts();
            ArrayList arrayList10 = new ArrayList();
            for (Object obj4 : parts2) {
                if (obj4 instanceof com.google.firebase.ai.type.TextPart) {
                    arrayList10.add(obj4);
                }
            }
            ArrayList arrayList11 = arrayList10;
            if (arrayList11.size() < content.getParts().size()) {
                List<Part> parts3 = content.getParts();
                ArrayList arrayList12 = new ArrayList();
                for (Object obj5 : parts3) {
                    if (!(((Part) obj5) instanceof com.google.firebase.ai.type.TextPart)) {
                        arrayList12.add(obj5);
                    }
                }
                FirebaseAIException.Companion companion2 = FirebaseAIException.INSTANCE;
                StringBuilder sb2 = new StringBuilder("On-device model does not support non-text parts in systemInstruction: ");
                ArrayList arrayList13 = arrayList12;
                ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList13, 10));
                Iterator it3 = arrayList13.iterator();
                while (it3.hasNext()) {
                    arrayList14.add(((Part) it3.next()).getClass().getSimpleName());
                }
                throw companion2.from$com_google_firebase_ai_logic_firebase_ai(new FirebaseAIOnDeviceInvalidRequestException(new IllegalArgumentException(sb2.append(arrayList14).toString())));
            }
            if (arrayList11.size() > 1) {
                Log.w(TAG, "On-device model does not support multiple text parts in systemInstruction, concatenating them instead");
            }
            textPart = arrayList11.isEmpty() ? null : new TextPart(CollectionsKt.joinToString$default(arrayList11, "\n", null, null, 0, null, new Function1() { // from class: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj6) {
                    return OnDeviceGenerativeModelProvider.buildOnDeviceGenerateContentRequest$lambda$4$2((com.google.firebase.ai.type.TextPart) obj6);
                }
            }, 30, null));
        } else {
            textPart = null;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList7, "\n", null, null, 0, null, new Function1() { // from class: com.google.firebase.ai.generativemodel.OnDeviceGenerativeModelProvider$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj6) {
                return OnDeviceGenerativeModelProvider.buildOnDeviceGenerateContentRequest$lambda$5((com.google.firebase.ai.type.TextPart) obj6);
            }
        }, 30, null);
        ImagePart imagePart = (ImagePart) CollectionsKt.firstOrNull((List) arrayList9);
        return new GenerateContentRequest(new TextPart(strJoinToString$default), imagePart != null ? new com.google.firebase.ai.ondevice.interop.ImagePart(imagePart.getImage()) : null, this.onDeviceConfig.getTemperature(), this.onDeviceConfig.getTopK(), this.onDeviceConfig.getSeed(), Integer.valueOf(this.onDeviceConfig.getCandidateCount()), this.onDeviceConfig.getMaxOutputTokens(), textPart, this.onDeviceConfig.getEnableThinking());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildOnDeviceGenerateContentRequest$lambda$4$2(com.google.firebase.ai.type.TextPart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    static final CharSequence buildOnDeviceGenerateContentRequest$lambda$5(com.google.firebase.ai.type.TextPart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: OnDeviceGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/generativemodel/OnDeviceGenerativeModelProvider$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
