package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: RadinDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0014HÆ\u0003J\t\u0010@\u001a\u00020\u0016HÆ\u0003J\t\u0010A\u001a\u00020\u0016HÆ\u0003J½\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0016HÆ\u0001J\u0014\u0010C\u001a\u00020\u00142\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010E\u001a\u00020\fHÖ\u0081\u0004J\n\u0010F\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010,R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0017\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.Ê\u0001\f\bH\u0012\b\bI\u0012\u0004\b\b(JÊ\u0001\f\bK\u0012\b\bL\u0012\u0004\b\u0003\u0010\u0002¨\u0006G"}, d2 = {"Lcom/example/data/local/CustomPersonalityEntity;", "", "id", "", "userId", "name", "nameFa", "shortDesc", "category", "tone", "responseLength", "formality", "", "writingStyle", "systemPrompt", "languagePref", "colorHex", "secondaryColorHex", "iconKey", "isGlobalAdmin", "", "createdAt", "", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJ)V", "getId", "()Ljava/lang/String;", "Landroidx/room/PrimaryKey;", "getUserId", "getName", "getNameFa", "getShortDesc", "getCategory", "getTone", "getResponseLength", "getFormality", "()I", "getWritingStyle", "getSystemPrompt", "getLanguagePref", "getColorHex", "getSecondaryColorHex", "getIconKey", "()Z", "getCreatedAt", "()J", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", "app", "Landroidx/room/Entity;", "tableName", "custom_personalities", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class CustomPersonalityEntity {
    public static final int $stable = 0;
    private final String category;
    private final String colorHex;
    private final long createdAt;
    private final int formality;
    private final String iconKey;
    private final String id;
    private final boolean isGlobalAdmin;
    private final String languagePref;
    private final String name;
    private final String nameFa;
    private final String responseLength;
    private final String secondaryColorHex;
    private final String shortDesc;
    private final String systemPrompt;
    private final String tone;
    private final long updatedAt;
    private final String userId;
    private final String writingStyle;

    public static /* synthetic */ CustomPersonalityEntity copy$default(CustomPersonalityEntity customPersonalityEntity, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10, String str11, String str12, String str13, String str14, boolean z, long j, long j2, int i2, Object obj) {
        long j3;
        long j4;
        String str15 = (i2 & 1) != 0 ? customPersonalityEntity.id : str;
        String str16 = (i2 & 2) != 0 ? customPersonalityEntity.userId : str2;
        String str17 = (i2 & 4) != 0 ? customPersonalityEntity.name : str3;
        String str18 = (i2 & 8) != 0 ? customPersonalityEntity.nameFa : str4;
        String str19 = (i2 & 16) != 0 ? customPersonalityEntity.shortDesc : str5;
        String str20 = (i2 & 32) != 0 ? customPersonalityEntity.category : str6;
        String str21 = (i2 & 64) != 0 ? customPersonalityEntity.tone : str7;
        String str22 = (i2 & 128) != 0 ? customPersonalityEntity.responseLength : str8;
        int i3 = (i2 & 256) != 0 ? customPersonalityEntity.formality : i;
        String str23 = (i2 & 512) != 0 ? customPersonalityEntity.writingStyle : str9;
        String str24 = (i2 & 1024) != 0 ? customPersonalityEntity.systemPrompt : str10;
        String str25 = (i2 & 2048) != 0 ? customPersonalityEntity.languagePref : str11;
        String str26 = (i2 & 4096) != 0 ? customPersonalityEntity.colorHex : str12;
        String str27 = (i2 & 8192) != 0 ? customPersonalityEntity.secondaryColorHex : str13;
        String str28 = str15;
        String str29 = (i2 & 16384) != 0 ? customPersonalityEntity.iconKey : str14;
        boolean z2 = (i2 & 32768) != 0 ? customPersonalityEntity.isGlobalAdmin : z;
        String str30 = str29;
        long j5 = (i2 & 65536) != 0 ? customPersonalityEntity.createdAt : j;
        if ((i2 & 131072) != 0) {
            j4 = j5;
            j3 = customPersonalityEntity.updatedAt;
        } else {
            j3 = j2;
            j4 = j5;
        }
        return customPersonalityEntity.copy(str28, str16, str17, str18, str19, str20, str21, str22, i3, str23, str24, str25, str26, str27, str30, z2, j4, j3);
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
    public final boolean getIsGlobalAdmin() {
        return this.isGlobalAdmin;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNameFa() {
        return this.nameFa;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShortDesc() {
        return this.shortDesc;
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

    public final CustomPersonalityEntity copy(String id, String userId, String name, String nameFa, String shortDesc, String category, String tone, String responseLength, int formality, String writingStyle, String systemPrompt, String languagePref, String colorHex, String secondaryColorHex, String iconKey, boolean isGlobalAdmin, long createdAt, long updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameFa, "nameFa");
        Intrinsics.checkNotNullParameter(shortDesc, "shortDesc");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tone, "tone");
        Intrinsics.checkNotNullParameter(responseLength, "responseLength");
        Intrinsics.checkNotNullParameter(writingStyle, "writingStyle");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(languagePref, "languagePref");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        Intrinsics.checkNotNullParameter(secondaryColorHex, "secondaryColorHex");
        Intrinsics.checkNotNullParameter(iconKey, "iconKey");
        return new CustomPersonalityEntity(id, userId, name, nameFa, shortDesc, category, tone, responseLength, formality, writingStyle, systemPrompt, languagePref, colorHex, secondaryColorHex, iconKey, isGlobalAdmin, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomPersonalityEntity)) {
            return false;
        }
        CustomPersonalityEntity customPersonalityEntity = (CustomPersonalityEntity) other;
        return Intrinsics.areEqual(this.id, customPersonalityEntity.id) && Intrinsics.areEqual(this.userId, customPersonalityEntity.userId) && Intrinsics.areEqual(this.name, customPersonalityEntity.name) && Intrinsics.areEqual(this.nameFa, customPersonalityEntity.nameFa) && Intrinsics.areEqual(this.shortDesc, customPersonalityEntity.shortDesc) && Intrinsics.areEqual(this.category, customPersonalityEntity.category) && Intrinsics.areEqual(this.tone, customPersonalityEntity.tone) && Intrinsics.areEqual(this.responseLength, customPersonalityEntity.responseLength) && this.formality == customPersonalityEntity.formality && Intrinsics.areEqual(this.writingStyle, customPersonalityEntity.writingStyle) && Intrinsics.areEqual(this.systemPrompt, customPersonalityEntity.systemPrompt) && Intrinsics.areEqual(this.languagePref, customPersonalityEntity.languagePref) && Intrinsics.areEqual(this.colorHex, customPersonalityEntity.colorHex) && Intrinsics.areEqual(this.secondaryColorHex, customPersonalityEntity.secondaryColorHex) && Intrinsics.areEqual(this.iconKey, customPersonalityEntity.iconKey) && this.isGlobalAdmin == customPersonalityEntity.isGlobalAdmin && this.createdAt == customPersonalityEntity.createdAt && this.updatedAt == customPersonalityEntity.updatedAt;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.name.hashCode()) * 31) + this.nameFa.hashCode()) * 31) + this.shortDesc.hashCode()) * 31) + this.category.hashCode()) * 31) + this.tone.hashCode()) * 31) + this.responseLength.hashCode()) * 31) + Integer.hashCode(this.formality)) * 31) + this.writingStyle.hashCode()) * 31) + this.systemPrompt.hashCode()) * 31) + this.languagePref.hashCode()) * 31) + this.colorHex.hashCode()) * 31) + this.secondaryColorHex.hashCode()) * 31) + this.iconKey.hashCode()) * 31) + Boolean.hashCode(this.isGlobalAdmin)) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.updatedAt);
    }

    public String toString() {
        return "CustomPersonalityEntity(id=" + this.id + ", userId=" + this.userId + ", name=" + this.name + ", nameFa=" + this.nameFa + ", shortDesc=" + this.shortDesc + ", category=" + this.category + ", tone=" + this.tone + ", responseLength=" + this.responseLength + ", formality=" + this.formality + ", writingStyle=" + this.writingStyle + ", systemPrompt=" + this.systemPrompt + ", languagePref=" + this.languagePref + ", colorHex=" + this.colorHex + ", secondaryColorHex=" + this.secondaryColorHex + ", iconKey=" + this.iconKey + ", isGlobalAdmin=" + this.isGlobalAdmin + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public CustomPersonalityEntity(String id, String userId, String name, String nameFa, String shortDesc, String category, String tone, String responseLength, int i, String writingStyle, String systemPrompt, String languagePref, String colorHex, String secondaryColorHex, String iconKey, boolean z, long j, long j2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameFa, "nameFa");
        Intrinsics.checkNotNullParameter(shortDesc, "shortDesc");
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
        this.userId = userId;
        this.name = name;
        this.nameFa = nameFa;
        this.shortDesc = shortDesc;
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
        this.isGlobalAdmin = z;
        this.createdAt = j;
        this.updatedAt = j2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameFa() {
        return this.nameFa;
    }

    public final String getShortDesc() {
        return this.shortDesc;
    }

    public /* synthetic */ CustomPersonalityEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10, String str11, String str12, String str13, String str14, boolean z, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i2 & 32) != 0 ? "CUSTOM" : str6, (i2 & 64) != 0 ? "friendly" : str7, (i2 & 128) != 0 ? "balanced" : str8, (i2 & 256) != 0 ? 3 : i, (i2 & 512) != 0 ? "structured" : str9, str10, (i2 & 2048) != 0 ? DebugKt.DEBUG_PROPERTY_VALUE_AUTO : str11, (i2 & 4096) != 0 ? "#00D4FF" : str12, (i2 & 8192) != 0 ? "#1E6FFF" : str13, (i2 & 16384) != 0 ? "sparkles" : str14, (32768 & i2) != 0 ? false : z, (65536 & i2) != 0 ? System.currentTimeMillis() : j, (i2 & 131072) != 0 ? System.currentTimeMillis() : j2);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getTone() {
        return this.tone;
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

    public final boolean isGlobalAdmin() {
        return this.isGlobalAdmin;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }
}
