package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RadinPersonalities.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/example/data/model/PersonalityCategory;", "", "id", "", "labelFa", "labelEn", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabelFa", "getLabelEn", "ALL", "CORE", "TECH", "CREATIVE", "BUSINESS", "SCIENCE", "LIFESTYLE", "CUSTOM", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public enum PersonalityCategory {
    ALL("ALL", "همه", "All"),
    CORE("CORE", "اصلی", "Core"),
    TECH("TECH", "فناوری و کد", "Tech"),
    CREATIVE("CREATIVE", "خلاقیت و هنر", "Creative"),
    BUSINESS("BUSINESS", "کسب\u200cوکار", "Business"),
    SCIENCE("SCIENCE", "علم و دانش", "Science"),
    LIFESTYLE("LIFESTYLE", "مهارت و زندگی", "Life"),
    CUSTOM("CUSTOM", "سفارشی", "Custom");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;
    private final String labelEn;
    private final String labelFa;

    public static EnumEntries<PersonalityCategory> getEntries() {
        return $ENTRIES;
    }

    PersonalityCategory(String str, String str2, String str3) {
        this.id = str;
        this.labelFa = str2;
        this.labelEn = str3;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabelEn() {
        return this.labelEn;
    }

    public final String getLabelFa() {
        return this.labelFa;
    }
}
