package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import io.ktor.http.ContentType;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: LiveSession.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/google/firebase/ai/type/LiveSession.LiveRealtimeInput.Internal.LiveRealtimeInputData.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/google/firebase/ai/type/LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", Values.VECTOR_MAP_VECTORS_KEY, "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData$$serializer implements GeneratedSerializer<LiveSession.LiveRealtimeInput.Internal.LiveRealtimeInputData> {
    public static final LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData$$serializer liveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData$$serializer = new LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData$$serializer();
        INSTANCE = liveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.google.firebase.ai.type.LiveSession.LiveRealtimeInput.Internal.LiveRealtimeInputData", liveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement(ContentType.Audio.TYPE, true);
        pluginGeneratedSerialDescriptor.addElement(ContentType.Video.TYPE, true);
        pluginGeneratedSerialDescriptor.addElement(ContentType.Text.TYPE, true);
        pluginGeneratedSerialDescriptor.addElement("activityStart", true);
        pluginGeneratedSerialDescriptor.addElement("activityEnd", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private LiveSession$LiveRealtimeInput$Internal$LiveRealtimeInputData$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(InlineData$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(InlineData$Internal$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LiveSession$LiveRealtimeInput$ActivityStart$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(LiveSession$LiveRealtimeInput$ActivityEnd$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final LiveSession.LiveRealtimeInput.Internal.LiveRealtimeInputData deserialize(Decoder decoder) {
        int i;
        InlineData.Internal internal;
        InlineData.Internal internal2;
        String str;
        LiveSession.LiveRealtimeInput.ActivityStart activityStart;
        LiveSession.LiveRealtimeInput.ActivityEnd activityEnd;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        InlineData.Internal internal3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            InlineData.Internal internal4 = (InlineData.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, InlineData$Internal$$serializer.INSTANCE, null);
            InlineData.Internal internal5 = (InlineData.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, InlineData$Internal$$serializer.INSTANCE, null);
            String str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            internal = internal4;
            activityStart = (LiveSession.LiveRealtimeInput.ActivityStart) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LiveSession$LiveRealtimeInput$ActivityStart$$serializer.INSTANCE, null);
            activityEnd = (LiveSession.LiveRealtimeInput.ActivityEnd) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LiveSession$LiveRealtimeInput$ActivityEnd$$serializer.INSTANCE, null);
            str = str2;
            internal2 = internal5;
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            InlineData.Internal internal6 = null;
            String str3 = null;
            LiveSession.LiveRealtimeInput.ActivityStart activityStart2 = null;
            LiveSession.LiveRealtimeInput.ActivityEnd activityEnd2 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    internal3 = (InlineData.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, InlineData$Internal$$serializer.INSTANCE, internal3);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    internal6 = (InlineData.Internal) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, InlineData$Internal$$serializer.INSTANCE, internal6);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str3);
                    i2 |= 4;
                } else if (iDecodeElementIndex == 3) {
                    activityStart2 = (LiveSession.LiveRealtimeInput.ActivityStart) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LiveSession$LiveRealtimeInput$ActivityStart$$serializer.INSTANCE, activityStart2);
                    i2 |= 8;
                } else {
                    if (iDecodeElementIndex != 4) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    activityEnd2 = (LiveSession.LiveRealtimeInput.ActivityEnd) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LiveSession$LiveRealtimeInput$ActivityEnd$$serializer.INSTANCE, activityEnd2);
                    i2 |= 16;
                }
            }
            i = i2;
            internal = internal3;
            internal2 = internal6;
            str = str3;
            activityStart = activityStart2;
            activityEnd = activityEnd2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new LiveSession.LiveRealtimeInput.Internal.LiveRealtimeInputData(i, internal, internal2, str, activityStart, activityEnd, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, LiveSession.LiveRealtimeInput.Internal.LiveRealtimeInputData value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        LiveSession.LiveRealtimeInput.Internal.LiveRealtimeInputData.write$Self$com_google_firebase_ai_logic_firebase_ai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
