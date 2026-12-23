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

/* JADX INFO: compiled from: LiveClientSetupMessage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/google/firebase/ai/type/LiveClientSetupMessage.Internal.LiveClientSetup.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal$LiveClientSetup;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", Values.VECTOR_MAP_VECTORS_KEY, "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class LiveClientSetupMessage$Internal$LiveClientSetup$$serializer implements GeneratedSerializer<LiveClientSetupMessage.Internal.LiveClientSetup> {
    public static final LiveClientSetupMessage$Internal$LiveClientSetup$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        LiveClientSetupMessage$Internal$LiveClientSetup$$serializer liveClientSetupMessage$Internal$LiveClientSetup$$serializer = new LiveClientSetupMessage$Internal$LiveClientSetup$$serializer();
        INSTANCE = liveClientSetupMessage$Internal$LiveClientSetup$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.google.firebase.ai.type.LiveClientSetupMessage.Internal.LiveClientSetup", liveClientSetupMessage$Internal$LiveClientSetup$$serializer, 9);
        pluginGeneratedSerialDescriptor.addElement("model", false);
        pluginGeneratedSerialDescriptor.addElement("generationConfig", false);
        pluginGeneratedSerialDescriptor.addElement("tools", false);
        pluginGeneratedSerialDescriptor.addElement("systemInstruction", false);
        pluginGeneratedSerialDescriptor.addElement("inputAudioTranscription", false);
        pluginGeneratedSerialDescriptor.addElement("outputAudioTranscription", false);
        pluginGeneratedSerialDescriptor.addElement("sessionResumption", true);
        pluginGeneratedSerialDescriptor.addElement("contextWindowCompression", true);
        pluginGeneratedSerialDescriptor.addElement("realtimeInputConfig", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private LiveClientSetupMessage$Internal$LiveClientSetup$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = LiveClientSetupMessage.Internal.LiveClientSetup.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LiveGenerationConfig$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[2].getValue()), BuiltinSerializersKt.getNullable(Content$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable(SessionResumptionConfig$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ContextWindowCompressionConfig$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(RealtimeInputConfig$Internal$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final LiveClientSetupMessage.Internal.LiveClientSetup deserialize(Decoder decoder) {
        AudioTranscriptionConfig.Internal internal;
        Content.Internal internal2;
        int i;
        RealtimeInputConfig.Internal internal3;
        String str;
        AudioTranscriptionConfig.Internal internal4;
        List list;
        ContextWindowCompressionConfig.Internal internal5;
        LiveGenerationConfig.Internal internal6;
        SessionResumptionConfig.Internal internal7;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = LiveClientSetupMessage.Internal.LiveClientSetup.$childSerializers;
        int i2 = 7;
        String strDecodeStringElement = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            LiveGenerationConfig.Internal internal8 = (LiveGenerationConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LiveGenerationConfig$Internal$$serializer.INSTANCE, null);
            list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            Content.Internal internal9 = (Content.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, Content$Internal$$serializer.INSTANCE, null);
            AudioTranscriptionConfig.Internal internal10 = (AudioTranscriptionConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            AudioTranscriptionConfig.Internal internal11 = (AudioTranscriptionConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            SessionResumptionConfig.Internal internal12 = (SessionResumptionConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, SessionResumptionConfig$Internal$$serializer.INSTANCE, null);
            internal4 = internal11;
            internal5 = (ContextWindowCompressionConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, ContextWindowCompressionConfig$Internal$$serializer.INSTANCE, null);
            internal7 = internal12;
            internal3 = (RealtimeInputConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, RealtimeInputConfig$Internal$$serializer.INSTANCE, null);
            i = 511;
            internal = internal10;
            internal6 = internal8;
            str = strDecodeStringElement2;
            internal2 = internal9;
        } else {
            int i3 = 5;
            int i4 = 4;
            int i5 = 2;
            boolean z = true;
            int i6 = 0;
            SessionResumptionConfig.Internal internal13 = null;
            RealtimeInputConfig.Internal internal14 = null;
            ContextWindowCompressionConfig.Internal internal15 = null;
            AudioTranscriptionConfig.Internal internal16 = null;
            AudioTranscriptionConfig.Internal internal17 = null;
            Content.Internal internal18 = null;
            LiveGenerationConfig.Internal internal19 = null;
            List list2 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i5 = 2;
                        i4 = 4;
                        i3 = 5;
                        break;
                    case 0:
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i6 |= 1;
                        i2 = 7;
                        i5 = 2;
                        i4 = 4;
                        i3 = 5;
                        break;
                    case 1:
                        internal19 = (LiveGenerationConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LiveGenerationConfig$Internal$$serializer.INSTANCE, internal19);
                        i6 |= 2;
                        i2 = 7;
                        i5 = 2;
                        i4 = 4;
                        i3 = 5;
                        break;
                    case 2:
                        list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), list2);
                        i6 |= 4;
                        i2 = 7;
                        i4 = 4;
                        i3 = 5;
                        break;
                    case 3:
                        internal18 = (Content.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, Content$Internal$$serializer.INSTANCE, internal18);
                        i6 |= 8;
                        i2 = 7;
                        i4 = 4;
                        i3 = 5;
                        break;
                    case 4:
                        internal17 = (AudioTranscriptionConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), internal17);
                        i6 |= 16;
                        i2 = 7;
                        i3 = 5;
                        break;
                    case 5:
                        internal16 = (AudioTranscriptionConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), internal16);
                        i6 |= 32;
                        i2 = 7;
                        break;
                    case 6:
                        internal13 = (SessionResumptionConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, SessionResumptionConfig$Internal$$serializer.INSTANCE, internal13);
                        i6 |= 64;
                        i2 = 7;
                        break;
                    case 7:
                        internal15 = (ContextWindowCompressionConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, ContextWindowCompressionConfig$Internal$$serializer.INSTANCE, internal15);
                        i6 |= 128;
                        break;
                    case 8:
                        internal14 = (RealtimeInputConfig.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, RealtimeInputConfig$Internal$$serializer.INSTANCE, internal14);
                        i6 |= 256;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Content.Internal internal20 = internal18;
            internal = internal17;
            internal2 = internal20;
            i = i6;
            internal3 = internal14;
            str = strDecodeStringElement;
            internal4 = internal16;
            list = list2;
            internal5 = internal15;
            internal6 = internal19;
            internal7 = internal13;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new LiveClientSetupMessage.Internal.LiveClientSetup(i, str, internal6, list, internal2, internal, internal4, internal7, internal5, internal3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, LiveClientSetupMessage.Internal.LiveClientSetup value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        LiveClientSetupMessage.Internal.LiveClientSetup.write$Self$com_google_firebase_ai_logic_firebase_ai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
