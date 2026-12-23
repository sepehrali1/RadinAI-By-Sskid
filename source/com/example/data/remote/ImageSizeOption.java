package com.example.data.remote;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.ImageSize;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: GeminiEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/example/data/remote/ImageSizeOption;", "", "id", "", "label", "sdkSize", "Lcom/google/firebase/ai/type/ImageSize;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/google/firebase/ai/type/ImageSize;)V", "getId", "()Ljava/lang/String;", "getLabel", "getSdkSize", "()Lcom/google/firebase/ai/type/ImageSize;", "SIZE_1K", "SIZE_2K", "SIZE_4K", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public enum ImageSizeOption {
    SIZE_1K("1K", "1K", ImageSize.SIZE_1K),
    SIZE_2K("2K", "2K", ImageSize.SIZE_2K),
    SIZE_4K("4K", "4K", ImageSize.SIZE_4K);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;
    private final String label;
    private final ImageSize sdkSize;

    public static EnumEntries<ImageSizeOption> getEntries() {
        return $ENTRIES;
    }

    ImageSizeOption(String str, String str2, ImageSize imageSize) {
        this.id = str;
        this.label = str2;
        this.sdkSize = imageSize;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ImageSize getSdkSize() {
        return this.sdkSize;
    }
}
