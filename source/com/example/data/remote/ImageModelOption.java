package com.example.data.remote;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GeminiEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/example/data/remote/ImageModelOption;", "", "modelId", "", "labelFa", "labelEn", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getModelId", "()Ljava/lang/String;", "getLabelFa", "getLabelEn", "NANO_BANANA", "PRO_IMAGE", "FLASH_LITE_IMAGE", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public enum ImageModelOption {
    NANO_BANANA("gemini-nano-banana-2.1", "Nano Banana 2.1 (پیشنهادی)", "Nano Banana 2.1 (Default)"),
    PRO_IMAGE("gemini-3-pro-image", "Nano Banana Pro (کیفیت استودیو)", "Nano Banana Pro (Studio)"),
    FLASH_LITE_IMAGE("gemini-3.1-flash-lite-image", "Flash Lite Image (سریع)", "Flash Lite Image (Fast)");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String labelEn;
    private final String labelFa;
    private final String modelId;

    public static EnumEntries<ImageModelOption> getEntries() {
        return $ENTRIES;
    }

    ImageModelOption(String str, String str2, String str3) {
        this.modelId = str;
        this.labelFa = str2;
        this.labelEn = str3;
    }

    public final String getLabelEn() {
        return this.labelEn;
    }

    public final String getLabelFa() {
        return this.labelFa;
    }

    public final String getModelId() {
        return this.modelId;
    }
}
