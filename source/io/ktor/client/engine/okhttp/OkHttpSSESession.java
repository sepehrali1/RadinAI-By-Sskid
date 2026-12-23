package io.ktor.client.engine.okhttp;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.client.plugins.sse.SSEClientException;
import io.ktor.client.plugins.sse.SSESession;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.sse.ServerSentEvent;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import okhttp3.sse.EventSources;

/* JADX INFO: compiled from: OkHttpSSESession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020%2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b&\u0010'R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R \u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u00107\u001a\b\u0012\u0004\u0012\u000203068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpSSESession;", "Lio/ktor/client/plugins/sse/SSESession;", "Lokhttp3/sse/EventSourceListener;", "Lokhttp3/sse/EventSource$Factory;", "factory", "Lokhttp3/Request;", "engineRequest", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lokhttp3/sse/EventSource$Factory;Lokhttp3/Request;Lkotlin/coroutines/CoroutineContext;)V", "Lokhttp3/OkHttpClient;", "engine", "callContext", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/coroutines/CoroutineContext;)V", "Lokhttp3/sse/EventSource;", "eventSource", "Lokhttp3/Response;", "response", "", "onOpen", "(Lokhttp3/sse/EventSource;Lokhttp3/Response;)V", "", "id", "type", "data", "onEvent", "(Lokhttp3/sse/EventSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "t", "onFailure", "(Lokhttp3/sse/EventSource;Ljava/lang/Throwable;Lokhttp3/Response;)V", "onClosed", "(Lokhttp3/sse/EventSource;)V", "cause", "close", "(Ljava/lang/Throwable;)V", "Lio/ktor/client/plugins/sse/SSEClientException;", "mapException", "(Lokhttp3/Response;)Lio/ktor/client/plugins/sse/SSEClientException;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "serverSentEventsSource", "Lokhttp3/sse/EventSource;", "Lkotlinx/coroutines/CompletableDeferred;", "originResponse", "Lkotlinx/coroutines/CompletableDeferred;", "getOriginResponse$ktor_client_okhttp", "()Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/coroutines/channels/Channel;", "Lio/ktor/sse/ServerSentEvent;", "_incoming", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/flow/Flow;", "incoming", "Lkotlinx/coroutines/flow/Flow;", "getIncoming", "()Lkotlinx/coroutines/flow/Flow;", "ktor-client-okhttp"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class OkHttpSSESession extends EventSourceListener implements SSESession {
    private final Channel<ServerSentEvent> _incoming;
    private final CoroutineContext coroutineContext;
    private final Flow<ServerSentEvent> incoming;
    private final CompletableDeferred<Response> originResponse;
    private final EventSource serverSentEventsSource;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    private OkHttpSSESession(EventSource.Factory factory, Request request, CoroutineContext coroutineContext) {
        this.coroutineContext = coroutineContext;
        this.serverSentEventsSource = factory.newEventSource(request, this);
        this.originResponse = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        Channel<ServerSentEvent> channelChannel$default = ChannelKt.Channel$default(8, null, null, 6, null);
        this._incoming = channelChannel$default;
        this.incoming = FlowKt.onCompletion(FlowKt.consumeAsFlow(channelChannel$default), new OkHttpSSESession$incoming$1(this, null));
        JobKt.getJob(getCoroutineContext()).invokeOnCompletion(new Function1() { // from class: io.ktor.client.engine.okhttp.OkHttpSSESession$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OkHttpSSESession._init_$lambda$0(this.f$0, (Throwable) obj);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OkHttpSSESession(OkHttpClient engine, Request engineRequest, CoroutineContext callContext) {
        this(EventSources.createFactory(engine), engineRequest, callContext.plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)).plus(new CoroutineName("OkHttpSSESession")));
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(engineRequest, "engineRequest");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
    }

    public final CompletableDeferred<Response> getOriginResponse$ktor_client_okhttp() {
        return this.originResponse;
    }

    @Override // io.ktor.client.plugins.sse.SSESession
    public Flow<ServerSentEvent> getIncoming() {
        return this.incoming;
    }

    static final Unit _init_$lambda$0(OkHttpSSESession okHttpSSESession, Throwable th) {
        okHttpSSESession.close(null);
        return Unit.INSTANCE;
    }

    @Override // okhttp3.sse.EventSourceListener
    public void onOpen(EventSource eventSource, Response response) {
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        Intrinsics.checkNotNullParameter(response, "response");
        this.originResponse.complete(response);
    }

    @Override // okhttp3.sse.EventSourceListener
    public void onEvent(EventSource eventSource, String id, String type, String data) throws Throwable {
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        Intrinsics.checkNotNullParameter(data, "data");
        Object objTrySendBlocking = ChannelsKt.trySendBlocking(this._incoming, new ServerSentEvent(data, type, id, null, null, 24, null));
        if (objTrySendBlocking instanceof ChannelResult.Failed) {
            Throwable thM10928exceptionOrNullimpl = ChannelResult.m10928exceptionOrNullimpl(objTrySendBlocking);
            if (thM10928exceptionOrNullimpl instanceof CancellationException) {
                throw thM10928exceptionOrNullimpl;
            }
        }
    }

    @Override // okhttp3.sse.EventSourceListener
    public void onFailure(EventSource eventSource, Throwable t, Response response) {
        SSEClientException sSEClientExceptionMapException;
        Headers headers;
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        Integer numValueOf = response != null ? Integer.valueOf(response.code()) : null;
        String str = (response == null || (headers = response.headers()) == null) ? null : headers.get(HttpHeaders.INSTANCE.getContentType());
        if (response != null) {
            int value = HttpStatusCode.INSTANCE.getOK().getValue();
            if (numValueOf == null || numValueOf.intValue() != value || !Intrinsics.areEqual(str, ContentType.Text.INSTANCE.getEventStream().toString())) {
                this.originResponse.complete(response);
                close(null);
                return;
            }
        }
        if (t != null) {
            sSEClientExceptionMapException = new SSEClientException(null, t, "Exception during OkHttpSSESession: " + t.getMessage(), 1, null);
        } else {
            sSEClientExceptionMapException = mapException(response);
        }
        SSEClientException sSEClientException = sSEClientExceptionMapException;
        this.originResponse.completeExceptionally(sSEClientException);
        close(sSEClientException);
    }

    @Override // okhttp3.sse.EventSourceListener
    public void onClosed(EventSource eventSource) {
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        close(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void close(Throwable cause) {
        this._incoming.close(cause);
        this.serverSentEventsSource.cancel();
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    private static final SSEClientException mapException$unexpectedError() {
        return new SSEClientException(null, null, "Unexpected error occurred in OkHttpSSESession", 3, null);
    }

    private final SSEClientException mapException(Response response) {
        ContentType contentType;
        if (response == null) {
            return mapException$unexpectedError();
        }
        if (response.code() != HttpStatusCode.INSTANCE.getOK().getValue()) {
            return new SSEClientException(null, null, "Expected status code " + HttpStatusCode.INSTANCE.getOK().getValue() + " but was " + response.code(), 3, null);
        }
        String str = response.headers().get(HttpHeaders.INSTANCE.getContentType());
        if (!Intrinsics.areEqual((str == null || (contentType = ContentType.INSTANCE.parse(str)) == null) ? null : contentType.withoutParameters(), ContentType.Text.INSTANCE.getEventStream())) {
            return new SSEClientException(null, null, "Content type must be " + ContentType.Text.INSTANCE.getEventStream() + " but was " + response.headers().get(HttpHeaders.INSTANCE.getContentType()), 3, null);
        }
        return mapException$unexpectedError();
    }
}
