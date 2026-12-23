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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

/* JADX INFO: compiled from: Tool.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/google/firebase/ai/type/Tool.Internal.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/google/firebase/ai/type/Tool$Internal;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", Values.VECTOR_MAP_VECTORS_KEY, "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class Tool$Internal$$serializer implements GeneratedSerializer<Tool.Internal> {
    public static final Tool$Internal$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Tool$Internal$$serializer tool$Internal$$serializer = new Tool$Internal$$serializer();
        INSTANCE = tool$Internal$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.google.firebase.ai.type.Tool.Internal", tool$Internal$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("functionDeclarations", true);
        pluginGeneratedSerialDescriptor.addElement("googleSearch", true);
        pluginGeneratedSerialDescriptor.addElement("codeExecution", true);
        pluginGeneratedSerialDescriptor.addElement("urlContext", true);
        pluginGeneratedSerialDescriptor.addElement("googleMaps", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Tool$Internal$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable((KSerializer) Tool.Internal.$childSerializers[0].getValue()), BuiltinSerializersKt.getNullable(GoogleSearch$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(JsonObjectSerializer.INSTANCE), BuiltinSerializersKt.getNullable(UrlContext$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(GoogleMaps$Internal$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Tool.Internal deserialize(Decoder decoder) {
        int i;
        List list;
        GoogleSearch.Internal internal;
        JsonObject jsonObject;
        UrlContext.Internal internal2;
        GoogleMaps.Internal internal3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = Tool.Internal.$childSerializers;
        int i2 = 0;
        List list2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            List list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            GoogleSearch.Internal internal4 = (GoogleSearch.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, GoogleSearch$Internal$$serializer.INSTANCE, null);
            JsonObject jsonObject2 = (JsonObject) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, JsonObjectSerializer.INSTANCE, null);
            list = list3;
            internal = internal4;
            internal2 = (UrlContext.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, UrlContext$Internal$$serializer.INSTANCE, null);
            internal3 = (GoogleMaps.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, GoogleMaps$Internal$$serializer.INSTANCE, null);
            jsonObject = jsonObject2;
            i = 31;
        } else {
            int i3 = 1;
            int i4 = 0;
            GoogleSearch.Internal internal5 = null;
            JsonObject jsonObject3 = null;
            UrlContext.Internal internal6 = null;
            GoogleMaps.Internal internal7 = null;
            while (i3 != 0) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                int i5 = i2;
                if (iDecodeElementIndex == -1) {
                    i2 = i5;
                    i3 = i2;
                } else if (iDecodeElementIndex != 0) {
                    if (iDecodeElementIndex == 1) {
                        internal5 = (GoogleSearch.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, GoogleSearch$Internal$$serializer.INSTANCE, internal5);
                        i4 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        jsonObject3 = (JsonObject) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, JsonObjectSerializer.INSTANCE, jsonObject3);
                        i4 |= 4;
                    } else if (iDecodeElementIndex == 3) {
                        internal6 = (UrlContext.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, UrlContext$Internal$$serializer.INSTANCE, internal6);
                        i4 |= 8;
                    } else {
                        if (iDecodeElementIndex != 4) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        internal7 = (GoogleMaps.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, GoogleMaps$Internal$$serializer.INSTANCE, internal7);
                        i4 |= 16;
                    }
                    i2 = i5;
                } else {
                    list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), list2);
                    i4 |= 1;
                    i2 = i5;
                }
            }
            i = i4;
            list = list2;
            internal = internal5;
            jsonObject = jsonObject3;
            internal2 = internal6;
            internal3 = internal7;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new Tool.Internal(i, list, internal, jsonObject, internal2, internal3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Tool.Internal value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        Tool.Internal.write$Self$com_google_firebase_ai_logic_firebase_ai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
