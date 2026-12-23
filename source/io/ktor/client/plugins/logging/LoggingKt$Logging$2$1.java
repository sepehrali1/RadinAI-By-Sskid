package io.ktor.client.plugins.logging;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.HttpRequestBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/logging/SendHook$Context;", "request", "Lio/ktor/client/request/HttpRequestBuilder;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$1", f = "Logging.kt", i = {0, 0, 3, 3, 4}, l = {547, 555, 557, 568, 574}, m = "invokeSuspend", n = {"$this$on", "requestLogLines", "$this$on", "request", "request"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
final class LoggingKt$Logging$2$1 extends SuspendLambda implements Function3<SendHook.Context, HttpRequestBuilder, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Function1<HttpRequestBuilder, Boolean>> $filters;
    final /* synthetic */ LogLevel $level;
    final /* synthetic */ Logger $logger;
    final /* synthetic */ boolean $okHttpFormat;
    final /* synthetic */ List<SanitizedHeader> $sanitizedHeaders;
    final /* synthetic */ ClientPluginBuilder<LoggingConfig> $this_createClientPlugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LoggingKt$Logging$2$1(boolean z, Logger logger, List<? extends Function1<? super HttpRequestBuilder, Boolean>> list, List<SanitizedHeader> list2, LogLevel logLevel, ClientPluginBuilder<LoggingConfig> clientPluginBuilder, Continuation<? super LoggingKt$Logging$2$1> continuation) {
        super(3, continuation);
        this.$okHttpFormat = z;
        this.$logger = logger;
        this.$filters = list;
        this.$sanitizedHeaders = list2;
        this.$level = logLevel;
        this.$this_createClientPlugin = clientPluginBuilder;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(SendHook.Context context, HttpRequestBuilder httpRequestBuilder, Continuation<? super Unit> continuation) {
        LoggingKt$Logging$2$1 loggingKt$Logging$2$1 = new LoggingKt$Logging$2$1(this.$okHttpFormat, this.$logger, this.$filters, this.$sanitizedHeaders, this.$level, this.$this_createClientPlugin, continuation);
        loggingKt$Logging$2$1.L$0 = context;
        loggingKt$Logging$2$1.L$1 = httpRequestBuilder;
        return loggingKt$Logging$2$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #0 {all -> 0x0044, blocks: (B:19:0x003f, B:38:0x00c3, B:41:0x00d3), top: B:67:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:19:0x003f, B:38:0x00c3, B:41:0x00d3), top: B:67:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:58:0x011e A[Catch: all -> 0x0024, TRY_ENTER, TryCatch #1 {all -> 0x0024, blocks: (B:10:0x001f, B:58:0x011e, B:59:0x0122), top: B:67:0x000e }] */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e0, code lost:
    
        if (r1 == r0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012f, code lost:
    
        if (r5.proceedWith(r4, r1) == r0) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, io.ktor.client.request.HttpRequestBuilder] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.LoggingKt$Logging$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
