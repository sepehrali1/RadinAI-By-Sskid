package io.ktor.client.plugins.logging;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt", f = "Logging.kt", i = {0, 1, 1}, l = {446, 452}, m = "Logging$lambda$18$logResponseOkHttpFormat", n = {"response", "response", "origChannel"}, s = {"L$0", "L$0", "L$1"})
final class LoggingKt$Logging$2$logResponseOkHttpFormat$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    LoggingKt$Logging$2$logResponseOkHttpFormat$1(Continuation<? super LoggingKt$Logging$2$logResponseOkHttpFormat$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LoggingKt.Logging$lambda$18$logResponseOkHttpFormat(null, null, null, null, null, this);
    }
}
