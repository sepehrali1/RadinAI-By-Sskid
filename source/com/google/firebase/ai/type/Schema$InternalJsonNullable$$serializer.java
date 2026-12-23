package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import io.ktor.http.LinkHeader;
import java.util.List;
import java.util.Map;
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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Schema.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/google/firebase/ai/type/Schema.InternalJsonNullable.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/google/firebase/ai/type/Schema$InternalJsonNullable;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", Values.VECTOR_MAP_VECTORS_KEY, "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class Schema$InternalJsonNullable$$serializer implements GeneratedSerializer<Schema.InternalJsonNullable> {
    public static final Schema$InternalJsonNullable$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Schema$InternalJsonNullable$$serializer schema$InternalJsonNullable$$serializer = new Schema$InternalJsonNullable$$serializer();
        INSTANCE = schema$InternalJsonNullable$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.google.firebase.ai.type.Schema.InternalJsonNullable", schema$InternalJsonNullable$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("type", true);
        pluginGeneratedSerialDescriptor.addElement("description", true);
        pluginGeneratedSerialDescriptor.addElement("format", true);
        pluginGeneratedSerialDescriptor.addElement("enum", true);
        pluginGeneratedSerialDescriptor.addElement("properties", true);
        pluginGeneratedSerialDescriptor.addElement("required", true);
        pluginGeneratedSerialDescriptor.addElement("items", true);
        pluginGeneratedSerialDescriptor.addElement(LinkHeader.Parameters.Title, true);
        pluginGeneratedSerialDescriptor.addElement("minItems", true);
        pluginGeneratedSerialDescriptor.addElement("maxItems", true);
        pluginGeneratedSerialDescriptor.addElement("minimum", true);
        pluginGeneratedSerialDescriptor.addElement("maximum", true);
        pluginGeneratedSerialDescriptor.addElement("anyOf", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Schema$InternalJsonNullable$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = Schema.InternalJsonNullable.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable((KSerializer) lazyArr[0].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[3].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[6].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[12].getValue())};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Schema.InternalJsonNullable deserialize(Decoder decoder) {
        int i;
        Double d;
        Integer num;
        Double d2;
        Map map;
        Integer num2;
        String str;
        List list;
        Schema.InternalJson internalJson;
        List list2;
        List list3;
        String str2;
        String str3;
        List list4;
        int i2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = Schema.InternalJsonNullable.$childSerializers;
        List list5 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            List list6 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            List list7 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            Map map2 = (Map) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            List list8 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            Schema.InternalJson internalJson2 = (Schema.InternalJson) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, IntSerializer.INSTANCE, null);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, IntSerializer.INSTANCE, null);
            Double d3 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, DoubleSerializer.INSTANCE, null);
            i = 8191;
            d = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, DoubleSerializer.INSTANCE, null);
            list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            d2 = d3;
            num = num4;
            str = str6;
            num2 = num3;
            str2 = str5;
            internalJson = internalJson2;
            list = list8;
            list2 = list7;
            map = map2;
            str3 = str4;
            list4 = list6;
        } else {
            int i3 = 12;
            int i4 = 0;
            int i5 = 0;
            String str7 = null;
            String str8 = null;
            List list9 = null;
            Double d4 = null;
            Integer num5 = null;
            Double d5 = null;
            Map map3 = null;
            int i6 = 6;
            int i7 = 5;
            int i8 = 3;
            int i9 = 4;
            int i10 = 1;
            Integer num6 = null;
            String str9 = null;
            List list10 = null;
            Schema.InternalJson internalJson3 = null;
            List list11 = null;
            while (i10 != 0) {
                int i11 = i3;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        i10 = i4;
                        list9 = list9;
                        str7 = str7;
                        i8 = 3;
                        i9 = 4;
                        i7 = 5;
                        i6 = 6;
                        i5 = i5;
                        i3 = 12;
                        break;
                    case 0:
                        List list12 = list5;
                        DeserializationStrategy deserializationStrategy = (DeserializationStrategy) lazyArr[i4].getValue();
                        String str10 = str7;
                        int i12 = i4;
                        list5 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i12, deserializationStrategy, list12);
                        i5 |= 1;
                        list9 = list9;
                        i4 = i12;
                        str7 = str10;
                        i3 = 12;
                        i8 = 3;
                        i9 = 4;
                        i7 = 5;
                        i6 = 6;
                        break;
                    case 1:
                        str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str8);
                        i2 = i5 | 2;
                        list9 = list9;
                        i3 = 12;
                        i8 = 3;
                        i9 = 4;
                        i7 = 5;
                        i6 = 6;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 2:
                        str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str7);
                        i2 = i5 | 4;
                        list9 = list9;
                        i3 = 12;
                        i8 = 3;
                        i9 = 4;
                        i7 = 5;
                        i6 = 6;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 3:
                        list5 = list5;
                        int i13 = i5;
                        list11 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), list11);
                        i2 = i13 | 8;
                        list9 = list9;
                        i3 = 12;
                        i9 = 4;
                        i7 = 5;
                        i6 = 6;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 4:
                        list5 = list5;
                        int i14 = i5;
                        map3 = (Map) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), map3);
                        i2 = i14 | 16;
                        list9 = list9;
                        i3 = 12;
                        i7 = 5;
                        i6 = 6;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 5:
                        list5 = list5;
                        int i15 = i5;
                        list10 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), list10);
                        i2 = i15 | 32;
                        list9 = list9;
                        i3 = 12;
                        i6 = 6;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 6:
                        internalJson3 = (Schema.InternalJson) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), internalJson3);
                        i2 = i5 | 64;
                        list9 = list9;
                        i3 = 12;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 7:
                        str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str9);
                        i2 = i5 | 128;
                        list9 = list9;
                        i3 = 12;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 8:
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, IntSerializer.INSTANCE, num6);
                        i2 = i5 | 256;
                        list9 = list9;
                        i3 = 12;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 9:
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, IntSerializer.INSTANCE, num5);
                        i2 = i5 | 512;
                        list9 = list9;
                        i3 = 12;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 10:
                        d5 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, DoubleSerializer.INSTANCE, d5);
                        i2 = i5 | 1024;
                        list9 = list9;
                        i3 = 12;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 11:
                        d4 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, DoubleSerializer.INSTANCE, d4);
                        i2 = i5 | 2048;
                        list9 = list9;
                        i3 = 12;
                        i5 = i2;
                        list5 = list5;
                        break;
                    case 12:
                        list5 = list5;
                        list9 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i11, (DeserializationStrategy) lazyArr[i11].getValue(), list9);
                        i5 |= 4096;
                        i3 = i11;
                        list5 = list5;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            i = i5;
            d = d4;
            num = num5;
            d2 = d5;
            map = map3;
            num2 = num6;
            str = str9;
            list = list10;
            internalJson = internalJson3;
            list2 = list11;
            list3 = list9;
            str2 = str7;
            str3 = str8;
            list4 = list5;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new Schema.InternalJsonNullable(i, list4, str3, str2, list2, map, list, internalJson, str, num2, num, d2, d, list3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Schema.InternalJsonNullable value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        Schema.InternalJsonNullable.write$Self$com_google_firebase_ai_logic_firebase_ai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
