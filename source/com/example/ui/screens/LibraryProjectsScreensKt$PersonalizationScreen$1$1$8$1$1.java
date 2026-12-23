package com.example.ui.screens;

import androidx.compose.runtime.MutableState;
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

/* JADX INFO: compiled from: LibraryProjectsScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.ui.screens.LibraryProjectsScreensKt$PersonalizationScreen$1$1$8$1$1", f = "LibraryProjectsScreens.kt", i = {}, l = {452}, m = "invokeSuspend", n = {}, nl = {453}, s = {}, v = 2)
final class LibraryProjectsScreensKt$PersonalizationScreen$1$1$8$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $assistantName$delegate;
    final /* synthetic */ MutableState<String> $customInst$delegate;
    final /* synthetic */ boolean $isFa;
    final /* synthetic */ MutableState<String> $length$delegate;
    final /* synthetic */ MutableState<Boolean> $memoryEnabled$delegate;
    final /* synthetic */ MutableState<String> $tone$delegate;
    final /* synthetic */ RadinViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LibraryProjectsScreensKt$PersonalizationScreen$1$1$8$1$1(RadinViewModel radinViewModel, boolean z, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, Continuation<? super LibraryProjectsScreensKt$PersonalizationScreen$1$1$8$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = radinViewModel;
        this.$isFa = z;
        this.$assistantName$delegate = mutableState;
        this.$tone$delegate = mutableState2;
        this.$length$delegate = mutableState3;
        this.$customInst$delegate = mutableState4;
        this.$memoryEnabled$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LibraryProjectsScreensKt$PersonalizationScreen$1$1$8$1$1(this.$viewModel, this.$isFa, this.$assistantName$delegate, this.$tone$delegate, this.$length$delegate, this.$customInst$delegate, this.$memoryEnabled$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LibraryProjectsScreensKt$PersonalizationScreen$1$1$8$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.$viewModel.getSettingsPrefs().setPersonalization(LibraryProjectsScreensKt.PersonalizationScreen$lambda$3(this.$assistantName$delegate), LibraryProjectsScreensKt.PersonalizationScreen$lambda$6(this.$tone$delegate), LibraryProjectsScreensKt.PersonalizationScreen$lambda$9(this.$length$delegate), LibraryProjectsScreensKt.PersonalizationScreen$lambda$12(this.$customInst$delegate), LibraryProjectsScreensKt.PersonalizationScreen$lambda$15(this.$memoryEnabled$delegate), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$viewModel.showToast(this.$isFa ? "تنظیمات شخصی\u200cسازی ذخیره شد" : "Saved personalization");
        return Unit.INSTANCE;
    }
}
