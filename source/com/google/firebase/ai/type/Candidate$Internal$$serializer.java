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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Candidate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/google/firebase/ai/type/Candidate.Internal.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/google/firebase/ai/type/Candidate$Internal;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", Values.VECTOR_MAP_VECTORS_KEY, "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class Candidate$Internal$$serializer implements GeneratedSerializer<Candidate.Internal> {
    public static final Candidate$Internal$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Candidate$Internal$$serializer candidate$Internal$$serializer = new Candidate$Internal$$serializer();
        INSTANCE = candidate$Internal$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.google.firebase.ai.type.Candidate.Internal", candidate$Internal$$serializer, 7);
        pluginGeneratedSerialDescriptor.addElement("content", true);
        pluginGeneratedSerialDescriptor.addElement("finishReason", true);
        pluginGeneratedSerialDescriptor.addElement("finishMessage", true);
        pluginGeneratedSerialDescriptor.addElement("safetyRatings", true);
        pluginGeneratedSerialDescriptor.addElement("citationMetadata", true);
        pluginGeneratedSerialDescriptor.addElement("groundingMetadata", true);
        pluginGeneratedSerialDescriptor.addElement("urlContextMetadata", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Candidate$Internal$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(Content$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(FinishReason.Internal.Serializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) Candidate.Internal.$childSerializers[3].getValue()), BuiltinSerializersKt.getNullable(CitationMetadata$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(GroundingMetadata$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(UrlContextMetadata$Internal$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Candidate.Internal deserialize(Decoder decoder) {
        GroundingMetadata.Internal internal;
        Content.Internal internal2;
        FinishReason.Internal internal3;
        String str;
        List list;
        CitationMetadata.Internal internal4;
        UrlContextMetadata.Internal internal5;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = Candidate.Internal.$childSerializers;
        int i2 = 6;
        Content.Internal internal6 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Content.Internal internal7 = (Content.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, Content$Internal$$serializer.INSTANCE, null);
            FinishReason.Internal internal8 = (FinishReason.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, FinishReason.Internal.Serializer.INSTANCE, null);
            String str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            List list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            CitationMetadata.Internal internal9 = (CitationMetadata.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, CitationMetadata$Internal$$serializer.INSTANCE, null);
            GroundingMetadata.Internal internal10 = (GroundingMetadata.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, GroundingMetadata$Internal$$serializer.INSTANCE, null);
            list = list2;
            internal2 = internal7;
            internal5 = (UrlContextMetadata.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, UrlContextMetadata$Internal$$serializer.INSTANCE, null);
            internal = internal10;
            internal4 = internal9;
            str = str2;
            internal3 = internal8;
            i = 127;
        } else {
            boolean z = true;
            int i3 = 0;
            UrlContextMetadata.Internal internal11 = null;
            GroundingMetadata.Internal internal12 = null;
            FinishReason.Internal internal13 = null;
            String str3 = null;
            List list3 = null;
            CitationMetadata.Internal internal14 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 6;
                        break;
                    case 0:
                        internal6 = (Content.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, Content$Internal$$serializer.INSTANCE, internal6);
                        i3 |= 1;
                        i2 = 6;
                        break;
                    case 1:
                        internal13 = (FinishReason.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, FinishReason.Internal.Serializer.INSTANCE, internal13);
                        i3 |= 2;
                        i2 = 6;
                        break;
                    case 2:
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str3);
                        i3 |= 4;
                        i2 = 6;
                        break;
                    case 3:
                        list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), list3);
                        i3 |= 8;
                        break;
                    case 4:
                        internal14 = (CitationMetadata.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, CitationMetadata$Internal$$serializer.INSTANCE, internal14);
                        i3 |= 16;
                        break;
                    case 5:
                        internal12 = (GroundingMetadata.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, GroundingMetadata$Internal$$serializer.INSTANCE, internal12);
                        i3 |= 32;
                        break;
                    case 6:
                        internal11 = (UrlContextMetadata.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, UrlContextMetadata$Internal$$serializer.INSTANCE, internal11);
                        i3 |= 64;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            CitationMetadata.Internal internal15 = internal14;
            internal = internal12;
            internal2 = internal6;
            internal3 = internal13;
            str = str3;
            list = list3;
            internal4 = internal15;
            internal5 = internal11;
            i = i3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new Candidate.Internal(i, internal2, internal3, str, list, internal4, internal, internal5, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Candidate.Internal value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        Candidate.Internal.write$Self$com_google_firebase_ai_logic_firebase_ai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
