package com.google.firebase.ai.java;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.concurrent.futures.SuspendToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.FunctionCallPart;
import com.google.firebase.ai.type.FunctionResponsePart;
import com.google.firebase.ai.type.InlineData;
import com.google.firebase.ai.type.LiveAudioConversationConfig;
import com.google.firebase.ai.type.LiveServerMessage;
import com.google.firebase.ai.type.LiveSession;
import com.google.firebase.ai.type.Transcription;
import io.ktor.http.ContentType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.reactive.ReactiveFlowKt;
import org.reactivestreams.Publisher;

/* JADX INFO: compiled from: LiveSessionFutures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 *2\u00020\u0001:\u0002)*B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH'J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nH'J.\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u001e\u0010\r\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000eH'J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0010\u001a\u00020\u0011H'J6\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u001e\u0010\r\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H'J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u0011H'JL\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\u001e\u0010\r\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H'J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\b\u0010\u0013\u001a\u00020\u0006H&J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0016H&J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001b\u001a\u00020\u0019H&J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001d\u001a\u00020\u001eH&J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\"\u001a\u00020#H&J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0011H&J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001d\u001a\u00020\u001eH&J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H&¨\u0006+"}, d2 = {"Lcom/google/firebase/ai/java/LiveSessionFutures;", "", "<init>", "()V", "startAudioConversation", "Lcom/google/common/util/concurrent/ListenableFuture;", "", "liveAudioConversationConfig", "Lcom/google/firebase/ai/type/LiveAudioConversationConfig;", "functionCallHandler", "Lkotlin/Function1;", "Lcom/google/firebase/ai/type/FunctionCallPart;", "Lcom/google/firebase/ai/type/FunctionResponsePart;", "transcriptHandler", "Lkotlin/Function2;", "Lcom/google/firebase/ai/type/Transcription;", "enableInterruptions", "", "stopAudioConversation", "stopReceiving", "sendFunctionResponse", "functionList", "", "sendAudioRealtime", ContentType.Audio.TYPE, "Lcom/google/firebase/ai/type/InlineData;", "sendVideoRealtime", ContentType.Video.TYPE, "sendTextRealtime", ContentType.Text.TYPE, "", "sendStartActivityRealtime", "sendStopActivityRealtime", "send", "content", "Lcom/google/firebase/ai/type/Content;", "turnComplete", "close", "receive", "Lorg/reactivestreams/Publisher;", "Lcom/google/firebase/ai/type/LiveServerMessage;", "FuturesImpl", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class LiveSessionFutures {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final LiveSessionFutures from(LiveSession liveSession) {
        return INSTANCE.from(liveSession);
    }

    public abstract ListenableFuture<Unit> close();

    public abstract Publisher<LiveServerMessage> receive();

    public abstract ListenableFuture<Unit> send(Content content);

    public abstract ListenableFuture<Unit> send(Content content, boolean turnComplete);

    public abstract ListenableFuture<Unit> send(String text);

    public abstract ListenableFuture<Unit> sendAudioRealtime(InlineData audio);

    public abstract ListenableFuture<Unit> sendFunctionResponse(List<FunctionResponsePart> functionList);

    public abstract ListenableFuture<Unit> sendStartActivityRealtime();

    public abstract ListenableFuture<Unit> sendStopActivityRealtime();

    public abstract ListenableFuture<Unit> sendTextRealtime(String text);

    public abstract ListenableFuture<Unit> sendVideoRealtime(InlineData video);

    public abstract ListenableFuture<Unit> startAudioConversation();

    public abstract ListenableFuture<Unit> startAudioConversation(LiveAudioConversationConfig liveAudioConversationConfig);

    public abstract ListenableFuture<Unit> startAudioConversation(Function1<? super FunctionCallPart, FunctionResponsePart> functionCallHandler);

    public abstract ListenableFuture<Unit> startAudioConversation(Function1<? super FunctionCallPart, FunctionResponsePart> functionCallHandler, Function2<? super Transcription, ? super Transcription, Unit> transcriptHandler, boolean enableInterruptions);

    public abstract ListenableFuture<Unit> startAudioConversation(Function1<? super FunctionCallPart, FunctionResponsePart> functionCallHandler, boolean enableInterruptions);

    public abstract ListenableFuture<Unit> startAudioConversation(Function2<? super Transcription, ? super Transcription, Unit> transcriptHandler);

    public abstract ListenableFuture<Unit> startAudioConversation(Function2<? super Transcription, ? super Transcription, Unit> transcriptHandler, boolean enableInterruptions);

    public abstract ListenableFuture<Unit> startAudioConversation(boolean enableInterruptions);

    public abstract ListenableFuture<Unit> stopAudioConversation();

    public abstract void stopReceiving();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LiveSessionFutures.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J$\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0016\u0018\u00010!H\u0017J.\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u001e\u0010#\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020\u000b\u0018\u00010$H\u0017J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010&\u001a\u00020'H\u0017J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0017J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010(\u001a\u00020\u0012H\u0017J6\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u001e\u0010#\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020\u000b\u0018\u00010$2\u0006\u0010(\u001a\u00020\u0012H\u0017JL\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0016\u0018\u00010!2\u001e\u0010#\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020\u000b\u0018\u00010$2\u0006\u0010(\u001a\u00020\u0012H\u0017J,\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0016\u0018\u00010!2\u0006\u0010(\u001a\u00020\u0012H\u0017J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\b\u0010*\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/google/firebase/ai/java/LiveSessionFutures$FuturesImpl;", "Lcom/google/firebase/ai/java/LiveSessionFutures;", "session", "Lcom/google/firebase/ai/type/LiveSession;", "<init>", "(Lcom/google/firebase/ai/type/LiveSession;)V", "receive", "Lorg/reactivestreams/Publisher;", "Lcom/google/firebase/ai/type/LiveServerMessage;", "close", "Lcom/google/common/util/concurrent/ListenableFuture;", "", "send", ContentType.Text.TYPE, "", "content", "Lcom/google/firebase/ai/type/Content;", "turnComplete", "", "sendFunctionResponse", "functionList", "", "Lcom/google/firebase/ai/type/FunctionResponsePart;", "sendAudioRealtime", ContentType.Audio.TYPE, "Lcom/google/firebase/ai/type/InlineData;", "sendVideoRealtime", ContentType.Video.TYPE, "sendTextRealtime", "sendStartActivityRealtime", "sendStopActivityRealtime", "startAudioConversation", "functionCallHandler", "Lkotlin/Function1;", "Lcom/google/firebase/ai/type/FunctionCallPart;", "transcriptHandler", "Lkotlin/Function2;", "Lcom/google/firebase/ai/type/Transcription;", "liveAudioConversationConfig", "Lcom/google/firebase/ai/type/LiveAudioConversationConfig;", "enableInterruptions", "stopAudioConversation", "stopReceiving", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final class FuturesImpl extends LiveSessionFutures {
        private final LiveSession session;

        public FuturesImpl(LiveSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
            this.session = session;
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public Publisher<LiveServerMessage> receive() {
            return ReactiveFlowKt.asPublisher$default(this.session.receive(), null, 1, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> close() {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$close$1(this, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> send(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$send$1(this, text, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> send(Content content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$send$2(this, content, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> send(Content content, boolean turnComplete) {
            Intrinsics.checkNotNullParameter(content, "content");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$send$3(this, content, turnComplete, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> sendFunctionResponse(List<FunctionResponsePart> functionList) {
            Intrinsics.checkNotNullParameter(functionList, "functionList");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$sendFunctionResponse$1(this, functionList, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> sendAudioRealtime(InlineData audio) {
            Intrinsics.checkNotNullParameter(audio, "audio");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$sendAudioRealtime$1(this, audio, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> sendVideoRealtime(InlineData video) {
            Intrinsics.checkNotNullParameter(video, "video");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$sendVideoRealtime$1(this, video, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> sendTextRealtime(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$sendTextRealtime$1(this, text, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> sendStartActivityRealtime() {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$sendStartActivityRealtime$1(this, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> sendStopActivityRealtime() {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$sendStopActivityRealtime$1(this, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> startAudioConversation(Function1<? super FunctionCallPart, FunctionResponsePart> functionCallHandler) {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$startAudioConversation$1(this, functionCallHandler, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> startAudioConversation(Function2<? super Transcription, ? super Transcription, Unit> transcriptHandler) {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$startAudioConversation$2(this, transcriptHandler, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> startAudioConversation(LiveAudioConversationConfig liveAudioConversationConfig) {
            Intrinsics.checkNotNullParameter(liveAudioConversationConfig, "liveAudioConversationConfig");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$startAudioConversation$3(this, liveAudioConversationConfig, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> startAudioConversation() {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$startAudioConversation$4(this, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> startAudioConversation(boolean enableInterruptions) {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$startAudioConversation$5(this, enableInterruptions, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> startAudioConversation(Function2<? super Transcription, ? super Transcription, Unit> transcriptHandler, boolean enableInterruptions) {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$startAudioConversation$6(this, transcriptHandler, enableInterruptions, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> startAudioConversation(Function1<? super FunctionCallPart, FunctionResponsePart> functionCallHandler, Function2<? super Transcription, ? super Transcription, Unit> transcriptHandler, boolean enableInterruptions) {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$startAudioConversation$7(this, functionCallHandler, transcriptHandler, enableInterruptions, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> startAudioConversation(Function1<? super FunctionCallPart, FunctionResponsePart> functionCallHandler, boolean enableInterruptions) {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$startAudioConversation$8(this, functionCallHandler, enableInterruptions, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public ListenableFuture<Unit> stopAudioConversation() {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveSessionFutures$FuturesImpl$stopAudioConversation$1(this, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.LiveSessionFutures
        public void stopReceiving() {
            this.session.stopReceiving();
        }
    }

    /* JADX INFO: compiled from: LiveSessionFutures.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ai/java/LiveSessionFutures$Companion;", "", "<init>", "()V", "from", "Lcom/google/firebase/ai/java/LiveSessionFutures;", "session", "Lcom/google/firebase/ai/type/LiveSession;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final LiveSessionFutures from(LiveSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
            return new FuturesImpl(session);
        }
    }
}
