package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: RadinPersonalities.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010*\u001a\u00020\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0014HÆ\u0003J\t\u0010;\u001a\u00020\u0014HÆ\u0003J³\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001J\u0014\u0010=\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010?\u001a\u00020\fHÖ\u0081\u0004J\n\u0010@\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010)R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010)Ê\u0001\f\bB\u0012\b\bC\u0012\u0004\b\u0003\u0010\u0002¨\u0006A"}, d2 = {"Lcom/example/data/model/RadinPersonality;", "", "id", "", "name", "nameFa", "shortDescFa", "shortDescEn", "category", "tone", "responseLength", "formality", "", "writingStyle", "systemPrompt", "languagePref", "colorHex", "secondaryColorHex", "iconKey", "isCustom", "", "isGlobalAdmin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getId", "()Ljava/lang/String;", "getName", "getNameFa", "getShortDescFa", "getShortDescEn", "getCategory", "getTone", "getResponseLength", "getFormality", "()I", "getWritingStyle", "getSystemPrompt", "getLanguagePref", "getColorHex", "getSecondaryColorHex", "getIconKey", "()Z", "buildBehaviorBlock", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class RadinPersonality {
    public static final int $stable = 0;
    private final String category;
    private final String colorHex;
    private final int formality;
    private final String iconKey;
    private final String id;
    private final boolean isCustom;
    private final boolean isGlobalAdmin;
    private final String languagePref;
    private final String name;
    private final String nameFa;
    private final String responseLength;
    private final String secondaryColorHex;
    private final String shortDescEn;
    private final String shortDescFa;
    private final String systemPrompt;
    private final String tone;
    private final String writingStyle;

    public static /* synthetic */ RadinPersonality copy$default(RadinPersonality radinPersonality, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10, String str11, String str12, String str13, String str14, boolean z, boolean z2, int i2, Object obj) {
        boolean z3;
        boolean z4;
        String str15 = (i2 & 1) != 0 ? radinPersonality.id : str;
        String str16 = (i2 & 2) != 0 ? radinPersonality.name : str2;
        String str17 = (i2 & 4) != 0 ? radinPersonality.nameFa : str3;
        String str18 = (i2 & 8) != 0 ? radinPersonality.shortDescFa : str4;
        String str19 = (i2 & 16) != 0 ? radinPersonality.shortDescEn : str5;
        String str20 = (i2 & 32) != 0 ? radinPersonality.category : str6;
        String str21 = (i2 & 64) != 0 ? radinPersonality.tone : str7;
        String str22 = (i2 & 128) != 0 ? radinPersonality.responseLength : str8;
        int i3 = (i2 & 256) != 0 ? radinPersonality.formality : i;
        String str23 = (i2 & 512) != 0 ? radinPersonality.writingStyle : str9;
        String str24 = (i2 & 1024) != 0 ? radinPersonality.systemPrompt : str10;
        String str25 = (i2 & 2048) != 0 ? radinPersonality.languagePref : str11;
        String str26 = (i2 & 4096) != 0 ? radinPersonality.colorHex : str12;
        String str27 = (i2 & 8192) != 0 ? radinPersonality.secondaryColorHex : str13;
        String str28 = str15;
        String str29 = (i2 & 16384) != 0 ? radinPersonality.iconKey : str14;
        boolean z5 = (i2 & 32768) != 0 ? radinPersonality.isCustom : z;
        if ((i2 & 65536) != 0) {
            z4 = z5;
            z3 = radinPersonality.isGlobalAdmin;
        } else {
            z3 = z2;
            z4 = z5;
        }
        return radinPersonality.copy(str28, str16, str17, str18, str19, str20, str21, str22, i3, str23, str24, str25, str26, str27, str29, z4, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getWritingStyle() {
        return this.writingStyle;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSystemPrompt() {
        return this.systemPrompt;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLanguagePref() {
        return this.languagePref;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getColorHex() {
        return this.colorHex;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSecondaryColorHex() {
        return this.secondaryColorHex;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getIconKey() {
        return this.iconKey;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsCustom() {
        return this.isCustom;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsGlobalAdmin() {
        return this.isGlobalAdmin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNameFa() {
        return this.nameFa;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShortDescFa() {
        return this.shortDescFa;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShortDescEn() {
        return this.shortDescEn;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTone() {
        return this.tone;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getResponseLength() {
        return this.responseLength;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getFormality() {
        return this.formality;
    }

    public final RadinPersonality copy(String id, String name, String nameFa, String shortDescFa, String shortDescEn, String category, String tone, String responseLength, int formality, String writingStyle, String systemPrompt, String languagePref, String colorHex, String secondaryColorHex, String iconKey, boolean isCustom, boolean isGlobalAdmin) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameFa, "nameFa");
        Intrinsics.checkNotNullParameter(shortDescFa, "shortDescFa");
        Intrinsics.checkNotNullParameter(shortDescEn, "shortDescEn");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tone, "tone");
        Intrinsics.checkNotNullParameter(responseLength, "responseLength");
        Intrinsics.checkNotNullParameter(writingStyle, "writingStyle");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(languagePref, "languagePref");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        Intrinsics.checkNotNullParameter(secondaryColorHex, "secondaryColorHex");
        Intrinsics.checkNotNullParameter(iconKey, "iconKey");
        return new RadinPersonality(id, name, nameFa, shortDescFa, shortDescEn, category, tone, responseLength, formality, writingStyle, systemPrompt, languagePref, colorHex, secondaryColorHex, iconKey, isCustom, isGlobalAdmin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadinPersonality)) {
            return false;
        }
        RadinPersonality radinPersonality = (RadinPersonality) other;
        return Intrinsics.areEqual(this.id, radinPersonality.id) && Intrinsics.areEqual(this.name, radinPersonality.name) && Intrinsics.areEqual(this.nameFa, radinPersonality.nameFa) && Intrinsics.areEqual(this.shortDescFa, radinPersonality.shortDescFa) && Intrinsics.areEqual(this.shortDescEn, radinPersonality.shortDescEn) && Intrinsics.areEqual(this.category, radinPersonality.category) && Intrinsics.areEqual(this.tone, radinPersonality.tone) && Intrinsics.areEqual(this.responseLength, radinPersonality.responseLength) && this.formality == radinPersonality.formality && Intrinsics.areEqual(this.writingStyle, radinPersonality.writingStyle) && Intrinsics.areEqual(this.systemPrompt, radinPersonality.systemPrompt) && Intrinsics.areEqual(this.languagePref, radinPersonality.languagePref) && Intrinsics.areEqual(this.colorHex, radinPersonality.colorHex) && Intrinsics.areEqual(this.secondaryColorHex, radinPersonality.secondaryColorHex) && Intrinsics.areEqual(this.iconKey, radinPersonality.iconKey) && this.isCustom == radinPersonality.isCustom && this.isGlobalAdmin == radinPersonality.isGlobalAdmin;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.nameFa.hashCode()) * 31) + this.shortDescFa.hashCode()) * 31) + this.shortDescEn.hashCode()) * 31) + this.category.hashCode()) * 31) + this.tone.hashCode()) * 31) + this.responseLength.hashCode()) * 31) + Integer.hashCode(this.formality)) * 31) + this.writingStyle.hashCode()) * 31) + this.systemPrompt.hashCode()) * 31) + this.languagePref.hashCode()) * 31) + this.colorHex.hashCode()) * 31) + this.secondaryColorHex.hashCode()) * 31) + this.iconKey.hashCode()) * 31) + Boolean.hashCode(this.isCustom)) * 31) + Boolean.hashCode(this.isGlobalAdmin);
    }

    public String toString() {
        return "RadinPersonality(id=" + this.id + ", name=" + this.name + ", nameFa=" + this.nameFa + ", shortDescFa=" + this.shortDescFa + ", shortDescEn=" + this.shortDescEn + ", category=" + this.category + ", tone=" + this.tone + ", responseLength=" + this.responseLength + ", formality=" + this.formality + ", writingStyle=" + this.writingStyle + ", systemPrompt=" + this.systemPrompt + ", languagePref=" + this.languagePref + ", colorHex=" + this.colorHex + ", secondaryColorHex=" + this.secondaryColorHex + ", iconKey=" + this.iconKey + ", isCustom=" + this.isCustom + ", isGlobalAdmin=" + this.isGlobalAdmin + ")";
    }

    public RadinPersonality(String id, String name, String nameFa, String shortDescFa, String shortDescEn, String category, String tone, String responseLength, int i, String writingStyle, String systemPrompt, String languagePref, String colorHex, String secondaryColorHex, String iconKey, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameFa, "nameFa");
        Intrinsics.checkNotNullParameter(shortDescFa, "shortDescFa");
        Intrinsics.checkNotNullParameter(shortDescEn, "shortDescEn");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tone, "tone");
        Intrinsics.checkNotNullParameter(responseLength, "responseLength");
        Intrinsics.checkNotNullParameter(writingStyle, "writingStyle");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(languagePref, "languagePref");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        Intrinsics.checkNotNullParameter(secondaryColorHex, "secondaryColorHex");
        Intrinsics.checkNotNullParameter(iconKey, "iconKey");
        this.id = id;
        this.name = name;
        this.nameFa = nameFa;
        this.shortDescFa = shortDescFa;
        this.shortDescEn = shortDescEn;
        this.category = category;
        this.tone = tone;
        this.responseLength = responseLength;
        this.formality = i;
        this.writingStyle = writingStyle;
        this.systemPrompt = systemPrompt;
        this.languagePref = languagePref;
        this.colorHex = colorHex;
        this.secondaryColorHex = secondaryColorHex;
        this.iconKey = iconKey;
        this.isCustom = z;
        this.isGlobalAdmin = z2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameFa() {
        return this.nameFa;
    }

    public final String getShortDescFa() {
        return this.shortDescFa;
    }

    public final String getShortDescEn() {
        return this.shortDescEn;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getTone() {
        return this.tone;
    }

    public /* synthetic */ RadinPersonality(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10, String str11, String str12, String str13, String str14, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, (i2 & 128) != 0 ? "balanced" : str8, (i2 & 256) != 0 ? 3 : i, (i2 & 512) != 0 ? "structured" : str9, str10, (i2 & 2048) != 0 ? DebugKt.DEBUG_PROPERTY_VALUE_AUTO : str11, str12, str13, str14, (32768 & i2) != 0 ? false : z, (i2 & 65536) != 0 ? false : z2);
    }

    public final String getResponseLength() {
        return this.responseLength;
    }

    public final int getFormality() {
        return this.formality;
    }

    public final String getWritingStyle() {
        return this.writingStyle;
    }

    public final String getSystemPrompt() {
        return this.systemPrompt;
    }

    public final String getLanguagePref() {
        return this.languagePref;
    }

    public final String getColorHex() {
        return this.colorHex;
    }

    public final String getSecondaryColorHex() {
        return this.secondaryColorHex;
    }

    public final String getIconKey() {
        return this.iconKey;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final boolean isGlobalAdmin() {
        return this.isGlobalAdmin;
    }

    public final String buildBehaviorBlock() {
        Object next;
        String str;
        Iterator<T> it = RadinPersonalitiesKt.getRADIN_TONE_OPTIONS().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ToneOption) next).getId(), this.tone));
        ToneOption toneOption = (ToneOption) next;
        String str2 = this.languagePref;
        if (Intrinsics.areEqual(str2, "fa")) {
            str = "Respond primarily in Persian (Farsi) unless the user asks for another language.";
        } else {
            str = Intrinsics.areEqual(str2, "en") ? "Respond primarily in English unless the user asks for another language." : "Match the user's message language naturally.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Active Personality Persona: " + this.name + " (" + this.nameFa + ").\n");
        sb.append("Persona Identity & Behavioral Directive:\n" + this.systemPrompt + "\n");
        if (toneOption != null) {
            sb.append("Tone Style (" + toneOption.getLabelEn() + "): " + toneOption.getInstruction() + "\n");
        }
        sb.append("Formality Level: " + this.formality + "/5. Response Length Target: " + this.responseLength + ". Writing Style: " + this.writingStyle + ".\n");
        sb.append(str.concat("\n"));
        sb.append("Never break character into a generic disclaimer tone unless required for accuracy or safety.");
        return sb.toString();
    }
}
