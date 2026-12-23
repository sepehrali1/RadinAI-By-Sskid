package com.example.ui.screens;

import androidx.compose.runtime.State;
import com.example.data.local.RadinSettings;
import com.example.viewmodel.RadinViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SettingsScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.ui.screens.SettingsScreensKt$NotificationSettingsScreen$1$1$1$2$1$1$1", f = "SettingsScreens.kt", i = {}, l = {630}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class SettingsScreensKt$NotificationSettingsScreen$1$1$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ State<RadinSettings> $settings$delegate;
    final /* synthetic */ RadinViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsScreensKt$NotificationSettingsScreen$1$1$1$2$1$1$1(RadinViewModel radinViewModel, boolean z, State<RadinSettings> state, Continuation<? super SettingsScreensKt$NotificationSettingsScreen$1$1$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = radinViewModel;
        this.$enabled = z;
        this.$settings$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsScreensKt$NotificationSettingsScreen$1$1$1$2$1$1$1(this.$viewModel, this.$enabled, this.$settings$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsScreensKt$NotificationSettingsScreen$1$1$1$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.$viewModel.getSettingsPrefs().setNotifications(this.$enabled, SettingsScreensKt.NotificationSettingsScreen$lambda$0(this.$settings$delegate).getNotifyMediaComplete(), SettingsScreensKt.NotificationSettingsScreen$lambda$0(this.$settings$delegate).getNotifyErrors(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
