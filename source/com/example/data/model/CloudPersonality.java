package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;
import com.google.firebase.firestore.IgnoreExtraProperties;
import com.google.firebase.firestore.ServerTimestamp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: RadinModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0014HÆ\u0003J»\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0001J\u0014\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010C\u001a\u00020DHÖ\u0081\u0004J\n\u0010E\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004\u0092\u0002\u0002\b,¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004\u0092\u0002\u0002\b,¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+Ê\u0001\u0002\bGÊ\u0001\u0002\bHÊ\u0001\f\bI\u0012\b\bJ\u0012\u0004\b\u0003\u0010\u0000¨\u0006F"}, d2 = {"Lcom/example/data/model/CloudPersonality;", "", "id", "", "userId", "name", "nameFa", "shortDesc", "category", "tone", "responseLength", "formality", "", "writingStyle", "systemPrompt", "languagePref", "colorHex", "secondaryColorHex", "iconKey", "createdAt", "Lcom/google/firebase/Timestamp;", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/Timestamp;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/DocumentId;", "getUserId", "getName", "getNameFa", "getShortDesc", "getCategory", "getTone", "getResponseLength", "getFormality", "()J", "getWritingStyle", "getSystemPrompt", "getLanguagePref", "getColorHex", "getSecondaryColorHex", "getIconKey", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "Lcom/google/firebase/firestore/ServerTimestamp;", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/annotation/Keep;", "Lcom/google/firebase/firestore/IgnoreExtraProperties;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@IgnoreExtraProperties
public final /* data */ class CloudPersonality {
    public static final int $stable = 8;
    private final String category;
    private final String colorHex;

    @ServerTimestamp
    private final Timestamp createdAt;
    private final long formality;
    private final String iconKey;

    @DocumentId
    private final String id;
    private final String languagePref;
    private final String name;
    private final String nameFa;
    private final String responseLength;
    private final String secondaryColorHex;
    private final String shortDesc;
    private final String systemPrompt;
    private final String tone;

    @ServerTimestamp
    private final Timestamp updatedAt;
    private final String userId;
    private final String writingStyle;

    public CloudPersonality() {
        this(null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, 131071, null);
    }

    public static /* synthetic */ CloudPersonality copy$default(CloudPersonality cloudPersonality, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, String str9, String str10, String str11, String str12, String str13, String str14, Timestamp timestamp, Timestamp timestamp2, int i, Object obj) {
        Timestamp timestamp3;
        Timestamp timestamp4;
        String str15 = (i & 1) != 0 ? cloudPersonality.id : str;
        String str16 = (i & 2) != 0 ? cloudPersonality.userId : str2;
        String str17 = (i & 4) != 0 ? cloudPersonality.name : str3;
        String str18 = (i & 8) != 0 ? cloudPersonality.nameFa : str4;
        String str19 = (i & 16) != 0 ? cloudPersonality.shortDesc : str5;
        String str20 = (i & 32) != 0 ? cloudPersonality.category : str6;
        String str21 = (i & 64) != 0 ? cloudPersonality.tone : str7;
        String str22 = (i & 128) != 0 ? cloudPersonality.responseLength : str8;
        long j2 = (i & 256) != 0 ? cloudPersonality.formality : j;
        String str23 = (i & 512) != 0 ? cloudPersonality.writingStyle : str9;
        String str24 = (i & 1024) != 0 ? cloudPersonality.systemPrompt : str10;
        String str25 = (i & 2048) != 0 ? cloudPersonality.languagePref : str11;
        String str26 = (i & 4096) != 0 ? cloudPersonality.colorHex : str12;
        String str27 = str15;
        String str28 = (i & 8192) != 0 ? cloudPersonality.secondaryColorHex : str13;
        String str29 = (i & 16384) != 0 ? cloudPersonality.iconKey : str14;
        Timestamp timestamp5 = (i & 32768) != 0 ? cloudPersonality.createdAt : timestamp;
        if ((i & 65536) != 0) {
            timestamp4 = timestamp5;
            timestamp3 = cloudPersonality.updatedAt;
        } else {
            timestamp3 = timestamp2;
            timestamp4 = timestamp5;
        }
        return cloudPersonality.copy(str27, str16, str17, str18, str19, str20, str21, str22, j2, str23, str24, str25, str26, str28, str29, timestamp4, timestamp3);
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
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Timestamp getUpdatedAt() {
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
    public final long getFormality() {
        return this.formality;
    }

    public final CloudPersonality copy(String id, String userId, String name, String nameFa, String shortDesc, String category, String tone, String responseLength, long formality, String writingStyle, String systemPrompt, String languagePref, String colorHex, String secondaryColorHex, String iconKey, Timestamp createdAt, Timestamp updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(shortDesc, "shortDesc");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tone, "tone");
        Intrinsics.checkNotNullParameter(responseLength, "responseLength");
        Intrinsics.checkNotNullParameter(writingStyle, "writingStyle");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(languagePref, "languagePref");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        Intrinsics.checkNotNullParameter(iconKey, "iconKey");
        return new CloudPersonality(id, userId, name, nameFa, shortDesc, category, tone, responseLength, formality, writingStyle, systemPrompt, languagePref, colorHex, secondaryColorHex, iconKey, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudPersonality)) {
            return false;
        }
        CloudPersonality cloudPersonality = (CloudPersonality) other;
        return Intrinsics.areEqual(this.id, cloudPersonality.id) && Intrinsics.areEqual(this.userId, cloudPersonality.userId) && Intrinsics.areEqual(this.name, cloudPersonality.name) && Intrinsics.areEqual(this.nameFa, cloudPersonality.nameFa) && Intrinsics.areEqual(this.shortDesc, cloudPersonality.shortDesc) && Intrinsics.areEqual(this.category, cloudPersonality.category) && Intrinsics.areEqual(this.tone, cloudPersonality.tone) && Intrinsics.areEqual(this.responseLength, cloudPersonality.responseLength) && this.formality == cloudPersonality.formality && Intrinsics.areEqual(this.writingStyle, cloudPersonality.writingStyle) && Intrinsics.areEqual(this.systemPrompt, cloudPersonality.systemPrompt) && Intrinsics.areEqual(this.languagePref, cloudPersonality.languagePref) && Intrinsics.areEqual(this.colorHex, cloudPersonality.colorHex) && Intrinsics.areEqual(this.secondaryColorHex, cloudPersonality.secondaryColorHex) && Intrinsics.areEqual(this.iconKey, cloudPersonality.iconKey) && Intrinsics.areEqual(this.createdAt, cloudPersonality.createdAt) && Intrinsics.areEqual(this.updatedAt, cloudPersonality.updatedAt);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.name.hashCode()) * 31;
        String str = this.nameFa;
        int iHashCode2 = (((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.shortDesc.hashCode()) * 31) + this.category.hashCode()) * 31) + this.tone.hashCode()) * 31) + this.responseLength.hashCode()) * 31) + Long.hashCode(this.formality)) * 31) + this.writingStyle.hashCode()) * 31) + this.systemPrompt.hashCode()) * 31) + this.languagePref.hashCode()) * 31) + this.colorHex.hashCode()) * 31;
        String str2 = this.secondaryColorHex;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.iconKey.hashCode()) * 31;
        Timestamp timestamp = this.createdAt;
        int iHashCode4 = (iHashCode3 + (timestamp == null ? 0 : timestamp.hashCode())) * 31;
        Timestamp timestamp2 = this.updatedAt;
        return iHashCode4 + (timestamp2 != null ? timestamp2.hashCode() : 0);
    }

    public String toString() {
        return "CloudPersonality(id=" + this.id + ", userId=" + this.userId + ", name=" + this.name + ", nameFa=" + this.nameFa + ", shortDesc=" + this.shortDesc + ", category=" + this.category + ", tone=" + this.tone + ", responseLength=" + this.responseLength + ", formality=" + this.formality + ", writingStyle=" + this.writingStyle + ", systemPrompt=" + this.systemPrompt + ", languagePref=" + this.languagePref + ", colorHex=" + this.colorHex + ", secondaryColorHex=" + this.secondaryColorHex + ", iconKey=" + this.iconKey + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public CloudPersonality(String id, String userId, String name, String str, String shortDesc, String category, String tone, String responseLength, long j, String writingStyle, String systemPrompt, String languagePref, String colorHex, String str2, String iconKey, Timestamp timestamp, Timestamp timestamp2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(shortDesc, "shortDesc");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tone, "tone");
        Intrinsics.checkNotNullParameter(responseLength, "responseLength");
        Intrinsics.checkNotNullParameter(writingStyle, "writingStyle");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(languagePref, "languagePref");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        Intrinsics.checkNotNullParameter(iconKey, "iconKey");
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.nameFa = str;
        this.shortDesc = shortDesc;
        this.category = category;
        this.tone = tone;
        this.responseLength = responseLength;
        this.formality = j;
        this.writingStyle = writingStyle;
        this.systemPrompt = systemPrompt;
        this.languagePref = languagePref;
        this.colorHex = colorHex;
        this.secondaryColorHex = str2;
        this.iconKey = iconKey;
        this.createdAt = timestamp;
        this.updatedAt = timestamp2;
    }

    public /* synthetic */ CloudPersonality(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, String str9, String str10, String str11, String str12, String str13, String str14, Timestamp timestamp, Timestamp timestamp2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "CUSTOM" : str6, (i & 64) != 0 ? "friendly" : str7, (i & 128) != 0 ? "balanced" : str8, (i & 256) != 0 ? 3L : j, (i & 512) != 0 ? "structured" : str9, (i & 1024) == 0 ? str10 : "", (i & 2048) != 0 ? DebugKt.DEBUG_PROPERTY_VALUE_AUTO : str11, (i & 4096) != 0 ? "#00D4FF" : str12, (i & 8192) != 0 ? "#1E6FFF" : str13, (i & 16384) != 0 ? "sparkles" : str14, (i & 32768) != 0 ? null : timestamp, (i & 65536) != 0 ? null : timestamp2);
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

    public final String getCategory() {
        return this.category;
    }

    public final String getTone() {
        return this.tone;
    }

    public final String getResponseLength() {
        return this.responseLength;
    }

    public final long getFormality() {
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

    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }
}
