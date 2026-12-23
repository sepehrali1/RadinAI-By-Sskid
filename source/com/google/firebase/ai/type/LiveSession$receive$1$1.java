package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: LiveSession.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/google/firebase/ai/type/LiveServerMessage;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.type.LiveSession$receive$1$1", f = "LiveSession.kt", i = {0, 1, 2}, l = {331, 342, 345}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow"}, s = {"L$0", "L$0", "L$0"}, v = 1)
final class LiveSession$receive$1$1 extends SuspendLambda implements Function2<FlowCollector<? super LiveServerMessage>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LiveSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LiveSession$receive$1$1(LiveSession liveSession, Continuation<? super LiveSession$receive$1$1> continuation) {
        super(2, continuation);
        this.this$0 = liveSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveSession$receive$1$1 liveSession$receive$1$1 = new LiveSession$receive$1$1(this.this$0, continuation);
        liveSession$receive$1$1.L$0 = obj;
        return liveSession$receive$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super LiveServerMessage> flowCollector, Continuation<? super Unit> continuation) {
        return ((LiveSession$receive$1$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[PHI: r1
  0x00a5: PHI (r1v3 kotlinx.coroutines.flow.FlowCollector) = 
  (r1v2 kotlinx.coroutines.flow.FlowCollector)
  (r1v2 kotlinx.coroutines.flow.FlowCollector)
  (r1v2 kotlinx.coroutines.flow.FlowCollector)
  (r1v7 kotlinx.coroutines.flow.FlowCollector)
 binds: [B:24:0x0072, B:26:0x0094, B:28:0x00a2, B:10:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[PHI: r1
  PHI (r1v2 kotlinx.coroutines.flow.FlowCollector) = 
  (r1v1 kotlinx.coroutines.flow.FlowCollector)
  (r1v3 kotlinx.coroutines.flow.FlowCollector)
  (r1v5 kotlinx.coroutines.flow.FlowCollector)
 binds: [B:12:0x002d, B:31:0x00b0, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00b0 -> B:13:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2d
            if (r1 == r6) goto L25
            if (r1 == r5) goto L1c
            if (r1 != r4) goto L14
            goto L25
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1c:
            java.lang.Object r1 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto La5
        L25:
            java.lang.Object r1 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L35
        L2d:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
            r1 = r11
        L35:
            com.google.firebase.ai.type.LiveSession r11 = r10.this$0
            io.ktor.client.plugins.websocket.DefaultClientWebSocketSession r11 = com.google.firebase.ai.type.LiveSession.access$getSession$p(r11)
            kotlinx.coroutines.channels.ReceiveChannel r7 = r11.getIncoming()
            java.lang.Object r7 = r7.mo10917tryReceivePtdJZtk()
            com.google.firebase.ai.type.LiveSession r8 = r10.this$0
            java.util.concurrent.atomic.AtomicBoolean r8 = com.google.firebase.ai.type.LiveSession.access$getStartedReceiving$p(r8)
            boolean r8 = r8.get()
            if (r8 == 0) goto Lb3
            boolean r8 = kotlinx.coroutines.channels.ChannelResult.m10932isClosedimpl(r7)
            if (r8 == 0) goto L6c
            com.google.firebase.ai.type.LiveSession r7 = r10.this$0
            io.ktor.client.plugins.websocket.DefaultClientWebSocketSession r7 = com.google.firebase.ai.type.LiveSession.access$getSession$p(r7)
            if (r11 != r7) goto L5e
            goto Lb3
        L5e:
            r11 = r10
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r10.L$0 = r1
            r10.label = r6
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r2, r11)
            if (r11 != r0) goto L35
            goto Lb2
        L6c:
            java.lang.Object r11 = kotlinx.coroutines.channels.ChannelResult.m10929getOrNullimpl(r7)
            io.ktor.websocket.Frame r11 = (io.ktor.websocket.Frame) r11
            if (r11 == 0) goto La5
            kotlinx.serialization.json.Json r7 = com.google.firebase.ai.common.APIControllerKt.getJSON()
            java.lang.String r8 = new java.lang.String
            byte[] r11 = io.ktor.websocket.FrameCommonKt.readBytes(r11)
            java.nio.charset.Charset r9 = kotlin.text.Charsets.UTF_8
            r8.<init>(r11, r9)
            r7.getSerializersModule()
            com.google.firebase.ai.type.InternalLiveServerMessage$Companion r11 = com.google.firebase.ai.type.InternalLiveServerMessage.INSTANCE
            kotlinx.serialization.KSerializer r11 = r11.serializer()
            kotlinx.serialization.DeserializationStrategy r11 = (kotlinx.serialization.DeserializationStrategy) r11
            java.lang.Object r11 = r7.decodeFromString(r11, r8)
            com.google.firebase.ai.type.InternalLiveServerMessage r11 = (com.google.firebase.ai.type.InternalLiveServerMessage) r11
            if (r11 == 0) goto La5
            com.google.firebase.ai.type.LiveServerMessage r11 = r11.toPublic()
            r10.L$0 = r1
            r10.label = r5
            java.lang.Object r11 = r1.emit(r11, r10)
            if (r11 != r0) goto La5
            goto Lb2
        La5:
            r11 = r10
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r10.L$0 = r1
            r10.label = r4
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r2, r11)
            if (r11 != r0) goto L35
        Lb2:
            return r0
        Lb3:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.type.LiveSession$receive$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
