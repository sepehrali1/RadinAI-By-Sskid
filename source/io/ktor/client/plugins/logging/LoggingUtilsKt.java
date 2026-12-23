package io.ktor.client.plugins.logging;

import androidx.compose.ui.spatial.RectListKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.core.StringsKt;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.io.Source;

/* JADX INFO: compiled from: LoggingUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\n\u001a\u00020\t*\u00060\u0000j\u0002`\u00012\u001e\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00030\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\t*\u00060\u0000j\u0002`\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0017\u001a\u00020\t2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\"\u0010\u001d\u001a\u0004\u0018\u00010\u0004*\u00020\u00192\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001bH\u0080H¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001c\u0010 \u001a\u00020\t*\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0080@¢\u0006\u0004\b \u0010!\u001a*\u0010%\u001a\u00020\t*\u00060\u0010j\u0002`\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\u0019H\u0080@¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "", "", "", "", "headers", "Lio/ktor/client/plugins/logging/SanitizedHeader;", "sanitizedHeaders", "", "logHeaders", "(Ljava/lang/Appendable;Ljava/util/Set;Ljava/util/List;)V", "key", Values.VECTOR_MAP_VECTORS_KEY, "logHeader", "(Ljava/lang/Appendable;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "log", "Lio/ktor/client/statement/HttpResponse;", "response", "Lio/ktor/client/plugins/logging/LogLevel;", "level", "logResponseHeader", "(Ljava/lang/StringBuilder;Lio/ktor/client/statement/HttpResponse;Lio/ktor/client/plugins/logging/LogLevel;Ljava/util/List;)V", "Lio/ktor/utils/io/ByteReadChannel;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", HttpAuthHeader.Parameters.Charset, "tryReadText", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/charset/Charset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/plugins/logging/HttpClientCallLogger;", "logResponseBody", "(Lio/ktor/client/plugins/logging/HttpClientCallLogger;Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/ContentType;", "contentType", "content", "appendResponseBody", "(Ljava/lang/StringBuilder;Lio/ktor/http/ContentType;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-client-logging"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LoggingUtilsKt {

    /* JADX INFO: renamed from: io.ktor.client.plugins.logging.LoggingUtilsKt$appendResponseBody$1, reason: invalid class name */
    /* JADX INFO: compiled from: LoggingUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingUtilsKt", f = "LoggingUtils.kt", i = {0, 0}, l = {79}, m = "appendResponseBody", n = {"$this$appendResponseBody", "charset$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoggingUtilsKt.appendResponseBody(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.logging.LoggingUtilsKt$logResponseBody$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoggingUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingUtilsKt", f = "LoggingUtils.kt", i = {0, 0}, l = {59, RectListKt.BitOffsetForGesturable, RectListKt.BitOffsetForGesturable, RectListKt.BitOffsetForGesturable}, m = "logResponseBody", n = {"$this$logResponseBody", "log"}, s = {"L$0", "L$1"})
    static final class C06151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C06151(Continuation<? super C06151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoggingUtilsKt.logResponseBody(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.logging.LoggingUtilsKt$tryReadText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LoggingUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingUtilsKt", f = "LoggingUtils.kt", i = {0}, l = {50}, m = "tryReadText", n = {HttpAuthHeader.Parameters.Charset}, s = {"L$0"})
    static final class C06161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C06161(Continuation<? super C06161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoggingUtilsKt.tryReadText(null, null, this);
        }
    }

    public static final void logHeaders(Appendable appendable, Set<? extends Map.Entry<String, ? extends List<String>>> headers, List<SanitizedHeader> sanitizedHeaders) throws IOException {
        Object next;
        Intrinsics.checkNotNullParameter(appendable, "<this>");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(sanitizedHeaders, "sanitizedHeaders");
        for (Map.Entry entry : CollectionsKt.sortedWith(CollectionsKt.toList(headers), new Comparator() { // from class: io.ktor.client.plugins.logging.LoggingUtilsKt$logHeaders$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((String) ((Map.Entry) t).getKey(), (String) ((Map.Entry) t2).getKey());
            }
        })) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            Iterator<T> it = sanitizedHeaders.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((SanitizedHeader) next).getPredicate().invoke(str).booleanValue());
            SanitizedHeader sanitizedHeader = (SanitizedHeader) next;
            String placeholder = sanitizedHeader != null ? sanitizedHeader.getPlaceholder() : null;
            if (placeholder == null) {
                placeholder = CollectionsKt.joinToString$default(list, "; ", null, null, 0, null, null, 62, null);
            }
            logHeader(appendable, str, placeholder);
        }
    }

    public static final void logHeader(Appendable appendable, String key, String value) throws IOException {
        Intrinsics.checkNotNullParameter(appendable, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        appendable.append("-> " + key + ": " + value).append('\n');
    }

    public static final void logResponseHeader(StringBuilder log, HttpResponse response, LogLevel level, List<SanitizedHeader> sanitizedHeaders) throws IOException {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(sanitizedHeaders, "sanitizedHeaders");
        if (level.getInfo()) {
            log.append("RESPONSE: " + response.getStatus()).append('\n');
            log.append("METHOD: " + response.getCall().getRequest().getMethod()).append('\n');
            log.append("FROM: " + response.getCall().getRequest().getUrl()).append('\n');
        }
        if (level.getHeaders()) {
            log.append("COMMON HEADERS").append('\n');
            logHeaders(log, response.getHeaders().entries(), sanitizedHeaders);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object tryReadText(ByteReadChannel byteReadChannel, Charset charset, Continuation<? super String> continuation) {
        C06161 c06161;
        if (continuation instanceof C06161) {
            c06161 = (C06161) continuation;
            if ((c06161.label & Integer.MIN_VALUE) != 0) {
                c06161.label -= Integer.MIN_VALUE;
            } else {
                c06161 = new C06161(continuation);
            }
        } else {
            c06161 = new C06161(continuation);
        }
        Object remaining = c06161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c06161.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(remaining);
                c06161.L$0 = charset;
                c06161.label = 1;
                remaining = ByteReadChannelOperationsKt.readRemaining(byteReadChannel, c06161);
                if (remaining == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                charset = (Charset) c06161.L$0;
                ResultKt.throwOnFailure(remaining);
            }
            return StringsKt.readText$default((Source) remaining, charset, 0, 2, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static final Object tryReadText$$forInline(ByteReadChannel byteReadChannel, Charset charset, Continuation<? super String> continuation) {
        try {
            return StringsKt.readText$default((Source) ByteReadChannelOperationsKt.readRemaining(byteReadChannel, continuation), charset, 0, 2, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0093, code lost:
    
        if (r8.logResponseBody(r9, r0) == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b1, code lost:
    
        if (r8.logResponseBody(r9, r0) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object logResponseBody(io.ktor.client.plugins.logging.HttpClientCallLogger r8, io.ktor.client.statement.HttpResponse r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof io.ktor.client.plugins.logging.LoggingUtilsKt.C06151
            if (r0 == 0) goto L14
            r0 = r10
            io.ktor.client.plugins.logging.LoggingUtilsKt$logResponseBody$1 r0 = (io.ktor.client.plugins.logging.LoggingUtilsKt.C06151) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            io.ktor.client.plugins.logging.LoggingUtilsKt$logResponseBody$1 r0 = new io.ktor.client.plugins.logging.LoggingUtilsKt$logResponseBody$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.String r3 = "toString(...)"
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L58
            if (r2 == r6) goto L47
            if (r2 == r5) goto L42
            if (r2 == r4) goto L42
            r8 = 4
            if (r2 == r8) goto L3a
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            java.lang.Object r8 = r0.L$0
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            kotlin.ResultKt.throwOnFailure(r10)
            throw r8
        L42:
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb4
        L47:
            java.lang.Object r8 = r0.L$1
            java.lang.StringBuilder r8 = (java.lang.StringBuilder) r8
            java.lang.Object r9 = r0.L$0
            io.ktor.client.plugins.logging.HttpClientCallLogger r9 = (io.ktor.client.plugins.logging.HttpClientCallLogger) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L55
            r10 = r8
            r8 = r9
            goto L78
        L55:
            r10 = r8
            r8 = r9
            goto L96
        L58:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r2 = r9
            io.ktor.http.HttpMessage r2 = (io.ktor.http.HttpMessage) r2     // Catch: java.lang.Throwable -> L96
            io.ktor.http.ContentType r2 = io.ktor.http.HttpMessagePropertiesKt.contentType(r2)     // Catch: java.lang.Throwable -> L96
            io.ktor.utils.io.ByteReadChannel r9 = r9.getRawContent()     // Catch: java.lang.Throwable -> L96
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L96
            r0.L$1 = r10     // Catch: java.lang.Throwable -> L96
            r0.label = r6     // Catch: java.lang.Throwable -> L96
            java.lang.Object r9 = appendResponseBody(r10, r2, r9, r0)     // Catch: java.lang.Throwable -> L96
            if (r9 != r1) goto L78
            goto Lb3
        L78:
            java.lang.String r9 = r10.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r3)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            java.lang.CharSequence r9 = kotlin.text.StringsKt.trim(r9)
            java.lang.String r9 = r9.toString()
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r8 = r8.logResponseBody(r9, r0)
            if (r8 != r1) goto Lb4
            goto Lb3
        L96:
            java.lang.String r9 = r10.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r3)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            java.lang.CharSequence r9 = kotlin.text.StringsKt.trim(r9)
            java.lang.String r9 = r9.toString()
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r8.logResponseBody(r9, r0)
            if (r8 != r1) goto Lb4
        Lb3:
            return r1
        Lb4:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.LoggingUtilsKt.logResponseBody(io.ktor.client.plugins.logging.HttpClientCallLogger, io.ktor.client.statement.HttpResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object appendResponseBody(StringBuilder sb, ContentType contentType, ByteReadChannel byteReadChannel, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Charset charset;
        StringBuilder sb2;
        Charset charset2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object remaining = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        String text$default = null;
        if (i == 0) {
            ResultKt.throwOnFailure(remaining);
            sb.append("BODY Content-Type: " + contentType).append('\n');
            sb.append("BODY START").append('\n');
            if (contentType == null || (charset = ContentTypesKt.charset(contentType)) == null) {
                charset = Charsets.UTF_8;
            }
            try {
                anonymousClass1.L$0 = sb;
                anonymousClass1.L$1 = charset;
                anonymousClass1.label = 1;
                remaining = ByteReadChannelOperationsKt.readRemaining(byteReadChannel, anonymousClass1);
                if (remaining == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Charset charset3 = charset;
                sb2 = sb;
                charset2 = charset3;
            } catch (Throwable unused) {
                sb2 = sb;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            charset2 = (Charset) anonymousClass1.L$1;
            sb2 = (StringBuilder) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(remaining);
            } catch (Throwable unused2) {
                sb = sb2;
                sb2 = sb;
            }
        }
        text$default = StringsKt.readText$default((Source) remaining, charset2, 0, 2, null);
        if (text$default == null) {
            text$default = "[response body omitted]";
        }
        sb2.append(text$default).append("\nBODY END");
        return Unit.INSTANCE;
    }
}
