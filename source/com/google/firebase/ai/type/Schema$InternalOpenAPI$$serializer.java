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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Schema.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/google/firebase/ai/type/Schema.InternalOpenAPI.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/google/firebase/ai/type/Schema$InternalOpenAPI;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", Values.VECTOR_MAP_VECTORS_KEY, "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class Schema$InternalOpenAPI$$serializer implements GeneratedSerializer<Schema.InternalOpenAPI> {
    public static final Schema$InternalOpenAPI$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Schema$InternalOpenAPI$$serializer schema$InternalOpenAPI$$serializer = new Schema$InternalOpenAPI$$serializer();
        INSTANCE = schema$InternalOpenAPI$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.google.firebase.ai.type.Schema.InternalOpenAPI", schema$InternalOpenAPI$$serializer, 14);
        pluginGeneratedSerialDescriptor.addElement("type", true);
        pluginGeneratedSerialDescriptor.addElement("description", true);
        pluginGeneratedSerialDescriptor.addElement("format", true);
        pluginGeneratedSerialDescriptor.addElement("nullable", true);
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

    private Schema$InternalOpenAPI$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = Schema.InternalOpenAPI.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[6].getValue()), BuiltinSerializersKt.getNullable(INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[13].getValue())};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Schema.InternalOpenAPI deserialize(Decoder decoder) {
        int i;
        Schema.InternalOpenAPI internalOpenAPI;
        List list;
        Integer num;
        Integer num2;
        Boolean bool;
        Double d;
        List list2;
        String str;
        Double d2;
        List list3;
        String str2;
        Map map;
        String str3;
        String str4;
        Double d3;
        String str5;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = Schema.InternalOpenAPI.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, null);
            String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            Boolean bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, BooleanSerializer.INSTANCE, null);
            List list4 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            Map map2 = (Map) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            Schema.InternalOpenAPI internalOpenAPI2 = (Schema.InternalOpenAPI) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, INSTANCE, null);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, IntSerializer.INSTANCE, null);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, IntSerializer.INSTANCE, null);
            Double d4 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, DoubleSerializer.INSTANCE, null);
            i = 16383;
            d = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, DoubleSerializer.INSTANCE, null);
            list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            num = num4;
            str3 = str9;
            d2 = d4;
            num2 = num3;
            bool = bool2;
            str2 = str8;
            list3 = list4;
            map = map2;
            str = str6;
            internalOpenAPI = internalOpenAPI2;
            str4 = str7;
        } else {
            int i2 = 13;
            List list5 = null;
            Double d5 = null;
            Integer num5 = null;
            String str10 = null;
            List list6 = null;
            Integer num6 = null;
            Boolean bool3 = null;
            Double d6 = null;
            String str11 = null;
            boolean z = true;
            int i3 = 6;
            int i4 = 5;
            int i5 = 4;
            i = 0;
            String str12 = null;
            String str13 = null;
            Schema.InternalOpenAPI internalOpenAPI3 = null;
            List list7 = null;
            Map map3 = null;
            while (z) {
                int i6 = i2;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        d3 = d6;
                        list5 = list5;
                        str11 = str11;
                        str12 = str12;
                        z = false;
                        list5 = list5;
                        i2 = 13;
                        i5 = 4;
                        i4 = 5;
                        i3 = 6;
                        d6 = d3;
                        break;
                    case 0:
                        d3 = d6;
                        i |= 1;
                        str5 = str12;
                        str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, str11);
                        str12 = str5;
                        list5 = list5;
                        i2 = 13;
                        i5 = 4;
                        i4 = 5;
                        i3 = 6;
                        d6 = d3;
                        break;
                    case 1:
                        d3 = d6;
                        str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str12);
                        i |= 2;
                        str12 = str5;
                        list5 = list5;
                        i2 = 13;
                        i5 = 4;
                        i4 = 5;
                        i3 = 6;
                        d6 = d3;
                        break;
                    case 2:
                        str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str13);
                        i |= 4;
                        list5 = list5;
                        i2 = 13;
                        i5 = 4;
                        i4 = 5;
                        i3 = 6;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 3:
                        bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, BooleanSerializer.INSTANCE, bool3);
                        i |= 8;
                        list5 = list5;
                        i2 = 13;
                        i5 = 4;
                        i4 = 5;
                        i3 = 6;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 4:
                        str12 = str12;
                        d6 = d6;
                        list6 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), list6);
                        i |= 16;
                        list5 = list5;
                        i2 = 13;
                        i4 = 5;
                        i3 = 6;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 5:
                        str12 = str12;
                        d6 = d6;
                        map3 = (Map) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), map3);
                        i |= 32;
                        list5 = list5;
                        i2 = 13;
                        i3 = 6;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 6:
                        d6 = d6;
                        list7 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), list7);
                        i |= 64;
                        list5 = list5;
                        i2 = 13;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 7:
                        d6 = d6;
                        internalOpenAPI3 = (Schema.InternalOpenAPI) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, INSTANCE, internalOpenAPI3);
                        i |= 128;
                        list5 = list5;
                        i2 = 13;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 8:
                        d6 = d6;
                        str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str10);
                        i |= 256;
                        list5 = list5;
                        i2 = 13;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 9:
                        d6 = d6;
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, IntSerializer.INSTANCE, num6);
                        i |= 512;
                        list5 = list5;
                        i2 = 13;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 10:
                        d6 = d6;
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, IntSerializer.INSTANCE, num5);
                        i |= 1024;
                        list5 = list5;
                        i2 = 13;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 11:
                        d6 = d6;
                        d5 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, DoubleSerializer.INSTANCE, d5);
                        i |= 2048;
                        list5 = list5;
                        i2 = 13;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 12:
                        d6 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, DoubleSerializer.INSTANCE, d6);
                        i |= 4096;
                        list5 = list5;
                        i2 = 13;
                        d6 = d6;
                        str12 = str12;
                        break;
                    case 13:
                        str12 = str12;
                        list5 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), list5);
                        i |= 8192;
                        i2 = i6;
                        str12 = str12;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            List list8 = list7;
            internalOpenAPI = internalOpenAPI3;
            list = list8;
            num = num5;
            num2 = num6;
            bool = bool3;
            d = d6;
            list2 = list5;
            str = str11;
            d2 = d5;
            list3 = list6;
            str2 = str13;
            map = map3;
            str3 = str10;
            str4 = str12;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new Schema.InternalOpenAPI(i, str, str4, str2, bool, list3, map, list, internalOpenAPI, str3, num2, num, d2, d, list2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Schema.InternalOpenAPI value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        Schema.InternalOpenAPI.write$Self$com_google_firebase_ai_logic_firebase_ai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
