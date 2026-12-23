package com.example.ui.screens;

import android.content.Context;
import android.graphics.Bitmap;
import com.example.util.MediaStorageHelper;
import com.example.viewmodel.RadinViewModel;
import com.example.viewmodel.ToolResultState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CreateHubAndStudios.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.ui.screens.CreateHubAndStudiosKt$ImageStudioScreen$1$1$10$1$1$1$1$1", f = "CreateHubAndStudios.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, nl = {429}, s = {}, v = 2)
final class CreateHubAndStudiosKt$ImageStudioScreen$1$1$10$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $isFa;
    final /* synthetic */ ToolResultState $s;
    final /* synthetic */ RadinViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateHubAndStudiosKt$ImageStudioScreen$1$1$10$1$1$1$1$1(Context context, ToolResultState toolResultState, RadinViewModel radinViewModel, boolean z, Continuation<? super CreateHubAndStudiosKt$ImageStudioScreen$1$1$10$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$s = toolResultState;
        this.$viewModel = radinViewModel;
        this.$isFa = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreateHubAndStudiosKt$ImageStudioScreen$1$1$10$1$1$1$1$1(this.$context, this.$s, this.$viewModel, this.$isFa, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CreateHubAndStudiosKt$ImageStudioScreen$1$1$10$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM8905saveBitmapToGalleryBWLJW6A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaStorageHelper mediaStorageHelper = MediaStorageHelper.INSTANCE;
            Context context = this.$context;
            Bitmap bitmap = ((ToolResultState.ImageSuccess) this.$s).getBitmap();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.label = 1;
            objM8905saveBitmapToGalleryBWLJW6A = mediaStorageHelper.m8905saveBitmapToGalleryBWLJW6A(context, bitmap, "RADIN_" + jCurrentTimeMillis, this);
            if (objM8905saveBitmapToGalleryBWLJW6A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM8905saveBitmapToGalleryBWLJW6A = ((Result) obj).getValue();
        }
        RadinViewModel radinViewModel = this.$viewModel;
        boolean z = this.$isFa;
        if (Result.m9352isSuccessimpl(objM8905saveBitmapToGalleryBWLJW6A)) {
            radinViewModel.showToast(z ? "در گالری ذخیره شد" : "Saved to Gallery");
        }
        RadinViewModel radinViewModel2 = this.$viewModel;
        Throwable thM9348exceptionOrNullimpl = Result.m9348exceptionOrNullimpl(objM8905saveBitmapToGalleryBWLJW6A);
        if (thM9348exceptionOrNullimpl != null) {
            String localizedMessage = thM9348exceptionOrNullimpl.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "Save failed";
            }
            radinViewModel2.showToast(localizedMessage);
        }
        return Unit.INSTANCE;
    }
}
