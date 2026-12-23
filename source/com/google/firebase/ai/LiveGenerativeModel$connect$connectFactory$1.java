package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.SessionResumptionConfig;
import io.ktor.client.plugins.websocket.DefaultClientWebSocketSession;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: LiveGenerativeModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lio/ktor/client/plugins/websocket/DefaultClientWebSocketSession;", "resumption", "Lcom/google/firebase/ai/type/SessionResumptionConfig;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.LiveGenerativeModel$connect$connectFactory$1", f = "LiveGenerativeModel.kt", i = {0, 1, 2}, l = {136, 137, 138, 143}, m = "invokeSuspend", n = {"data", "webSession", "webSession"}, s = {"L$0", "L$0", "L$0"}, v = 1)
final class LiveGenerativeModel$connect$connectFactory$1 extends SuspendLambda implements Function2<SessionResumptionConfig, Continuation<? super DefaultClientWebSocketSession>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LiveGenerativeModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LiveGenerativeModel$connect$connectFactory$1(LiveGenerativeModel liveGenerativeModel, Continuation<? super LiveGenerativeModel$connect$connectFactory$1> continuation) {
        super(2, continuation);
        this.this$0 = liveGenerativeModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveGenerativeModel$connect$connectFactory$1 liveGenerativeModel$connect$connectFactory$1 = new LiveGenerativeModel$connect$connectFactory$1(this.this$0, continuation);
        liveGenerativeModel$connect$connectFactory$1.L$0 = obj;
        return liveGenerativeModel$connect$connectFactory$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SessionResumptionConfig sessionResumptionConfig, Continuation<? super DefaultClientWebSocketSession> continuation) {
        return ((LiveGenerativeModel$connect$connectFactory$1) create(sessionResumptionConfig, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x016c A[PHI: r2 r4
  0x016c: PHI (r2v20 io.ktor.client.plugins.websocket.DefaultClientWebSocketSession) = 
  (r2v19 io.ktor.client.plugins.websocket.DefaultClientWebSocketSession)
  (r2v27 io.ktor.client.plugins.websocket.DefaultClientWebSocketSession)
 binds: [B:65:0x0169, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]
  0x016c: PHI (r4v2 java.lang.Object) = (r4v1 java.lang.Object), (r4v11 java.lang.Object) binds: [B:65:0x0169, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0185  */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019d, code lost:
    
        if (io.ktor.websocket.WebSocketSessionKt.close$default(r2, null, r19, 1, null) == r1) goto L74;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.LiveGenerativeModel$connect$connectFactory$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
