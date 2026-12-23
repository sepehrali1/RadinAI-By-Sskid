package io.ktor.client.plugins.logging;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$responseObserver$1$2", f = "Logging.kt", i = {0}, l = {656, 657}, m = "invokeSuspend", n = {"callLogger"}, s = {"L$0"})
final class LoggingKt$Logging$2$responseObserver$1$2 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
    final /* synthetic */ LogLevel $level;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoggingKt$Logging$2$responseObserver$1$2(LogLevel logLevel, Continuation<? super LoggingKt$Logging$2$responseObserver$1$2> continuation) {
        super(2, continuation);
        this.$level = logLevel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoggingKt$Logging$2$responseObserver$1$2 loggingKt$Logging$2$responseObserver$1$2 = new LoggingKt$Logging$2$responseObserver$1$2(this.$level, continuation);
        loggingKt$Logging$2$responseObserver$1$2.L$0 = obj;
        return loggingKt$Logging$2$responseObserver$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        return ((LoggingKt$Logging$2$responseObserver$1$2) create(httpResponse, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
    
        if (r1.closeResponseLog(r5) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L71
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            java.lang.Object r1 = r5.L$0
            io.ktor.client.plugins.logging.HttpClientCallLogger r1 = (io.ktor.client.plugins.logging.HttpClientCallLogger) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L62
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            io.ktor.client.statement.HttpResponse r6 = (io.ktor.client.statement.HttpResponse) r6
            io.ktor.client.plugins.logging.LogLevel r1 = r5.$level
            io.ktor.client.plugins.logging.LogLevel r4 = io.ktor.client.plugins.logging.LogLevel.NONE
            if (r1 == r4) goto L74
            io.ktor.client.call.HttpClientCall r1 = r6.getCall()
            io.ktor.util.Attributes r1 = r1.getAttributes()
            io.ktor.util.AttributeKey r4 = io.ktor.client.plugins.logging.LoggingKt.access$getDisableLogging$p()
            boolean r1 = r1.contains(r4)
            if (r1 == 0) goto L42
            goto L74
        L42:
            io.ktor.client.call.HttpClientCall r1 = r6.getCall()
            io.ktor.util.Attributes r1 = r1.getAttributes()
            io.ktor.util.AttributeKey r4 = io.ktor.client.plugins.logging.LoggingKt.access$getClientCallLogger$p()
            java.lang.Object r1 = r1.get(r4)
            io.ktor.client.plugins.logging.HttpClientCallLogger r1 = (io.ktor.client.plugins.logging.HttpClientCallLogger) r1
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.L$0 = r1
            r5.label = r3
            java.lang.Object r6 = io.ktor.client.plugins.logging.LoggingUtilsKt.logResponseBody(r1, r6, r4)
            if (r6 != r0) goto L62
            goto L70
        L62:
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r3 = 0
            r5.L$0 = r3
            r5.label = r2
            java.lang.Object r5 = r1.closeResponseLog(r6)
            if (r5 != r0) goto L71
        L70:
            return r0
        L71:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L74:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.LoggingKt$Logging$2$responseObserver$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
