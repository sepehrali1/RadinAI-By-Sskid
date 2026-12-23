package io.ktor.client.plugins.logging;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.http.auth.HttpAuthHeader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt", f = "Logging.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {147, 184}, m = "Logging$lambda$18$detectIfBinary", n = {"$this_createClientPlugin", "body", "contentLength", HttpAuthHeader.Parameters.Charset, "firstChunk", "isBinary", "channel", "isBinary", "firstReadSize"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "I$0", "I$1"})
final class LoggingKt$Logging$2$detectIfBinary$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    LoggingKt$Logging$2$detectIfBinary$1(Continuation<? super LoggingKt$Logging$2$detectIfBinary$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LoggingKt.Logging$lambda$18$detectIfBinary(null, null, null, null, null, this);
    }
}
