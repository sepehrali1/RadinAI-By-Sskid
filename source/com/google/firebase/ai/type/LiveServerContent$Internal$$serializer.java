package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: LiveServerMessage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/google/firebase/ai/type/LiveServerContent.Internal.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/google/firebase/ai/type/LiveServerContent$Internal;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", Values.VECTOR_MAP_VECTORS_KEY, "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class LiveServerContent$Internal$$serializer implements GeneratedSerializer<LiveServerContent.Internal> {
    public static final LiveServerContent$Internal$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        LiveServerContent$Internal$$serializer liveServerContent$Internal$$serializer = new LiveServerContent$Internal$$serializer();
        INSTANCE = liveServerContent$Internal$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.google.firebase.ai.type.LiveServerContent.Internal", liveServerContent$Internal$$serializer, 6);
        pluginGeneratedSerialDescriptor.addElement("modelTurn", false);
        pluginGeneratedSerialDescriptor.addElement("interrupted", false);
        pluginGeneratedSerialDescriptor.addElement("turnComplete", false);
        pluginGeneratedSerialDescriptor.addElement("generationComplete", false);
        pluginGeneratedSerialDescriptor.addElement("inputTranscription", false);
        pluginGeneratedSerialDescriptor.addElement("outputTranscription", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private LiveServerContent$Internal$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(Content$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(Transcription$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(Transcription$Internal$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final LiveServerContent.Internal deserialize(Decoder decoder) {
        Transcription.Internal internal;
        Transcription.Internal internal2;
        Boolean bool;
        Boolean bool2;
        Content.Internal internal3;
        Boolean bool3;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i2 = 5;
        Content.Internal internal4 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Content.Internal internal5 = (Content.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, Content$Internal$$serializer.INSTANCE, null);
            Boolean bool4 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, BooleanSerializer.INSTANCE, null);
            Boolean bool5 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, BooleanSerializer.INSTANCE, null);
            Boolean bool6 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, BooleanSerializer.INSTANCE, null);
            Transcription.Internal internal6 = (Transcription.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, Transcription$Internal$$serializer.INSTANCE, null);
            internal3 = internal5;
            internal2 = (Transcription.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, Transcription$Internal$$serializer.INSTANCE, null);
            bool2 = bool6;
            internal = internal6;
            bool = bool5;
            bool3 = bool4;
            i = 63;
        } else {
            boolean z = true;
            int i3 = 0;
            Boolean bool7 = null;
            Boolean bool8 = null;
            Boolean bool9 = null;
            Transcription.Internal internal7 = null;
            Transcription.Internal internal8 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 5;
                        break;
                    case 0:
                        internal4 = (Content.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, Content$Internal$$serializer.INSTANCE, internal4);
                        i3 |= 1;
                        i2 = 5;
                        break;
                    case 1:
                        bool7 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, BooleanSerializer.INSTANCE, bool7);
                        i3 |= 2;
                        break;
                    case 2:
                        bool8 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, BooleanSerializer.INSTANCE, bool8);
                        i3 |= 4;
                        break;
                    case 3:
                        bool9 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, BooleanSerializer.INSTANCE, bool9);
                        i3 |= 8;
                        break;
                    case 4:
                        internal7 = (Transcription.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, Transcription$Internal$$serializer.INSTANCE, internal7);
                        i3 |= 16;
                        break;
                    case 5:
                        internal8 = (Transcription.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, Transcription$Internal$$serializer.INSTANCE, internal8);
                        i3 |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            internal = internal7;
            internal2 = internal8;
            bool = bool8;
            bool2 = bool9;
            internal3 = internal4;
            bool3 = bool7;
            i = i3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new LiveServerContent.Internal(i, internal3, bool3, bool, bool2, internal, internal2, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, LiveServerContent.Internal value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        LiveServerContent.Internal.write$Self$com_google_firebase_ai_logic_firebase_ai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
