package com.example.util;

import android.content.Context;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.util.Locale;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TtsController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0016JH\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u00112\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u00112\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010%JH\u0010&\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0018\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u00180\u0015J\u0006\u0010)\u001a\u00020\u0018J\u0006\u0010*\u001a\u00020\u0018R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\"\u0010\u0014\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0000¨\u0006+"}, d2 = {"Lcom/example/util/TtsController;", "Landroid/speech/tts/TextToSpeech$OnInitListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "tts", "Landroid/speech/tts/TextToSpeech;", "_isReady", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isReady", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_isSpeaking", "isSpeaking", "_activeUtteranceId", "", "activeUtteranceId", "getActiveUtteranceId", "onFileExportCallback", "Lkotlin/Function1;", "Lkotlin/Result;", "Ljava/io/File;", "", "pendingExportFile", "onInit", NotificationCompat.CATEGORY_STATUS, "", "speak", ContentType.Text.TYPE, "languageCode", "rate", "", "pitch", "utteranceId", "onDone", "Lkotlin/Function0;", "synthesizeToFile", "outputFile", "onComplete", "stop", "shutdown", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TtsController implements TextToSpeech.OnInitListener {
    public static final int $stable = 8;
    private final MutableStateFlow<String> _activeUtteranceId;
    private final MutableStateFlow<Boolean> _isReady;
    private final MutableStateFlow<Boolean> _isSpeaking;
    private final StateFlow<String> activeUtteranceId;
    private final StateFlow<Boolean> isReady;
    private final StateFlow<Boolean> isSpeaking;
    private Function1<? super Result<? extends File>, Unit> onFileExportCallback;
    private File pendingExportFile;
    private final TextToSpeech tts;

    public TtsController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.tts = new TextToSpeech(context.getApplicationContext(), this);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._isReady = MutableStateFlow;
        this.isReady = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._isSpeaking = MutableStateFlow2;
        this.isSpeaking = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<String> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._activeUtteranceId = MutableStateFlow3;
        this.activeUtteranceId = FlowKt.asStateFlow(MutableStateFlow3);
    }

    public final StateFlow<Boolean> isReady() {
        return this.isReady;
    }

    public final StateFlow<Boolean> isSpeaking() {
        return this.isSpeaking;
    }

    public final StateFlow<String> getActiveUtteranceId() {
        return this.activeUtteranceId;
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public void onInit(int status) {
        if (status == 0) {
            this._isReady.setValue(true);
            this.tts.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.example.util.TtsController.onInit.1
                @Override // android.speech.tts.UtteranceProgressListener
                public void onStart(String utteranceId) {
                    TtsController.this._isSpeaking.setValue(true);
                    TtsController.this._activeUtteranceId.setValue(utteranceId);
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onDone(String utteranceId) {
                    TtsController.this._isSpeaking.setValue(false);
                    TtsController.this._activeUtteranceId.setValue(null);
                    if (utteranceId == null || !StringsKt.startsWith$default(utteranceId, "export_", false, 2, (Object) null)) {
                        return;
                    }
                    File file = TtsController.this.pendingExportFile;
                    Function1 function1 = TtsController.this.onFileExportCallback;
                    TtsController.this.pendingExportFile = null;
                    TtsController.this.onFileExportCallback = null;
                    if (file == null || !file.exists()) {
                        if (function1 != null) {
                            Result.Companion companion = Result.INSTANCE;
                            function1.invoke(Result.m9344boximpl(Result.m9345constructorimpl(ResultKt.createFailure(new IllegalStateException("Audio file export failed.")))));
                            return;
                        }
                        return;
                    }
                    if (function1 != null) {
                        Result.Companion companion2 = Result.INSTANCE;
                        function1.invoke(Result.m9344boximpl(Result.m9345constructorimpl(file)));
                    }
                }

                @Override // android.speech.tts.UtteranceProgressListener
                @Deprecated(message = "Deprecated in Java")
                public void onError(String utteranceId) {
                    TtsController.this._isSpeaking.setValue(false);
                    TtsController.this._activeUtteranceId.setValue(null);
                    if (utteranceId == null || !StringsKt.startsWith$default(utteranceId, "export_", false, 2, (Object) null)) {
                        return;
                    }
                    Function1 function1 = TtsController.this.onFileExportCallback;
                    TtsController.this.pendingExportFile = null;
                    TtsController.this.onFileExportCallback = null;
                    if (function1 != null) {
                        Result.Companion companion = Result.INSTANCE;
                        function1.invoke(Result.m9344boximpl(Result.m9345constructorimpl(ResultKt.createFailure(new IllegalStateException("TTS synthesis failed.")))));
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void speak$default(TtsController ttsController, String str, String str2, float f, float f2, String str3, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "fa";
        }
        String str4 = str2;
        float f3 = (i & 4) != 0 ? 1.0f : f;
        float f4 = (i & 8) != 0 ? 1.0f : f2;
        if ((i & 16) != 0) {
            str3 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str3, "toString(...)");
        }
        String str5 = str3;
        if ((i & 32) != 0) {
            function0 = null;
        }
        ttsController.speak(str, str4, f3, f4, str5, function0);
    }

    public final void speak(String text, String languageCode, float rate, float pitch, final String utteranceId, final Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
        if (this._isReady.getValue().booleanValue()) {
            String string = StringsKt.trim((CharSequence) new Regex("[#*_`~>|]").replace(new Regex("```[\\s\\S]*?```").replace(text, ServerSentEventKt.SPACE), ServerSentEventKt.SPACE)).toString();
            if (StringsKt.isBlank(string)) {
                return;
            }
            int language = this.tts.setLanguage(Intrinsics.areEqual(languageCode, "fa") ? Locale.forLanguageTag("fa-IR") : Locale.US);
            if (language == -2 || language == -1) {
                this.tts.setLanguage(Locale.US);
            }
            this.tts.setSpeechRate(RangesKt.coerceIn(rate, 0.5f, 2.0f));
            this.tts.setPitch(RangesKt.coerceIn(pitch, 0.6f, 1.5f));
            if (onDone != null) {
                this.tts.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.example.util.TtsController.speak.1
                    @Override // android.speech.tts.UtteranceProgressListener
                    public void onStart(String id) {
                        TtsController.this._isSpeaking.setValue(true);
                        TtsController.this._activeUtteranceId.setValue(id);
                    }

                    @Override // android.speech.tts.UtteranceProgressListener
                    public void onDone(String id) {
                        TtsController.this._isSpeaking.setValue(false);
                        TtsController.this._activeUtteranceId.setValue(null);
                        if (Intrinsics.areEqual(id, utteranceId)) {
                            onDone.invoke();
                        }
                    }

                    @Override // android.speech.tts.UtteranceProgressListener
                    @Deprecated(message = "Deprecated in Java")
                    public void onError(String id) {
                        TtsController.this._isSpeaking.setValue(false);
                        TtsController.this._activeUtteranceId.setValue(null);
                    }
                });
            }
            this.tts.speak(StringsKt.take(string, 3900), 0, null, utteranceId);
        }
    }

    public final void synthesizeToFile(String text, File outputFile, String languageCode, float rate, float pitch, Function1<? super Result<? extends File>, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (!this._isReady.getValue().booleanValue()) {
            Result.Companion companion = Result.INSTANCE;
            onComplete.invoke(Result.m9344boximpl(Result.m9345constructorimpl(ResultKt.createFailure(new IllegalStateException("TTS engine is still initializing.")))));
            return;
        }
        int language = this.tts.setLanguage(Intrinsics.areEqual(languageCode, "fa") ? Locale.forLanguageTag("fa-IR") : Locale.US);
        if (language == -2 || language == -1) {
            this.tts.setLanguage(Locale.US);
        }
        this.tts.setSpeechRate(RangesKt.coerceIn(rate, 0.5f, 2.0f));
        this.tts.setPitch(RangesKt.coerceIn(pitch, 0.6f, 1.5f));
        this.pendingExportFile = outputFile;
        this.onFileExportCallback = onComplete;
        this.tts.synthesizeToFile(StringsKt.take(text, 3900), (Bundle) null, outputFile, "export_" + System.currentTimeMillis());
    }

    public final void stop() {
        this.tts.stop();
        this._isSpeaking.setValue(false);
        this._activeUtteranceId.setValue(null);
    }

    public final void shutdown() {
        this.tts.stop();
        this.tts.shutdown();
    }
}
