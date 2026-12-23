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
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/example/data/model/LibraryItemType;", "", "id", "", "labelFa", "labelEn", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabelFa", "getLabelEn", "IMAGE", "VIDEO_PLAN", "MUSIC_PLAN", "AUDIO", "FILE", "ENHANCED", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public enum LibraryItemType {
    IMAGE("IMAGE", "تصویر", "Image"),
    VIDEO_PLAN("VIDEO_PLAN", "سناریو ویدئو", "Video Plan"),
    MUSIC_PLAN("MUSIC_PLAN", "طرح موسیقی", "Music Plan"),
    AUDIO("AUDIO", "صدا", "Audio"),
    FILE("FILE", "فایل", "File"),
    ENHANCED("ENHANCED", "تصویر ارتقایافته", "Enhanced");

    private final String id;
    private final String labelEn;
    private final String labelFa;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<LibraryItemType> getEntries() {
        return $ENTRIES;
    }

    LibraryItemType(String str, String str2, String str3) {
        this.id = str;
        this.labelFa = str2;
        this.labelEn = str3;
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

    /* JADX INFO: compiled from: RadinModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/example/data/model/LibraryItemType$Companion;", "", "<init>", "()V", "fromId", "Lcom/example/data/model/LibraryItemType;", "id", "", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LibraryItemType fromId(String id) {
            LibraryItemType next;
            Iterator<LibraryItemType> it = LibraryItemType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.getId(), id));
            LibraryItemType libraryItemType = next;
            return libraryItemType == null ? LibraryItemType.IMAGE : libraryItemType;
        }
    }
}
