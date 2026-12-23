package io.ktor.client.plugins.logging;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.call.DelegatedCallKt;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.plugins.observer.ResponseObserverConfig;
import io.ktor.client.plugins.observer.ResponseObserverKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.ByteChannelsKt;
import io.ktor.util.Encoder;
import io.ktor.util.GZipEncoder;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.charsets.EncodingKt;
import io.ktor.utils.io.charsets.MalformedInputException;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.StringsKt;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.io.Buffer;
import kotlinx.io.Source;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\u000f\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\t2\u0019\b\u0002\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014\"#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0006¢\u0006\u0012\n\u0004\b\u000f\u0010\u0017\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lio/ktor/http/Url;", "", "pathQuery", "(Lio/ktor/http/Url;)Ljava/lang/String;", "", "content", "", "computeRequestBodySize", "(Ljava/lang/Object;)J", "Lio/ktor/client/HttpClientConfig;", "Lkotlin/Function1;", "Lio/ktor/client/plugins/logging/LoggingConfig;", "", "Lkotlin/ExtensionFunctionType;", "block", "Logging", "(Lio/ktor/client/HttpClientConfig;Lkotlin/jvm/functions/Function1;)V", "Lio/ktor/util/AttributeKey;", "Lio/ktor/client/plugins/logging/HttpClientCallLogger;", "ClientCallLogger", "Lio/ktor/util/AttributeKey;", "DisableLogging", "Lio/ktor/client/plugins/api/ClientPlugin;", "Lio/ktor/client/plugins/api/ClientPlugin;", "getLogging", "()Lio/ktor/client/plugins/api/ClientPlugin;", "getLogging$annotations", "()V", "ktor-client-logging"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LoggingKt {
    private static final AttributeKey<HttpClientCallLogger> ClientCallLogger;
    private static final AttributeKey<Unit> DisableLogging;
    private static final ClientPlugin<LoggingConfig> Logging;

    static final ByteReadChannel Logging$lambda$18$logOutgoingContent$lambda$2(ByteReadChannel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    static final ByteReadChannel Logging$lambda$18$logResponseOkHttpFormat$lambda$9(ByteReadChannel byteReadChannel, HttpResponse replaceResponse) {
        Intrinsics.checkNotNullParameter(replaceResponse, "$this$replaceResponse");
        return byteReadChannel;
    }

    public static /* synthetic */ void getLogging$annotations() {
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.logging.LoggingKt$Logging$1, reason: invalid class name */
    /* JADX INFO: compiled from: Logging.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<LoggingConfig> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, LoggingConfig.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LoggingConfig invoke() {
            return new LoggingConfig();
        }
    }

    public static final ClientPlugin<LoggingConfig> getLogging() {
        return Logging;
    }

    static final Unit Logging$lambda$18(ClientPluginBuilder createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        Logger logger = ((LoggingConfig) createClientPlugin.getPluginConfig()).getLogger();
        final LogLevel level = ((LoggingConfig) createClientPlugin.getPluginConfig()).getLevel();
        List<Function1<HttpRequestBuilder, Boolean>> filters$ktor_client_logging = ((LoggingConfig) createClientPlugin.getPluginConfig()).getFilters$ktor_client_logging();
        List<SanitizedHeader> sanitizedHeaders$ktor_client_logging = ((LoggingConfig) createClientPlugin.getPluginConfig()).getSanitizedHeaders$ktor_client_logging();
        boolean z = ((LoggingConfig) createClientPlugin.getPluginConfig()).getFormat() == LoggingFormat.OkHttp;
        createClientPlugin.on(SendHook.INSTANCE, new LoggingKt$Logging$2$1(z, logger, filters$ktor_client_logging, sanitizedHeaders$ktor_client_logging, level, createClientPlugin, null));
        createClientPlugin.on(ResponseAfterEncodingHook.INSTANCE, new LoggingKt$Logging$2$2(z, logger, sanitizedHeaders$ktor_client_logging, level, createClientPlugin, null));
        createClientPlugin.on(ResponseHook.INSTANCE, new LoggingKt$Logging$2$3(z, level, sanitizedHeaders$ktor_client_logging, null));
        createClientPlugin.on(ReceiveHook.INSTANCE, new LoggingKt$Logging$2$4(z, level, null));
        if (z) {
            return Unit.INSTANCE;
        }
        if (!level.getBody()) {
            return Unit.INSTANCE;
        }
        ResponseObserverKt.getResponseObserver().install(ResponseObserverKt.getResponseObserver().prepare(new Function1() { // from class: io.ktor.client.plugins.logging.LoggingKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoggingKt.Logging$lambda$18$lambda$17(level, (ResponseObserverConfig) obj);
            }
        }), createClientPlugin.getClient());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Logging$lambda$18$shouldBeLogged(List<? extends Function1<? super HttpRequestBuilder, Boolean>> list, HttpRequestBuilder httpRequestBuilder) {
        if (list.isEmpty()) {
            return true;
        }
        List<? extends Function1<? super HttpRequestBuilder, Boolean>> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((Boolean) ((Function1) it.next()).invoke(httpRequestBuilder)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private static final boolean Logging$lambda$18$isNone(LogLevel logLevel) {
        return logLevel == LogLevel.NONE;
    }

    private static final boolean Logging$lambda$18$isInfo(LogLevel logLevel) {
        return logLevel == LogLevel.INFO;
    }

    private static final boolean Logging$lambda$18$isHeaders(LogLevel logLevel) {
        return logLevel == LogLevel.HEADERS;
    }

    private static final boolean Logging$lambda$18$isBody(LogLevel logLevel) {
        return logLevel == LogLevel.BODY || logLevel == LogLevel.ALL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:55:0x0179  */
    /* JADX WARN: Code duplicated, block: B:56:0x017b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object Logging$lambda$18$detectIfBinary(ClientPluginBuilder<LoggingConfig> clientPluginBuilder, ByteReadChannel byteReadChannel, Long l, ContentType contentType, Headers headers, Continuation<? super Triple<Boolean, Long, ? extends ByteReadChannel>> continuation) {
        LoggingKt$Logging$2$detectIfBinary$1 loggingKt$Logging$2$detectIfBinary$1;
        Charset charset;
        ClientPluginBuilder<LoggingConfig> clientPluginBuilder2;
        byte[] bArr;
        ByteReadChannel byteReadChannel2;
        Long l2;
        int i;
        Charset charset2;
        String strDecode$default;
        ByteChannel byteChannel;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        if (continuation instanceof LoggingKt$Logging$2$detectIfBinary$1) {
            loggingKt$Logging$2$detectIfBinary$1 = (LoggingKt$Logging$2$detectIfBinary$1) continuation;
            if ((loggingKt$Logging$2$detectIfBinary$1.label & Integer.MIN_VALUE) != 0) {
                loggingKt$Logging$2$detectIfBinary$1.label -= Integer.MIN_VALUE;
            } else {
                loggingKt$Logging$2$detectIfBinary$1 = new LoggingKt$Logging$2$detectIfBinary$1(continuation);
            }
        } else {
            loggingKt$Logging$2$detectIfBinary$1 = new LoggingKt$Logging$2$detectIfBinary$1(continuation);
        }
        LoggingKt$Logging$2$detectIfBinary$1 loggingKt$Logging$2$detectIfBinary$2 = loggingKt$Logging$2$detectIfBinary$1;
        Object obj = loggingKt$Logging$2$detectIfBinary$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = loggingKt$Logging$2$detectIfBinary$2.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (headers.contains(HttpHeaders.INSTANCE.getContentEncoding())) {
                return new Triple(Boxing.boxBoolean(true), l, byteReadChannel);
            }
            if (contentType == null || (charset = ContentTypesKt.charset(contentType)) == null) {
                charset = Charsets.UTF_8;
            }
            Charset charset3 = charset;
            byte[] bArr2 = new byte[1024];
            clientPluginBuilder2 = clientPluginBuilder;
            loggingKt$Logging$2$detectIfBinary$2.L$0 = clientPluginBuilder2;
            loggingKt$Logging$2$detectIfBinary$2.L$1 = byteReadChannel;
            loggingKt$Logging$2$detectIfBinary$2.L$2 = l;
            loggingKt$Logging$2$detectIfBinary$2.L$3 = charset3;
            loggingKt$Logging$2$detectIfBinary$2.L$4 = bArr2;
            loggingKt$Logging$2$detectIfBinary$2.I$0 = 0;
            loggingKt$Logging$2$detectIfBinary$2.label = 1;
            Object available$default = ByteReadChannelOperationsKt.readAvailable$default(byteReadChannel, bArr2, 0, 0, loggingKt$Logging$2$detectIfBinary$2, 6, null);
            if (available$default != coroutine_suspended) {
                bArr = bArr2;
                obj = available$default;
                byteReadChannel2 = byteReadChannel;
                l2 = l;
                i = 0;
                charset2 = charset3;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            i = loggingKt$Logging$2$detectIfBinary$2.I$0;
            bArr = (byte[]) loggingKt$Logging$2$detectIfBinary$2.L$4;
            charset2 = (Charset) loggingKt$Logging$2$detectIfBinary$2.L$3;
            l2 = (Long) loggingKt$Logging$2$detectIfBinary$2.L$2;
            byteReadChannel2 = (ByteReadChannel) loggingKt$Logging$2$detectIfBinary$2.L$1;
            ClientPluginBuilder<LoggingConfig> clientPluginBuilder3 = (ClientPluginBuilder) loggingKt$Logging$2$detectIfBinary$2.L$0;
            ResultKt.throwOnFailure(obj);
            clientPluginBuilder2 = clientPluginBuilder3;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = loggingKt$Logging$2$detectIfBinary$2.I$1;
            i2 = loggingKt$Logging$2$detectIfBinary$2.I$0;
            byteChannel = (ByteChannel) loggingKt$Logging$2$detectIfBinary$2.L$0;
            ResultKt.throwOnFailure(obj);
            z = false;
        }
        long jLongValue = ((Number) obj).longValue();
        if (i2 != 0) {
            z2 = true;
        } else {
            z2 = z;
        }
        return new Triple(Boxing.boxBoolean(z2), Boxing.boxLong(jLongValue + ((long) i3)), byteChannel);
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 1) {
            return new Triple(Boxing.boxBoolean(false), Boxing.boxLong(0L), byteReadChannel2);
        }
        Buffer buffer = new Buffer();
        BytePacketBuilderKt.writeFully(buffer, bArr, 0, iIntValue);
        try {
            CharsetDecoder charsetDecoderNewDecoder = charset2.newDecoder();
            Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "newDecoder(...)");
            strDecode$default = EncodingKt.decode$default(charsetDecoderNewDecoder, buffer, 0, 2, null);
        } catch (MalformedInputException unused) {
            strDecode$default = "";
            i = 1;
        }
        if (i == 0) {
            int length = strDecode$default.length();
            int i5 = -1;
            for (int i6 = 0; i6 < length; i6++) {
                strDecode$default.charAt(i6);
                i5++;
            }
            int length2 = strDecode$default.length();
            for (int i7 = 0; i7 < length2; i7++) {
                if (strDecode$default.charAt(i7) == 65533 && i7 != i5) {
                    i = 1;
                    break;
                }
            }
        }
        if (i == 0) {
            z = false;
            byteChannel = new ByteChannel(false, 1, null);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(clientPluginBuilder2.getClient(), null, null, new LoggingKt$Logging$2$detectIfBinary$copied$1(byteChannel, bArr, iIntValue, byteReadChannel2, null), 3, null);
            loggingKt$Logging$2$detectIfBinary$2.L$0 = byteChannel;
            loggingKt$Logging$2$detectIfBinary$2.L$1 = null;
            loggingKt$Logging$2$detectIfBinary$2.L$2 = null;
            loggingKt$Logging$2$detectIfBinary$2.L$3 = null;
            loggingKt$Logging$2$detectIfBinary$2.L$4 = null;
            loggingKt$Logging$2$detectIfBinary$2.I$0 = i;
            loggingKt$Logging$2$detectIfBinary$2.I$1 = iIntValue;
            loggingKt$Logging$2$detectIfBinary$2.label = 2;
            Object objAwait = deferredAsync$default.await(loggingKt$Logging$2$detectIfBinary$2);
            if (objAwait != coroutine_suspended) {
                i2 = i;
                i3 = iIntValue;
                obj = objAwait;
                long jLongValue2 = ((Number) obj).longValue();
                if (i2 != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                return new Triple(Boxing.boxBoolean(z2), Boxing.boxLong(jLongValue2 + ((long) i3)), byteChannel);
            }
            return coroutine_suspended;
        }
        return new Triple(Boxing.boxBoolean(i != 0), l2, byteReadChannel2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object Logging$lambda$18$logRequestBody(ClientPluginBuilder<LoggingConfig> clientPluginBuilder, OutgoingContent outgoingContent, Long l, Headers headers, HttpMethod httpMethod, List<String> list, ByteReadChannel byteReadChannel, Continuation<? super Unit> continuation) throws Throwable {
        LoggingKt$Logging$2$logRequestBody$1 loggingKt$Logging$2$logRequestBody$1;
        HttpMethod httpMethod2;
        Object obj;
        Headers headers2;
        List<String> list2;
        String str;
        Charset charset;
        List<String> list3;
        HttpMethod httpMethod3;
        Long l2;
        if (continuation instanceof LoggingKt$Logging$2$logRequestBody$1) {
            loggingKt$Logging$2$logRequestBody$1 = (LoggingKt$Logging$2$logRequestBody$1) continuation;
            if ((loggingKt$Logging$2$logRequestBody$1.label & Integer.MIN_VALUE) != 0) {
                loggingKt$Logging$2$logRequestBody$1.label -= Integer.MIN_VALUE;
            } else {
                loggingKt$Logging$2$logRequestBody$1 = new LoggingKt$Logging$2$logRequestBody$1(continuation);
            }
        } else {
            loggingKt$Logging$2$logRequestBody$1 = new LoggingKt$Logging$2$logRequestBody$1(continuation);
        }
        LoggingKt$Logging$2$logRequestBody$1 loggingKt$Logging$2$logRequestBody$2 = loggingKt$Logging$2$logRequestBody$1;
        Object obj2 = loggingKt$Logging$2$logRequestBody$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = loggingKt$Logging$2$logRequestBody$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            ContentType contentType = outgoingContent.getContentType();
            loggingKt$Logging$2$logRequestBody$2.L$0 = outgoingContent;
            loggingKt$Logging$2$logRequestBody$2.L$1 = headers;
            httpMethod2 = httpMethod;
            loggingKt$Logging$2$logRequestBody$2.L$2 = httpMethod2;
            loggingKt$Logging$2$logRequestBody$2.L$3 = list;
            loggingKt$Logging$2$logRequestBody$2.label = 1;
            Object objLogging$lambda$18$detectIfBinary = Logging$lambda$18$detectIfBinary(clientPluginBuilder, byteReadChannel, l, contentType, headers, loggingKt$Logging$2$logRequestBody$2);
            if (objLogging$lambda$18$detectIfBinary != coroutine_suspended) {
                obj = objLogging$lambda$18$detectIfBinary;
                headers2 = headers;
                list2 = list;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            list2 = (List) loggingKt$Logging$2$logRequestBody$2.L$3;
            HttpMethod httpMethod4 = (HttpMethod) loggingKt$Logging$2$logRequestBody$2.L$2;
            headers2 = (Headers) loggingKt$Logging$2$logRequestBody$2.L$1;
            OutgoingContent outgoingContent2 = (OutgoingContent) loggingKt$Logging$2$logRequestBody$2.L$0;
            ResultKt.throwOnFailure(obj2);
            httpMethod2 = httpMethod4;
            outgoingContent = outgoingContent2;
            obj = obj2;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) loggingKt$Logging$2$logRequestBody$2.L$4;
            charset = (Charset) loggingKt$Logging$2$logRequestBody$2.L$3;
            l2 = (Long) loggingKt$Logging$2$logRequestBody$2.L$2;
            list3 = (List) loggingKt$Logging$2$logRequestBody$2.L$1;
            httpMethod3 = (HttpMethod) loggingKt$Logging$2$logRequestBody$2.L$0;
            ResultKt.throwOnFailure(obj2);
        }
        list2.add(StringsKt.readText$default((Source) obj2, charset, 0, 2, null));
        list3.add("--> END " + httpMethod3.getValue() + " (" + l2 + "-byte body)");
        return Unit.INSTANCE;
        Triple triple = (Triple) obj;
        boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
        Long l3 = (Long) triple.component2();
        ByteReadChannel byteReadChannel2 = (ByteReadChannel) triple.component3();
        if (!zBooleanValue) {
            ContentType contentType2 = outgoingContent.getContentType();
            if (contentType2 == null || (charset = ContentTypesKt.charset(contentType2)) == null) {
                charset = Charsets.UTF_8;
            }
            loggingKt$Logging$2$logRequestBody$2.L$0 = httpMethod2;
            loggingKt$Logging$2$logRequestBody$2.L$1 = list2;
            loggingKt$Logging$2$logRequestBody$2.L$2 = l3;
            loggingKt$Logging$2$logRequestBody$2.L$3 = charset;
            loggingKt$Logging$2$logRequestBody$2.L$4 = list2;
            loggingKt$Logging$2$logRequestBody$2.label = 2;
            Object remaining = ByteReadChannelOperationsKt.readRemaining(byteReadChannel2, loggingKt$Logging$2$logRequestBody$2);
            if (remaining != coroutine_suspended) {
                list3 = list2;
                httpMethod3 = httpMethod2;
                obj2 = remaining;
                l2 = l3;
                list2.add(StringsKt.readText$default((Source) obj2, charset, 0, 2, null));
                list3.add("--> END " + httpMethod3.getValue() + " (" + l2 + "-byte body)");
            }
            return coroutine_suspended;
        }
        if (!headers2.contains(HttpHeaders.INSTANCE.getContentEncoding())) {
            str = "binary";
        } else {
            str = "encoded";
        }
        if (l3 != null) {
            list2.add("--> END " + httpMethod2.getValue() + " (" + str + ' ' + l3 + "-byte body omitted)");
        } else {
            list2.add("--> END " + httpMethod2.getValue() + " (" + str + " body omitted)");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x011e, code lost:
    
        if (Logging$lambda$18$logRequestBody(r16, r1, r2, r19, r18, r20, r6, r7) == r8) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object Logging$lambda$18$logOutgoingContent(io.ktor.client.plugins.api.ClientPluginBuilder<io.ktor.client.plugins.logging.LoggingConfig> r16, io.ktor.http.content.OutgoingContent r17, io.ktor.http.HttpMethod r18, io.ktor.http.Headers r19, java.util.List<java.lang.String> r20, kotlin.jvm.functions.Function1<? super io.ktor.utils.io.ByteReadChannel, ? extends io.ktor.utils.io.ByteReadChannel> r21, kotlin.coroutines.Continuation<? super io.ktor.http.content.OutgoingContent> r22) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.LoggingKt.Logging$lambda$18$logOutgoingContent(io.ktor.client.plugins.api.ClientPluginBuilder, io.ktor.http.content.OutgoingContent, io.ktor.http.HttpMethod, io.ktor.http.Headers, java.util.List, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object Logging$lambda$18$logOutgoingContent$default(ClientPluginBuilder clientPluginBuilder, OutgoingContent outgoingContent, HttpMethod httpMethod, Headers headers, List list, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 32) != 0) {
            function1 = new Function1() { // from class: io.ktor.client.plugins.logging.LoggingKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LoggingKt.Logging$lambda$18$logOutgoingContent$lambda$2((ByteReadChannel) obj2);
                }
            };
        }
        return Logging$lambda$18$logOutgoingContent(clientPluginBuilder, outgoingContent, httpMethod, headers, list, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to calculate best type for var: r12v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v5 ??, new type: java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v5 ??, new type: java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v9 ??, new type: java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v6 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final java.lang.Object Logging$lambda$18$logRequestOkHttpFormat(java.util.List<io.ktor.client.plugins.logging.SanitizedHeader> r22, io.ktor.client.plugins.logging.LogLevel r23, io.ktor.client.plugins.api.ClientPluginBuilder<io.ktor.client.plugins.logging.LoggingConfig> r24, io.ktor.client.request.HttpRequestBuilder r25, java.util.List<java.lang.String> r26, kotlin.coroutines.Continuation<? super io.ktor.http.content.OutgoingContent> r27) {
        /*
            Method dump skipped, instruction units count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.LoggingKt.Logging$lambda$18$logRequestOkHttpFormat(java.util.List, io.ktor.client.plugins.logging.LogLevel, io.ktor.client.plugins.api.ClientPluginBuilder, io.ktor.client.request.HttpRequestBuilder, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final ByteReadChannel Logging$lambda$18$logRequestOkHttpFormat$lambda$7(ByteReadChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return Encoder.DefaultImpls.decode$default(GZipEncoder.INSTANCE, channel, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object Logging$lambda$18$logResponseBody(ClientPluginBuilder<LoggingConfig> clientPluginBuilder, HttpResponse httpResponse, ByteReadChannel byteReadChannel, List<String> list, Continuation<? super Unit> continuation) throws Throwable {
        LoggingKt$Logging$2$logResponseBody$1 loggingKt$Logging$2$logResponseBody$1;
        Long l;
        String str;
        Charset charset;
        Charset charset2;
        List<String> list2;
        long j;
        List<String> list3;
        HttpResponse httpResponse2 = httpResponse;
        List<String> list4 = list;
        if (continuation instanceof LoggingKt$Logging$2$logResponseBody$1) {
            loggingKt$Logging$2$logResponseBody$1 = (LoggingKt$Logging$2$logResponseBody$1) continuation;
            if ((loggingKt$Logging$2$logResponseBody$1.label & Integer.MIN_VALUE) != 0) {
                loggingKt$Logging$2$logResponseBody$1.label -= Integer.MIN_VALUE;
            } else {
                loggingKt$Logging$2$logResponseBody$1 = new LoggingKt$Logging$2$logResponseBody$1(continuation);
            }
        } else {
            loggingKt$Logging$2$logResponseBody$1 = new LoggingKt$Logging$2$logResponseBody$1(continuation);
        }
        LoggingKt$Logging$2$logResponseBody$1 loggingKt$Logging$2$logResponseBody$2 = loggingKt$Logging$2$logResponseBody$1;
        Object objLogging$lambda$18$detectIfBinary = loggingKt$Logging$2$logResponseBody$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = loggingKt$Logging$2$logResponseBody$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLogging$lambda$18$detectIfBinary);
            list4.add("");
            HttpResponse httpResponse3 = httpResponse2;
            Long lContentLength = HttpMessagePropertiesKt.contentLength(httpResponse3);
            ContentType contentType = HttpMessagePropertiesKt.contentType(httpResponse3);
            Headers headers = httpResponse2.getHeaders();
            loggingKt$Logging$2$logResponseBody$2.L$0 = httpResponse2;
            loggingKt$Logging$2$logResponseBody$2.L$1 = list4;
            loggingKt$Logging$2$logResponseBody$2.label = 1;
            objLogging$lambda$18$detectIfBinary = Logging$lambda$18$detectIfBinary(clientPluginBuilder, byteReadChannel, lContentLength, contentType, headers, loggingKt$Logging$2$logResponseBody$2);
            if (objLogging$lambda$18$detectIfBinary != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            List<String> list5 = (List) loggingKt$Logging$2$logResponseBody$2.L$1;
            HttpResponse httpResponse4 = (HttpResponse) loggingKt$Logging$2$logResponseBody$2.L$0;
            ResultKt.throwOnFailure(objLogging$lambda$18$detectIfBinary);
            list4 = list5;
            httpResponse2 = httpResponse4;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = loggingKt$Logging$2$logResponseBody$2.J$0;
            list2 = (List) loggingKt$Logging$2$logResponseBody$2.L$3;
            charset2 = (Charset) loggingKt$Logging$2$logResponseBody$2.L$2;
            l = (Long) loggingKt$Logging$2$logResponseBody$2.L$1;
            list3 = (List) loggingKt$Logging$2$logResponseBody$2.L$0;
            ResultKt.throwOnFailure(objLogging$lambda$18$detectIfBinary);
        }
        list2.add(StringsKt.readText$default((Source) objLogging$lambda$18$detectIfBinary, charset2, 0, 2, null));
        list3.add("<-- END HTTP (" + j + "ms, " + l + "-byte body)");
        return Unit.INSTANCE;
        Triple triple = (Triple) objLogging$lambda$18$detectIfBinary;
        boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
        l = (Long) triple.component2();
        ByteReadChannel byteReadChannel2 = (ByteReadChannel) triple.component3();
        long timestamp = httpResponse2.getResponseTime().getTimestamp() - httpResponse2.getRequestTime().getTimestamp();
        if (l != null && l.longValue() == 0) {
            list4.add("<-- END HTTP (" + timestamp + "ms, " + l + "-byte body)");
            return Unit.INSTANCE;
        }
        if (!zBooleanValue) {
            ContentType contentType2 = HttpMessagePropertiesKt.contentType(httpResponse2);
            if (contentType2 == null || (charset = ContentTypesKt.charset(contentType2)) == null) {
                charset = Charsets.UTF_8;
            }
            charset2 = charset;
            loggingKt$Logging$2$logResponseBody$2.L$0 = list4;
            loggingKt$Logging$2$logResponseBody$2.L$1 = l;
            loggingKt$Logging$2$logResponseBody$2.L$2 = charset2;
            loggingKt$Logging$2$logResponseBody$2.L$3 = list4;
            loggingKt$Logging$2$logResponseBody$2.J$0 = timestamp;
            loggingKt$Logging$2$logResponseBody$2.label = 2;
            objLogging$lambda$18$detectIfBinary = ByteReadChannelOperationsKt.readRemaining(byteReadChannel2, loggingKt$Logging$2$logResponseBody$2);
            if (objLogging$lambda$18$detectIfBinary != coroutine_suspended) {
                list2 = list4;
                j = timestamp;
                list3 = list2;
                list2.add(StringsKt.readText$default((Source) objLogging$lambda$18$detectIfBinary, charset2, 0, 2, null));
                list3.add("<-- END HTTP (" + j + "ms, " + l + "-byte body)");
            }
            return coroutine_suspended;
        }
        if (!httpResponse2.getHeaders().contains(HttpHeaders.INSTANCE.getContentEncoding())) {
            str = "binary";
        } else {
            str = "encoded";
        }
        if (l != null) {
            list4.add("<-- END HTTP (" + timestamp + "ms, " + str + ' ' + l + "-byte body omitted)");
        } else {
            list4.add("<-- END HTTP (" + timestamp + "ms, " + str + " body omitted)");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object Logging$lambda$18$logResponseOkHttpFormat(List<SanitizedHeader> list, LogLevel logLevel, ClientPluginBuilder<LoggingConfig> clientPluginBuilder, HttpResponse httpResponse, List<String> list2, Continuation<? super HttpResponse> continuation) {
        LoggingKt$Logging$2$logResponseOkHttpFormat$1 loggingKt$Logging$2$logResponseOkHttpFormat$1;
        String str;
        final ByteReadChannel byteReadChannel;
        Object next;
        HttpResponse httpResponse2 = httpResponse;
        if (continuation instanceof LoggingKt$Logging$2$logResponseOkHttpFormat$1) {
            loggingKt$Logging$2$logResponseOkHttpFormat$1 = (LoggingKt$Logging$2$logResponseOkHttpFormat$1) continuation;
            if ((loggingKt$Logging$2$logResponseOkHttpFormat$1.label & Integer.MIN_VALUE) != 0) {
                loggingKt$Logging$2$logResponseOkHttpFormat$1.label -= Integer.MIN_VALUE;
            } else {
                loggingKt$Logging$2$logResponseOkHttpFormat$1 = new LoggingKt$Logging$2$logResponseOkHttpFormat$1(continuation);
            }
        } else {
            loggingKt$Logging$2$logResponseOkHttpFormat$1 = new LoggingKt$Logging$2$logResponseOkHttpFormat$1(continuation);
        }
        Object obj = loggingKt$Logging$2$logResponseOkHttpFormat$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = loggingKt$Logging$2$logResponseOkHttpFormat$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Logging$lambda$18$isNone(logLevel)) {
                String str2 = httpResponse2.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
                Long longOrNull = str2 != null ? kotlin.text.StringsKt.toLongOrNull(str2) : null;
                HttpRequest request = HttpResponseKt.getRequest(httpResponse2);
                long timestamp = httpResponse2.getResponseTime().getTimestamp() - httpResponse2.getRequestTime().getTimestamp();
                if (Intrinsics.areEqual(httpResponse2.getHeaders().get(HttpHeaders.INSTANCE.getTransferEncoding()), "chunked") && (Logging$lambda$18$isInfo(logLevel) || Logging$lambda$18$isHeaders(logLevel))) {
                    str = "<-- " + httpResponse2.getStatus() + ' ' + pathQuery(request.getUrl()) + " (" + timestamp + "ms, unknown-byte body)";
                } else if (Logging$lambda$18$isInfo(logLevel) && longOrNull != null) {
                    str = "<-- " + httpResponse2.getStatus() + ' ' + pathQuery(request.getUrl()) + " (" + timestamp + "ms, " + longOrNull + "-byte body)";
                } else if (Logging$lambda$18$isBody(logLevel) || ((Logging$lambda$18$isInfo(logLevel) && longOrNull == null) || ((Logging$lambda$18$isHeaders(logLevel) && longOrNull != null) || Intrinsics.areEqual(httpResponse2.getHeaders().get(HttpHeaders.INSTANCE.getContentEncoding()), "gzip")))) {
                    str = "<-- " + httpResponse2.getStatus() + ' ' + pathQuery(request.getUrl()) + " (" + timestamp + "ms)";
                } else {
                    str = "<-- " + httpResponse2.getStatus() + ' ' + pathQuery(request.getUrl()) + " (" + timestamp + "ms, unknown-byte body)";
                }
                list2.add(str);
                if (Logging$lambda$18$isHeaders(logLevel) || Logging$lambda$18$isBody(logLevel)) {
                    for (Map.Entry<String, List<String>> entry : httpResponse2.getHeaders().entries()) {
                        String key = entry.getKey();
                        List<String> value = entry.getValue();
                        Iterator<T> it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!((SanitizedHeader) next).getPredicate().invoke(key).booleanValue());
                        if (next == null) {
                            list2.add(key + ": " + CollectionsKt.joinToString$default(value, ", ", null, null, 0, null, null, 62, null));
                        } else {
                            list2.add(key + ": ██");
                        }
                    }
                    if (!Logging$lambda$18$isBody(logLevel)) {
                        list2.add("<-- END HTTP");
                        return httpResponse2;
                    }
                    if (longOrNull != null && longOrNull.longValue() == 0) {
                        list2.add("<-- END HTTP (" + timestamp + "ms, " + longOrNull + "-byte body)");
                        return httpResponse2;
                    }
                    if (Intrinsics.areEqual(HttpMessagePropertiesKt.contentType(httpResponse2), ContentType.Text.INSTANCE.getEventStream())) {
                        list2.add("<-- END HTTP (streaming)");
                        return httpResponse2;
                    }
                    if (DoubleReceivePluginKt.isSaved(httpResponse2)) {
                        ByteReadChannel rawContent = httpResponse2.getRawContent();
                        loggingKt$Logging$2$logResponseOkHttpFormat$1.L$0 = httpResponse2;
                        loggingKt$Logging$2$logResponseOkHttpFormat$1.label = 1;
                        if (Logging$lambda$18$logResponseBody(clientPluginBuilder, httpResponse2, rawContent, list2, loggingKt$Logging$2$logResponseOkHttpFormat$1) == coroutine_suspended) {
                        }
                    } else {
                        Pair<ByteReadChannel, ByteReadChannel> pairSplit = ByteChannelsKt.split(httpResponse2.getRawContent(), httpResponse2);
                        ByteReadChannel byteReadChannelComponent1 = pairSplit.component1();
                        ByteReadChannel byteReadChannelComponent2 = pairSplit.component2();
                        loggingKt$Logging$2$logResponseOkHttpFormat$1.L$0 = httpResponse2;
                        loggingKt$Logging$2$logResponseOkHttpFormat$1.L$1 = byteReadChannelComponent1;
                        loggingKt$Logging$2$logResponseOkHttpFormat$1.label = 2;
                        if (Logging$lambda$18$logResponseBody(clientPluginBuilder, httpResponse2, byteReadChannelComponent2, list2, loggingKt$Logging$2$logResponseOkHttpFormat$1) != coroutine_suspended) {
                            byteReadChannel = byteReadChannelComponent1;
                        }
                    }
                    return coroutine_suspended;
                }
            }
            return httpResponse2;
        }
        if (i == 1) {
            HttpResponse httpResponse3 = (HttpResponse) loggingKt$Logging$2$logResponseOkHttpFormat$1.L$0;
            ResultKt.throwOnFailure(obj);
            return httpResponse3;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        byteReadChannel = (ByteReadChannel) loggingKt$Logging$2$logResponseOkHttpFormat$1.L$1;
        httpResponse2 = (HttpResponse) loggingKt$Logging$2$logResponseOkHttpFormat$1.L$0;
        ResultKt.throwOnFailure(obj);
        return DelegatedCallKt.replaceResponse$default(httpResponse2.getCall(), null, new Function1() { // from class: io.ktor.client.plugins.logging.LoggingKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return LoggingKt.Logging$lambda$18$logResponseOkHttpFormat$lambda$9(byteReadChannel, (HttpResponse) obj2);
            }
        }, 1, null).getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object Logging$lambda$18$logRequestBody$10(OutgoingContent outgoingContent, HttpClientCallLogger httpClientCallLogger, Continuation<? super OutgoingContent> continuation) {
        Charset charset;
        StringBuilder sb = new StringBuilder();
        sb.append("BODY Content-Type: " + outgoingContent.getContentType()).append('\n');
        ContentType contentType = outgoingContent.getContentType();
        if (contentType == null || (charset = ContentTypesKt.charset(contentType)) == null) {
            charset = Charsets.UTF_8;
        }
        ByteChannel byteChannel = new ByteChannel(false, 1, null);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getDefault().plus(KtorMDCContext_jvmKt.MDCContext()), null, new LoggingKt$Logging$2$logRequestBody$3(byteChannel, charset, sb, httpClientCallLogger, null), 2, null);
        return ObservingUtilsKt.observe(outgoingContent, byteChannel, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Logging$lambda$18$logRequestException(LogLevel logLevel, Logger logger, HttpRequestBuilder httpRequestBuilder, Throwable th) {
        if (logLevel.getInfo()) {
            logger.log("REQUEST " + URLUtilsKt.Url(httpRequestBuilder.getUrl()) + " failed with exception: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object Logging$lambda$18$logRequest(Logger logger, LogLevel logLevel, List<SanitizedHeader> list, HttpRequestBuilder httpRequestBuilder, Continuation<? super OutgoingContent> continuation) throws IOException {
        Object next;
        Object next2;
        Object body = httpRequestBuilder.getBody();
        Intrinsics.checkNotNull(body, "null cannot be cast to non-null type io.ktor.http.content.OutgoingContent");
        OutgoingContent outgoingContent = (OutgoingContent) body;
        HttpClientCallLogger httpClientCallLogger = new HttpClientCallLogger(logger);
        httpRequestBuilder.getAttributes().put(ClientCallLogger, httpClientCallLogger);
        StringBuilder sb = new StringBuilder();
        if (logLevel.getInfo()) {
            sb.append("REQUEST: " + URLUtilsKt.Url(httpRequestBuilder.getUrl())).append('\n');
            sb.append("METHOD: " + httpRequestBuilder.getMethod()).append('\n');
        }
        if (logLevel.getHeaders()) {
            sb.append("COMMON HEADERS\n");
            StringBuilder sb2 = sb;
            LoggingUtilsKt.logHeaders(sb2, httpRequestBuilder.getHeaders().entries(), list);
            sb.append("CONTENT HEADERS\n");
            List<SanitizedHeader> list2 = list;
            Iterator<T> it = list2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((SanitizedHeader) next).getPredicate().invoke(HttpHeaders.INSTANCE.getContentLength()).booleanValue());
            SanitizedHeader sanitizedHeader = (SanitizedHeader) next;
            String placeholder = sanitizedHeader != null ? sanitizedHeader.getPlaceholder() : null;
            Iterator<T> it2 = list2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!((SanitizedHeader) next2).getPredicate().invoke(HttpHeaders.INSTANCE.getContentType()).booleanValue());
            SanitizedHeader sanitizedHeader2 = (SanitizedHeader) next2;
            String placeholder2 = sanitizedHeader2 != null ? sanitizedHeader2.getPlaceholder() : null;
            Long contentLength = outgoingContent.getContentLength();
            if (contentLength != null) {
                long jLongValue = contentLength.longValue();
                String contentLength2 = HttpHeaders.INSTANCE.getContentLength();
                if (placeholder == null) {
                    placeholder = String.valueOf(jLongValue);
                }
                LoggingUtilsKt.logHeader(sb2, contentLength2, placeholder);
            }
            ContentType contentType = outgoingContent.getContentType();
            if (contentType != null) {
                String contentType2 = HttpHeaders.INSTANCE.getContentType();
                if (placeholder2 == null) {
                    placeholder2 = contentType.toString();
                }
                LoggingUtilsKt.logHeader(sb2, contentType2, placeholder2);
            }
            LoggingUtilsKt.logHeaders(sb2, outgoingContent.getHeaders().entries(), list);
        }
        String string = sb.toString();
        String str = string;
        if (str.length() > 0) {
            httpClientCallLogger.logRequest(string);
        }
        if (str.length() == 0 || !logLevel.getBody()) {
            httpClientCallLogger.closeRequestLog();
            return null;
        }
        return Logging$lambda$18$logRequestBody$10(outgoingContent, httpClientCallLogger, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Logging$lambda$18$logResponseException(LogLevel logLevel, StringBuilder sb, HttpRequest httpRequest, Throwable th) {
        if (logLevel.getInfo()) {
            sb.append("RESPONSE " + httpRequest.getUrl() + " failed with exception: " + th);
        }
    }

    static final Unit Logging$lambda$18$lambda$17(LogLevel logLevel, ResponseObserverConfig prepare) {
        Intrinsics.checkNotNullParameter(prepare, "$this$prepare");
        prepare.filter(new Function1() { // from class: io.ktor.client.plugins.logging.LoggingKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LoggingKt.Logging$lambda$18$lambda$17$lambda$16((HttpClientCall) obj));
            }
        });
        prepare.onResponse(new LoggingKt$Logging$2$responseObserver$1$2(logLevel, null));
        return Unit.INSTANCE;
    }

    static final boolean Logging$lambda$18$lambda$17$lambda$16(HttpClientCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !DoubleReceivePluginKt.isSaved(it.getResponse());
    }

    private static final String pathQuery(Url url) {
        StringBuilder sb = new StringBuilder();
        if (url.getEncodedPath().length() == 0) {
            sb.append(DomExceptionUtils.SEPARATOR);
        } else {
            sb.append(url.getEncodedPath());
        }
        if (url.getEncodedQuery().length() != 0) {
            sb.append("?");
            sb.append(url.getEncodedQuery());
        }
        return sb.toString();
    }

    private static final long computeRequestBodySize(Object obj) {
        if (!(obj instanceof OutgoingContent)) {
            throw new IllegalStateException("Check failed.");
        }
        OutgoingContent outgoingContent = (OutgoingContent) obj;
        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
            return ((OutgoingContent.ByteArrayContent) obj).getContent().length;
        }
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return computeRequestBodySize(((OutgoingContent.ContentWrapper) obj).getDelegate());
        }
        if ((outgoingContent instanceof OutgoingContent.NoContent) || (outgoingContent instanceof OutgoingContent.ProtocolUpgrade)) {
            return 0L;
        }
        throw new IllegalStateException(("Unable to calculate the size for type " + Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName()).toString());
    }

    public static /* synthetic */ void Logging$default(HttpClientConfig httpClientConfig, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: io.ktor.client.plugins.logging.LoggingKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LoggingKt.Logging$lambda$20((LoggingConfig) obj2);
                }
            };
        }
        Logging(httpClientConfig, function1);
    }

    static final Unit Logging$lambda$20(LoggingConfig loggingConfig) {
        Intrinsics.checkNotNullParameter(loggingConfig, "<this>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Logging(HttpClientConfig<?> httpClientConfig, Function1<? super LoggingConfig, Unit> block) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        httpClientConfig.install(Logging, block);
    }

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HttpClientCallLogger.class);
        KType kTypeTypeOf2 = null;
        try {
            kTypeTypeOf = Reflection.typeOf(HttpClientCallLogger.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        ClientCallLogger = new AttributeKey<>("CallLogger", new TypeInfo(orCreateKotlinClass, kTypeTypeOf));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Unit.class);
        try {
            kTypeTypeOf2 = Reflection.typeOf(Unit.class);
        } catch (Throwable unused2) {
        }
        DisableLogging = new AttributeKey<>("DisableLogging", new TypeInfo(orCreateKotlinClass2, kTypeTypeOf2));
        Logging = CreatePluginUtilsKt.createClientPlugin("Logging", AnonymousClass1.INSTANCE, new Function1() { // from class: io.ktor.client.plugins.logging.LoggingKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoggingKt.Logging$lambda$18((ClientPluginBuilder) obj);
            }
        });
    }
}
