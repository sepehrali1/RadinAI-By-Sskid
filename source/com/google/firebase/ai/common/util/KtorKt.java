package com.google.firebase.ai.common.util;

import androidx.compose.foundation.style.ResolvedStyleKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: ktor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a6\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\"\u0010\u0003\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0080@¢\u0006\u0002\u0010\b\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0080\b\u001a\u001a\u0010\u000e\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0080@¢\u0006\u0002\u0010\u0012\"\u000e\u0010\u0013\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"onEachLine", "", "Lio/ktor/utils/io/ByteReadChannel;", "block", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeToFlow", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/serialization/json/Json;", "channel", "send", "Lio/ktor/utils/io/ByteChannel;", "bytes", "", "(Lio/ktor/utils/io/ByteChannel;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SSE_SEPARATOR", "com.google.firebase-ai-logic-firebase-ai"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class KtorKt {
    public static final String SSE_SEPARATOR = "\r\n\r\n";

    /* JADX INFO: renamed from: com.google.firebase.ai.common.util.KtorKt$onEachLine$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ktor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.util.KtorKt", f = "ktor.kt", i = {0, 0, 1, 1, 2, 2}, l = {50, 51, 52}, m = "onEachLine", n = {"$this$onEachLine", "block", "$this$onEachLine", "block", "$this$onEachLine", "block"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class C05631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05631(Continuation<? super C05631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KtorKt.onEachLine(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.util.KtorKt$send$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ktor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.util.KtorKt", f = "ktor.kt", i = {0}, l = {ResolvedStyleKt.InheritedFlags}, m = "send", n = {"$this$send"}, s = {"L$0"}, v = 1)
    static final class C05641 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05641(Continuation<? super C05641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KtorKt.send(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[PHI: r9 r10 r11
  0x0050: PHI (r9v1 kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
  (r9v3 kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r9v10 kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
 binds: [B:27:0x0083, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r10v1 io.ktor.utils.io.ByteReadChannel) = (r10v3 io.ktor.utils.io.ByteReadChannel), (r10v9 io.ktor.utils.io.ByteReadChannel) binds: [B:27:0x0083, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r11v2 java.lang.Object) = (r11v6 java.lang.Object), (r11v1 java.lang.Object) binds: [B:27:0x0083, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0063 A[PHI: r9 r10
  0x0063: PHI (r9v4 io.ktor.utils.io.ByteReadChannel) = 
  (r9v0 io.ktor.utils.io.ByteReadChannel)
  (r9v2 io.ktor.utils.io.ByteReadChannel)
  (r9v2 io.ktor.utils.io.ByteReadChannel)
  (r9v2 io.ktor.utils.io.ByteReadChannel)
  (r9v2 io.ktor.utils.io.ByteReadChannel)
  (r9v14 io.ktor.utils.io.ByteReadChannel)
 binds: [B:19:0x0060, B:30:0x0088, B:41:0x0063, B:34:0x0094, B:37:0x00a1, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r10v4 kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
  (r10v0 kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r10v2 kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r10v2 kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r10v2 kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r10v2 kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r10v13 kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
 binds: [B:19:0x0060, B:30:0x0088, B:41:0x0063, B:34:0x0094, B:37:0x00a1, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0088 -> B:20:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a1 -> B:20:0x0063). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object onEachLine(io.ktor.utils.io.ByteReadChannel r9, kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            boolean r0 = r11 instanceof com.google.firebase.ai.common.util.KtorKt.C05631
            if (r0 == 0) goto L14
            r0 = r11
            com.google.firebase.ai.common.util.KtorKt$onEachLine$1 r0 = (com.google.firebase.ai.common.util.KtorKt.C05631) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            com.google.firebase.ai.common.util.KtorKt$onEachLine$1 r0 = new com.google.firebase.ai.common.util.KtorKt$onEachLine$1
            r0.<init>(r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L60
            if (r2 == r7) goto L54
            if (r2 == r5) goto L45
            if (r2 != r4) goto L3d
            java.lang.Object r9 = r0.L$1
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            java.lang.Object r10 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r10 = (io.ktor.utils.io.ByteReadChannel) r10
            kotlin.ResultKt.throwOnFailure(r11)
            r8 = r10
            r10 = r9
            r9 = r8
            goto L63
        L3d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L45:
            java.lang.Object r9 = r0.L$1
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            java.lang.Object r10 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r10 = (io.ktor.utils.io.ByteReadChannel) r10
            kotlin.ResultKt.throwOnFailure(r11)
        L50:
            r8 = r10
            r10 = r9
            r9 = r8
            goto L86
        L54:
            java.lang.Object r9 = r0.L$1
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            java.lang.Object r10 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r10 = (io.ktor.utils.io.ByteReadChannel) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L79
        L60:
            kotlin.ResultKt.throwOnFailure(r11)
        L63:
            boolean r11 = r9.isClosedForRead()
            if (r11 != 0) goto La4
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r7
            java.lang.Object r11 = io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r9, r3, r0, r7, r6)
            if (r11 != r1) goto L76
            goto La3
        L76:
            r8 = r10
            r10 = r9
            r9 = r8
        L79:
            r0.L$0 = r10
            r0.L$1 = r9
            r0.label = r5
            java.lang.Object r11 = io.ktor.utils.io.ByteReadChannelOperationsKt.readUTF8Line$default(r10, r3, r0, r7, r6)
            if (r11 != r1) goto L50
            goto La3
        L86:
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto L63
            r2 = r11
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r2 = r2.length()
            if (r2 != 0) goto L94
            r11 = r6
        L94:
            if (r11 != 0) goto L97
            goto L63
        L97:
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r4
            java.lang.Object r11 = r10.invoke(r11, r0)
            if (r11 != r1) goto L63
        La3:
            return r1
        La4:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.common.util.KtorKt.onEachLine(io.ktor.utils.io.ByteReadChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.firebase.ai.common.util.KtorKt$decodeToFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: ktor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {2, 1, 0}, xi = 176)
    @DebugMetadata(c = "com.google.firebase.ai.common.util.KtorKt$decodeToFlow$1", f = "ktor.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class AnonymousClass1<T> extends SuspendLambda implements Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteReadChannel $channel;
        final /* synthetic */ Json $this_decodeToFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ByteReadChannel byteReadChannel, Json json, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$channel = byteReadChannel;
            this.$this_decodeToFlow = json;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.needClassReification();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$channel, this.$this_decodeToFlow, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super T> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.google.firebase.ai.common.util.KtorKt$decodeToFlow$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ktor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 176)
        @DebugMetadata(c = "com.google.firebase.ai.common.util.KtorKt$decodeToFlow$1$1", f = "ktor.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        public static final class C01161 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            final /* synthetic */ ProducerScope<T> $$this$channelFlow;
            final /* synthetic */ Json $this_decodeToFlow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01161(ProducerScope<? super T> producerScope, Json json, Continuation<? super C01161> continuation) {
                super(2, continuation);
                this.$$this$channelFlow = producerScope;
                this.$this_decodeToFlow = json;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01161 c01161 = new C01161(this.$$this$channelFlow, this.$this_decodeToFlow, continuation);
                c01161.L$0 = obj;
                return c01161;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return ((C01161) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String strRemovePrefix = StringsKt.removePrefix((String) this.L$0, (CharSequence) "data:");
                    ProducerScope<T> producerScope = this.$$this$channelFlow;
                    Json json = this.$this_decodeToFlow;
                    SerializersModule serializersModule = json.getSerializersModule();
                    Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
                    MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
                    Object objDecodeFromString = json.decodeFromString(SerializersKt.serializer(serializersModule, (KType) null), strRemovePrefix);
                    this.label = 1;
                    if (producerScope.send((T) objDecodeFromString, this) == coroutine_suspended) {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = (ProducerScope) this.L$0;
                ByteReadChannel byteReadChannel = this.$channel;
                Intrinsics.needClassReification();
                this.label = 1;
                if (KtorKt.onEachLine(byteReadChannel, new C01161(producerScope, this.$this_decodeToFlow, null), this) == coroutine_suspended) {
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

    public static final /* synthetic */ <T> Flow<T> decodeToFlow(Json json, ByteReadChannel channel) {
        Intrinsics.checkNotNullParameter(json, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.needClassReification();
        return FlowKt.channelFlow(new AnonymousClass1(channel, json, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object send(ByteChannel byteChannel, byte[] bArr, Continuation<? super Unit> continuation) {
        C05641 c05641;
        if (continuation instanceof C05641) {
            c05641 = (C05641) continuation;
            if ((c05641.label & Integer.MIN_VALUE) != 0) {
                c05641.label -= Integer.MIN_VALUE;
            } else {
                c05641 = new C05641(continuation);
            }
        } else {
            c05641 = new C05641(continuation);
        }
        C05641 c05642 = c05641;
        Object obj = c05642.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05642.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c05642.L$0 = byteChannel;
            c05642.label = 1;
            if (ByteWriteChannelOperationsKt.writeFully$default(byteChannel, bArr, 0, 0, c05642, 6, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteChannel = (ByteChannel) c05642.L$0;
            ResultKt.throwOnFailure(obj);
        }
        byteChannel.close();
        return Unit.INSTANCE;
    }
}
