package io.ktor.serialization.kotlinx;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.http.content.ByteArrayContent;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.serialization.ContentConverter;
import io.ktor.serialization.JsonConvertException;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.serialization.BinaryFormat;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialFormat;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.StringFormat;

/* JADX INFO: compiled from: KotlinxSerializationConverter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u0019\u001a\u00020\u00182\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lio/ktor/serialization/kotlinx/KotlinxSerializationConverter;", "Lio/ktor/serialization/ContentConverter;", "Lkotlinx/serialization/SerialFormat;", "format", "<init>", "(Lkotlinx/serialization/SerialFormat;)V", "Lio/ktor/http/ContentType;", "contentType", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", HttpAuthHeader.Parameters.Charset, "Lio/ktor/util/reflect/TypeInfo;", "typeInfo", "", Values.VECTOR_MAP_VECTORS_KEY, "Lio/ktor/http/content/OutgoingContent;", "serialize", "(Lio/ktor/http/ContentType;Ljava/nio/charset/Charset;Lio/ktor/util/reflect/TypeInfo;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "content", "deserialize", "(Ljava/nio/charset/Charset;Lio/ktor/util/reflect/TypeInfo;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/serialization/KSerializer;", "serializer", "Lio/ktor/http/content/OutgoingContent$ByteArrayContent;", "serializeContent", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/SerialFormat;Ljava/lang/Object;Lio/ktor/http/ContentType;Ljava/nio/charset/Charset;)Lio/ktor/http/content/OutgoingContent$ByteArrayContent;", "Lkotlinx/serialization/SerialFormat;", "", "Lio/ktor/serialization/kotlinx/KotlinxSerializationExtension;", "extensions", "Ljava/util/List;", "ktor-serialization-kotlinx"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class KotlinxSerializationConverter implements ContentConverter {
    private final List<KotlinxSerializationExtension> extensions;
    private final SerialFormat format;

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: KotlinxSerializationConverter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter", f = "KotlinxSerializationConverter.kt", i = {0, 0, 0, 1, 1}, l = {63, 67}, m = "deserialize", n = {HttpAuthHeader.Parameters.Charset, "typeInfo", "content", HttpAuthHeader.Parameters.Charset, "serializer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinxSerializationConverter.this.deserialize(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KotlinxSerializationConverter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter", f = "KotlinxSerializationConverter.kt", i = {0, 0, 0, 0}, l = {AndroidUiModes.UI_MODE_NIGHT_MASK}, m = "serialize", n = {"contentType", HttpAuthHeader.Parameters.Charset, "typeInfo", Values.VECTOR_MAP_VECTORS_KEY}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C06791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C06791(Continuation<? super C06791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinxSerializationConverter.this.serialize(null, null, null, null, this);
        }
    }

    public KotlinxSerializationConverter(SerialFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.format = format;
        this.extensions = ExtensionsKt.extensions(format);
        if (!(format instanceof BinaryFormat) && !(format instanceof StringFormat)) {
            throw new IllegalArgumentException(("Only binary and string formats are supported, " + format + " is not supported.").toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // io.ktor.serialization.ContentConverter
    public Object serialize(ContentType contentType, Charset charset, final TypeInfo typeInfo, final Object obj, Continuation<? super OutgoingContent> continuation) {
        C06791 c06791;
        final ContentType contentType2;
        final Charset charset2;
        TypeInfo typeInfo2;
        Object obj2;
        KSerializer<?> kSerializerGuessSerializer;
        if (continuation instanceof C06791) {
            c06791 = (C06791) continuation;
            if ((c06791.label & Integer.MIN_VALUE) != 0) {
                c06791.label -= Integer.MIN_VALUE;
            } else {
                c06791 = new C06791(continuation);
            }
        } else {
            c06791 = new C06791(continuation);
        }
        Object objFirstOrNull = c06791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c06791.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirstOrNull);
            final Flow flowAsFlow = FlowKt.asFlow(this.extensions);
            contentType2 = contentType;
            charset2 = charset;
            Flow<OutgoingContent> flow = new Flow<OutgoingContent>() { // from class: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1

                /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ Charset $charset$inlined;
                    final /* synthetic */ ContentType $contentType$inlined;
                    final /* synthetic */ FlowCollector $this_unsafeFlow;
                    final /* synthetic */ TypeInfo $typeInfo$inlined;
                    final /* synthetic */ Object $value$inlined;

                    /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                    @DebugMetadata(c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2", f = "KotlinxSerializationConverter.kt", i = {}, l = {51, 50}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector, ContentType contentType, Charset charset, TypeInfo typeInfo, Object obj) {
                        this.$this_unsafeFlow = flowCollector;
                        this.$contentType$inlined = contentType;
                        this.$charset$inlined = charset;
                        this.$typeInfo$inlined = typeInfo;
                        this.$value$inlined = obj;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                    /* JADX WARN: Code restructure failed: missing block: B:21:0x0069, code lost:
                    
                        if (r9.emit(r11, r6) == r0) goto L22;
                     */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                        /*
                            r9 = this;
                            boolean r0 = r11 instanceof io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L14
                            r0 = r11
                            io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1 r0 = (io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r1 = r1 & r2
                            if (r1 == 0) goto L14
                            int r11 = r0.label
                            int r11 = r11 - r2
                            r0.label = r11
                            goto L19
                        L14:
                            io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1 r0 = new io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1$2$1
                            r0.<init>(r11)
                        L19:
                            r6 = r0
                            java.lang.Object r11 = r6.result
                            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r1 = r6.label
                            r7 = 2
                            r2 = 1
                            if (r1 == 0) goto L3e
                            if (r1 == r2) goto L36
                            if (r1 != r7) goto L2e
                            kotlin.ResultKt.throwOnFailure(r11)
                            goto L6c
                        L2e:
                            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                            r9.<init>(r10)
                            throw r9
                        L36:
                            java.lang.Object r9 = r6.L$0
                            kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                            kotlin.ResultKt.throwOnFailure(r11)
                            goto L60
                        L3e:
                            kotlin.ResultKt.throwOnFailure(r11)
                            kotlinx.coroutines.flow.FlowCollector r11 = r9.$this_unsafeFlow
                            r1 = r6
                            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                            r1 = r10
                            io.ktor.serialization.kotlinx.KotlinxSerializationExtension r1 = (io.ktor.serialization.kotlinx.KotlinxSerializationExtension) r1
                            r10 = r2
                            io.ktor.http.ContentType r2 = r9.$contentType$inlined
                            java.nio.charset.Charset r3 = r9.$charset$inlined
                            io.ktor.util.reflect.TypeInfo r4 = r9.$typeInfo$inlined
                            java.lang.Object r5 = r9.$value$inlined
                            r6.L$0 = r11
                            r6.label = r10
                            java.lang.Object r9 = r1.serialize(r2, r3, r4, r5, r6)
                            if (r9 != r0) goto L5d
                            goto L6b
                        L5d:
                            r8 = r11
                            r11 = r9
                            r9 = r8
                        L60:
                            r10 = 0
                            r6.L$0 = r10
                            r6.label = r7
                            java.lang.Object r9 = r9.emit(r11, r6)
                            if (r9 != r0) goto L6c
                        L6b:
                            return r0
                        L6c:
                            kotlin.Unit r9 = kotlin.Unit.INSTANCE
                            return r9
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$serialize$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super OutgoingContent> flowCollector, Continuation continuation2) {
                    Object objCollect = flowAsFlow.collect(new AnonymousClass2(flowCollector, contentType2, charset2, typeInfo, obj), continuation2);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            KotlinxSerializationConverter$serialize$fromExtension$2 kotlinxSerializationConverter$serialize$fromExtension$2 = new KotlinxSerializationConverter$serialize$fromExtension$2(null);
            c06791.L$0 = contentType2;
            c06791.L$1 = charset2;
            c06791.L$2 = typeInfo;
            c06791.L$3 = obj;
            c06791.label = 1;
            objFirstOrNull = FlowKt.firstOrNull(flow, kotlinxSerializationConverter$serialize$fromExtension$2, c06791);
            if (objFirstOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            typeInfo2 = typeInfo;
            obj2 = obj;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = c06791.L$3;
            typeInfo2 = (TypeInfo) c06791.L$2;
            Charset charset3 = (Charset) c06791.L$1;
            ContentType contentType3 = (ContentType) c06791.L$0;
            ResultKt.throwOnFailure(objFirstOrNull);
            contentType2 = contentType3;
            charset2 = charset3;
            obj2 = obj3;
        }
        OutgoingContent outgoingContent = (OutgoingContent) objFirstOrNull;
        if (outgoingContent != null) {
            return outgoingContent;
        }
        try {
            kSerializerGuessSerializer = SerializerLookupKt.serializerForTypeInfo(this.format.getSerializersModule(), typeInfo2);
        } catch (SerializationException unused) {
            kSerializerGuessSerializer = SerializerLookupKt.guessSerializer(obj2, this.format.getSerializersModule());
        }
        return serializeContent(kSerializerGuessSerializer, this.format, obj2, contentType2, charset2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b2 A[Catch: all -> 0x00ef, TryCatch #0 {all -> 0x00ef, blocks: (B:30:0x00ac, B:32:0x00b2, B:34:0x00c0, B:36:0x00c4, B:38:0x00d1, B:39:0x00ee), top: B:43:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0 A[Catch: all -> 0x00ef, TryCatch #0 {all -> 0x00ef, blocks: (B:30:0x00ac, B:32:0x00b2, B:34:0x00c0, B:36:0x00c4, B:38:0x00d1, B:39:0x00ee), top: B:43:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4 A[Catch: all -> 0x00ef, TryCatch #0 {all -> 0x00ef, blocks: (B:30:0x00ac, B:32:0x00b2, B:34:0x00c0, B:36:0x00c4, B:38:0x00d1, B:39:0x00ee), top: B:43:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d1 A[Catch: all -> 0x00ef, TryCatch #0 {all -> 0x00ef, blocks: (B:30:0x00ac, B:32:0x00b2, B:34:0x00c0, B:36:0x00c4, B:38:0x00d1, B:39:0x00ee), top: B:43:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // io.ktor.serialization.ContentConverter
    public Object deserialize(final Charset charset, final TypeInfo typeInfo, final ByteReadChannel byteReadChannel, Continuation<Object> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Charset charset2;
        KSerializer<?> kSerializer;
        Source source;
        SerialFormat serialFormat;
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
        Object objFirstOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                byteReadChannel = (ByteReadChannel) anonymousClass1.L$2;
                typeInfo = (TypeInfo) anonymousClass1.L$1;
                charset = (Charset) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objFirstOrNull);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kSerializer = (KSerializer) anonymousClass1.L$1;
                charset2 = (Charset) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objFirstOrNull);
            }
            source = (Source) objFirstOrNull;
            try {
                serialFormat = this.format;
                if (serialFormat instanceof StringFormat) {
                    return ((StringFormat) serialFormat).decodeFromString(kSerializer, StringsKt.readText$default(source, charset2, 0, 2, null));
                }
                if (serialFormat instanceof BinaryFormat) {
                    return ((BinaryFormat) serialFormat).decodeFromByteArray(kSerializer, SourcesKt.readByteArray(source));
                }
                ByteReadPacketKt.discard$default(source, 0L, 1, null);
                throw new IllegalStateException(("Unsupported format " + this.format).toString());
            } catch (Throwable th) {
                throw new JsonConvertException("Illegal input: " + th.getMessage(), th);
            }
        }
        ResultKt.throwOnFailure(objFirstOrNull);
        final Flow flowAsFlow = FlowKt.asFlow(this.extensions);
        Flow<Object> flow = new Flow<Object>() { // from class: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1

            /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ Charset $charset$inlined;
                final /* synthetic */ ByteReadChannel $content$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ TypeInfo $typeInfo$inlined;

                /* JADX INFO: renamed from: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                @DebugMetadata(c = "io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2", f = "KotlinxSerializationConverter.kt", i = {}, l = {51, 50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, Charset charset, TypeInfo typeInfo, ByteReadChannel byteReadChannel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$charset$inlined = charset;
                    this.$typeInfo$inlined = typeInfo;
                    this.$content$inlined = byteReadChannel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
                
                    if (r7.emit(r9, r0) == r1) goto L22;
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r9
                        io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2$1 r0 = (io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r9 = r0.label
                        int r9 = r9 - r2
                        r0.label = r9
                        goto L19
                    L14:
                        io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2$1 r0 = new io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1$2$1
                        r0.<init>(r9)
                    L19:
                        java.lang.Object r9 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L3d
                        if (r2 == r4) goto L35
                        if (r2 != r3) goto L2d
                        kotlin.ResultKt.throwOnFailure(r9)
                        goto L67
                    L2d:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L35:
                        java.lang.Object r7 = r0.L$0
                        kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                        kotlin.ResultKt.throwOnFailure(r9)
                        goto L5b
                    L3d:
                        kotlin.ResultKt.throwOnFailure(r9)
                        kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        io.ktor.serialization.kotlinx.KotlinxSerializationExtension r8 = (io.ktor.serialization.kotlinx.KotlinxSerializationExtension) r8
                        java.nio.charset.Charset r2 = r7.$charset$inlined
                        io.ktor.util.reflect.TypeInfo r5 = r7.$typeInfo$inlined
                        io.ktor.utils.io.ByteReadChannel r7 = r7.$content$inlined
                        r0.L$0 = r9
                        r0.label = r4
                        java.lang.Object r7 = r8.deserialize(r2, r5, r7, r0)
                        if (r7 != r1) goto L58
                        goto L66
                    L58:
                        r6 = r9
                        r9 = r7
                        r7 = r6
                    L5b:
                        r8 = 0
                        r0.L$0 = r8
                        r0.label = r3
                        java.lang.Object r7 = r7.emit(r9, r0)
                        if (r7 != r1) goto L67
                    L66:
                        return r1
                    L67:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.ktor.serialization.kotlinx.KotlinxSerializationConverter$deserialize$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation2) {
                Object objCollect = flowAsFlow.collect(new AnonymousClass2(flowCollector, charset, typeInfo, byteReadChannel), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        KotlinxSerializationConverter$deserialize$fromExtension$2 kotlinxSerializationConverter$deserialize$fromExtension$2 = new KotlinxSerializationConverter$deserialize$fromExtension$2(byteReadChannel, null);
        anonymousClass1.L$0 = charset;
        anonymousClass1.L$1 = typeInfo;
        anonymousClass1.L$2 = byteReadChannel;
        anonymousClass1.label = 1;
        objFirstOrNull = FlowKt.firstOrNull(flow, kotlinxSerializationConverter$deserialize$fromExtension$2, anonymousClass1);
        if (objFirstOrNull != coroutine_suspended) {
        }
        return coroutine_suspended;
        if (!this.extensions.isEmpty() && (objFirstOrNull != null || byteReadChannel.isClosedForRead())) {
            return objFirstOrNull;
        }
        KSerializer<?> kSerializerSerializerForTypeInfo = SerializerLookupKt.serializerForTypeInfo(this.format.getSerializersModule(), typeInfo);
        anonymousClass1.L$0 = charset;
        anonymousClass1.L$1 = kSerializerSerializerForTypeInfo;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 2;
        objFirstOrNull = ByteReadChannelOperationsKt.readRemaining(byteReadChannel, anonymousClass1);
        if (objFirstOrNull != coroutine_suspended) {
            charset2 = charset;
            kSerializer = kSerializerSerializerForTypeInfo;
            source = (Source) objFirstOrNull;
            serialFormat = this.format;
            if (serialFormat instanceof StringFormat) {
                return ((StringFormat) serialFormat).decodeFromString(kSerializer, StringsKt.readText$default(source, charset2, 0, 2, null));
            }
            if (serialFormat instanceof BinaryFormat) {
                return ((BinaryFormat) serialFormat).decodeFromByteArray(kSerializer, SourcesKt.readByteArray(source));
            }
            ByteReadPacketKt.discard$default(source, 0L, 1, null);
            throw new IllegalStateException(("Unsupported format " + this.format).toString());
        }
        return coroutine_suspended;
    }

    private final OutgoingContent.ByteArrayContent serializeContent(KSerializer<?> serializer, SerialFormat format, Object value, ContentType contentType, Charset charset) {
        if (format instanceof StringFormat) {
            Intrinsics.checkNotNull(serializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
            return new TextContent(((StringFormat) format).encodeToString(serializer, value), ContentTypesKt.withCharsetIfNeeded(contentType, charset), null, 4, null);
        }
        if (format instanceof BinaryFormat) {
            Intrinsics.checkNotNull(serializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
            return new ByteArrayContent(((BinaryFormat) format).encodeToByteArray(serializer, value), contentType, null, 4, null);
        }
        throw new IllegalStateException(("Unsupported format " + format).toString());
    }
}
