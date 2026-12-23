package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: LiveClientSetupMessage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001)Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010'\u001a\u00020(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/google/firebase/ai/type/LiveClientSetupMessage;", "", "model", "", "generationConfig", "Lcom/google/firebase/ai/type/LiveGenerationConfig$Internal;", "tools", "", "Lcom/google/firebase/ai/type/Tool$Internal;", "systemInstruction", "Lcom/google/firebase/ai/type/Content$Internal;", "inputAudioTranscription", "Lcom/google/firebase/ai/type/AudioTranscriptionConfig$Internal;", "outputAudioTranscription", "sessionResumption", "Lcom/google/firebase/ai/type/SessionResumptionConfig$Internal;", "contextWindowCompression", "Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;", "realtimeInputConfig", "Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal;", "<init>", "(Ljava/lang/String;Lcom/google/firebase/ai/type/LiveGenerationConfig$Internal;Ljava/util/List;Lcom/google/firebase/ai/type/Content$Internal;Lcom/google/firebase/ai/type/AudioTranscriptionConfig$Internal;Lcom/google/firebase/ai/type/AudioTranscriptionConfig$Internal;Lcom/google/firebase/ai/type/SessionResumptionConfig$Internal;Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal;)V", "getModel", "()Ljava/lang/String;", "getGenerationConfig", "()Lcom/google/firebase/ai/type/LiveGenerationConfig$Internal;", "getTools", "()Ljava/util/List;", "getSystemInstruction", "()Lcom/google/firebase/ai/type/Content$Internal;", "getInputAudioTranscription", "()Lcom/google/firebase/ai/type/AudioTranscriptionConfig$Internal;", "getOutputAudioTranscription", "getSessionResumption", "()Lcom/google/firebase/ai/type/SessionResumptionConfig$Internal;", "getContextWindowCompression", "()Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;", "getRealtimeInputConfig", "()Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal;", "toInternal", "Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal;", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LiveClientSetupMessage {
    private final ContextWindowCompressionConfig.Internal contextWindowCompression;
    private final LiveGenerationConfig.Internal generationConfig;
    private final AudioTranscriptionConfig.Internal inputAudioTranscription;
    private final String model;
    private final AudioTranscriptionConfig.Internal outputAudioTranscription;
    private final RealtimeInputConfig.Internal realtimeInputConfig;
    private final SessionResumptionConfig.Internal sessionResumption;
    private final Content.Internal systemInstruction;
    private final List<Tool.Internal> tools;

    public LiveClientSetupMessage(String model, LiveGenerationConfig.Internal internal, List<Tool.Internal> list, Content.Internal internal2, AudioTranscriptionConfig.Internal internal3, AudioTranscriptionConfig.Internal internal4, SessionResumptionConfig.Internal internal5, ContextWindowCompressionConfig.Internal internal6, RealtimeInputConfig.Internal internal7) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        this.generationConfig = internal;
        this.tools = list;
        this.systemInstruction = internal2;
        this.inputAudioTranscription = internal3;
        this.outputAudioTranscription = internal4;
        this.sessionResumption = internal5;
        this.contextWindowCompression = internal6;
        this.realtimeInputConfig = internal7;
    }

    public final String getModel() {
        return this.model;
    }

    public final LiveGenerationConfig.Internal getGenerationConfig() {
        return this.generationConfig;
    }

    public final List<Tool.Internal> getTools() {
        return this.tools;
    }

    public final Content.Internal getSystemInstruction() {
        return this.systemInstruction;
    }

    public final AudioTranscriptionConfig.Internal getInputAudioTranscription() {
        return this.inputAudioTranscription;
    }

    public final AudioTranscriptionConfig.Internal getOutputAudioTranscription() {
        return this.outputAudioTranscription;
    }

    public final SessionResumptionConfig.Internal getSessionResumption() {
        return this.sessionResumption;
    }

    public final ContextWindowCompressionConfig.Internal getContextWindowCompression() {
        return this.contextWindowCompression;
    }

    /* JADX INFO: compiled from: LiveClientSetupMessage.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0003\u0015\u0016\u0017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ%\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal;", "", "setup", "Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal$LiveClientSetup;", "<init>", "(Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal$LiveClientSetup;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/google/firebase/ai/type/LiveClientSetupMessage$Internal$LiveClientSetup;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSetup", "()Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal$LiveClientSetup;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "LiveClientSetup", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final class Internal {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final LiveClientSetup setup;

        /* JADX INFO: compiled from: LiveClientSetupMessage.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return LiveClientSetupMessage$Internal$$serializer.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: LiveClientSetupMessage.kt */
        @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 D2\u00020\u0001:\u0002CDBk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015B{\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0014\u0010\u001aJ\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003Jy\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0014\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010:\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006E"}, d2 = {"Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal$LiveClientSetup;", "", "model", "", "generationConfig", "Lcom/google/firebase/ai/type/LiveGenerationConfig$Internal;", "tools", "", "Lcom/google/firebase/ai/type/Tool$Internal;", "systemInstruction", "Lcom/google/firebase/ai/type/Content$Internal;", "inputAudioTranscription", "Lcom/google/firebase/ai/type/AudioTranscriptionConfig$Internal;", "outputAudioTranscription", "sessionResumption", "Lcom/google/firebase/ai/type/SessionResumptionConfig$Internal;", "contextWindowCompression", "Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;", "realtimeInputConfig", "Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal;", "<init>", "(Ljava/lang/String;Lcom/google/firebase/ai/type/LiveGenerationConfig$Internal;Ljava/util/List;Lcom/google/firebase/ai/type/Content$Internal;Lcom/google/firebase/ai/type/AudioTranscriptionConfig$Internal;Lcom/google/firebase/ai/type/AudioTranscriptionConfig$Internal;Lcom/google/firebase/ai/type/SessionResumptionConfig$Internal;Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/google/firebase/ai/type/LiveGenerationConfig$Internal;Ljava/util/List;Lcom/google/firebase/ai/type/Content$Internal;Lcom/google/firebase/ai/type/AudioTranscriptionConfig$Internal;Lcom/google/firebase/ai/type/AudioTranscriptionConfig$Internal;Lcom/google/firebase/ai/type/SessionResumptionConfig$Internal;Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModel", "()Ljava/lang/String;", "getGenerationConfig", "()Lcom/google/firebase/ai/type/LiveGenerationConfig$Internal;", "getTools", "()Ljava/util/List;", "getSystemInstruction", "()Lcom/google/firebase/ai/type/Content$Internal;", "getInputAudioTranscription", "()Lcom/google/firebase/ai/type/AudioTranscriptionConfig$Internal;", "getOutputAudioTranscription", "getSessionResumption", "()Lcom/google/firebase/ai/type/SessionResumptionConfig$Internal;", "getContextWindowCompression", "()Lcom/google/firebase/ai/type/ContextWindowCompressionConfig$Internal;", "getRealtimeInputConfig", "()Lcom/google/firebase/ai/type/RealtimeInputConfig$Internal;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @Serializable
        public static final /* data */ class LiveClientSetup {
            private final ContextWindowCompressionConfig.Internal contextWindowCompression;
            private final LiveGenerationConfig.Internal generationConfig;
            private final AudioTranscriptionConfig.Internal inputAudioTranscription;
            private final String model;
            private final AudioTranscriptionConfig.Internal outputAudioTranscription;
            private final RealtimeInputConfig.Internal realtimeInputConfig;
            private final SessionResumptionConfig.Internal sessionResumption;
            private final Content.Internal systemInstruction;
            private final List<Tool.Internal> tools;

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.LiveClientSetupMessage$Internal$LiveClientSetup$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LiveClientSetupMessage.Internal.LiveClientSetup._childSerializers$_anonymous_();
                }
            }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.LiveClientSetupMessage$Internal$LiveClientSetup$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LiveClientSetupMessage.Internal.LiveClientSetup._childSerializers$_anonymous_$0();
                }
            }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.LiveClientSetupMessage$Internal$LiveClientSetup$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LiveClientSetupMessage.Internal.LiveClientSetup._childSerializers$_anonymous_$1();
                }
            }), null, null, null};

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
                return new ArrayListSerializer(Tool$Internal$$serializer.INSTANCE);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
                return new ObjectSerializer("com.google.firebase.ai.type.AudioTranscriptionConfig.Internal", AudioTranscriptionConfig.Internal.INSTANCE, new Annotation[0]);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
                return new ObjectSerializer("com.google.firebase.ai.type.AudioTranscriptionConfig.Internal", AudioTranscriptionConfig.Internal.INSTANCE, new Annotation[0]);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LiveClientSetup copy$default(LiveClientSetup liveClientSetup, String str, LiveGenerationConfig.Internal internal, List list, Content.Internal internal2, AudioTranscriptionConfig.Internal internal3, AudioTranscriptionConfig.Internal internal4, SessionResumptionConfig.Internal internal5, ContextWindowCompressionConfig.Internal internal6, RealtimeInputConfig.Internal internal7, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = liveClientSetup.model;
                }
                if ((i & 2) != 0) {
                    internal = liveClientSetup.generationConfig;
                }
                if ((i & 4) != 0) {
                    list = liveClientSetup.tools;
                }
                if ((i & 8) != 0) {
                    internal2 = liveClientSetup.systemInstruction;
                }
                if ((i & 16) != 0) {
                    internal3 = liveClientSetup.inputAudioTranscription;
                }
                if ((i & 32) != 0) {
                    internal4 = liveClientSetup.outputAudioTranscription;
                }
                if ((i & 64) != 0) {
                    internal5 = liveClientSetup.sessionResumption;
                }
                if ((i & 128) != 0) {
                    internal6 = liveClientSetup.contextWindowCompression;
                }
                if ((i & 256) != 0) {
                    internal7 = liveClientSetup.realtimeInputConfig;
                }
                ContextWindowCompressionConfig.Internal internal8 = internal6;
                RealtimeInputConfig.Internal internal9 = internal7;
                AudioTranscriptionConfig.Internal internal10 = internal4;
                SessionResumptionConfig.Internal internal11 = internal5;
                AudioTranscriptionConfig.Internal internal12 = internal3;
                List list2 = list;
                return liveClientSetup.copy(str, internal, list2, internal2, internal12, internal10, internal11, internal8, internal9);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getModel() {
                return this.model;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final LiveGenerationConfig.Internal getGenerationConfig() {
                return this.generationConfig;
            }

            public final List<Tool.Internal> component3() {
                return this.tools;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Content.Internal getSystemInstruction() {
                return this.systemInstruction;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final AudioTranscriptionConfig.Internal getInputAudioTranscription() {
                return this.inputAudioTranscription;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final AudioTranscriptionConfig.Internal getOutputAudioTranscription() {
                return this.outputAudioTranscription;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final SessionResumptionConfig.Internal getSessionResumption() {
                return this.sessionResumption;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final ContextWindowCompressionConfig.Internal getContextWindowCompression() {
                return this.contextWindowCompression;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final RealtimeInputConfig.Internal getRealtimeInputConfig() {
                return this.realtimeInputConfig;
            }

            public final LiveClientSetup copy(String model, LiveGenerationConfig.Internal generationConfig, List<Tool.Internal> tools, Content.Internal systemInstruction, AudioTranscriptionConfig.Internal inputAudioTranscription, AudioTranscriptionConfig.Internal outputAudioTranscription, SessionResumptionConfig.Internal sessionResumption, ContextWindowCompressionConfig.Internal contextWindowCompression, RealtimeInputConfig.Internal realtimeInputConfig) {
                Intrinsics.checkNotNullParameter(model, "model");
                return new LiveClientSetup(model, generationConfig, tools, systemInstruction, inputAudioTranscription, outputAudioTranscription, sessionResumption, contextWindowCompression, realtimeInputConfig);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LiveClientSetup)) {
                    return false;
                }
                LiveClientSetup liveClientSetup = (LiveClientSetup) other;
                return Intrinsics.areEqual(this.model, liveClientSetup.model) && Intrinsics.areEqual(this.generationConfig, liveClientSetup.generationConfig) && Intrinsics.areEqual(this.tools, liveClientSetup.tools) && Intrinsics.areEqual(this.systemInstruction, liveClientSetup.systemInstruction) && Intrinsics.areEqual(this.inputAudioTranscription, liveClientSetup.inputAudioTranscription) && Intrinsics.areEqual(this.outputAudioTranscription, liveClientSetup.outputAudioTranscription) && Intrinsics.areEqual(this.sessionResumption, liveClientSetup.sessionResumption) && Intrinsics.areEqual(this.contextWindowCompression, liveClientSetup.contextWindowCompression) && Intrinsics.areEqual(this.realtimeInputConfig, liveClientSetup.realtimeInputConfig);
            }

            public int hashCode() {
                int iHashCode = this.model.hashCode() * 31;
                LiveGenerationConfig.Internal internal = this.generationConfig;
                int iHashCode2 = (iHashCode + (internal == null ? 0 : internal.hashCode())) * 31;
                List<Tool.Internal> list = this.tools;
                int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
                Content.Internal internal2 = this.systemInstruction;
                int iHashCode4 = (iHashCode3 + (internal2 == null ? 0 : internal2.hashCode())) * 31;
                AudioTranscriptionConfig.Internal internal3 = this.inputAudioTranscription;
                int iHashCode5 = (iHashCode4 + (internal3 == null ? 0 : internal3.hashCode())) * 31;
                AudioTranscriptionConfig.Internal internal4 = this.outputAudioTranscription;
                int iHashCode6 = (iHashCode5 + (internal4 == null ? 0 : internal4.hashCode())) * 31;
                SessionResumptionConfig.Internal internal5 = this.sessionResumption;
                int iHashCode7 = (iHashCode6 + (internal5 == null ? 0 : internal5.hashCode())) * 31;
                ContextWindowCompressionConfig.Internal internal6 = this.contextWindowCompression;
                int iHashCode8 = (iHashCode7 + (internal6 == null ? 0 : internal6.hashCode())) * 31;
                RealtimeInputConfig.Internal internal7 = this.realtimeInputConfig;
                return iHashCode8 + (internal7 != null ? internal7.hashCode() : 0);
            }

            public String toString() {
                return "LiveClientSetup(model=" + this.model + ", generationConfig=" + this.generationConfig + ", tools=" + this.tools + ", systemInstruction=" + this.systemInstruction + ", inputAudioTranscription=" + this.inputAudioTranscription + ", outputAudioTranscription=" + this.outputAudioTranscription + ", sessionResumption=" + this.sessionResumption + ", contextWindowCompression=" + this.contextWindowCompression + ", realtimeInputConfig=" + this.realtimeInputConfig + ')';
            }

            /* JADX INFO: compiled from: LiveClientSetupMessage.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal$LiveClientSetup$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/LiveClientSetupMessage$Internal$LiveClientSetup;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final KSerializer<LiveClientSetup> serializer() {
                    return LiveClientSetupMessage$Internal$LiveClientSetup$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ LiveClientSetup(int i, String str, LiveGenerationConfig.Internal internal, List list, Content.Internal internal2, AudioTranscriptionConfig.Internal internal3, AudioTranscriptionConfig.Internal internal4, SessionResumptionConfig.Internal internal5, ContextWindowCompressionConfig.Internal internal6, RealtimeInputConfig.Internal internal7, SerializationConstructorMarker serializationConstructorMarker) {
                if (63 != (i & 63)) {
                    PluginExceptionsKt.throwMissingFieldException(i, 63, LiveClientSetupMessage$Internal$LiveClientSetup$$serializer.INSTANCE.getDescriptor());
                }
                this.model = str;
                this.generationConfig = internal;
                this.tools = list;
                this.systemInstruction = internal2;
                this.inputAudioTranscription = internal3;
                this.outputAudioTranscription = internal4;
                if ((i & 64) == 0) {
                    this.sessionResumption = null;
                } else {
                    this.sessionResumption = internal5;
                }
                if ((i & 128) == 0) {
                    this.contextWindowCompression = null;
                } else {
                    this.contextWindowCompression = internal6;
                }
                if ((i & 256) == 0) {
                    this.realtimeInputConfig = null;
                } else {
                    this.realtimeInputConfig = internal7;
                }
            }

            public LiveClientSetup(String model, LiveGenerationConfig.Internal internal, List<Tool.Internal> list, Content.Internal internal2, AudioTranscriptionConfig.Internal internal3, AudioTranscriptionConfig.Internal internal4, SessionResumptionConfig.Internal internal5, ContextWindowCompressionConfig.Internal internal6, RealtimeInputConfig.Internal internal7) {
                Intrinsics.checkNotNullParameter(model, "model");
                this.model = model;
                this.generationConfig = internal;
                this.tools = list;
                this.systemInstruction = internal2;
                this.inputAudioTranscription = internal3;
                this.outputAudioTranscription = internal4;
                this.sessionResumption = internal5;
                this.contextWindowCompression = internal6;
                this.realtimeInputConfig = internal7;
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(LiveClientSetup self, CompositeEncoder output, SerialDescriptor serialDesc) {
                Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
                output.encodeStringElement(serialDesc, 0, self.model);
                output.encodeNullableSerializableElement(serialDesc, 1, LiveGenerationConfig$Internal$$serializer.INSTANCE, self.generationConfig);
                output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.tools);
                output.encodeNullableSerializableElement(serialDesc, 3, Content$Internal$$serializer.INSTANCE, self.systemInstruction);
                output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.inputAudioTranscription);
                output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.outputAudioTranscription);
                if (output.shouldEncodeElementDefault(serialDesc, 6) || self.sessionResumption != null) {
                    output.encodeNullableSerializableElement(serialDesc, 6, SessionResumptionConfig$Internal$$serializer.INSTANCE, self.sessionResumption);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 7) || self.contextWindowCompression != null) {
                    output.encodeNullableSerializableElement(serialDesc, 7, ContextWindowCompressionConfig$Internal$$serializer.INSTANCE, self.contextWindowCompression);
                }
                if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.realtimeInputConfig == null) {
                    return;
                }
                output.encodeNullableSerializableElement(serialDesc, 8, RealtimeInputConfig$Internal$$serializer.INSTANCE, self.realtimeInputConfig);
            }

            public /* synthetic */ LiveClientSetup(String str, LiveGenerationConfig.Internal internal, List list, Content.Internal internal2, AudioTranscriptionConfig.Internal internal3, AudioTranscriptionConfig.Internal internal4, SessionResumptionConfig.Internal internal5, ContextWindowCompressionConfig.Internal internal6, RealtimeInputConfig.Internal internal7, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, internal, list, internal2, internal3, internal4, (i & 64) != 0 ? null : internal5, (i & 128) != 0 ? null : internal6, (i & 256) != 0 ? null : internal7);
            }

            public final String getModel() {
                return this.model;
            }

            public final LiveGenerationConfig.Internal getGenerationConfig() {
                return this.generationConfig;
            }

            public final List<Tool.Internal> getTools() {
                return this.tools;
            }

            public final Content.Internal getSystemInstruction() {
                return this.systemInstruction;
            }

            public final AudioTranscriptionConfig.Internal getInputAudioTranscription() {
                return this.inputAudioTranscription;
            }

            public final AudioTranscriptionConfig.Internal getOutputAudioTranscription() {
                return this.outputAudioTranscription;
            }

            public final SessionResumptionConfig.Internal getSessionResumption() {
                return this.sessionResumption;
            }

            public final ContextWindowCompressionConfig.Internal getContextWindowCompression() {
                return this.contextWindowCompression;
            }

            public final RealtimeInputConfig.Internal getRealtimeInputConfig() {
                return this.realtimeInputConfig;
            }
        }

        public /* synthetic */ Internal(int i, LiveClientSetup liveClientSetup, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, LiveClientSetupMessage$Internal$$serializer.INSTANCE.getDescriptor());
            }
            this.setup = liveClientSetup;
        }

        public Internal(LiveClientSetup setup) {
            Intrinsics.checkNotNullParameter(setup, "setup");
            this.setup = setup;
        }

        public final LiveClientSetup getSetup() {
            return this.setup;
        }
    }

    public final RealtimeInputConfig.Internal getRealtimeInputConfig() {
        return this.realtimeInputConfig;
    }

    public final Internal toInternal() {
        return new Internal(new Internal.LiveClientSetup(this.model, this.generationConfig, this.tools, this.systemInstruction, this.inputAudioTranscription, this.outputAudioTranscription, this.sessionResumption, this.contextWindowCompression, this.realtimeInputConfig));
    }
}
