package io.ktor.websocket;

import androidx.collection.SieveCacheKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.MemoryKt;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: RawWebSocketCommon.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a$\u0010\u000b\u001a\u00020\n*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0087@¢\u0006\u0004\b\u000b\u0010\f\u001a$\u0010\u0011\u001a\u00020\u0006*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0001H\u0087@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkotlinx/io/Source;", "", "maskKey", "mask", "(Lkotlinx/io/Source;I)Lkotlinx/io/Source;", "Lio/ktor/utils/io/ByteWriteChannel;", "Lio/ktor/websocket/Frame;", "frame", "", "masking", "", "writeFrame", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/websocket/Frame;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "", "maxFrameSize", "lastOpcode", "readFrame", "(Lio/ktor/utils/io/ByteReadChannel;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-websockets"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RawWebSocketCommonKt {

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketCommonKt$readFrame$1, reason: invalid class name */
    /* JADX INFO: compiled from: RawWebSocketCommon.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "io.ktor.websocket.RawWebSocketCommonKt", f = "RawWebSocketCommon.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5}, l = {226, 227, 246, 247, 255, 263}, m = "readFrame", n = {"$this$readFrame", "maxFrameSize", "lastOpcode", "$this$readFrame", "maxFrameSize", "lastOpcode", "flagsAndOpcode", "$this$readFrame", "frameType", "maxFrameSize", "flagsAndOpcode", "maskAndLength", "fin", "$this$readFrame", "frameType", "maxFrameSize", "flagsAndOpcode", "maskAndLength", "fin", "$this$readFrame", "frameType", "maxFrameSize", "flagsAndOpcode", "fin", "length", "frameType", "flagsAndOpcode", "fin", "maskKey"}, s = {"L$0", "J$0", "I$0", "L$0", "J$0", "I$0", "B$0", "L$0", "L$1", "J$0", "B$0", "B$1", "I$0", "L$0", "L$1", "J$0", "B$0", "B$1", "I$0", "L$0", "L$1", "J$0", "B$0", "I$0", "J$1", "L$0", "B$0", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        byte B$0;
        byte B$1;
        int I$0;
        int I$1;
        long J$0;
        long J$1;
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
            return RawWebSocketCommonKt.readFrame(null, 0L, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RawWebSocketCommon.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "io.ktor.websocket.RawWebSocketCommonKt", f = "RawWebSocketCommon.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {183, 193, 196, 197, 205, 211}, m = "writeFrame", n = {"$this$writeFrame", "frame", "masking", "length", "$this$writeFrame", "frame", "masking", "length", "formattedLength", "$this$writeFrame", "frame", "masking", "$this$writeFrame", "frame", "masking", "$this$writeFrame", "data", "maskKey"}, s = {"L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "I$0"})
    static final class C07301 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C07301(Continuation<? super C07301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RawWebSocketCommonKt.writeFrame(null, null, false, this);
        }
    }

    private static final Source mask(final Source source, final int i) {
        return (Source) MemoryKt.withMemory(4, new Function1() { // from class: io.ktor.websocket.RawWebSocketCommonKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RawWebSocketCommonKt.mask$lambda$2(i, source, (byte[]) obj);
            }
        });
    }

    static final Source mask$lambda$2(int i, Source source, byte[] maskMemory) {
        Intrinsics.checkNotNullParameter(maskMemory, "maskMemory");
        MemoryKt.storeIntAt(maskMemory, 0, i);
        Buffer buffer = new Buffer();
        Buffer buffer2 = buffer;
        int remaining = (int) ByteReadPacketKt.getRemaining(source);
        for (int i2 = 0; i2 < remaining; i2++) {
            buffer2.writeByte((byte) (source.readByte() ^ maskMemory[i2 % 4]));
        }
        return buffer;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x0113  */
    /* JADX WARN: Code duplicated, block: B:61:0x012a A[PHI: r2 r6 r14
  0x012a: PHI (r2v22 io.ktor.websocket.Frame) = (r2v19 io.ktor.websocket.Frame), (r2v23 io.ktor.websocket.Frame) binds: [B:51:0x00ff, B:60:0x0127] A[DONT_GENERATE, DONT_INLINE]
  0x012a: PHI (r6v10 io.ktor.utils.io.ByteWriteChannel) = (r6v7 io.ktor.utils.io.ByteWriteChannel), (r6v11 io.ktor.utils.io.ByteWriteChannel) binds: [B:51:0x00ff, B:60:0x0127] A[DONT_GENERATE, DONT_INLINE]
  0x012a: PHI (r14v9 boolean) = (r14v6 boolean), (r14v14 boolean) binds: [B:51:0x00ff, B:60:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:66:0x014a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0163  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0110, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeLong(r6, r13, r0) == r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0121, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeShort(r6, (short) r13, r0) == r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0124, code lost:
    
        r12 = r14;
        r13 = r2;
        r14 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015d, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writePacket(r6, r13, r0) == r1) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object writeFrame(io.ktor.utils.io.ByteWriteChannel r12, io.ktor.websocket.Frame r13, boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommonKt.writeFrame(io.ktor.utils.io.ByteWriteChannel, io.ktor.websocket.Frame, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0207  */
    /* JADX WARN: Code duplicated, block: B:103:0x0209  */
    /* JADX WARN: Code duplicated, block: B:106:0x0212  */
    /* JADX WARN: Code duplicated, block: B:107:0x0214  */
    /* JADX WARN: Code duplicated, block: B:110:0x0219  */
    /* JADX WARN: Code duplicated, block: B:111:0x021b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0220  */
    /* JADX WARN: Code duplicated, block: B:115:0x0222  */
    /* JADX WARN: Code duplicated, block: B:120:0x022e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0234  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0114  */
    /* JADX WARN: Code duplicated, block: B:46:0x0116  */
    /* JADX WARN: Code duplicated, block: B:49:0x011d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x012e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132  */
    /* JADX WARN: Code duplicated, block: B:58:0x013a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0151  */
    /* JADX WARN: Code duplicated, block: B:63:0x015d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0174  */
    /* JADX WARN: Code duplicated, block: B:71:0x0194  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ff  */
    public static final Object readFrame(ByteReadChannel byteReadChannel, long j, int i, Continuation<? super Frame> continuation) throws FrameTooBigException, ProtocolViolationException, EOFException {
        AnonymousClass1 anonymousClass1;
        long j2;
        int i2;
        Object obj;
        byte bByteValue;
        Object obj2;
        int i3;
        long j3;
        byte b;
        ByteReadChannel byteReadChannel2;
        byte bByteValue2;
        int i4;
        int i5;
        FrameType frameType;
        int i6;
        int i7;
        Object obj3;
        byte b2;
        int i8;
        FrameType frameType2;
        Object obj4;
        ByteReadChannel byteReadChannel3;
        FrameType frameType3;
        byte b3;
        long j4;
        long j5;
        long jShortValue;
        boolean z;
        int i9;
        Object obj5;
        int i10;
        int i11;
        FrameType frameType4;
        Source sourceMask;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ByteReadChannel byteReadChannel4 = byteReadChannel;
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
        Object obj6 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj6);
                anonymousClass1.L$0 = byteReadChannel4;
                j2 = j;
                anonymousClass1.J$0 = j2;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 1;
                obj = ByteReadChannelOperationsKt.readByte(byteReadChannel4, anonymousClass1);
                if (obj != coroutine_suspended) {
                    bByteValue = ((Number) obj).byteValue();
                    anonymousClass1.L$0 = byteReadChannel4;
                    anonymousClass1.J$0 = j2;
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.B$0 = bByteValue;
                    anonymousClass1.label = 2;
                    obj2 = ByteReadChannelOperationsKt.readByte(byteReadChannel4, anonymousClass1);
                    if (obj2 != coroutine_suspended) {
                        i3 = i2;
                        obj6 = obj2;
                        j3 = j2;
                        b = bByteValue;
                        byteReadChannel2 = byteReadChannel4;
                        bByteValue2 = ((Number) obj6).byteValue();
                        i4 = b & Ascii.SI;
                        if (i4 != 0 && i3 == 0) {
                            throw new ProtocolViolationException("Can't continue finished frames");
                        }
                        if (i4 == 0) {
                            i5 = i3;
                        } else {
                            i5 = i4;
                        }
                        frameType = FrameType.INSTANCE.get(i5);
                        if (frameType == null) {
                            throw new ProtocolViolationException("Unsupported opcode: " + i5);
                        }
                        if (i4 == 0 && i3 != 0 && !frameType.getControlFrame()) {
                            throw new ProtocolViolationException("Can't start new data frame before finishing previous one");
                        }
                        if ((b & 128) != 0) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        if (!frameType.getControlFrame() && i6 == 0) {
                            throw new ProtocolViolationException("control frames can't be fragmented");
                        }
                        i7 = bByteValue2 & 127;
                        if (i7 == 126) {
                            anonymousClass1.L$0 = byteReadChannel2;
                            anonymousClass1.L$1 = frameType;
                            anonymousClass1.J$0 = j3;
                            anonymousClass1.B$0 = b;
                            anonymousClass1.B$1 = bByteValue2;
                            anonymousClass1.I$0 = i6;
                            anonymousClass1.label = 3;
                            obj3 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, anonymousClass1);
                            if (obj3 != coroutine_suspended) {
                                b2 = bByteValue2;
                                i8 = i6;
                                obj6 = obj3;
                                frameType2 = frameType;
                                jShortValue = ((long) ((Number) obj6).shortValue()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                i6 = i8;
                                bByteValue2 = b2;
                                b3 = b;
                                ByteReadChannel byteReadChannel5 = byteReadChannel2;
                                frameType3 = frameType2;
                                j4 = j3;
                                j5 = jShortValue;
                                byteReadChannel3 = byteReadChannel5;
                                if (!frameType3.getControlFrame()) {
                                }
                                if ((bByteValue2 & 128) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    if (z) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    i9 = -1;
                                    if (j5 <= SieveCacheKt.NodeLinkMask) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                                anonymousClass1.L$0 = byteReadChannel3;
                                anonymousClass1.L$1 = frameType3;
                                anonymousClass1.J$0 = j4;
                                anonymousClass1.B$0 = b3;
                                anonymousClass1.I$0 = i6;
                                anonymousClass1.J$1 = j5;
                                anonymousClass1.label = 5;
                                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                                if (obj5 != coroutine_suspended) {
                                    int i12 = i6;
                                    obj6 = obj5;
                                    i10 = i12;
                                    int iIntValue = ((Number) obj6).intValue();
                                    i6 = i10;
                                    i9 = iIntValue;
                                    if (j5 <= SieveCacheKt.NodeLinkMask) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                            }
                        } else if (i7 == 127) {
                            anonymousClass1.L$0 = byteReadChannel2;
                            anonymousClass1.L$1 = frameType;
                            anonymousClass1.J$0 = j3;
                            anonymousClass1.B$0 = b;
                            anonymousClass1.B$1 = bByteValue2;
                            anonymousClass1.I$0 = i6;
                            anonymousClass1.label = 4;
                            obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel2, anonymousClass1);
                            if (obj4 != coroutine_suspended) {
                                b2 = bByteValue2;
                                i8 = i6;
                                obj6 = obj4;
                                frameType2 = frameType;
                                jShortValue = ((Number) obj6).longValue();
                                i6 = i8;
                                bByteValue2 = b2;
                                b3 = b;
                                ByteReadChannel byteReadChannel6 = byteReadChannel2;
                                frameType3 = frameType2;
                                j4 = j3;
                                j5 = jShortValue;
                                byteReadChannel3 = byteReadChannel6;
                                if (!frameType3.getControlFrame()) {
                                }
                                if ((bByteValue2 & 128) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    if (z) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    i9 = -1;
                                    if (j5 <= SieveCacheKt.NodeLinkMask) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                                anonymousClass1.L$0 = byteReadChannel3;
                                anonymousClass1.L$1 = frameType3;
                                anonymousClass1.J$0 = j4;
                                anonymousClass1.B$0 = b3;
                                anonymousClass1.I$0 = i6;
                                anonymousClass1.J$1 = j5;
                                anonymousClass1.label = 5;
                                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                                if (obj5 != coroutine_suspended) {
                                    int i13 = i6;
                                    obj6 = obj5;
                                    i10 = i13;
                                    int iIntValue2 = ((Number) obj6).intValue();
                                    i6 = i10;
                                    i9 = iIntValue2;
                                    if (j5 <= SieveCacheKt.NodeLinkMask) {
                                    }
                                    throw new FrameTooBigException(j5);
                                }
                            }
                        } else {
                            long j6 = i7;
                            byteReadChannel3 = byteReadChannel2;
                            frameType3 = frameType;
                            b3 = b;
                            j4 = j3;
                            j5 = j6;
                            if (!frameType3.getControlFrame() && j5 > 125) {
                                throw new ProtocolViolationException("control frames can't be larger than 125 bytes");
                            }
                            if ((bByteValue2 & 128) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (z) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                i9 = -1;
                                if (j5 <= SieveCacheKt.NodeLinkMask) {
                                }
                                throw new FrameTooBigException(j5);
                            }
                            anonymousClass1.L$0 = byteReadChannel3;
                            anonymousClass1.L$1 = frameType3;
                            anonymousClass1.J$0 = j4;
                            anonymousClass1.B$0 = b3;
                            anonymousClass1.I$0 = i6;
                            anonymousClass1.J$1 = j5;
                            anonymousClass1.label = 5;
                            obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                            if (obj5 != coroutine_suspended) {
                                int i14 = i6;
                                obj6 = obj5;
                                i10 = i14;
                                int iIntValue3 = ((Number) obj6).intValue();
                                i6 = i10;
                                i9 = iIntValue3;
                                if (j5 <= SieveCacheKt.NodeLinkMask || j5 > j4) {
                                    throw new FrameTooBigException(j5);
                                }
                                anonymousClass1.L$0 = frameType3;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.B$0 = b3;
                                anonymousClass1.I$0 = i6;
                                anonymousClass1.I$1 = i9;
                                anonymousClass1.label = 6;
                                Object packet = ByteReadChannelOperationsKt.readPacket(byteReadChannel3, (int) j5, anonymousClass1);
                                if (packet != coroutine_suspended) {
                                    i11 = i6;
                                    obj6 = packet;
                                    frameType4 = frameType3;
                                    sourceMask = (Source) obj6;
                                    if (i9 != -1) {
                                        sourceMask = mask(sourceMask, i9);
                                    }
                                    Frame.Companion companion = Frame.INSTANCE;
                                    if (i11 != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    byte[] byteArray = SourcesKt.readByteArray(sourceMask);
                                    if ((b3 & SignedBytes.MAX_POWER_OF_TWO) != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if ((b3 & 32) != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if ((b3 & Ascii.DLE) != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    return companion.byType(z2, frameType4, byteArray, z3, z4, z5);
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                int i15 = anonymousClass1.I$0;
                j2 = anonymousClass1.J$0;
                ByteReadChannel byteReadChannel7 = (ByteReadChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj6);
                i2 = i15;
                byteReadChannel4 = byteReadChannel7;
                obj = obj6;
                bByteValue = ((Number) obj).byteValue();
                anonymousClass1.L$0 = byteReadChannel4;
                anonymousClass1.J$0 = j2;
                anonymousClass1.I$0 = i2;
                anonymousClass1.B$0 = bByteValue;
                anonymousClass1.label = 2;
                obj2 = ByteReadChannelOperationsKt.readByte(byteReadChannel4, anonymousClass1);
                if (obj2 != coroutine_suspended) {
                    i3 = i2;
                    obj6 = obj2;
                    j3 = j2;
                    b = bByteValue;
                    byteReadChannel2 = byteReadChannel4;
                    bByteValue2 = ((Number) obj6).byteValue();
                    i4 = b & Ascii.SI;
                    if (i4 != 0) {
                    }
                    if (i4 == 0) {
                        i5 = i3;
                    } else {
                        i5 = i4;
                    }
                    frameType = FrameType.INSTANCE.get(i5);
                    if (frameType == null) {
                        throw new ProtocolViolationException("Unsupported opcode: " + i5);
                    }
                    if (i4 == 0) {
                    }
                    if ((b & 128) != 0) {
                        i6 = 1;
                    } else {
                        i6 = 0;
                    }
                    if (!frameType.getControlFrame()) {
                    }
                    i7 = bByteValue2 & 127;
                    if (i7 == 126) {
                        anonymousClass1.L$0 = byteReadChannel2;
                        anonymousClass1.L$1 = frameType;
                        anonymousClass1.J$0 = j3;
                        anonymousClass1.B$0 = b;
                        anonymousClass1.B$1 = bByteValue2;
                        anonymousClass1.I$0 = i6;
                        anonymousClass1.label = 3;
                        obj3 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, anonymousClass1);
                        if (obj3 != coroutine_suspended) {
                            b2 = bByteValue2;
                            i8 = i6;
                            obj6 = obj3;
                            frameType2 = frameType;
                            jShortValue = ((long) ((Number) obj6).shortValue()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                            i6 = i8;
                            bByteValue2 = b2;
                            b3 = b;
                            ByteReadChannel byteReadChannel8 = byteReadChannel2;
                            frameType3 = frameType2;
                            j4 = j3;
                            j5 = jShortValue;
                            byteReadChannel3 = byteReadChannel8;
                            if (!frameType3.getControlFrame()) {
                            }
                            if ((bByteValue2 & 128) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (z) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                i9 = -1;
                                if (j5 <= SieveCacheKt.NodeLinkMask) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                            anonymousClass1.L$0 = byteReadChannel3;
                            anonymousClass1.L$1 = frameType3;
                            anonymousClass1.J$0 = j4;
                            anonymousClass1.B$0 = b3;
                            anonymousClass1.I$0 = i6;
                            anonymousClass1.J$1 = j5;
                            anonymousClass1.label = 5;
                            obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                            if (obj5 != coroutine_suspended) {
                                int i16 = i6;
                                obj6 = obj5;
                                i10 = i16;
                                int iIntValue4 = ((Number) obj6).intValue();
                                i6 = i10;
                                i9 = iIntValue4;
                                if (j5 <= SieveCacheKt.NodeLinkMask) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                        }
                    } else if (i7 == 127) {
                        anonymousClass1.L$0 = byteReadChannel2;
                        anonymousClass1.L$1 = frameType;
                        anonymousClass1.J$0 = j3;
                        anonymousClass1.B$0 = b;
                        anonymousClass1.B$1 = bByteValue2;
                        anonymousClass1.I$0 = i6;
                        anonymousClass1.label = 4;
                        obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel2, anonymousClass1);
                        if (obj4 != coroutine_suspended) {
                            b2 = bByteValue2;
                            i8 = i6;
                            obj6 = obj4;
                            frameType2 = frameType;
                            jShortValue = ((Number) obj6).longValue();
                            i6 = i8;
                            bByteValue2 = b2;
                            b3 = b;
                            ByteReadChannel byteReadChannel9 = byteReadChannel2;
                            frameType3 = frameType2;
                            j4 = j3;
                            j5 = jShortValue;
                            byteReadChannel3 = byteReadChannel9;
                            if (!frameType3.getControlFrame()) {
                            }
                            if ((bByteValue2 & 128) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (z) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                i9 = -1;
                                if (j5 <= SieveCacheKt.NodeLinkMask) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                            anonymousClass1.L$0 = byteReadChannel3;
                            anonymousClass1.L$1 = frameType3;
                            anonymousClass1.J$0 = j4;
                            anonymousClass1.B$0 = b3;
                            anonymousClass1.I$0 = i6;
                            anonymousClass1.J$1 = j5;
                            anonymousClass1.label = 5;
                            obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                            if (obj5 != coroutine_suspended) {
                                int i17 = i6;
                                obj6 = obj5;
                                i10 = i17;
                                int iIntValue5 = ((Number) obj6).intValue();
                                i6 = i10;
                                i9 = iIntValue5;
                                if (j5 <= SieveCacheKt.NodeLinkMask) {
                                    break;
                                }
                                throw new FrameTooBigException(j5);
                            }
                        }
                    } else {
                        long j7 = i7;
                        byteReadChannel3 = byteReadChannel2;
                        frameType3 = frameType;
                        b3 = b;
                        j4 = j3;
                        j5 = j7;
                        if (!frameType3.getControlFrame()) {
                        }
                        if ((bByteValue2 & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (z) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i9 = -1;
                            if (j5 <= SieveCacheKt.NodeLinkMask) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                        anonymousClass1.L$0 = byteReadChannel3;
                        anonymousClass1.L$1 = frameType3;
                        anonymousClass1.J$0 = j4;
                        anonymousClass1.B$0 = b3;
                        anonymousClass1.I$0 = i6;
                        anonymousClass1.J$1 = j5;
                        anonymousClass1.label = 5;
                        obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                        if (obj5 != coroutine_suspended) {
                            int i18 = i6;
                            obj6 = obj5;
                            i10 = i18;
                            int iIntValue6 = ((Number) obj6).intValue();
                            i6 = i10;
                            i9 = iIntValue6;
                            if (j5 <= SieveCacheKt.NodeLinkMask) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 2:
                byte b4 = anonymousClass1.B$0;
                i3 = anonymousClass1.I$0;
                long j8 = anonymousClass1.J$0;
                ByteReadChannel byteReadChannel10 = (ByteReadChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj6);
                byteReadChannel2 = byteReadChannel10;
                j3 = j8;
                b = b4;
                bByteValue2 = ((Number) obj6).byteValue();
                i4 = b & Ascii.SI;
                if (i4 != 0) {
                }
                if (i4 == 0) {
                    i5 = i3;
                } else {
                    i5 = i4;
                }
                frameType = FrameType.INSTANCE.get(i5);
                if (frameType == null) {
                    throw new ProtocolViolationException("Unsupported opcode: " + i5);
                }
                if (i4 == 0) {
                }
                if ((b & 128) != 0) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                if (!frameType.getControlFrame()) {
                }
                i7 = bByteValue2 & 127;
                if (i7 == 126) {
                    anonymousClass1.L$0 = byteReadChannel2;
                    anonymousClass1.L$1 = frameType;
                    anonymousClass1.J$0 = j3;
                    anonymousClass1.B$0 = b;
                    anonymousClass1.B$1 = bByteValue2;
                    anonymousClass1.I$0 = i6;
                    anonymousClass1.label = 3;
                    obj3 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, anonymousClass1);
                    if (obj3 != coroutine_suspended) {
                        b2 = bByteValue2;
                        i8 = i6;
                        obj6 = obj3;
                        frameType2 = frameType;
                        jShortValue = ((long) ((Number) obj6).shortValue()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                        i6 = i8;
                        bByteValue2 = b2;
                        b3 = b;
                        ByteReadChannel byteReadChannel11 = byteReadChannel2;
                        frameType3 = frameType2;
                        j4 = j3;
                        j5 = jShortValue;
                        byteReadChannel3 = byteReadChannel11;
                        if (!frameType3.getControlFrame()) {
                        }
                        if ((bByteValue2 & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (z) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i9 = -1;
                            if (j5 <= SieveCacheKt.NodeLinkMask) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                        anonymousClass1.L$0 = byteReadChannel3;
                        anonymousClass1.L$1 = frameType3;
                        anonymousClass1.J$0 = j4;
                        anonymousClass1.B$0 = b3;
                        anonymousClass1.I$0 = i6;
                        anonymousClass1.J$1 = j5;
                        anonymousClass1.label = 5;
                        obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                        if (obj5 != coroutine_suspended) {
                            int i19 = i6;
                            obj6 = obj5;
                            i10 = i19;
                            int iIntValue7 = ((Number) obj6).intValue();
                            i6 = i10;
                            i9 = iIntValue7;
                            if (j5 <= SieveCacheKt.NodeLinkMask) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                    }
                    break;
                } else if (i7 == 127) {
                    anonymousClass1.L$0 = byteReadChannel2;
                    anonymousClass1.L$1 = frameType;
                    anonymousClass1.J$0 = j3;
                    anonymousClass1.B$0 = b;
                    anonymousClass1.B$1 = bByteValue2;
                    anonymousClass1.I$0 = i6;
                    anonymousClass1.label = 4;
                    obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel2, anonymousClass1);
                    if (obj4 != coroutine_suspended) {
                        b2 = bByteValue2;
                        i8 = i6;
                        obj6 = obj4;
                        frameType2 = frameType;
                        jShortValue = ((Number) obj6).longValue();
                        i6 = i8;
                        bByteValue2 = b2;
                        b3 = b;
                        ByteReadChannel byteReadChannel12 = byteReadChannel2;
                        frameType3 = frameType2;
                        j4 = j3;
                        j5 = jShortValue;
                        byteReadChannel3 = byteReadChannel12;
                        if (!frameType3.getControlFrame()) {
                        }
                        if ((bByteValue2 & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            if (z) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i9 = -1;
                            if (j5 <= SieveCacheKt.NodeLinkMask) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                        anonymousClass1.L$0 = byteReadChannel3;
                        anonymousClass1.L$1 = frameType3;
                        anonymousClass1.J$0 = j4;
                        anonymousClass1.B$0 = b3;
                        anonymousClass1.I$0 = i6;
                        anonymousClass1.J$1 = j5;
                        anonymousClass1.label = 5;
                        obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                        if (obj5 != coroutine_suspended) {
                            int i110 = i6;
                            obj6 = obj5;
                            i10 = i110;
                            int iIntValue8 = ((Number) obj6).intValue();
                            i6 = i10;
                            i9 = iIntValue8;
                            if (j5 <= SieveCacheKt.NodeLinkMask) {
                                break;
                            }
                            throw new FrameTooBigException(j5);
                        }
                    }
                } else {
                    long j9 = i7;
                    byteReadChannel3 = byteReadChannel2;
                    frameType3 = frameType;
                    b3 = b;
                    j4 = j3;
                    j5 = j9;
                    if (!frameType3.getControlFrame()) {
                    }
                    if ((bByteValue2 & 128) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        if (z) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i9 = -1;
                        if (j5 <= SieveCacheKt.NodeLinkMask) {
                            break;
                        }
                        throw new FrameTooBigException(j5);
                    }
                    anonymousClass1.L$0 = byteReadChannel3;
                    anonymousClass1.L$1 = frameType3;
                    anonymousClass1.J$0 = j4;
                    anonymousClass1.B$0 = b3;
                    anonymousClass1.I$0 = i6;
                    anonymousClass1.J$1 = j5;
                    anonymousClass1.label = 5;
                    obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                    if (obj5 != coroutine_suspended) {
                        int i111 = i6;
                        obj6 = obj5;
                        i10 = i111;
                        int iIntValue9 = ((Number) obj6).intValue();
                        i6 = i10;
                        i9 = iIntValue9;
                        if (j5 <= SieveCacheKt.NodeLinkMask) {
                            break;
                        }
                        throw new FrameTooBigException(j5);
                    }
                }
                return coroutine_suspended;
            case 3:
                i8 = anonymousClass1.I$0;
                b2 = anonymousClass1.B$1;
                b = anonymousClass1.B$0;
                j3 = anonymousClass1.J$0;
                frameType2 = (FrameType) anonymousClass1.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj6);
                jShortValue = ((long) ((Number) obj6).shortValue()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                i6 = i8;
                bByteValue2 = b2;
                b3 = b;
                ByteReadChannel byteReadChannel13 = byteReadChannel2;
                frameType3 = frameType2;
                j4 = j3;
                j5 = jShortValue;
                byteReadChannel3 = byteReadChannel13;
                if (!frameType3.getControlFrame()) {
                    break;
                }
                if ((bByteValue2 & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (z) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i9 = -1;
                    if (j5 <= SieveCacheKt.NodeLinkMask) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                anonymousClass1.L$0 = byteReadChannel3;
                anonymousClass1.L$1 = frameType3;
                anonymousClass1.J$0 = j4;
                anonymousClass1.B$0 = b3;
                anonymousClass1.I$0 = i6;
                anonymousClass1.J$1 = j5;
                anonymousClass1.label = 5;
                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                if (obj5 != coroutine_suspended) {
                    int i112 = i6;
                    obj6 = obj5;
                    i10 = i112;
                    int iIntValue10 = ((Number) obj6).intValue();
                    i6 = i10;
                    i9 = iIntValue10;
                    if (j5 <= SieveCacheKt.NodeLinkMask) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                return coroutine_suspended;
            case 4:
                i8 = anonymousClass1.I$0;
                b2 = anonymousClass1.B$1;
                b = anonymousClass1.B$0;
                j3 = anonymousClass1.J$0;
                frameType2 = (FrameType) anonymousClass1.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj6);
                jShortValue = ((Number) obj6).longValue();
                i6 = i8;
                bByteValue2 = b2;
                b3 = b;
                ByteReadChannel byteReadChannel14 = byteReadChannel2;
                frameType3 = frameType2;
                j4 = j3;
                j5 = jShortValue;
                byteReadChannel3 = byteReadChannel14;
                if (!frameType3.getControlFrame()) {
                    break;
                }
                if ((bByteValue2 & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (z) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i9 = -1;
                    if (j5 <= SieveCacheKt.NodeLinkMask) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                anonymousClass1.L$0 = byteReadChannel3;
                anonymousClass1.L$1 = frameType3;
                anonymousClass1.J$0 = j4;
                anonymousClass1.B$0 = b3;
                anonymousClass1.I$0 = i6;
                anonymousClass1.J$1 = j5;
                anonymousClass1.label = 5;
                obj5 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                if (obj5 != coroutine_suspended) {
                    int i113 = i6;
                    obj6 = obj5;
                    i10 = i113;
                    int iIntValue11 = ((Number) obj6).intValue();
                    i6 = i10;
                    i9 = iIntValue11;
                    if (j5 <= SieveCacheKt.NodeLinkMask) {
                        break;
                    }
                    throw new FrameTooBigException(j5);
                }
                return coroutine_suspended;
            case 5:
                j5 = anonymousClass1.J$1;
                i10 = anonymousClass1.I$0;
                b3 = anonymousClass1.B$0;
                j4 = anonymousClass1.J$0;
                frameType3 = (FrameType) anonymousClass1.L$1;
                byteReadChannel3 = (ByteReadChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj6);
                int iIntValue12 = ((Number) obj6).intValue();
                i6 = i10;
                i9 = iIntValue12;
                if (j5 <= SieveCacheKt.NodeLinkMask) {
                    break;
                }
                throw new FrameTooBigException(j5);
            case 6:
                i9 = anonymousClass1.I$1;
                i11 = anonymousClass1.I$0;
                b3 = anonymousClass1.B$0;
                FrameType frameType5 = (FrameType) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj6);
                frameType4 = frameType5;
                sourceMask = (Source) obj6;
                if (i9 != -1) {
                    sourceMask = mask(sourceMask, i9);
                }
                Frame.Companion companion2 = Frame.INSTANCE;
                if (i11 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                byte[] byteArray2 = SourcesKt.readByteArray(sourceMask);
                if ((b3 & SignedBytes.MAX_POWER_OF_TWO) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((b3 & 32) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((b3 & Ascii.DLE) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                return companion2.byType(z2, frameType4, byteArray2, z3, z4, z5);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
