package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/example/data/model/SpeedMode;", "", "id", "", "labelFa", "labelEn", "subtitleFa", "subtitleEn", "modelId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabelFa", "getLabelEn", "getSubtitleFa", "getSubtitleEn", "getModelId", "FAST", "SMART", "DEEP", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public enum SpeedMode {
    FAST("FAST", "سریع", "Fast", "پاسخ فوری برای سؤالات روزمره", "Instant low-latency answers", "gemini-3.5-flash-lite"),
    SMART("SMART", "هوشمند", "Smart", "تعادل ایده\u200cآل بین سرعت و دقت", "Balanced speed and accuracy", "gemini-4-hydrogen"),
    DEEP("DEEP", "تفکر عمیق", "Deep Thinking", "استدلال چندمرحله\u200cای، کدنویسی و تحلیل", "Multi-step reasoning & coding", "gemini-4-hydrogen");

    private final String id;
    private final String labelEn;
    private final String labelFa;
    private final String modelId;
    private final String subtitleEn;
    private final String subtitleFa;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<SpeedMode> getEntries() {
        return $ENTRIES;
    }

    SpeedMode(String str, String str2, String str3, String str4, String str5, String str6) {
        this.id = str;
        this.labelFa = str2;
        this.labelEn = str3;
        this.subtitleFa = str4;
        this.subtitleEn = str5;
        this.modelId = str6;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabelFa() {
        return this.labelFa;
    }

    public final String getLabelEn() {
        return this.labelEn;
    }

    public final String getSubtitleFa() {
        return this.subtitleFa;
    }

    public final String getSubtitleEn() {
        return this.subtitleEn;
    }

    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: compiled from: RadinModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/example/data/model/SpeedMode$Companion;", "", "<init>", "()V", "fromId", "Lcom/example/data/model/SpeedMode;", "id", "", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SpeedMode fromId(String id) {
            SpeedMode next;
            Iterator<SpeedMode> it = SpeedMode.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.getId(), id));
            SpeedMode speedMode = next;
            return speedMode == null ? SpeedMode.SMART : speedMode;
        }
    }
}
