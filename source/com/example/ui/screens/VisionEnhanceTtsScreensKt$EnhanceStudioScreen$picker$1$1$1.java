package com.example.ui.screens;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import com.example.util.MediaStorageHelper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VisionEnhanceTtsScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.ui.screens.VisionEnhanceTtsScreensKt$EnhanceStudioScreen$picker$1$1$1", f = "VisionEnhanceTtsScreens.kt", i = {1}, l = {242, 245}, m = "invokeSuspend", n = {"bmp"}, nl = {243, 247}, s = {"L$0"}, v = 2)
final class VisionEnhanceTtsScreensKt$EnhanceStudioScreen$picker$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableFloatState $brightness$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableFloatState $contrast$delegate;
    final /* synthetic */ MutableState<Bitmap> $enhancedBmp$delegate;
    final /* synthetic */ MutableState<Bitmap> $originalBmp$delegate;
    final /* synthetic */ MutableFloatState $saturation$delegate;
    final /* synthetic */ MutableFloatState $sharpen$delegate;
    final /* synthetic */ MutableState<Boolean> $upscale$delegate;
    final /* synthetic */ Uri $uri;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VisionEnhanceTtsScreensKt$EnhanceStudioScreen$picker$1$1$1(Context context, Uri uri, MutableState<Bitmap> mutableState, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, MutableFloatState mutableFloatState3, MutableFloatState mutableFloatState4, MutableState<Boolean> mutableState2, MutableState<Bitmap> mutableState3, Continuation<? super VisionEnhanceTtsScreensKt$EnhanceStudioScreen$picker$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$originalBmp$delegate = mutableState;
        this.$contrast$delegate = mutableFloatState;
        this.$brightness$delegate = mutableFloatState2;
        this.$saturation$delegate = mutableFloatState3;
        this.$sharpen$delegate = mutableFloatState4;
        this.$upscale$delegate = mutableState2;
        this.$enhancedBmp$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VisionEnhanceTtsScreensKt$EnhanceStudioScreen$picker$1$1$1(this.$context, this.$uri, this.$originalBmp$delegate, this.$contrast$delegate, this.$brightness$delegate, this.$saturation$delegate, this.$sharpen$delegate, this.$upscale$delegate, this.$enhancedBmp$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VisionEnhanceTtsScreensKt$EnhanceStudioScreen$picker$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Bitmap> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = MediaStorageHelper.INSTANCE.loadScaledBitmap(this.$context, this.$uri, 1280, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue((Bitmap) obj);
        return Unit.INSTANCE;
        Bitmap bitmap = (Bitmap) obj;
        this.$originalBmp$delegate.setValue(bitmap);
        if (bitmap != null) {
            MutableState<Bitmap> mutableState2 = this.$enhancedBmp$delegate;
            this.L$0 = SpillingKt.nullOutSpilledVariable(bitmap);
            this.L$1 = mutableState2;
            this.label = 2;
            Object objEnhanceBitmap = MediaStorageHelper.INSTANCE.enhanceBitmap(bitmap, VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$12(this.$contrast$delegate), VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$15(this.$brightness$delegate), VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$18(this.$saturation$delegate), VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$21(this.$sharpen$delegate), VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$24(this.$upscale$delegate), this);
            if (objEnhanceBitmap != coroutine_suspended) {
                mutableState = mutableState2;
                obj = objEnhanceBitmap;
                mutableState.setValue((Bitmap) obj);
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
