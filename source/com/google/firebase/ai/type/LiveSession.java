package com.google.firebase.ai.type;

import android.content.Context;
import android.media.AudioTrack;
import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.FirebaseApp;
import com.google.firebase.ai.common.APIControllerKt;
import com.google.firebase.ai.common.util.KotlinKt;
import com.google.firebase.annotations.concurrent.Blocking;
import io.ktor.client.plugins.websocket.DefaultClientWebSocketSession;
import io.ktor.http.ContentType;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketSessionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ContextKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: LiveSession.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 Z2\u00020\u0001:\u0004WXYZB\u0099\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012(\b\u0002\u0010\n\u001a\"\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f\u0012&\b\u0002\u0010\u0012\u001a \b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u001f\u001a\u00020 2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000fH\u0087@¢\u0006\u0002\u0010\"J0\u0010\u001f\u001a\u00020 2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f2\b\b\u0002\u0010#\u001a\u00020\u0011H\u0087@¢\u0006\u0002\u0010$JR\u0010\u001f\u001a\u00020 2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f2 \b\u0002\u0010%\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020 \u0018\u00010\u000b2\b\b\u0002\u0010#\u001a\u00020\u0011H\u0087@¢\u0006\u0002\u0010'Jj\u0010\u001f\u001a\u00020 2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f2 \b\u0002\u0010%\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020 \u0018\u00010\u000b2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020 \u0018\u00010\u000f2\b\b\u0002\u0010#\u001a\u00020\u0011H\u0087@¢\u0006\u0002\u0010*J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010+\u001a\u00020,H\u0087@¢\u0006\u0002\u0010-J\u0006\u0010.\u001a\u00020 J\u0006\u0010/\u001a\u00020\u0011J\u0006\u00100\u001a\u00020\u0011J\f\u00101\u001a\b\u0012\u0004\u0012\u00020302J\u0006\u00104\u001a\u00020 J\u001c\u00105\u001a\u00020 2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001307H\u0086@¢\u0006\u0002\u00108J\u0016\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020;H\u0086@¢\u0006\u0002\u0010<J\u0016\u0010=\u001a\u00020 2\u0006\u0010>\u001a\u00020;H\u0086@¢\u0006\u0002\u0010<J\u0016\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020AH\u0086@¢\u0006\u0002\u0010BJ\u000e\u0010C\u001a\u00020 H\u0086@¢\u0006\u0002\u0010DJ\u000e\u0010E\u001a\u00020 H\u0086@¢\u0006\u0002\u0010DJ \u0010F\u001a\u00020 2\u0006\u0010G\u001a\u00020H2\b\b\u0002\u0010I\u001a\u00020\u0011H\u0087@¢\u0006\u0002\u0010JJ\u001e\u0010K\u001a\u00020 \"\u0006\b\u0000\u0010L\u0018\u00012\u0006\u0010M\u001a\u0002HLH\u0082H¢\u0006\u0002\u0010NJ \u0010F\u001a\u00020 2\u0006\u0010@\u001a\u00020A2\b\b\u0002\u0010I\u001a\u00020\u0011H\u0087@¢\u0006\u0002\u0010OJ\u000e\u0010P\u001a\u00020 H\u0086@¢\u0006\u0002\u0010DJ\u001a\u0010Q\u001a\u00020 2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\fH\u0087@¢\u0006\u0002\u0010SJ\b\u0010T\u001a\u00020 H\u0002JT\u0010U\u001a\u00020 2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f2\u001e\u0010%\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020 \u0018\u00010\u000b2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020 \u0018\u00010\u000fH\u0002J\u0012\u0010V\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\n\u001a\"\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0012\u001a \b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/google/firebase/ai/type/LiveSession;", "", "session", "Lio/ktor/client/plugins/websocket/DefaultClientWebSocketSession;", "blockingDispatcher", "Lkotlin/coroutines/CoroutineContext;", "audioHelper", "Lcom/google/firebase/ai/type/AudioHelper;", "firebaseApp", "Lcom/google/firebase/FirebaseApp;", "connectionFactory", "Lkotlin/Function2;", "Lcom/google/firebase/ai/type/SessionResumptionConfig;", "Lkotlin/coroutines/Continuation;", "hasFunction", "Lkotlin/Function1;", "Lcom/google/firebase/ai/type/FunctionCallPart;", "", "executeFunction", "Lcom/google/firebase/ai/type/FunctionResponsePart;", "<init>", "(Lio/ktor/client/plugins/websocket/DefaultClientWebSocketSession;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/ai/type/AudioHelper;Lcom/google/firebase/FirebaseApp;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "networkScope", "Lkotlinx/coroutines/CoroutineScope;", "audioScope", "playBackQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "", "startedReceiving", "Ljava/util/concurrent/atomic/AtomicBoolean;", "startAudioConversation", "", "functionCallHandler", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableInterruptions", "(Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transcriptHandler", "Lcom/google/firebase/ai/type/Transcription;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "goAwayHandler", "Lcom/google/firebase/ai/type/LiveServerGoAway;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "liveAudioConversationConfig", "Lcom/google/firebase/ai/type/LiveAudioConversationConfig;", "(Lcom/google/firebase/ai/type/LiveAudioConversationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopAudioConversation", "isClosed", "isAudioConversationActive", "receive", "Lkotlinx/coroutines/flow/Flow;", "Lcom/google/firebase/ai/type/LiveServerMessage;", "stopReceiving", "sendFunctionResponse", "functionList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendAudioRealtime", ContentType.Audio.TYPE, "Lcom/google/firebase/ai/type/InlineData;", "(Lcom/google/firebase/ai/type/InlineData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendVideoRealtime", ContentType.Video.TYPE, "sendTextRealtime", ContentType.Text.TYPE, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendStartActivityRealtime", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendStopActivityRealtime", "send", "content", "Lcom/google/firebase/ai/type/Content;", "turnComplete", "(Lcom/google/firebase/ai/type/Content;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendFrame", ExifInterface.GPS_DIRECTION_TRUE, "data", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "resumeSession", "sessionResumption", "(Lcom/google/firebase/ai/type/SessionResumptionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordUserAudio", "processModelResponses", "listenForModelPlayback", "LiveClientContent", "LiveClientToolResponse", "LiveRealtimeInput", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LiveSession {
    private static final ExecutorCoroutineDispatcher audioDispatcher;
    private AudioHelper audioHelper;
    private CoroutineScope audioScope;
    private final CoroutineContext blockingDispatcher;
    private final Function2<SessionResumptionConfig, Continuation<? super DefaultClientWebSocketSession>, Object> connectionFactory;
    private final Function2<FunctionCallPart, Continuation<? super FunctionResponsePart>, Object> executeFunction;
    private final FirebaseApp firebaseApp;
    private final Function1<FunctionCallPart, Boolean> hasFunction;
    private CoroutineScope networkScope;
    private final ConcurrentLinkedQueue<byte[]> playBackQueue;
    private volatile DefaultClientWebSocketSession session;
    private final AtomicBoolean startedReceiving;
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "LiveSession";
    private static final int MIN_BUFFER_SIZE = AudioTrack.getMinBufferSize(24000, 4, 2);

    /* JADX INFO: renamed from: com.google.firebase.ai.type.LiveSession$resumeSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.type.LiveSession", f = "LiveSession.kt", i = {}, l = {537, 542}, m = "resumeSession", n = {}, s = {}, v = 1)
    static final class C05801 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05801(Continuation<? super C05801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LiveSession.this.resumeSession(null, this);
        }
    }

    public final Object resumeSession(Continuation<? super Unit> continuation) {
        return resumeSession$default(this, null, continuation, 1, null);
    }

    public final Object send(Content content, Continuation<? super Unit> continuation) {
        return send$default(this, content, false, (Continuation) continuation, 2, (Object) null);
    }

    public final Object send(String str, Continuation<? super Unit> continuation) {
        return send$default(this, str, false, (Continuation) continuation, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveSession(DefaultClientWebSocketSession session, @Blocking CoroutineContext blockingDispatcher, AudioHelper audioHelper, FirebaseApp firebaseApp, Function2<? super SessionResumptionConfig, ? super Continuation<? super DefaultClientWebSocketSession>, ? extends Object> function2, Function1<? super FunctionCallPart, Boolean> function1, Function2<? super FunctionCallPart, ? super Continuation<? super FunctionResponsePart>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        this.session = session;
        this.blockingDispatcher = blockingDispatcher;
        this.audioHelper = audioHelper;
        this.firebaseApp = firebaseApp;
        this.connectionFactory = function2;
        this.hasFunction = function1;
        this.executeFunction = function3;
        this.networkScope = KotlinKt.getCancelledCoroutineScope();
        this.audioScope = KotlinKt.getCancelledCoroutineScope();
        this.playBackQueue = new ConcurrentLinkedQueue<>();
        this.startedReceiving = new AtomicBoolean(false);
    }

    public /* synthetic */ LiveSession(DefaultClientWebSocketSession defaultClientWebSocketSession, CoroutineContext coroutineContext, AudioHelper audioHelper, FirebaseApp firebaseApp, Function2 function2, Function1 function1, Function2 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(defaultClientWebSocketSession, coroutineContext, (i & 4) != 0 ? null : audioHelper, firebaseApp, (i & 16) != 0 ? null : function2, (i & 32) != 0 ? null : function1, (i & 64) != 0 ? null : function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object startAudioConversation$default(LiveSession liveSession, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        return liveSession.startAudioConversation((Function1<? super FunctionCallPart, FunctionResponsePart>) function1, (Continuation<? super Unit>) continuation);
    }

    public final Object startAudioConversation(Function1<? super FunctionCallPart, FunctionResponsePart> function1, Continuation<? super Unit> continuation) {
        Object objStartAudioConversation = startAudioConversation(function1, null, null, false, continuation);
        return objStartAudioConversation == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartAudioConversation : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object startAudioConversation$default(LiveSession liveSession, Function1 function1, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return liveSession.startAudioConversation(function1, z, continuation);
    }

    public final Object startAudioConversation(Function1<? super FunctionCallPart, FunctionResponsePart> function1, boolean z, Continuation<? super Unit> continuation) {
        Object objStartAudioConversation = startAudioConversation(function1, null, null, z, continuation);
        return objStartAudioConversation == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartAudioConversation : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object startAudioConversation$default(LiveSession liveSession, Function1 function1, Function2 function2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return liveSession.startAudioConversation(function1, function2, z, continuation);
    }

    public final Object startAudioConversation(final Function1<? super FunctionCallPart, FunctionResponsePart> function1, final Function2<? super Transcription, ? super Transcription, Unit> function2, final boolean z, Continuation<? super Unit> continuation) {
        Object objStartAudioConversation = startAudioConversation(LiveAudioConversationConfigKt.liveAudioConversationConfig(new Function1() { // from class: com.google.firebase.ai.type.LiveSession$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LiveSession.startAudioConversation$lambda$0(function1, function2, z, (LiveAudioConversationConfig.Builder) obj);
            }
        }), continuation);
        return objStartAudioConversation == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartAudioConversation : Unit.INSTANCE;
    }

    static final Unit startAudioConversation$lambda$0(Function1 function1, Function2 function2, boolean z, LiveAudioConversationConfig.Builder liveAudioConversationConfig) {
        Intrinsics.checkNotNullParameter(liveAudioConversationConfig, "$this$liveAudioConversationConfig");
        liveAudioConversationConfig.functionCallHandler = function1;
        liveAudioConversationConfig.transcriptHandler = function2;
        liveAudioConversationConfig.goAwayHandler = null;
        liveAudioConversationConfig.enableInterruptions = z;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object startAudioConversation$default(LiveSession liveSession, Function1 function1, Function2 function2, Function1 function3, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        if ((i & 4) != 0) {
            function3 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        return liveSession.startAudioConversation(function1, function2, function3, z, continuation);
    }

    public final Object startAudioConversation(final Function1<? super FunctionCallPart, FunctionResponsePart> function1, final Function2<? super Transcription, ? super Transcription, Unit> function2, final Function1<? super LiveServerGoAway, Unit> function3, final boolean z, Continuation<? super Unit> continuation) {
        Object objStartAudioConversation = startAudioConversation(LiveAudioConversationConfigKt.liveAudioConversationConfig(new Function1() { // from class: com.google.firebase.ai.type.LiveSession$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LiveSession.startAudioConversation$lambda$1(function1, function2, function3, z, (LiveAudioConversationConfig.Builder) obj);
            }
        }), continuation);
        return objStartAudioConversation == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartAudioConversation : Unit.INSTANCE;
    }

    static final Unit startAudioConversation$lambda$1(Function1 function1, Function2 function2, Function1 function3, boolean z, LiveAudioConversationConfig.Builder liveAudioConversationConfig) {
        Intrinsics.checkNotNullParameter(liveAudioConversationConfig, "$this$liveAudioConversationConfig");
        liveAudioConversationConfig.functionCallHandler = function1;
        liveAudioConversationConfig.transcriptHandler = function2;
        liveAudioConversationConfig.goAwayHandler = function3;
        liveAudioConversationConfig.enableInterruptions = z;
        return Unit.INSTANCE;
    }

    public final Object startAudioConversation(LiveAudioConversationConfig liveAudioConversationConfig, Continuation<? super Unit> continuation) {
        Context applicationContext = this.firebaseApp.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (ContextCompat.checkSelfPermission(applicationContext, "android.permission.RECORD_AUDIO") != 0) {
            throw new PermissionMissingException("Audio access not provided by the user", null, 2, null);
        }
        Object objCatchAsync$com_google_firebase_ai_logic_firebase_ai = FirebaseAIException.INSTANCE.catchAsync$com_google_firebase_ai_logic_firebase_ai(new AnonymousClass8(liveAudioConversationConfig, null), continuation);
        return objCatchAsync$com_google_firebase_ai_logic_firebase_ai == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCatchAsync$com_google_firebase_ai_logic_firebase_ai : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.type.LiveSession$startAudioConversation$8, reason: invalid class name */
    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.type.LiveSession$startAudioConversation$8", f = "LiveSession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass8 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ LiveAudioConversationConfig $liveAudioConversationConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(LiveAudioConversationConfig liveAudioConversationConfig, Continuation<? super AnonymousClass8> continuation) {
            super(1, continuation);
            this.$liveAudioConversationConfig = liveAudioConversationConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return LiveSession.this.new AnonymousClass8(this.$liveAudioConversationConfig, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (CoroutineScopeKt.isActive(LiveSession.this.networkScope) || CoroutineScopeKt.isActive(LiveSession.this.audioScope)) {
                    Log.w(LiveSession.Companion.getTAG(), "startAudioConversation called after the recording has already started. Call stopAudioConversation to close the previous connection.");
                    return Unit.INSTANCE;
                }
                LiveSession liveSession = LiveSession.this;
                CoroutineContext coroutineContext = liveSession.blockingDispatcher;
                CompletableJob completableJobJob$default = (Job) get$context().get(Job.INSTANCE);
                if (completableJobJob$default == null) {
                    completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
                }
                liveSession.networkScope = CoroutineScopeKt.CoroutineScope(coroutineContext.plus(JobKt.Job(completableJobJob$default)).plus(new CoroutineName("LiveSession Network")));
                LiveSession liveSession2 = LiveSession.this;
                ExecutorCoroutineDispatcher audioDispatcher = LiveSession.Companion.getAudioDispatcher();
                CompletableJob completableJobJob$default2 = (Job) get$context().get(Job.INSTANCE);
                if (completableJobJob$default2 == null) {
                    completableJobJob$default2 = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
                }
                liveSession2.audioScope = CoroutineScopeKt.CoroutineScope(audioDispatcher.plus(JobKt.Job(completableJobJob$default2)).plus(new CoroutineName("LiveSession Audio")));
                LiveSession.this.audioHelper = AudioHelper.INSTANCE.build(this.$liveAudioConversationConfig.getInitializationHandler$com_google_firebase_ai_logic_firebase_ai());
                LiveSession.this.recordUserAudio();
                LiveSession.this.processModelResponses(this.$liveAudioConversationConfig.getFunctionCallHandler$com_google_firebase_ai_logic_firebase_ai(), this.$liveAudioConversationConfig.getTranscriptHandler$com_google_firebase_ai_logic_firebase_ai(), this.$liveAudioConversationConfig.getGoAwayHandler$com_google_firebase_ai_logic_firebase_ai());
                LiveSession.this.listenForModelPlayback(this.$liveAudioConversationConfig.getEnableInterruptions());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void stopAudioConversation() {
        FirebaseAIException.INSTANCE.catch$com_google_firebase_ai_logic_firebase_ai(new Function0() { // from class: com.google.firebase.ai.type.LiveSession$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LiveSession.stopAudioConversation$lambda$0(this.f$0);
            }
        });
    }

    static final Unit stopAudioConversation$lambda$0(LiveSession liveSession) {
        if (!liveSession.startedReceiving.getAndSet(false)) {
            return Unit.INSTANCE;
        }
        CoroutineScopeKt.cancel$default(liveSession.networkScope, null, 1, null);
        CoroutineScopeKt.cancel$default(liveSession.audioScope, null, 1, null);
        liveSession.playBackQueue.clear();
        AudioHelper audioHelper = liveSession.audioHelper;
        if (audioHelper != null) {
            audioHelper.release();
        }
        liveSession.audioHelper = null;
        return Unit.INSTANCE;
    }

    public final boolean isClosed() {
        DefaultClientWebSocketSession defaultClientWebSocketSession = this.session;
        return !CoroutineScopeKt.isActive(defaultClientWebSocketSession) || defaultClientWebSocketSession.getCloseReason().isCompleted();
    }

    public final boolean isAudioConversationActive() {
        return this.audioHelper != null;
    }

    public final Flow<LiveServerMessage> receive() {
        return (Flow) FirebaseAIException.INSTANCE.catch$com_google_firebase_ai_logic_firebase_ai(new Function0() { // from class: com.google.firebase.ai.type.LiveSession$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LiveSession.receive$lambda$0(this.f$0);
            }
        });
    }

    static final Flow receive$lambda$0(LiveSession liveSession) {
        if (liveSession.startedReceiving.getAndSet(true)) {
            throw new SessionAlreadyReceivingException();
        }
        return FlowKt.m10944catch(FlowKt.onCompletion(FlowKt.flow(new LiveSession$receive$1$1(liveSession, null)), new LiveSession$receive$1$2(liveSession, null)), new LiveSession$receive$1$3(null));
    }

    public final void stopReceiving() {
        FirebaseAIException.INSTANCE.catch$com_google_firebase_ai_logic_firebase_ai(new Function0() { // from class: com.google.firebase.ai.type.LiveSession$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LiveSession.stopReceiving$lambda$0(this.f$0);
            }
        });
    }

    static final Unit stopReceiving$lambda$0(LiveSession liveSession) {
        if (!liveSession.startedReceiving.getAndSet(false)) {
            return Unit.INSTANCE;
        }
        CoroutineScopeKt.cancel$default(liveSession.networkScope, null, 1, null);
        CoroutineScopeKt.cancel$default(liveSession.audioScope, null, 1, null);
        liveSession.playBackQueue.clear();
        AudioHelper audioHelper = liveSession.audioHelper;
        if (audioHelper != null) {
            audioHelper.release();
        }
        liveSession.audioHelper = null;
        return Unit.INSTANCE;
    }

    public final Object sendFunctionResponse(List<FunctionResponsePart> list, Continuation<? super Unit> continuation) {
        List<FunctionResponsePart> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((FunctionResponsePart) it.next()).toInternalFunctionResponse$com_google_firebase_ai_logic_firebase_ai());
        }
        Object objCatchAsync$com_google_firebase_ai_logic_firebase_ai = FirebaseAIException.INSTANCE.catchAsync$com_google_firebase_ai_logic_firebase_ai(new LiveSession$sendFunctionResponse$$inlined$sendFrame$1(new LiveClientToolResponse(arrayList).toInternal(), this, null), continuation);
        return objCatchAsync$com_google_firebase_ai_logic_firebase_ai == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCatchAsync$com_google_firebase_ai_logic_firebase_ai : Unit.INSTANCE;
    }

    public final Object sendAudioRealtime(InlineData inlineData, Continuation<? super Unit> continuation) {
        Object objCatchAsync$com_google_firebase_ai_logic_firebase_ai = FirebaseAIException.INSTANCE.catchAsync$com_google_firebase_ai_logic_firebase_ai(new LiveSession$sendAudioRealtime$$inlined$sendFrame$1(new LiveRealtimeInput(inlineData, null, null, false, false, 30, null).toInternal(), this, null), continuation);
        return objCatchAsync$com_google_firebase_ai_logic_firebase_ai == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCatchAsync$com_google_firebase_ai_logic_firebase_ai : Unit.INSTANCE;
    }

    public final Object sendVideoRealtime(InlineData inlineData, Continuation<? super Unit> continuation) {
        Object objCatchAsync$com_google_firebase_ai_logic_firebase_ai = FirebaseAIException.INSTANCE.catchAsync$com_google_firebase_ai_logic_firebase_ai(new LiveSession$sendVideoRealtime$$inlined$sendFrame$1(new LiveRealtimeInput(null, inlineData, null, false, false, 29, null).toInternal(), this, null), continuation);
        return objCatchAsync$com_google_firebase_ai_logic_firebase_ai == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCatchAsync$com_google_firebase_ai_logic_firebase_ai : Unit.INSTANCE;
    }

    public final Object sendTextRealtime(String str, Continuation<? super Unit> continuation) {
        Object objCatchAsync$com_google_firebase_ai_logic_firebase_ai = FirebaseAIException.INSTANCE.catchAsync$com_google_firebase_ai_logic_firebase_ai(new LiveSession$sendTextRealtime$$inlined$sendFrame$1(new LiveRealtimeInput(null, null, str, false, false, 27, null).toInternal(), this, null), continuation);
        return objCatchAsync$com_google_firebase_ai_logic_firebase_ai == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCatchAsync$com_google_firebase_ai_logic_firebase_ai : Unit.INSTANCE;
    }

    public final Object sendStartActivityRealtime(Continuation<? super Unit> continuation) {
        Object objCatchAsync$com_google_firebase_ai_logic_firebase_ai = FirebaseAIException.INSTANCE.catchAsync$com_google_firebase_ai_logic_firebase_ai(new LiveSession$sendStartActivityRealtime$$inlined$sendFrame$1(new LiveRealtimeInput(null, null, null, true, false, 23, null).toInternal(), this, null), continuation);
        return objCatchAsync$com_google_firebase_ai_logic_firebase_ai == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCatchAsync$com_google_firebase_ai_logic_firebase_ai : Unit.INSTANCE;
    }

    public final Object sendStopActivityRealtime(Continuation<? super Unit> continuation) {
        Object objCatchAsync$com_google_firebase_ai_logic_firebase_ai = FirebaseAIException.INSTANCE.catchAsync$com_google_firebase_ai_logic_firebase_ai(new LiveSession$sendStopActivityRealtime$$inlined$sendFrame$1(new LiveRealtimeInput(null, null, null, false, true, 15, null).toInternal(), this, null), continuation);
        return objCatchAsync$com_google_firebase_ai_logic_firebase_ai == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCatchAsync$com_google_firebase_ai_logic_firebase_ai : Unit.INSTANCE;
    }

    public static /* synthetic */ Object send$default(LiveSession liveSession, Content content, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return liveSession.send(content, z, (Continuation<? super Unit>) continuation);
    }

    public final Object send(Content content, boolean z, Continuation<? super Unit> continuation) {
        Object objCatchAsync$com_google_firebase_ai_logic_firebase_ai = FirebaseAIException.INSTANCE.catchAsync$com_google_firebase_ai_logic_firebase_ai(new LiveSession$send$$inlined$sendFrame$1(new LiveClientContent(CollectionsKt.listOf(content.toInternal$com_google_firebase_ai_logic_firebase_ai()), z).toInternal(), this, null), continuation);
        return objCatchAsync$com_google_firebase_ai_logic_firebase_ai == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCatchAsync$com_google_firebase_ai_logic_firebase_ai : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.type.LiveSession$sendFrame$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.type.LiveSession$sendFrame$2", f = "LiveSession.kt", i = {}, l = {491}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class C05812 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ T $data;
        int label;
        final /* synthetic */ LiveSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05812(T t, LiveSession liveSession, Continuation<? super C05812> continuation) {
            super(1, continuation);
            this.$data = t;
            this.this$0 = liveSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C05812(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C05812) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Json json = APIControllerKt.getJSON();
                T t = this.$data;
                SerializersModule serializersModule = json.getSerializersModule();
                Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
                MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
                String strEncodeToString = json.encodeToString(SerializersKt.serializer(serializersModule, (KType) null), t);
                this.label = 1;
                if (this.this$0.session.send(new Frame.Text(strEncodeToString), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final /* synthetic */ <T> Object sendFrame(T t, Continuation<? super Unit> continuation) {
        FirebaseAIException.Companion companion = FirebaseAIException.INSTANCE;
        Intrinsics.needClassReification();
        companion.catchAsync$com_google_firebase_ai_logic_firebase_ai(new C05812(t, this, null), continuation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.type.LiveSession$send$3, reason: invalid class name */
    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.type.LiveSession$send$3", f = "LiveSession.kt", i = {}, l = {504}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        final /* synthetic */ boolean $turnComplete;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, boolean z, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$text = str;
            this.$turnComplete = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return LiveSession.this.new AnonymousClass3(this.$text, this.$turnComplete, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (LiveSession.this.send(new Content.Builder().addText(this.$text).build(), this.$turnComplete, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Object send$default(LiveSession liveSession, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return liveSession.send(str, z, (Continuation<? super Unit>) continuation);
    }

    public final Object send(String str, boolean z, Continuation<? super Unit> continuation) {
        Object objCatchAsync$com_google_firebase_ai_logic_firebase_ai = FirebaseAIException.INSTANCE.catchAsync$com_google_firebase_ai_logic_firebase_ai(new AnonymousClass3(str, z, null), continuation);
        return objCatchAsync$com_google_firebase_ai_logic_firebase_ai == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCatchAsync$com_google_firebase_ai_logic_firebase_ai : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.type.LiveSession$close$2, reason: invalid class name */
    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.type.LiveSession$close$2", f = "LiveSession.kt", i = {}, l = {517}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return LiveSession.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WebSocketSessionKt.close$default(LiveSession.this.session, null, this, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LiveSession.this.stopAudioConversation();
            return Unit.INSTANCE;
        }
    }

    public final Object close(Continuation<? super Unit> continuation) {
        Object objCatchAsync$com_google_firebase_ai_logic_firebase_ai = FirebaseAIException.INSTANCE.catchAsync$com_google_firebase_ai_logic_firebase_ai(new AnonymousClass2(null), continuation);
        return objCatchAsync$com_google_firebase_ai_logic_firebase_ai == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCatchAsync$com_google_firebase_ai_logic_firebase_ai : Unit.INSTANCE;
    }

    public static /* synthetic */ Object resumeSession$default(LiveSession liveSession, SessionResumptionConfig sessionResumptionConfig, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            sessionResumptionConfig = null;
        }
        return liveSession.resumeSession(sessionResumptionConfig, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (io.ktor.websocket.WebSocketSessionKt.close$default(r6, null, r0, 1, null) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resumeSession(com.google.firebase.ai.type.SessionResumptionConfig r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.google.firebase.ai.type.LiveSession.C05801
            if (r0 == 0) goto L14
            r0 = r7
            com.google.firebase.ai.type.LiveSession$resumeSession$1 r0 = (com.google.firebase.ai.type.LiveSession.C05801) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.google.firebase.ai.type.LiveSession$resumeSession$1 r0 = new com.google.firebase.ai.type.LiveSession$resumeSession$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L5b
            goto L5b
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.functions.Function2<com.google.firebase.ai.type.SessionResumptionConfig, kotlin.coroutines.Continuation<? super io.ktor.client.plugins.websocket.DefaultClientWebSocketSession>, java.lang.Object> r7 = r5.connectionFactory
            if (r7 == 0) goto L5e
            r0.label = r4
            java.lang.Object r7 = r7.invoke(r6, r0)
            if (r7 != r1) goto L49
            goto L5a
        L49:
            io.ktor.client.plugins.websocket.DefaultClientWebSocketSession r7 = (io.ktor.client.plugins.websocket.DefaultClientWebSocketSession) r7
            io.ktor.client.plugins.websocket.DefaultClientWebSocketSession r6 = r5.session
            r5.session = r7
            io.ktor.websocket.WebSocketSession r6 = (io.ktor.websocket.WebSocketSession) r6     // Catch: java.lang.Exception -> L5b
            r0.label = r3     // Catch: java.lang.Exception -> L5b
            r5 = 0
            java.lang.Object r5 = io.ktor.websocket.WebSocketSessionKt.close$default(r6, r5, r0, r4, r5)     // Catch: java.lang.Exception -> L5b
            if (r5 != r1) goto L5b
        L5a:
            return r1
        L5b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L5e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "resumeSession is not supported on this instance."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.type.LiveSession.resumeSession(com.google.firebase.ai.type.SessionResumptionConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordUserAudio() {
        Flow<byte[]> flowListenToRecording;
        Flow flowBuffer$default;
        Flow flowFlowOn;
        Flow flowAccumulateUntil$default;
        Flow flowOnEach;
        Flow flowM10944catch;
        AudioHelper audioHelper = this.audioHelper;
        if (audioHelper == null || (flowListenToRecording = audioHelper.listenToRecording()) == null || (flowBuffer$default = FlowKt__ContextKt.buffer$default(flowListenToRecording, Integer.MAX_VALUE, null, 2, null)) == null || (flowFlowOn = FlowKt.flowOn(flowBuffer$default, audioDispatcher)) == null || (flowAccumulateUntil$default = KotlinKt.accumulateUntil$default(flowFlowOn, MIN_BUFFER_SIZE, false, 2, null)) == null || (flowOnEach = FlowKt.onEach(flowAccumulateUntil$default, new C05781(null))) == null || (flowM10944catch = FlowKt.m10944catch(flowOnEach, new C05792(null))) == null) {
            return;
        }
        FlowKt.launchIn(flowM10944catch, this.networkScope);
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.type.LiveSession$recordUserAudio$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.type.LiveSession$recordUserAudio$1", f = "LiveSession.kt", i = {}, l = {557, 560}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C05781 extends SuspendLambda implements Function2<byte[], Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05781(Continuation<? super C05781> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05781 c05781 = LiveSession.this.new C05781(continuation);
            c05781.L$0 = obj;
            return c05781;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(byte[] bArr, Continuation<? super Unit> continuation) {
            return ((C05781) create(bArr, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(0, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L48
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3a
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                byte[] r7 = (byte[]) r7
                com.google.firebase.ai.type.LiveSession r1 = com.google.firebase.ai.type.LiveSession.this
                com.google.firebase.ai.type.InlineData r4 = new com.google.firebase.ai.type.InlineData
                java.lang.String r5 = "audio/pcm"
                r4.<init>(r7, r5)
                r7 = r6
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r6.label = r3
                java.lang.Object r7 = r1.sendAudioRealtime(r4, r7)
                if (r7 != r0) goto L3a
                goto L47
            L3a:
                r7 = r6
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r6.label = r2
                r1 = 0
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r1, r7)
                if (r6 != r0) goto L48
            L47:
                return r0
            L48:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.type.LiveSession.C05781.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.type.LiveSession$recordUserAudio$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.type.LiveSession$recordUserAudio$2", f = "LiveSession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C05792 extends SuspendLambda implements Function3<FlowCollector<? super byte[]>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05792(Continuation<? super C05792> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super byte[]> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C05792 c05792 = new C05792(continuation);
            c05792.L$0 = th;
            return c05792.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai((Throwable) this.L$0);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.type.LiveSession$processModelResponses$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/google/firebase/ai/type/LiveServerMessage;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.type.LiveSession$processModelResponses$1", f = "LiveSession.kt", i = {1}, l = {597, 604, 603}, m = "invokeSuspend", n = {"destination$iv$iv"}, s = {"L$1"}, v = 1)
    static final class C05771 extends SuspendLambda implements Function2<LiveServerMessage, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<FunctionCallPart, FunctionResponsePart> $functionCallHandler;
        final /* synthetic */ Function1<LiveServerGoAway, Unit> $goAwayHandler;
        final /* synthetic */ Function2<Transcription, Transcription, Unit> $transcriptHandler;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ LiveSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C05771(Function1<? super FunctionCallPart, FunctionResponsePart> function1, LiveSession liveSession, Function2<? super Transcription, ? super Transcription, Unit> function2, Function1<? super LiveServerGoAway, Unit> function3, Continuation<? super C05771> continuation) {
            super(2, continuation);
            this.$functionCallHandler = function1;
            this.this$0 = liveSession;
            this.$transcriptHandler = function2;
            this.$goAwayHandler = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05771 c05771 = new C05771(this.$functionCallHandler, this.this$0, this.$transcriptHandler, this.$goAwayHandler, continuation);
            c05771.L$0 = obj;
            return c05771;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(LiveServerMessage liveServerMessage, Continuation<? super Unit> continuation) {
            return ((C05771) create(liveServerMessage, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0111  */
        /* JADX WARN: Code duplicated, block: B:47:0x012e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x012e -> B:48:0x012f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 613
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.type.LiveSession.C05771.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processModelResponses(Function1<? super FunctionCallPart, FunctionResponsePart> functionCallHandler, Function2<? super Transcription, ? super Transcription, Unit> transcriptHandler, Function1<? super LiveServerGoAway, Unit> goAwayHandler) {
        FlowKt.launchIn(FlowKt.onEach(receive(), new C05771(functionCallHandler, this, transcriptHandler, goAwayHandler, null)), this.networkScope);
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.type.LiveSession$listenForModelPlayback$1, reason: invalid class name */
    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.type.LiveSession$listenForModelPlayback$1", f = "LiveSession.kt", i = {0}, l = {671}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enableInterruptions;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$enableInterruptions = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = LiveSession.this.new AnonymousClass1(this.$enableInterruptions, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            AudioHelper audioHelper;
            AudioHelper audioHelper2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (CoroutineScopeKt.isActive(coroutineScope)) {
                byte[] bArr = (byte[]) LiveSession.this.playBackQueue.poll();
                boolean z = this.$enableInterruptions;
                if (bArr != null) {
                    if (!z && (audioHelper2 = LiveSession.this.audioHelper) != null) {
                        audioHelper2.pauseRecording();
                    }
                    AudioHelper audioHelper3 = LiveSession.this.audioHelper;
                    if (audioHelper3 != null) {
                        audioHelper3.playAudio(bArr);
                    }
                } else {
                    if (!z && (audioHelper = LiveSession.this.audioHelper) != null) {
                        audioHelper.resumeRecording();
                    }
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (DelayKt.delay(0L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ void listenForModelPlayback$default(LiveSession liveSession, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        liveSession.listenForModelPlayback(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void listenForModelPlayback(boolean enableInterruptions) {
        BuildersKt__Builders_commonKt.launch$default(this.audioScope, null, null, new AnonymousClass1(enableInterruptions, null), 3, null);
    }

    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000fB\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveClientContent;", "", "turns", "", "Lcom/google/firebase/ai/type/Content$Internal;", "turnComplete", "", "<init>", "(Ljava/util/List;Z)V", "getTurns", "()Ljava/util/List;", "getTurnComplete", "()Z", "toInternal", "Lcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal;", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class LiveClientContent {
        private final boolean turnComplete;
        private final List<Content.Internal> turns;

        /* JADX INFO: compiled from: LiveSession.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0003\u0015\u0016\u0017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ%\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal;", "", "clientContent", "Lcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal$LiveClientContentData;", "<init>", "(Lcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal$LiveClientContentData;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal$LiveClientContentData;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getClientContent", "()Lcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal$LiveClientContentData;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "LiveClientContentData", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @Serializable
        public static final class Internal {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final LiveClientContentData clientContent;

            /* JADX INFO: compiled from: LiveSession.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final KSerializer<Internal> serializer() {
                    return LiveSession$LiveClientContent$Internal$$serializer.INSTANCE;
                }
            }

            /* JADX INFO: compiled from: LiveSession.kt */
            @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J#\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal$LiveClientContentData;", "", "turns", "", "Lcom/google/firebase/ai/type/Content$Internal;", "turnComplete", "", "<init>", "(Ljava/util/List;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTurns", "()Ljava/util/List;", "getTurnComplete", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            @Serializable
            public static final /* data */ class LiveClientContentData {
                private final boolean turnComplete;
                private final List<Content.Internal> turns;

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.LiveSession$LiveClientContent$Internal$LiveClientContentData$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LiveSession.LiveClientContent.Internal.LiveClientContentData._childSerializers$_anonymous_();
                    }
                }), null};

                /* JADX INFO: Access modifiers changed from: private */
                public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                    return new ArrayListSerializer(Content$Internal$$serializer.INSTANCE);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ LiveClientContentData copy$default(LiveClientContentData liveClientContentData, List list, boolean z, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = liveClientContentData.turns;
                    }
                    if ((i & 2) != 0) {
                        z = liveClientContentData.turnComplete;
                    }
                    return liveClientContentData.copy(list, z);
                }

                public final List<Content.Internal> component1() {
                    return this.turns;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final boolean getTurnComplete() {
                    return this.turnComplete;
                }

                public final LiveClientContentData copy(List<Content.Internal> turns, boolean turnComplete) {
                    Intrinsics.checkNotNullParameter(turns, "turns");
                    return new LiveClientContentData(turns, turnComplete);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof LiveClientContentData)) {
                        return false;
                    }
                    LiveClientContentData liveClientContentData = (LiveClientContentData) other;
                    return Intrinsics.areEqual(this.turns, liveClientContentData.turns) && this.turnComplete == liveClientContentData.turnComplete;
                }

                public int hashCode() {
                    return (this.turns.hashCode() * 31) + Boolean.hashCode(this.turnComplete);
                }

                public String toString() {
                    return "LiveClientContentData(turns=" + this.turns + ", turnComplete=" + this.turnComplete + ')';
                }

                /* JADX INFO: compiled from: LiveSession.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal$LiveClientContentData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveSession$LiveClientContent$Internal$LiveClientContentData;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    public final KSerializer<LiveClientContentData> serializer() {
                        return LiveSession$LiveClientContent$Internal$LiveClientContentData$$serializer.INSTANCE;
                    }
                }

                public /* synthetic */ LiveClientContentData(int i, List list, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
                    if (3 != (i & 3)) {
                        PluginExceptionsKt.throwMissingFieldException(i, 3, LiveSession$LiveClientContent$Internal$LiveClientContentData$$serializer.INSTANCE.getDescriptor());
                    }
                    this.turns = list;
                    this.turnComplete = z;
                }

                public LiveClientContentData(List<Content.Internal> turns, boolean z) {
                    Intrinsics.checkNotNullParameter(turns, "turns");
                    this.turns = turns;
                    this.turnComplete = z;
                }

                @JvmStatic
                public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(LiveClientContentData self, CompositeEncoder output, SerialDescriptor serialDesc) {
                    output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.turns);
                    output.encodeBooleanElement(serialDesc, 1, self.turnComplete);
                }

                public final List<Content.Internal> getTurns() {
                    return this.turns;
                }

                public final boolean getTurnComplete() {
                    return this.turnComplete;
                }
            }

            public /* synthetic */ Internal(int i, LiveClientContentData liveClientContentData, SerializationConstructorMarker serializationConstructorMarker) {
                if (1 != (i & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 1, LiveSession$LiveClientContent$Internal$$serializer.INSTANCE.getDescriptor());
                }
                this.clientContent = liveClientContentData;
            }

            public Internal(LiveClientContentData clientContent) {
                Intrinsics.checkNotNullParameter(clientContent, "clientContent");
                this.clientContent = clientContent;
            }

            public final LiveClientContentData getClientContent() {
                return this.clientContent;
            }
        }

        public LiveClientContent(List<Content.Internal> turns, boolean z) {
            Intrinsics.checkNotNullParameter(turns, "turns");
            this.turns = turns;
            this.turnComplete = z;
        }

        public final boolean getTurnComplete() {
            return this.turnComplete;
        }

        public final List<Content.Internal> getTurns() {
            return this.turns;
        }

        public final Internal toInternal() {
            return new Internal(new Internal.LiveClientContentData(this.turns, this.turnComplete));
        }
    }

    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\t\u001a\u00020\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse;", "", "functionResponses", "", "Lcom/google/firebase/ai/type/FunctionResponsePart$Internal$FunctionResponse;", "<init>", "(Ljava/util/List;)V", "getFunctionResponses", "()Ljava/util/List;", "toInternal", "Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal;", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class LiveClientToolResponse {
        private final List<FunctionResponsePart.Internal.FunctionResponse> functionResponses;

        public LiveClientToolResponse(List<FunctionResponsePart.Internal.FunctionResponse> functionResponses) {
            Intrinsics.checkNotNullParameter(functionResponses, "functionResponses");
            this.functionResponses = functionResponses;
        }

        /* JADX INFO: compiled from: LiveSession.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0081\b\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001d\u001e\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006 "}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal;", "", "toolResponse", "Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal$LiveClientToolResponseData;", "<init>", "(Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal$LiveClientToolResponseData;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal$LiveClientToolResponseData;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getToolResponse", "()Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal$LiveClientToolResponseData;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "LiveClientToolResponseData", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @Serializable
        public static final /* data */ class Internal {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final LiveClientToolResponseData toolResponse;

            public static /* synthetic */ Internal copy$default(Internal internal, LiveClientToolResponseData liveClientToolResponseData, int i, Object obj) {
                if ((i & 1) != 0) {
                    liveClientToolResponseData = internal.toolResponse;
                }
                return internal.copy(liveClientToolResponseData);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LiveClientToolResponseData getToolResponse() {
                return this.toolResponse;
            }

            public final Internal copy(LiveClientToolResponseData toolResponse) {
                Intrinsics.checkNotNullParameter(toolResponse, "toolResponse");
                return new Internal(toolResponse);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Internal) && Intrinsics.areEqual(this.toolResponse, ((Internal) other).toolResponse);
            }

            public int hashCode() {
                return this.toolResponse.hashCode();
            }

            public String toString() {
                return "Internal(toolResponse=" + this.toolResponse + ')';
            }

            /* JADX INFO: compiled from: LiveSession.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final KSerializer<Internal> serializer() {
                    return LiveSession$LiveClientToolResponse$Internal$$serializer.INSTANCE;
                }
            }

            /* JADX INFO: compiled from: LiveSession.kt */
            @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006 "}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal$LiveClientToolResponseData;", "", "functionResponses", "", "Lcom/google/firebase/ai/type/FunctionResponsePart$Internal$FunctionResponse;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFunctionResponses", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            @Serializable
            public static final /* data */ class LiveClientToolResponseData {
                private final List<FunctionResponsePart.Internal.FunctionResponse> functionResponses;

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.LiveSession$LiveClientToolResponse$Internal$LiveClientToolResponseData$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LiveSession.LiveClientToolResponse.Internal.LiveClientToolResponseData._childSerializers$_anonymous_();
                    }
                })};

                /* JADX INFO: Access modifiers changed from: private */
                public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                    return new ArrayListSerializer(FunctionResponsePart$Internal$FunctionResponse$$serializer.INSTANCE);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ LiveClientToolResponseData copy$default(LiveClientToolResponseData liveClientToolResponseData, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = liveClientToolResponseData.functionResponses;
                    }
                    return liveClientToolResponseData.copy(list);
                }

                public final List<FunctionResponsePart.Internal.FunctionResponse> component1() {
                    return this.functionResponses;
                }

                public final LiveClientToolResponseData copy(List<FunctionResponsePart.Internal.FunctionResponse> functionResponses) {
                    Intrinsics.checkNotNullParameter(functionResponses, "functionResponses");
                    return new LiveClientToolResponseData(functionResponses);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof LiveClientToolResponseData) && Intrinsics.areEqual(this.functionResponses, ((LiveClientToolResponseData) other).functionResponses);
                }

                public int hashCode() {
                    return this.functionResponses.hashCode();
                }

                public String toString() {
                    return "LiveClientToolResponseData(functionResponses=" + this.functionResponses + ')';
                }

                /* JADX INFO: compiled from: LiveSession.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal$LiveClientToolResponseData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveSession$LiveClientToolResponse$Internal$LiveClientToolResponseData;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    public final KSerializer<LiveClientToolResponseData> serializer() {
                        return LiveSession$LiveClientToolResponse$Internal$LiveClientToolResponseData$$serializer.INSTANCE;
                    }
                }

                public /* synthetic */ LiveClientToolResponseData(int i, List list, SerializationConstructorMarker serializationConstructorMarker) {
                    if (1 != (i & 1)) {
                        PluginExceptionsKt.throwMissingFieldException(i, 1, LiveSession$LiveClientToolResponse$Internal$LiveClientToolResponseData$$serializer.INSTANCE.getDescriptor());
                    }
                    this.functionResponses = list;
                }

                public LiveClientToolResponseData(List<FunctionResponsePart.Internal.FunctionResponse> functionResponses) {
                    Intrinsics.checkNotNullParameter(functionResponses, "functionResponses");
                    this.functionResponses = functionResponses;
                }

                public final List<FunctionResponsePart.Internal.FunctionResponse> getFunctionResponses() {
                    return this.functionResponses;
                }
            }

            public /* synthetic */ Internal(int i, LiveClientToolResponseData liveClientToolResponseData, SerializationConstructorMarker serializationConstructorMarker) {
                if (1 != (i & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 1, LiveSession$LiveClientToolResponse$Internal$$serializer.INSTANCE.getDescriptor());
                }
                this.toolResponse = liveClientToolResponseData;
            }

            public Internal(LiveClientToolResponseData toolResponse) {
                Intrinsics.checkNotNullParameter(toolResponse, "toolResponse");
                this.toolResponse = toolResponse;
            }

            public final LiveClientToolResponseData getToolResponse() {
                return this.toolResponse;
            }
        }

        public final List<FunctionResponsePart.Internal.FunctionResponse> getFunctionResponses() {
            return this.functionResponses;
        }

        public final Internal toInternal() {
            return new Internal(new Internal.LiveClientToolResponseData(this.functionResponses));
        }
    }

    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0018B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0014\u001a\u00020\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput;", "", ContentType.Audio.TYPE, "Lcom/google/firebase/ai/type/InlineData;", ContentType.Video.TYPE, ContentType.Text.TYPE, "", "activityStart", "", "activityEnd", "<init>", "(Lcom/google/firebase/ai/type/InlineData;Lcom/google/firebase/ai/type/InlineData;Ljava/lang/String;ZZ)V", "getAudio", "()Lcom/google/firebase/ai/type/InlineData;", "getVideo", "getText", "()Ljava/lang/String;", "getActivityStart", "()Z", "getActivityEnd", "toInternal", "Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal;", "ActivityStart", "ActivityEnd", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class LiveRealtimeInput {
        private final boolean activityEnd;
        private final boolean activityStart;
        private final InlineData audio;
        private final String text;
        private final InlineData video;

        public LiveRealtimeInput() {
            this(null, null, null, false, false, 31, null);
        }

        public LiveRealtimeInput(InlineData inlineData, InlineData inlineData2, String str, boolean z, boolean z2) {
            this.audio = inlineData;
            this.video = inlineData2;
            this.text = str;
            this.activityStart = z;
            this.activityEnd = z2;
        }

        public /* synthetic */ LiveRealtimeInput(InlineData inlineData, InlineData inlineData2, String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : inlineData, (i & 2) != 0 ? null : inlineData2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
        }

        public final InlineData getAudio() {
            return this.audio;
        }

        public final InlineData getVideo() {
            return this.video;
        }

        public final String getText() {
            return this.text;
        }

        public final boolean getActivityStart() {
            return this.activityStart;
        }

        /* JADX INFO: compiled from: LiveSession.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0002\u0010\bJ%\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0002\b\u0010¨\u0006\u0013"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityStart;", "", "<init>", "()V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @Serializable
        public static final class ActivityStart {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @JvmStatic
            public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(ActivityStart self, CompositeEncoder output, SerialDescriptor serialDesc) {
            }

            /* JADX INFO: compiled from: LiveSession.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityStart$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityStart;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final KSerializer<ActivityStart> serializer() {
                    return LiveSession$LiveRealtimeInput$ActivityStart$$serializer.INSTANCE;
                }
            }

            public ActivityStart() {
            }

            public /* synthetic */ ActivityStart(int i, SerializationConstructorMarker serializationConstructorMarker) {
            }
        }

        public final boolean getActivityEnd() {
            return this.activityEnd;
        }

        /* JADX INFO: compiled from: LiveSession.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0002\u0010\bJ%\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0002\b\u0010¨\u0006\u0013"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityEnd;", "", "<init>", "()V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @Serializable
        public static final class ActivityEnd {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @JvmStatic
            public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(ActivityEnd self, CompositeEncoder output, SerialDescriptor serialDesc) {
            }

            /* JADX INFO: compiled from: LiveSession.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityEnd$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityEnd;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final KSerializer<ActivityEnd> serializer() {
                    return LiveSession$LiveRealtimeInput$ActivityEnd$$serializer.INSTANCE;
                }
            }

            public ActivityEnd() {
            }

            public /* synthetic */ ActivityEnd(int i, SerializationConstructorMarker serializationConstructorMarker) {
            }
        }

        /* JADX INFO: compiled from: LiveSession.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0003\u0015\u0016\u0017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ%\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal;", "", "realtimeInput", "Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData;", "<init>", "(Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRealtimeInput", "()Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "LiveRealtimeInputData", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @Serializable
        public static final class Internal {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final LiveRealtimeInputData realtimeInput;

            /* JADX INFO: compiled from: LiveSession.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final KSerializer<Internal> serializer() {
                    return LiveSession$LiveRealtimeInput$Internal$$serializer.INSTANCE;
                }
            }

            /* JADX INFO: compiled from: LiveSession.kt */
            @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 /2\u00020\u0001:\u0002./BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0006HÖ\u0081\u0004J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData;", "", ContentType.Audio.TYPE, "Lcom/google/firebase/ai/type/InlineData$Internal;", ContentType.Video.TYPE, ContentType.Text.TYPE, "", "activityStart", "Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityStart;", "activityEnd", "Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityEnd;", "<init>", "(Lcom/google/firebase/ai/type/InlineData$Internal;Lcom/google/firebase/ai/type/InlineData$Internal;Ljava/lang/String;Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityStart;Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityEnd;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/InlineData$Internal;Lcom/google/firebase/ai/type/InlineData$Internal;Ljava/lang/String;Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityStart;Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityEnd;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAudio", "()Lcom/google/firebase/ai/type/InlineData$Internal;", "getVideo", "getText", "()Ljava/lang/String;", "getActivityStart", "()Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityStart;", "getActivityEnd", "()Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$ActivityEnd;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            @Serializable
            public static final /* data */ class LiveRealtimeInputData {

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final ActivityEnd activityEnd;
                private final ActivityStart activityStart;
                private final InlineData.Internal audio;
                private final String text;
                private final InlineData.Internal video;

                public LiveRealtimeInputData() {
                    this((InlineData.Internal) null, (InlineData.Internal) null, (String) null, (ActivityStart) null, (ActivityEnd) null, 31, (DefaultConstructorMarker) null);
                }

                public static /* synthetic */ LiveRealtimeInputData copy$default(LiveRealtimeInputData liveRealtimeInputData, InlineData.Internal internal, InlineData.Internal internal2, String str, ActivityStart activityStart, ActivityEnd activityEnd, int i, Object obj) {
                    if ((i & 1) != 0) {
                        internal = liveRealtimeInputData.audio;
                    }
                    if ((i & 2) != 0) {
                        internal2 = liveRealtimeInputData.video;
                    }
                    if ((i & 4) != 0) {
                        str = liveRealtimeInputData.text;
                    }
                    if ((i & 8) != 0) {
                        activityStart = liveRealtimeInputData.activityStart;
                    }
                    if ((i & 16) != 0) {
                        activityEnd = liveRealtimeInputData.activityEnd;
                    }
                    ActivityEnd activityEnd2 = activityEnd;
                    String str2 = str;
                    return liveRealtimeInputData.copy(internal, internal2, str2, activityStart, activityEnd2);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final InlineData.Internal getAudio() {
                    return this.audio;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final InlineData.Internal getVideo() {
                    return this.video;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getText() {
                    return this.text;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final ActivityStart getActivityStart() {
                    return this.activityStart;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final ActivityEnd getActivityEnd() {
                    return this.activityEnd;
                }

                public final LiveRealtimeInputData copy(InlineData.Internal audio, InlineData.Internal video, String text, ActivityStart activityStart, ActivityEnd activityEnd) {
                    return new LiveRealtimeInputData(audio, video, text, activityStart, activityEnd);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof LiveRealtimeInputData)) {
                        return false;
                    }
                    LiveRealtimeInputData liveRealtimeInputData = (LiveRealtimeInputData) other;
                    return Intrinsics.areEqual(this.audio, liveRealtimeInputData.audio) && Intrinsics.areEqual(this.video, liveRealtimeInputData.video) && Intrinsics.areEqual(this.text, liveRealtimeInputData.text) && Intrinsics.areEqual(this.activityStart, liveRealtimeInputData.activityStart) && Intrinsics.areEqual(this.activityEnd, liveRealtimeInputData.activityEnd);
                }

                public int hashCode() {
                    InlineData.Internal internal = this.audio;
                    int iHashCode = (internal == null ? 0 : internal.hashCode()) * 31;
                    InlineData.Internal internal2 = this.video;
                    int iHashCode2 = (iHashCode + (internal2 == null ? 0 : internal2.hashCode())) * 31;
                    String str = this.text;
                    int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
                    ActivityStart activityStart = this.activityStart;
                    int iHashCode4 = (iHashCode3 + (activityStart == null ? 0 : activityStart.hashCode())) * 31;
                    ActivityEnd activityEnd = this.activityEnd;
                    return iHashCode4 + (activityEnd != null ? activityEnd.hashCode() : 0);
                }

                public String toString() {
                    return "LiveRealtimeInputData(audio=" + this.audio + ", video=" + this.video + ", text=" + this.text + ", activityStart=" + this.activityStart + ", activityEnd=" + this.activityEnd + ')';
                }

                /* JADX INFO: compiled from: LiveSession.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                public static final class Companion {
                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    public final KSerializer<LiveRealtimeInputData> serializer() {
                        return LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData$$serializer.INSTANCE;
                    }
                }

                public /* synthetic */ LiveRealtimeInputData(int i, InlineData.Internal internal, InlineData.Internal internal2, String str, ActivityStart activityStart, ActivityEnd activityEnd, SerializationConstructorMarker serializationConstructorMarker) {
                    if ((i & 1) == 0) {
                        this.audio = null;
                    } else {
                        this.audio = internal;
                    }
                    if ((i & 2) == 0) {
                        this.video = null;
                    } else {
                        this.video = internal2;
                    }
                    if ((i & 4) == 0) {
                        this.text = null;
                    } else {
                        this.text = str;
                    }
                    if ((i & 8) == 0) {
                        this.activityStart = null;
                    } else {
                        this.activityStart = activityStart;
                    }
                    if ((i & 16) == 0) {
                        this.activityEnd = null;
                    } else {
                        this.activityEnd = activityEnd;
                    }
                }

                public LiveRealtimeInputData(InlineData.Internal internal, InlineData.Internal internal2, String str, ActivityStart activityStart, ActivityEnd activityEnd) {
                    this.audio = internal;
                    this.video = internal2;
                    this.text = str;
                    this.activityStart = activityStart;
                    this.activityEnd = activityEnd;
                }

                @JvmStatic
                public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(LiveRealtimeInputData self, CompositeEncoder output, SerialDescriptor serialDesc) {
                    if (output.shouldEncodeElementDefault(serialDesc, 0) || self.audio != null) {
                        output.encodeNullableSerializableElement(serialDesc, 0, InlineData$Internal$$serializer.INSTANCE, self.audio);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 1) || self.video != null) {
                        output.encodeNullableSerializableElement(serialDesc, 1, InlineData$Internal$$serializer.INSTANCE, self.video);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 2) || self.text != null) {
                        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.text);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 3) || self.activityStart != null) {
                        output.encodeNullableSerializableElement(serialDesc, 3, LiveSession$LiveRealtimeInput$ActivityStart$$serializer.INSTANCE, self.activityStart);
                    }
                    if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.activityEnd == null) {
                        return;
                    }
                    output.encodeNullableSerializableElement(serialDesc, 4, LiveSession$LiveRealtimeInput$ActivityEnd$$serializer.INSTANCE, self.activityEnd);
                }

                public /* synthetic */ LiveRealtimeInputData(InlineData.Internal internal, InlineData.Internal internal2, String str, ActivityStart activityStart, ActivityEnd activityEnd, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : internal, (i & 2) != 0 ? null : internal2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : activityStart, (i & 16) != 0 ? null : activityEnd);
                }

                public final InlineData.Internal getAudio() {
                    return this.audio;
                }

                public final InlineData.Internal getVideo() {
                    return this.video;
                }

                public final String getText() {
                    return this.text;
                }

                public final ActivityStart getActivityStart() {
                    return this.activityStart;
                }

                public final ActivityEnd getActivityEnd() {
                    return this.activityEnd;
                }
            }

            public /* synthetic */ Internal(int i, LiveRealtimeInputData liveRealtimeInputData, SerializationConstructorMarker serializationConstructorMarker) {
                if (1 != (i & 1)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 1, LiveSession$LiveRealtimeInput$Internal$$serializer.INSTANCE.getDescriptor());
                }
                this.realtimeInput = liveRealtimeInputData;
            }

            public Internal(LiveRealtimeInputData realtimeInput) {
                Intrinsics.checkNotNullParameter(realtimeInput, "realtimeInput");
                this.realtimeInput = realtimeInput;
            }

            public final LiveRealtimeInputData getRealtimeInput() {
                return this.realtimeInput;
            }
        }

        public final Internal toInternal() {
            InlineData inlineData = this.audio;
            InlineData.Internal internal$com_google_firebase_ai_logic_firebase_ai = inlineData != null ? inlineData.toInternal$com_google_firebase_ai_logic_firebase_ai() : null;
            InlineData inlineData2 = this.video;
            return new Internal(new Internal.LiveRealtimeInputData(internal$com_google_firebase_ai_logic_firebase_ai, inlineData2 != null ? inlineData2.toInternal$com_google_firebase_ai_logic_firebase_ai() : null, this.text, this.activityStart ? new ActivityStart() : null, this.activityEnd ? new ActivityEnd() : null));
        }
    }

    /* JADX INFO: compiled from: LiveSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/google/firebase/ai/type/LiveSession$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "MIN_BUFFER_SIZE", "", "getMIN_BUFFER_SIZE", "()I", "audioDispatcher", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "getAudioDispatcher", "()Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getTAG() {
            return LiveSession.TAG;
        }

        public final int getMIN_BUFFER_SIZE() {
            return LiveSession.MIN_BUFFER_SIZE;
        }

        public final ExecutorCoroutineDispatcher getAudioDispatcher() {
            return LiveSession.audioDispatcher;
        }
    }

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new AudioThreadFactory());
        Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        audioDispatcher = ExecutorsKt.from(executorServiceNewCachedThreadPool);
    }
}
