package com.example.data.remote;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.AspectRatio;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeminiEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, d2 = {"Lcom/example/data/remote/ImageAspectOption;", "", "id", "", "label", "sdkRatio", "Lcom/google/firebase/ai/type/AspectRatio;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/google/firebase/ai/type/AspectRatio;)V", "getId", "()Ljava/lang/String;", "getLabel", "getSdkRatio", "()Lcom/google/firebase/ai/type/AspectRatio;", "SQUARE", "PORTRAIT_2_3", "LANDSCAPE_3_2", "PORTRAIT_3_4", "LANDSCAPE_4_3", "PORTRAIT_9_16", "LANDSCAPE_16_9", "LANDSCAPE_21_9", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public enum ImageAspectOption {
    SQUARE("1:1", "1:1", AspectRatio.SQUARE_1x1),
    PORTRAIT_2_3("2:3", "2:3", AspectRatio.PORTRAIT_2x3),
    LANDSCAPE_3_2("3:2", "3:2", AspectRatio.LANDSCAPE_3x2),
    PORTRAIT_3_4("3:4", "3:4", AspectRatio.PORTRAIT_3x4),
    LANDSCAPE_4_3("4:3", "4:3", AspectRatio.LANDSCAPE_4x3),
    PORTRAIT_9_16("9:16", "9:16", AspectRatio.PORTRAIT_9x16),
    LANDSCAPE_16_9("16:9", "16:9", AspectRatio.LANDSCAPE_16x9),
    LANDSCAPE_21_9("21:9", "21:9", AspectRatio.LANDSCAPE_21x9);

    private final String id;
    private final String label;
    private final AspectRatio sdkRatio;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ImageAspectOption> getEntries() {
        return $ENTRIES;
    }

    ImageAspectOption(String str, String str2, AspectRatio aspectRatio) {
        this.id = str;
        this.label = str2;
        this.sdkRatio = aspectRatio;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final AspectRatio getSdkRatio() {
        return this.sdkRatio;
    }

    /* JADX INFO: compiled from: GeminiEngine.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/example/data/remote/ImageAspectOption$Companion;", "", "<init>", "()V", "fromId", "Lcom/example/data/remote/ImageAspectOption;", "id", "", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ImageAspectOption fromId(String id) {
            ImageAspectOption next;
            Intrinsics.checkNotNullParameter(id, "id");
            Iterator<ImageAspectOption> it = ImageAspectOption.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.getId(), id));
            ImageAspectOption imageAspectOption = next;
            return imageAspectOption == null ? ImageAspectOption.SQUARE : imageAspectOption;
        }
    }
}
