package io.ktor.client.plugins.logging;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt", f = "Logging.kt", i = {2, 2, 3, 3}, l = {236, 241, 256, 269}, m = "Logging$lambda$18$logOutgoingContent", n = {"content", "origChannel", "content", "origChannel"}, s = {"L$0", "L$1", "L$0", "L$1"})
final class LoggingKt$Logging$2$logOutgoingContent$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    LoggingKt$Logging$2$logOutgoingContent$1(Continuation<? super LoggingKt$Logging$2$logOutgoingContent$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LoggingKt.Logging$lambda$18$logOutgoingContent(null, null, null, null, null, null, this);
    }
}
