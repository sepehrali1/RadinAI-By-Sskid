package io.ktor.client.plugins.logging;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import io.ktor.client.call.HttpClientCall;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/logging/ReceiveHook$Context;", NotificationCompat.CATEGORY_CALL, "Lio/ktor/client/call/HttpClientCall;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$4", f = "Logging.kt", i = {0, 1, 1, 2}, l = {633, 638, 639}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_CALL, "cause", "callLogger", "cause"}, s = {"L$0", "L$0", "L$1", "L$0"})
final class LoggingKt$Logging$2$4 extends SuspendLambda implements Function3<ReceiveHook.Context, HttpClientCall, Continuation<? super Unit>, Object> {
    final /* synthetic */ LogLevel $level;
    final /* synthetic */ boolean $okHttpFormat;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoggingKt$Logging$2$4(boolean z, LogLevel logLevel, Continuation<? super LoggingKt$Logging$2$4> continuation) {
        super(3, continuation);
        this.$okHttpFormat = z;
        this.$level = logLevel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(ReceiveHook.Context context, HttpClientCall httpClientCall, Continuation<? super Unit> continuation) {
        LoggingKt$Logging$2$4 loggingKt$Logging$2$4 = new LoggingKt$Logging$2$4(this.$okHttpFormat, this.$level, continuation);
        loggingKt$Logging$2$4.L$0 = context;
        loggingKt$Logging$2$4.L$1 = httpClientCall;
        return loggingKt$Logging$2$4.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [io.ktor.client.call.HttpClientCall] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        HttpClientCallLogger httpClientCallLogger;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        try {
            if (r1 == 0) {
                ResultKt.throwOnFailure(obj);
                ReceiveHook.Context context = (ReceiveHook.Context) this.L$0;
                HttpClientCall httpClientCall = (HttpClientCall) this.L$1;
                if (this.$okHttpFormat) {
                    return Unit.INSTANCE;
                }
                if (this.$level == LogLevel.NONE || httpClientCall.getAttributes().contains(LoggingKt.DisableLogging)) {
                    return Unit.INSTANCE;
                }
                this.L$0 = httpClientCall;
                this.label = 1;
                obj = context.proceed(this);
                r1 = httpClientCall;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (r1 != 1) {
                    if (r1 != 2) {
                        if (r1 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        throw th;
                    }
                    httpClientCallLogger = (HttpClientCallLogger) this.L$1;
                    Throwable th2 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    th = th2;
                    this.L$0 = th;
                    this.L$1 = null;
                    this.label = 3;
                    if (httpClientCallLogger.closeResponseLog(this) != coroutine_suspended) {
                        throw th;
                    }
                    return coroutine_suspended;
                }
                HttpClientCall httpClientCall2 = (HttpClientCall) this.L$0;
                ResultKt.throwOnFailure(obj);
                r1 = httpClientCall2;
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            StringBuilder sb = new StringBuilder();
            HttpClientCallLogger httpClientCallLogger2 = (HttpClientCallLogger) r1.getAttributes().get(LoggingKt.ClientCallLogger);
            LoggingKt.Logging$lambda$18$logResponseException(this.$level, sb, r1.getRequest(), th);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.L$0 = th;
            this.L$1 = httpClientCallLogger2;
            this.label = 2;
            if (httpClientCallLogger2.logResponseException(string, this) != coroutine_suspended) {
                httpClientCallLogger = httpClientCallLogger2;
            }
        }
    }
}
