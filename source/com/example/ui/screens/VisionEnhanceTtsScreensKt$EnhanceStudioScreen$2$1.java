package com.example.ui.screens;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.viewmodel.ToolResultState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VisionEnhanceTtsScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.ui.screens.VisionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1", f = "VisionEnhanceTtsScreens.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class VisionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<ToolResultState> $aiState$delegate;
    final /* synthetic */ MutableState<Bitmap> $enhancedBmp$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    VisionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1(State<? extends ToolResultState> state, MutableState<Bitmap> mutableState, Continuation<? super VisionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1> continuation) {
        super(2, continuation);
        this.$aiState$delegate = state;
        this.$enhancedBmp$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VisionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1(this.$aiState$delegate, this.$enhancedBmp$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VisionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$1(this.$aiState$delegate) instanceof ToolResultState.ImageSuccess) {
                MutableState<Bitmap> mutableState = this.$enhancedBmp$delegate;
                ToolResultState toolResultStateEnhanceStudioScreen$lambda$1 = VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$1(this.$aiState$delegate);
                Intrinsics.checkNotNull(toolResultStateEnhanceStudioScreen$lambda$1, "null cannot be cast to non-null type com.example.viewmodel.ToolResultState.ImageSuccess");
                mutableState.setValue(((ToolResultState.ImageSuccess) toolResultStateEnhanceStudioScreen$lambda$1).getBitmap());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
