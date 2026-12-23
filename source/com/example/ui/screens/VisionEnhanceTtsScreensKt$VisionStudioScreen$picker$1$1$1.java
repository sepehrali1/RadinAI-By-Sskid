package com.example.ui.screens;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.example.util.MediaStorageHelper;
import com.google.api.Publishing;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VisionEnhanceTtsScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.ui.screens.VisionEnhanceTtsScreensKt$VisionStudioScreen$picker$1$1$1", f = "VisionEnhanceTtsScreens.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, nl = {Publishing.API_SHORT_NAME_FIELD_NUMBER}, s = {}, v = 2)
final class VisionEnhanceTtsScreensKt$VisionStudioScreen$picker$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Bitmap> $selectedBitmap$delegate;
    final /* synthetic */ Uri $uri;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VisionEnhanceTtsScreensKt$VisionStudioScreen$picker$1$1$1(Context context, Uri uri, MutableState<Bitmap> mutableState, Continuation<? super VisionEnhanceTtsScreensKt$VisionStudioScreen$picker$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$selectedBitmap$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VisionEnhanceTtsScreensKt$VisionStudioScreen$picker$1$1$1(this.$context, this.$uri, this.$selectedBitmap$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VisionEnhanceTtsScreensKt$VisionStudioScreen$picker$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Bitmap> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableState<Bitmap> mutableState2 = this.$selectedBitmap$delegate;
            this.L$0 = mutableState2;
            this.label = 1;
            Object objLoadScaledBitmap = MediaStorageHelper.INSTANCE.loadScaledBitmap(this.$context, this.$uri, 1280, this);
            if (objLoadScaledBitmap == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objLoadScaledBitmap;
            mutableState = mutableState2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue((Bitmap) obj);
        return Unit.INSTANCE;
    }
}
