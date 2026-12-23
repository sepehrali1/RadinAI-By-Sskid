package com.example.ui.screens;

import android.net.Uri;
import com.example.data.local.SettingsPreferences;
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
@DebugMetadata(c = "com.example.ui.screens.SettingsScreensKt$AppearanceSettingsScreen$wallpaperPicker$1$1$1", f = "SettingsScreens.kt", i = {}, l = {390}, m = "invokeSuspend", n = {}, nl = {391}, s = {}, v = 2)
final class SettingsScreensKt$AppearanceSettingsScreen$wallpaperPicker$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $uri;
    final /* synthetic */ RadinViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsScreensKt$AppearanceSettingsScreen$wallpaperPicker$1$1$1(RadinViewModel radinViewModel, Uri uri, Continuation<? super SettingsScreensKt$AppearanceSettingsScreen$wallpaperPicker$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = radinViewModel;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsScreensKt$AppearanceSettingsScreen$wallpaperPicker$1$1$1(this.$viewModel, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsScreensKt$AppearanceSettingsScreen$wallpaperPicker$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SettingsPreferences settingsPrefs = this.$viewModel.getSettingsPrefs();
            Uri uri = this.$uri;
            String string = uri != null ? uri.toString() : null;
            this.label = 1;
            if (settingsPrefs.setWallpaperUri(string, this) == coroutine_suspended) {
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
