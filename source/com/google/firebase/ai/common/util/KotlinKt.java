package com.google.firebase.ai.common.util;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import com.google.api.Publishing;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: kotlin.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u0002H\u0000\u001a&\u0010\u0003\u001a\n \u0005*\u0004\u0018\u0001H\u0004H\u0004\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u0006*\u00020\u0007H\u0080\b¢\u0006\u0002\u0010\b\u001a*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u000e\u0010\u0010\u001a\u00020\u0011H\u0080H¢\u0006\u0002\u0010\u0012\"\u0014\u0010\u0013\u001a\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"removeLast", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "getAnnotation", ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)Ljava/lang/annotation/Annotation;", "accumulateUntil", "Lkotlinx/coroutines/flow/Flow;", "", "minSize", "", "emitLeftOvers", "", "childJob", "Lkotlinx/coroutines/CompletableJob;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CancelledCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCancelledCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "com.google.firebase-ai-logic-firebase-ai"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class KotlinKt {
    private static final CoroutineScope CancelledCoroutineScope;

    public static final StringBuilder removeLast(StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        if (sb.length() == 0) {
            throw new IndexOutOfBoundsException("StringBuilder is empty.");
        }
        StringBuilder sbDeleteCharAt = sb.deleteCharAt(sb.length() - 1);
        Intrinsics.checkNotNullExpressionValue(sbDeleteCharAt, "deleteCharAt(...)");
        return sbDeleteCharAt;
    }

    public static final /* synthetic */ <T extends Annotation> T getAnnotation(Field field) {
        Intrinsics.checkNotNullParameter(field, "<this>");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) field.getAnnotation(Annotation.class);
    }

    public static /* synthetic */ Flow accumulateUntil$default(Flow flow, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return accumulateUntil(flow, i, z);
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.util.KotlinKt$accumulateUntil$1, reason: invalid class name */
    /* JADX INFO: compiled from: kotlin.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.util.KotlinKt$accumulateUntil$1", f = "kotlin.kt", i = {0, 0}, l = {Publishing.DOC_TAG_PREFIX_FIELD_NUMBER, 83}, m = "invokeSuspend", n = {"$this$flow", "accumulator$iv"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super byte[]>, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $emitLeftOvers;
        final /* synthetic */ int $minSize;
        final /* synthetic */ Flow<byte[]> $this_accumulateUntil;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Flow<byte[]> flow, boolean z, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_accumulateUntil = flow;
            this.$emitLeftOvers = z;
            this.$minSize = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_accumulateUntil, this.$emitLeftOvers, this.$minSize, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super byte[]> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x007b, code lost:
        
            if (r3.emit(r8, r7) == r0) goto L20;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [T, java.io.ByteArrayOutputStream] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7e
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                java.lang.Object r1 = r7.L$1
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r3 = r7.L$0
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                kotlin.ResultKt.throwOnFailure(r8)
                goto L56
            L26:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                kotlinx.coroutines.flow.Flow<byte[]> r1 = r7.$this_accumulateUntil
                java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
                r4.<init>()
                int r5 = r7.$minSize
                kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
                r6.<init>()
                r6.element = r4
                com.google.firebase.ai.common.util.KotlinKt$accumulateUntil$1$invokeSuspend$$inlined$fold$1 r4 = new com.google.firebase.ai.common.util.KotlinKt$accumulateUntil$1$invokeSuspend$$inlined$fold$1
                r4.<init>(r6, r5, r8)
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                r5 = r7
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r7.L$0 = r8
                r7.L$1 = r6
                r7.label = r3
                java.lang.Object r1 = r1.collect(r4, r5)
                if (r1 != r0) goto L54
                goto L7d
            L54:
                r3 = r8
                r1 = r6
            L56:
                T r8 = r1.element
                java.io.ByteArrayOutputStream r8 = (java.io.ByteArrayOutputStream) r8
                boolean r1 = r7.$emitLeftOvers
                if (r1 == 0) goto L7e
                int r1 = r8.size()
                if (r1 <= 0) goto L7e
                byte[] r8 = r8.toByteArray()
                java.lang.String r1 = "toByteArray(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)
                r1 = r7
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r4 = 0
                r7.L$0 = r4
                r7.L$1 = r4
                r7.label = r2
                java.lang.Object r7 = r3.emit(r8, r1)
                if (r7 != r0) goto L7e
            L7d:
                return r0
            L7e:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.common.util.KotlinKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Flow<byte[]> accumulateUntil(Flow<byte[]> flow, int i, boolean z) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        return FlowKt.flow(new AnonymousClass1(flow, z, i, null));
    }

    static {
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(EmptyCoroutineContext.INSTANCE);
        CoroutineScopeKt.cancel$default(CoroutineScope, null, 1, null);
        CancelledCoroutineScope = CoroutineScope;
    }

    public static final CoroutineScope getCancelledCoroutineScope() {
        return CancelledCoroutineScope;
    }

    public static final Object childJob(Continuation<? super CompletableJob> continuation) {
        CompletableJob completableJobJob$default = (Job) continuation.get$context().get(Job.INSTANCE);
        if (completableJobJob$default == null) {
            completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        }
        return JobKt.Job(completableJobJob$default);
    }

    private static final Object childJob$$forInline(Continuation<? super CompletableJob> continuation) {
        Continuation continuation2 = null;
        continuation2.get$context();
        throw null;
    }
}
