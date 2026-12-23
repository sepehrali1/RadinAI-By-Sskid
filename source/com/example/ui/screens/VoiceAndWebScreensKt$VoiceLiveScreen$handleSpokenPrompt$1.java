package com.example.ui.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.example.data.local.RadinSettings;
import com.example.data.model.SpeedMode;
import com.example.data.remote.GeminiEngine;
import com.example.util.TtsController;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceAndWebScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.ui.screens.VoiceAndWebScreensKt$VoiceLiveScreen$handleSpokenPrompt$1", f = "VoiceAndWebScreens.kt", i = {0}, l = {117}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_SYSTEM}, nl = {118}, s = {"L$0"}, v = 2)
final class VoiceAndWebScreensKt$VoiceLiveScreen$handleSpokenPrompt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $errorText$delegate;
    final /* synthetic */ MutableState<Boolean> $isThinking$delegate;
    final /* synthetic */ MutableState<String> $lastAiText$delegate;
    final /* synthetic */ State<RadinSettings> $settings$delegate;
    final /* synthetic */ String $spoken;
    final /* synthetic */ RadinViewModel $viewModel;
    final /* synthetic */ MutableState<String> $voiceLang$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceAndWebScreensKt$VoiceLiveScreen$handleSpokenPrompt$1(RadinViewModel radinViewModel, String str, State<RadinSettings> state, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super VoiceAndWebScreensKt$VoiceLiveScreen$handleSpokenPrompt$1> continuation) {
        super(2, continuation);
        this.$viewModel = radinViewModel;
        this.$spoken = str;
        this.$settings$delegate = state;
        this.$voiceLang$delegate = mutableState;
        this.$lastAiText$delegate = mutableState2;
        this.$errorText$delegate = mutableState3;
        this.$isThinking$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceAndWebScreensKt$VoiceLiveScreen$handleSpokenPrompt$1(this.$viewModel, this.$spoken, this.$settings$delegate, this.$voiceLang$delegate, this.$lastAiText$delegate, this.$errorText$delegate, this.$isThinking$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceAndWebScreensKt$VoiceLiveScreen$handleSpokenPrompt$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = "You are " + VoiceAndWebScreensKt.VoiceLiveScreen$lambda$1(this.$settings$delegate).getAssistantName() + " in a natural live voice conversation. Reply concisely (2-4 spoken sentences) in " + (Intrinsics.areEqual(VoiceAndWebScreensKt.VoiceLiveScreen$lambda$4(this.$voiceLang$delegate), "fa") ? "Persian (Farsi)" : "English") + " without markdown symbols.";
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                obj = GeminiEngine.generateSingleText$default(this.$viewModel.getGemini(), this.$spoken, str, SpeedMode.FAST, null, this, 8, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str2 = (String) obj;
            this.$lastAiText$delegate.setValue(str2);
            TtsController.speak$default(this.$viewModel.getTts(), str2, VoiceAndWebScreensKt.VoiceLiveScreen$lambda$4(this.$voiceLang$delegate), VoiceAndWebScreensKt.VoiceLiveScreen$lambda$1(this.$settings$delegate).getVoiceRate(), VoiceAndWebScreensKt.VoiceLiveScreen$lambda$1(this.$settings$delegate).getVoicePitch(), null, null, 48, null);
        } catch (Exception e) {
            MutableState<String> mutableState = this.$errorText$delegate;
            String localizedMessage = e.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "Voice turn failed.";
            }
            mutableState.setValue(localizedMessage);
        } finally {
            VoiceAndWebScreensKt.VoiceLiveScreen$lambda$14(this.$isThinking$delegate, false);
        }
        return Unit.INSTANCE;
    }
}
