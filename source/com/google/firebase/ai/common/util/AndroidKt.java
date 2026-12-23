package com.google.firebase.ai.common.util;

import android.media.AudioRecord;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: android.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\u001a\u0012\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u0002H\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"minBufferSize", "", "Landroid/media/AudioRecord;", "getMinBufferSize", "(Landroid/media/AudioRecord;)I", "readAsFlow", "Lkotlinx/coroutines/flow/Flow;", "", "com.google.firebase-ai-logic-firebase-ai"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AndroidKt {
    public static final int getMinBufferSize(AudioRecord audioRecord) {
        Intrinsics.checkNotNullParameter(audioRecord, "<this>");
        return AudioRecord.getMinBufferSize(audioRecord.getSampleRate(), audioRecord.getChannelConfiguration(), audioRecord.getAudioFormat());
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.util.AndroidKt$readAsFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.util.AndroidKt$readAsFlow$1", f = "android.kt", i = {0, 0, 1, 1, 2, 2}, l = {43, AndroidUiModes.UI_MODE_NIGHT_MASK, 52}, m = "invokeSuspend", n = {"$this$flow", "buffer", "$this$flow", "buffer", "$this$flow", "buffer"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super byte[]>, Continuation<? super Unit>, Object> {
        final /* synthetic */ AudioRecord $this_readAsFlow;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AudioRecord audioRecord, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_readAsFlow = audioRecord;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_readAsFlow, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super byte[]> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x004c  */
        /* JADX WARN: Code duplicated, block: B:20:0x0066  */
        /* JADX WARN: Code duplicated, block: B:23:0x007f A[PHI: r1 r7
  0x007f: PHI (r1v5 byte[]) = (r1v4 byte[]), (r1v4 byte[]), (r1v9 byte[]) binds: [B:19:0x0064, B:21:0x007c, B:10:0x001c] A[DONT_GENERATE, DONT_INLINE]
  0x007f: PHI (r7v2 kotlinx.coroutines.flow.FlowCollector) = 
  (r7v1 kotlinx.coroutines.flow.FlowCollector)
  (r7v1 kotlinx.coroutines.flow.FlowCollector)
  (r7v6 kotlinx.coroutines.flow.FlowCollector)
 binds: [B:19:0x0064, B:21:0x007c, B:10:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:26:0x008e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:28:? A[PHI: r1 r7
  PHI (r1v4 byte[]) = (r1v3 byte[]), (r1v5 byte[]), (r1v7 byte[]) binds: [B:12:0x0034, B:24:0x008c, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE]
  PHI (r7v1 kotlinx.coroutines.flow.FlowCollector) = 
  (r7v0 kotlinx.coroutines.flow.FlowCollector)
  (r7v2 kotlinx.coroutines.flow.FlowCollector)
  (r7v4 kotlinx.coroutines.flow.FlowCollector)
 binds: [B:12:0x0034, B:24:0x008c, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:29:? A[LOOP:0: B:13:0x0044->B:29:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008c -> B:13:0x0044). Please report as a decompilation issue!!! */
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
                r4 = 2
                r5 = 1
                r6 = 3
                if (r1 == 0) goto L34
                if (r1 == r5) goto L28
                if (r1 == r4) goto L1c
                if (r1 != r6) goto L14
                goto L28
            L14:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1c:
                java.lang.Object r1 = r10.L$1
                byte[] r1 = (byte[]) r1
                java.lang.Object r7 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                kotlin.ResultKt.throwOnFailure(r11)
                goto L7f
            L28:
                java.lang.Object r1 = r10.L$1
                byte[] r1 = (byte[]) r1
                java.lang.Object r7 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                kotlin.ResultKt.throwOnFailure(r11)
                goto L44
            L34:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                android.media.AudioRecord r1 = r10.$this_readAsFlow
                int r1 = com.google.firebase.ai.common.util.AndroidKt.getMinBufferSize(r1)
                byte[] r1 = new byte[r1]
                r7 = r11
            L44:
                android.media.AudioRecord r11 = r10.$this_readAsFlow
                int r11 = r11.getRecordingState()
                if (r11 == r6) goto L5c
                r11 = r10
                kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
                r10.L$0 = r7
                r10.L$1 = r1
                r10.label = r5
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r2, r11)
                if (r11 != r0) goto L44
                goto L8e
            L5c:
                android.media.AudioRecord r11 = r10.$this_readAsFlow
                r8 = 0
                int r9 = r1.length
                int r11 = r11.read(r1, r8, r9)
                if (r11 <= 0) goto L7f
                byte[] r11 = java.util.Arrays.copyOf(r1, r11)
                java.lang.String r8 = "copyOf(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r8)
                r8 = r10
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r10.L$0 = r7
                r10.L$1 = r1
                r10.label = r4
                java.lang.Object r11 = r7.emit(r11, r8)
                if (r11 != r0) goto L7f
                goto L8e
            L7f:
                r11 = r10
                kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
                r10.L$0 = r7
                r10.L$1 = r1
                r10.label = r6
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r2, r11)
                if (r11 != r0) goto L44
            L8e:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.common.util.AndroidKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Flow<byte[]> readAsFlow(AudioRecord audioRecord) {
        Intrinsics.checkNotNullParameter(audioRecord, "<this>");
        return FlowKt.flow(new AnonymousClass1(audioRecord, null));
    }
}
