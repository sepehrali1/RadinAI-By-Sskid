package com.google.firebase.ai.generativemodel;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.ai.type.GenerateContentResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: FallbackGenerativeModelProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "com/google/firebase/ai/generativemodel/FallbackGenerativeModelProvider$withFlowFallback$1"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1", f = "FallbackGenerativeModelProvider.kt", i = {0, 0}, l = {133, 145}, m = "invokeSuspend", n = {"$this$flow", "hasEmitted"}, s = {"L$0", "L$1"}, v = 1)
public final class FallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1 extends SuspendLambda implements Function2<FlowCollector<? super GenerateContentResponse>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $methodName;
    final /* synthetic */ List $prompt$inlined;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FallbackGenerativeModelProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1(FallbackGenerativeModelProvider fallbackGenerativeModelProvider, String str, Continuation continuation, List list) {
        super(2, continuation);
        this.this$0 = fallbackGenerativeModelProvider;
        this.$methodName = str;
        this.$prompt$inlined = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1 fallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1 = new FallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1(this.this$0, this.$methodName, continuation, this.$prompt$inlined);
        fallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1.L$0 = obj;
        return fallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super GenerateContentResponse> flowCollector, Continuation<? super Unit> continuation) {
        return ((FallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r9, r5, r8) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e0, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r3, r8.this$0.getFallbackModel().generateContentStream(r8.$prompt$inlined), r8) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e2, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$generateContentStream$$inlined$withFlowFallback$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: FallbackGenerativeModelProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it", "com/google/firebase/ai/generativemodel/FallbackGenerativeModelProvider$withFlowFallback$1$defaultFlow$1"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.generativemodel.FallbackGenerativeModelProvider$withFlowFallback$1$defaultFlow$1", f = "FallbackGenerativeModelProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<GenerateContentResponse, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $hasEmitted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.BooleanRef booleanRef, Continuation continuation) {
            super(2, continuation);
            this.$hasEmitted = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$hasEmitted, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(GenerateContentResponse generateContentResponse, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(generateContentResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$hasEmitted.element = true;
            return Unit.INSTANCE;
        }
    }
}
