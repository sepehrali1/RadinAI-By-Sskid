package com.example;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.example.viewmodel.RadinViewModel;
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

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.MainActivityKt$RadinAuthenticatedShell$1$1", f = "MainActivity.kt", i = {0}, l = {183}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_MESSAGE}, nl = {184}, s = {"L$0"}, v = 2)
final class MainActivityKt$RadinAuthenticatedShell$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnackbarHostState $snackbarHostState;
    final /* synthetic */ State<String> $toastMessage$delegate;
    final /* synthetic */ RadinViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$RadinAuthenticatedShell$1$1(SnackbarHostState snackbarHostState, RadinViewModel radinViewModel, State<String> state, Continuation<? super MainActivityKt$RadinAuthenticatedShell$1$1> continuation) {
        super(2, continuation);
        this.$snackbarHostState = snackbarHostState;
        this.$viewModel = radinViewModel;
        this.$toastMessage$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$RadinAuthenticatedShell$1$1(this.$snackbarHostState, this.$viewModel, this.$toastMessage$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$RadinAuthenticatedShell$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strRadinAuthenticatedShell$lambda$5 = MainActivityKt.RadinAuthenticatedShell$lambda$5(this.$toastMessage$delegate);
            if (strRadinAuthenticatedShell$lambda$5 == null) {
                return Unit.INSTANCE;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(strRadinAuthenticatedShell$lambda$5);
            this.label = 1;
            if (SnackbarHostState.showSnackbar$default(this.$snackbarHostState, strRadinAuthenticatedShell$lambda$5, null, false, null, this, 14, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$viewModel.clearToast();
        return Unit.INSTANCE;
    }
}
