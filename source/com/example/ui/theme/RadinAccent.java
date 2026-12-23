package com.example.ui.theme;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Color.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bBA\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\t\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\n\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001c"}, d2 = {"Lcom/example/ui/theme/RadinAccent;", "", "id", "", "labelFa", "labelEn", "primaryDark", "Landroidx/compose/ui/graphics/Color;", "secondaryDark", "primaryLight", "secondaryLight", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJJ)V", "getId", "()Ljava/lang/String;", "getLabelFa", "getLabelEn", "getPrimaryDark-0d7_KjU", "()J", "J", "getSecondaryDark-0d7_KjU", "getPrimaryLight-0d7_KjU", "getSecondaryLight-0d7_KjU", "NEON_BLUE", "CYBER_PURPLE", "EMERALD", "CRIMSON", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public enum RadinAccent {
    NEON_BLUE("neon_blue", "آبی نئونی", "Neon Blue", androidx.compose.ui.graphics.ColorKt.Color(4278244607L), androidx.compose.ui.graphics.ColorKt.Color(4280184831L), androidx.compose.ui.graphics.ColorKt.Color(4279921663L), androidx.compose.ui.graphics.ColorKt.Color(4278229452L)),
    CYBER_PURPLE("purple", "بنفش", "Cyber Purple", androidx.compose.ui.graphics.ColorKt.Color(4289956095L), androidx.compose.ui.graphics.ColorKt.Color(4286336511L), androidx.compose.ui.graphics.ColorKt.Color(4285343961L), androidx.compose.ui.graphics.ColorKt.Color(4287837162L)),
    EMERALD("green", "سبز", "Emerald", androidx.compose.ui.graphics.ColorKt.Color(4281132699L), androidx.compose.ui.graphics.ColorKt.Color(4278237308L), androidx.compose.ui.graphics.ColorKt.Color(4278556265L), androidx.compose.ui.graphics.ColorKt.Color(4279286145L)),
    CRIMSON("red", "قرمز", "Crimson", androidx.compose.ui.graphics.ColorKt.Color(4294925436L), androidx.compose.ui.graphics.ColorKt.Color(4292943176L), androidx.compose.ui.graphics.ColorKt.Color(4292617766L), androidx.compose.ui.graphics.ColorKt.Color(4294197086L));

    private final String id;
    private final String labelEn;
    private final String labelFa;
    private final long primaryDark;
    private final long primaryLight;
    private final long secondaryDark;
    private final long secondaryLight;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<RadinAccent> getEntries() {
        return $ENTRIES;
    }

    RadinAccent(String str, String str2, String str3, long j, long j2, long j3, long j4) {
        this.id = str;
        this.labelFa = str2;
        this.labelEn = str3;
        this.primaryDark = j;
        this.secondaryDark = j2;
        this.primaryLight = j3;
        this.secondaryLight = j4;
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

    /* JADX INFO: renamed from: getPrimaryDark-0d7_KjU, reason: not valid java name and from getter */
    public final long getPrimaryDark() {
        return this.primaryDark;
    }

    /* JADX INFO: renamed from: getSecondaryDark-0d7_KjU, reason: not valid java name and from getter */
    public final long getSecondaryDark() {
        return this.secondaryDark;
    }

    /* JADX INFO: renamed from: getPrimaryLight-0d7_KjU, reason: not valid java name and from getter */
    public final long getPrimaryLight() {
        return this.primaryLight;
    }

    /* JADX INFO: renamed from: getSecondaryLight-0d7_KjU, reason: not valid java name and from getter */
    public final long getSecondaryLight() {
        return this.secondaryLight;
    }

    /* JADX INFO: compiled from: Color.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/example/ui/theme/RadinAccent$Companion;", "", "<init>", "()V", "fromId", "Lcom/example/ui/theme/RadinAccent;", "id", "", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RadinAccent fromId(String id) {
            RadinAccent next;
            Iterator<RadinAccent> it = RadinAccent.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.getId(), id));
            RadinAccent radinAccent = next;
            return radinAccent == null ? RadinAccent.NEON_BLUE : radinAccent;
        }
    }
}
