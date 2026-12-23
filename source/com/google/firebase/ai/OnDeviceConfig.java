package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnDeviceConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"Bc\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0019\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/google/firebase/ai/OnDeviceConfig;", "", "mode", "Lcom/google/firebase/ai/InferenceMode;", "maxOutputTokens", "", "temperature", "", "topK", "seed", "candidateCount", "modelOption", "Lcom/google/firebase/ai/OnDeviceModelOption;", "enableThinking", "", "<init>", "(Lcom/google/firebase/ai/InferenceMode;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;ILcom/google/firebase/ai/OnDeviceModelOption;Ljava/lang/Boolean;)V", "getMode", "()Lcom/google/firebase/ai/InferenceMode;", "getMaxOutputTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTemperature", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTopK", "getSeed", "getCandidateCount", "()I", "getModelOption", "()Lcom/google/firebase/ai/OnDeviceModelOption;", "getEnableThinking", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class OnDeviceConfig {
    public static final OnDeviceConfig IN_CLOUD = new OnDeviceConfig(InferenceMode.ONLY_IN_CLOUD, null, null, null, null, 0, null, null, 254, null);
    private final int candidateCount;
    private final Boolean enableThinking;
    private final Integer maxOutputTokens;
    private final InferenceMode mode;
    private final OnDeviceModelOption modelOption;
    private final Integer seed;
    private final Float temperature;
    private final Integer topK;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnDeviceConfig(InferenceMode mode) {
        this(mode, null, null, null, null, 0, null, null, 254, null);
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnDeviceConfig(InferenceMode mode, Integer num) {
        this(mode, num, null, null, null, 0, null, null, 252, null);
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnDeviceConfig(InferenceMode mode, Integer num, Float f) {
        this(mode, num, f, null, null, 0, null, null, 248, null);
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnDeviceConfig(InferenceMode mode, Integer num, Float f, Integer num2) {
        this(mode, num, f, num2, null, 0, null, null, 240, null);
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnDeviceConfig(InferenceMode mode, Integer num, Float f, Integer num2, Integer num3) {
        this(mode, num, f, num2, num3, 0, null, null, 224, null);
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnDeviceConfig(InferenceMode mode, Integer num, Float f, Integer num2, Integer num3, int i) {
        this(mode, num, f, num2, num3, i, null, null, 192, null);
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnDeviceConfig(InferenceMode mode, Integer num, Float f, Integer num2, Integer num3, int i, OnDeviceModelOption onDeviceModelOption) {
        this(mode, num, f, num2, num3, i, onDeviceModelOption, null, 128, null);
        Intrinsics.checkNotNullParameter(mode, "mode");
    }

    public OnDeviceConfig(InferenceMode mode, Integer num, Float f, Integer num2, Integer num3, int i, OnDeviceModelOption onDeviceModelOption, Boolean bool) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.mode = mode;
        this.maxOutputTokens = num;
        this.temperature = f;
        this.topK = num2;
        this.seed = num3;
        this.candidateCount = i;
        this.modelOption = onDeviceModelOption;
        this.enableThinking = bool;
    }

    public /* synthetic */ OnDeviceConfig(InferenceMode inferenceMode, Integer num, Float f, Integer num2, Integer num3, int i, OnDeviceModelOption onDeviceModelOption, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(inferenceMode, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : f, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? null : num3, (i2 & 32) != 0 ? 1 : i, (i2 & 64) != 0 ? null : onDeviceModelOption, (i2 & 128) != 0 ? null : bool);
    }

    public final InferenceMode getMode() {
        return this.mode;
    }

    public final Integer getMaxOutputTokens() {
        return this.maxOutputTokens;
    }

    public final Float getTemperature() {
        return this.temperature;
    }

    public final Integer getTopK() {
        return this.topK;
    }

    public final Integer getSeed() {
        return this.seed;
    }

    public final int getCandidateCount() {
        return this.candidateCount;
    }

    public final OnDeviceModelOption getModelOption() {
        return this.modelOption;
    }

    public final Boolean getEnableThinking() {
        return this.enableThinking;
    }
}
