package io.ktor.client.plugins.logging;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.statement.HttpResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/logging/ResponseAfterEncodingHook$Context;", "response", "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$2", f = "Logging.kt", i = {0, 0, 0}, l = {585, 592}, m = "invokeSuspend", n = {"$this$on", "response", "responseLogLines"}, s = {"L$0", "L$1", "L$2"})
final class LoggingKt$Logging$2$2 extends SuspendLambda implements Function3<ResponseAfterEncodingHook.Context, HttpResponse, Continuation<? super Unit>, Object> {
    final /* synthetic */ LogLevel $level;
    final /* synthetic */ Logger $logger;
    final /* synthetic */ boolean $okHttpFormat;
    final /* synthetic */ List<SanitizedHeader> $sanitizedHeaders;
    final /* synthetic */ ClientPluginBuilder<LoggingConfig> $this_createClientPlugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoggingKt$Logging$2$2(boolean z, Logger logger, List<SanitizedHeader> list, LogLevel logLevel, ClientPluginBuilder<LoggingConfig> clientPluginBuilder, Continuation<? super LoggingKt$Logging$2$2> continuation) {
        super(3, continuation);
        this.$okHttpFormat = z;
        this.$logger = logger;
        this.$sanitizedHeaders = list;
        this.$level = logLevel;
        this.$this_createClientPlugin = clientPluginBuilder;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(ResponseAfterEncodingHook.Context context, HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        LoggingKt$Logging$2$2 loggingKt$Logging$2$2 = new LoggingKt$Logging$2$2(this.$okHttpFormat, this.$logger, this.$sanitizedHeaders, this.$level, this.$this_createClientPlugin, continuation);
        loggingKt$Logging$2$2.L$0 = context;
        loggingKt$Logging$2$2.L$1 = httpResponse;
        return loggingKt$Logging$2$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006a  */
    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009c, code lost:
    
        if (r5.proceedWith(r2, r20) == r1) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L1d
            if (r2 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r21)
            goto L9f
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1d:
            java.lang.Object r2 = r0.L$2
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.L$1
            io.ktor.client.statement.HttpResponse r4 = (io.ktor.client.statement.HttpResponse) r4
            java.lang.Object r5 = r0.L$0
            io.ktor.client.plugins.logging.ResponseAfterEncodingHook$Context r5 = (io.ktor.client.plugins.logging.ResponseAfterEncodingHook.Context) r5
            kotlin.ResultKt.throwOnFailure(r21)
            r10 = r2
            r2 = r21
            goto L62
        L30:
            kotlin.ResultKt.throwOnFailure(r21)
            java.lang.Object r2 = r0.L$0
            r5 = r2
            io.ktor.client.plugins.logging.ResponseAfterEncodingHook$Context r5 = (io.ktor.client.plugins.logging.ResponseAfterEncodingHook.Context) r5
            java.lang.Object r2 = r0.L$1
            r9 = r2
            io.ktor.client.statement.HttpResponse r9 = (io.ktor.client.statement.HttpResponse) r9
            boolean r2 = r0.$okHttpFormat
            if (r2 == 0) goto L9f
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r10 = r2
            java.util.List r10 = (java.util.List) r10
            java.util.List<io.ktor.client.plugins.logging.SanitizedHeader> r6 = r0.$sanitizedHeaders
            io.ktor.client.plugins.logging.LogLevel r7 = r0.$level
            io.ktor.client.plugins.api.ClientPluginBuilder<io.ktor.client.plugins.logging.LoggingConfig> r8 = r0.$this_createClientPlugin
            r11 = r0
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r0.L$0 = r5
            r0.L$1 = r9
            r0.L$2 = r10
            r0.label = r4
            java.lang.Object r2 = io.ktor.client.plugins.logging.LoggingKt.access$Logging$lambda$18$logResponseOkHttpFormat(r6, r7, r8, r9, r10, r11)
            if (r2 != r1) goto L61
            goto L9e
        L61:
            r4 = r9
        L62:
            io.ktor.client.statement.HttpResponse r2 = (io.ktor.client.statement.HttpResponse) r2
            int r6 = r10.size()
            if (r6 <= 0) goto L86
            io.ktor.client.plugins.logging.Logger r6 = r0.$logger
            r11 = r10
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.lang.String r7 = "\n"
            r12 = r7
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            r18 = 62
            r19 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            java.lang.String r7 = kotlin.collections.CollectionsKt.joinToString$default(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r6.log(r7)
        L86:
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r4 != 0) goto L9f
            r4 = r0
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6 = 0
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r0 = r5.proceedWith(r2, r4)
            if (r0 != r1) goto L9f
        L9e:
            return r1
        L9f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.LoggingKt$Logging$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
