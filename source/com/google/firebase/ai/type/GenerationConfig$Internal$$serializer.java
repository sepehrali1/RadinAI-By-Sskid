package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GenerationConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/google/firebase/ai/type/GenerationConfig.Internal.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/google/firebase/ai/type/GenerationConfig$Internal;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", Values.VECTOR_MAP_VECTORS_KEY, "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class GenerationConfig$Internal$$serializer implements GeneratedSerializer<GenerationConfig.Internal> {
    public static final GenerationConfig$Internal$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        GenerationConfig$Internal$$serializer generationConfig$Internal$$serializer = new GenerationConfig$Internal$$serializer();
        INSTANCE = generationConfig$Internal$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.google.firebase.ai.type.GenerationConfig.Internal", generationConfig$Internal$$serializer, 15);
        pluginGeneratedSerialDescriptor.addElement("temperature", false);
        pluginGeneratedSerialDescriptor.addElement("topP", false);
        pluginGeneratedSerialDescriptor.addElement("topK", false);
        pluginGeneratedSerialDescriptor.addElement("candidateCount", false);
        pluginGeneratedSerialDescriptor.addElement("maxOutputTokens", false);
        pluginGeneratedSerialDescriptor.addElement("stopSequences", false);
        pluginGeneratedSerialDescriptor.addElement("responseMimeType", true);
        pluginGeneratedSerialDescriptor.addElement("presencePenalty", true);
        pluginGeneratedSerialDescriptor.addElement("frequencyPenalty", true);
        pluginGeneratedSerialDescriptor.addElement("responseSchema", true);
        pluginGeneratedSerialDescriptor.addElement("responseJsonSchema", true);
        pluginGeneratedSerialDescriptor.addElement("responseModalities", true);
        pluginGeneratedSerialDescriptor.addElement("thinkingConfig", true);
        pluginGeneratedSerialDescriptor.addElement("imageConfig", true);
        pluginGeneratedSerialDescriptor.addElement("speechConfig", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private GenerationConfig$Internal$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = GenerationConfig.Internal.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(FloatSerializer.INSTANCE), BuiltinSerializersKt.getNullable(FloatSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(FloatSerializer.INSTANCE), BuiltinSerializersKt.getNullable(FloatSerializer.INSTANCE), BuiltinSerializersKt.getNullable(Schema$InternalOpenAPI$$serializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[10].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[11].getValue()), BuiltinSerializersKt.getNullable(ThinkingConfig$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ImageConfig$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(SpeechConfig$Internal$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final GenerationConfig.Internal deserialize(Decoder decoder) {
        Schema.InternalOpenAPI internalOpenAPI;
        List list;
        ImageConfig.Internal internal;
        ThinkingConfig.Internal internal2;
        String str;
        SpeechConfig.Internal internal3;
        Integer num;
        Schema.InternalJson internalJson;
        Float f;
        Float f2;
        int i;
        Float f3;
        List list2;
        Integer num2;
        Integer num3;
        Float f4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = GenerationConfig.Internal.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Float f5 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, FloatSerializer.INSTANCE, null);
            Float f6 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, FloatSerializer.INSTANCE, null);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, null);
            Integer num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, IntSerializer.INSTANCE, null);
            Integer num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, IntSerializer.INSTANCE, null);
            List list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            String str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            Float f7 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, FloatSerializer.INSTANCE, null);
            Float f8 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, FloatSerializer.INSTANCE, null);
            Schema.InternalOpenAPI internalOpenAPI2 = (Schema.InternalOpenAPI) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, Schema$InternalOpenAPI$$serializer.INSTANCE, null);
            Schema.InternalJson internalJson2 = (Schema.InternalJson) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            List list4 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            ThinkingConfig.Internal internal4 = (ThinkingConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, ThinkingConfig$Internal$$serializer.INSTANCE, null);
            internal = (ImageConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, ImageConfig$Internal$$serializer.INSTANCE, null);
            internal3 = (SpeechConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, SpeechConfig$Internal$$serializer.INSTANCE, null);
            internalOpenAPI = internalOpenAPI2;
            str = str2;
            internalJson = internalJson2;
            internal2 = internal4;
            list = list4;
            f3 = f5;
            f2 = f7;
            f = f8;
            num3 = num6;
            i = 32767;
            num = num4;
            list2 = list3;
            num2 = num5;
            f4 = f6;
        } else {
            int i2 = 5;
            boolean z = true;
            SpeechConfig.Internal internal5 = null;
            String str3 = null;
            Integer num7 = null;
            Schema.InternalJson internalJson3 = null;
            Float f9 = null;
            Float f10 = null;
            Integer num8 = null;
            Schema.InternalOpenAPI internalOpenAPI3 = null;
            List list5 = null;
            Integer num9 = null;
            Float f11 = null;
            ThinkingConfig.Internal internal6 = null;
            ImageConfig.Internal internal7 = null;
            int i3 = 10;
            int i4 = 0;
            Float f12 = null;
            List list6 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        str3 = str3;
                        i2 = 5;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 0:
                        f11 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, FloatSerializer.INSTANCE, f11);
                        i4 |= 1;
                        f12 = f12;
                        str3 = str3;
                        i2 = 5;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 1:
                        f12 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, FloatSerializer.INSTANCE, f12);
                        i4 |= 2;
                        str3 = str3;
                        i2 = 5;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 2:
                        num7 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, num7);
                        i4 |= 4;
                        f12 = f12;
                        i2 = 5;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 3:
                        num9 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, IntSerializer.INSTANCE, num9);
                        i4 |= 8;
                        f12 = f12;
                        i2 = 5;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 4:
                        num8 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, IntSerializer.INSTANCE, num8);
                        i4 |= 16;
                        f12 = f12;
                        i2 = 5;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 5:
                        list5 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), list5);
                        i4 |= 32;
                        internal5 = internal5;
                        f12 = f12;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 6:
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str3);
                        i4 |= 64;
                        internal5 = internal5;
                        f12 = f12;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 7:
                        f10 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, FloatSerializer.INSTANCE, f10);
                        i4 |= 128;
                        internal5 = internal5;
                        f12 = f12;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 8:
                        f9 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, FloatSerializer.INSTANCE, f9);
                        i4 |= 256;
                        internal5 = internal5;
                        f12 = f12;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 9:
                        internalOpenAPI3 = (Schema.InternalOpenAPI) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, Schema$InternalOpenAPI$$serializer.INSTANCE, internalOpenAPI3);
                        i4 |= 512;
                        internal5 = internal5;
                        f12 = f12;
                        i3 = 10;
                        internal7 = internal7;
                        break;
                    case 10:
                        internal7 = internal7;
                        internalJson3 = (Schema.InternalJson) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), internalJson3);
                        i4 |= 1024;
                        internal6 = internal6;
                        internal5 = internal5;
                        f12 = f12;
                        internal7 = internal7;
                        break;
                    case 11:
                        internal7 = internal7;
                        list6 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), list6);
                        i4 |= 2048;
                        internal5 = internal5;
                        f12 = f12;
                        internal7 = internal7;
                        break;
                    case 12:
                        internal7 = internal7;
                        internal6 = (ThinkingConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, ThinkingConfig$Internal$$serializer.INSTANCE, internal6);
                        i4 |= 4096;
                        internal5 = internal5;
                        f12 = f12;
                        internal7 = internal7;
                        break;
                    case 13:
                        i4 |= 8192;
                        internal5 = internal5;
                        internal7 = (ImageConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, ImageConfig$Internal$$serializer.INSTANCE, internal7);
                        f12 = f12;
                        break;
                    case 14:
                        internal5 = (SpeechConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, SpeechConfig$Internal$$serializer.INSTANCE, internal5);
                        i4 |= 16384;
                        f12 = f12;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            String str4 = str3;
            Float f13 = f11;
            internalOpenAPI = internalOpenAPI3;
            list = list6;
            internal = internal7;
            internal2 = internal6;
            str = str4;
            internal3 = internal5;
            num = num7;
            internalJson = internalJson3;
            f = f9;
            f2 = f10;
            i = i4;
            f3 = f13;
            list2 = list5;
            num2 = num9;
            num3 = num8;
            f4 = f12;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new GenerationConfig.Internal(i, f3, f4, num, num2, num3, list2, str, f2, f, internalOpenAPI, internalJson, list, internal2, internal, internal3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, GenerationConfig.Internal value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        GenerationConfig.Internal.write$Self$com_google_firebase_ai_logic_firebase_ai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
