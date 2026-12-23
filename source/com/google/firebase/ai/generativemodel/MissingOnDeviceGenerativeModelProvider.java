package com.google.firebase.ai.generativemodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceNotAvailableException;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.CountTokensResponse;
import com.google.firebase.ai.type.FirebaseAIException;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.GenerateObjectResponse;
import com.google.firebase.ai.type.JsonSchema;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: MissingOnDeviceGenerativeModelProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0002\u0010\tJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J:\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00100\u000f\"\b\b\u0000\u0010\u0010*\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00132\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/ai/generativemodel/MissingOnDeviceGenerativeModelProvider;", "Lcom/google/firebase/ai/generativemodel/GenerativeModelProvider;", "<init>", "()V", "generateContent", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "", "Lcom/google/firebase/ai/type/Content;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countTokens", "Lcom/google/firebase/ai/type/CountTokensResponse;", "generateContentStream", "Lkotlinx/coroutines/flow/Flow;", "generateObject", "Lcom/google/firebase/ai/type/GenerateObjectResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "jsonSchema", "Lcom/google/firebase/ai/type/JsonSchema;", "(Lcom/google/firebase/ai/type/JsonSchema;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "warmUp", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class MissingOnDeviceGenerativeModelProvider implements GenerativeModelProvider {
    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Object generateContent(List<Content> list, Continuation<? super GenerateContentResponse> continuation) {
        throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(new FirebaseAIOnDeviceNotAvailableException("On-device model is not available", null, 2, null));
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Object countTokens(List<Content> list, Continuation<? super CountTokensResponse> continuation) {
        throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(new FirebaseAIOnDeviceNotAvailableException("On-device model is not available", null, 2, null));
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.MissingOnDeviceGenerativeModelProvider$generateContentStream$1, reason: invalid class name */
    /* JADX INFO: compiled from: MissingOnDeviceGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/google/firebase/ai/type/GenerateContentResponse;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.MissingOnDeviceGenerativeModelProvider$generateContentStream$1", f = "MissingOnDeviceGenerativeModelProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super GenerateContentResponse>, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super GenerateContentResponse> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(new FirebaseAIOnDeviceNotAvailableException("On-device model is not available", null, 2, null));
        }
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Flow<GenerateContentResponse> generateContentStream(List<Content> prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return FlowKt.flow(new AnonymousClass1(null));
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public <T> Object generateObject(JsonSchema<T> jsonSchema, List<Content> list, Continuation<? super GenerateObjectResponse<T>> continuation) {
        throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(new FirebaseAIOnDeviceNotAvailableException("On-device model is not available", null, 2, null));
    }

    @Override // com.google.firebase.ai.generativemodel.GenerativeModelProvider
    public Object warmUp(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
