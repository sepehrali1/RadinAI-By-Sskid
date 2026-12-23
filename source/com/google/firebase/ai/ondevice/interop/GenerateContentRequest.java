package com.google.firebase.ai.ondevice.interop;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenerateContentRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/GenerateContentRequest;", "", ContentType.Text.TYPE, "Lcom/google/firebase/ai/ondevice/interop/TextPart;", ContentType.Image.TYPE, "Lcom/google/firebase/ai/ondevice/interop/ImagePart;", "temperature", "", "topK", "", "seed", "candidateCount", "maxOutputTokens", "systemInstruction", "enableThinking", "", "<init>", "(Lcom/google/firebase/ai/ondevice/interop/TextPart;Lcom/google/firebase/ai/ondevice/interop/ImagePart;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/google/firebase/ai/ondevice/interop/TextPart;Ljava/lang/Boolean;)V", "getText", "()Lcom/google/firebase/ai/ondevice/interop/TextPart;", "getImage", "()Lcom/google/firebase/ai/ondevice/interop/ImagePart;", "getTemperature", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTopK", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSeed", "getCandidateCount", "getMaxOutputTokens", "getSystemInstruction", "getEnableThinking", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GenerateContentRequest {
    private final Integer candidateCount;
    private final Boolean enableThinking;
    private final ImagePart image;
    private final Integer maxOutputTokens;
    private final Integer seed;
    private final TextPart systemInstruction;
    private final Float temperature;
    private final TextPart text;
    private final Integer topK;

    public GenerateContentRequest(TextPart text, ImagePart imagePart, Float f, Integer num, Integer num2, Integer num3, Integer num4, TextPart textPart, Boolean bool) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.image = imagePart;
        this.temperature = f;
        this.topK = num;
        this.seed = num2;
        this.candidateCount = num3;
        this.maxOutputTokens = num4;
        this.systemInstruction = textPart;
        this.enableThinking = bool;
    }

    public /* synthetic */ GenerateContentRequest(TextPart textPart, ImagePart imagePart, Float f, Integer num, Integer num2, Integer num3, Integer num4, TextPart textPart2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textPart, (i & 2) != 0 ? null : imagePart, (i & 4) != 0 ? null : f, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? null : textPart2, (i & 256) != 0 ? null : bool);
    }

    public final TextPart getText() {
        return this.text;
    }

    public final ImagePart getImage() {
        return this.image;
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

    public final Integer getCandidateCount() {
        return this.candidateCount;
    }

    public final Integer getMaxOutputTokens() {
        return this.maxOutputTokens;
    }

    public final TextPart getSystemInstruction() {
        return this.systemInstruction;
    }

    public final Boolean getEnableThinking() {
        return this.enableThinking;
    }
}
