package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;
import com.google.firebase.firestore.IgnoreExtraProperties;
import com.google.firebase.firestore.ServerTimestamp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u008d\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0014\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00107\u001a\u000208HÖ\u0081\u0004J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004\u0092\u0002\u0002\b%¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$Ê\u0001\u0002\b;Ê\u0001\u0002\b<Ê\u0001\f\b=\u0012\b\b>\u0012\u0004\b\u0003\u0010\u0000¨\u0006:"}, d2 = {"Lcom/example/data/model/CloudSystemConfig;", "", "id", "", "model1Id", "model1Name", "model1QuotaLimit", "", "model2Id", "model2Name", "model2QuotaLimit", "cooldownHours", "trialDays", "creatorName", "creatorTelegram", "creatorOfficialMessage", "updatedAt", "Lcom/google/firebase/Timestamp;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/DocumentId;", "getModel1Id", "getModel1Name", "getModel1QuotaLimit", "()J", "getModel2Id", "getModel2Name", "getModel2QuotaLimit", "getCooldownHours", "getTrialDays", "getCreatorName", "getCreatorTelegram", "getCreatorOfficialMessage", "getUpdatedAt", "()Lcom/google/firebase/Timestamp;", "Lcom/google/firebase/firestore/ServerTimestamp;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/annotation/Keep;", "Lcom/google/firebase/firestore/IgnoreExtraProperties;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@IgnoreExtraProperties
public final /* data */ class CloudSystemConfig {
    public static final int $stable = 8;
    private final long cooldownHours;
    private final String creatorName;
    private final String creatorOfficialMessage;
    private final String creatorTelegram;

    @DocumentId
    private final String id;
    private final String model1Id;
    private final String model1Name;
    private final long model1QuotaLimit;
    private final String model2Id;
    private final String model2Name;
    private final long model2QuotaLimit;
    private final long trialDays;

    @ServerTimestamp
    private final Timestamp updatedAt;

    public CloudSystemConfig() {
        this(null, null, null, 0L, null, null, 0L, 0L, 0L, null, null, null, null, 8191, null);
    }

    public static /* synthetic */ CloudSystemConfig copy$default(CloudSystemConfig cloudSystemConfig, String str, String str2, String str3, long j, String str4, String str5, long j2, long j3, long j4, String str6, String str7, String str8, Timestamp timestamp, int i, Object obj) {
        String str9 = (i & 1) != 0 ? cloudSystemConfig.id : str;
        return cloudSystemConfig.copy(str9, (i & 2) != 0 ? cloudSystemConfig.model1Id : str2, (i & 4) != 0 ? cloudSystemConfig.model1Name : str3, (i & 8) != 0 ? cloudSystemConfig.model1QuotaLimit : j, (i & 16) != 0 ? cloudSystemConfig.model2Id : str4, (i & 32) != 0 ? cloudSystemConfig.model2Name : str5, (i & 64) != 0 ? cloudSystemConfig.model2QuotaLimit : j2, (i & 128) != 0 ? cloudSystemConfig.cooldownHours : j3, (i & 256) != 0 ? cloudSystemConfig.trialDays : j4, (i & 512) != 0 ? cloudSystemConfig.creatorName : str6, (i & 1024) != 0 ? cloudSystemConfig.creatorTelegram : str7, (i & 2048) != 0 ? cloudSystemConfig.creatorOfficialMessage : str8, (i & 4096) != 0 ? cloudSystemConfig.updatedAt : timestamp);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCreatorName() {
        return this.creatorName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCreatorTelegram() {
        return this.creatorTelegram;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCreatorOfficialMessage() {
        return this.creatorOfficialMessage;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel1Id() {
        return this.model1Id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModel1Name() {
        return this.model1Name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getModel1QuotaLimit() {
        return this.model1QuotaLimit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModel2Id() {
        return this.model2Id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getModel2Name() {
        return this.model2Name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getModel2QuotaLimit() {
        return this.model2QuotaLimit;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCooldownHours() {
        return this.cooldownHours;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getTrialDays() {
        return this.trialDays;
    }

    public final CloudSystemConfig copy(String id, String model1Id, String model1Name, long model1QuotaLimit, String model2Id, String model2Name, long model2QuotaLimit, long cooldownHours, long trialDays, String creatorName, String creatorTelegram, String creatorOfficialMessage, Timestamp updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(model1Id, "model1Id");
        Intrinsics.checkNotNullParameter(model1Name, "model1Name");
        Intrinsics.checkNotNullParameter(model2Id, "model2Id");
        Intrinsics.checkNotNullParameter(model2Name, "model2Name");
        Intrinsics.checkNotNullParameter(creatorName, "creatorName");
        Intrinsics.checkNotNullParameter(creatorTelegram, "creatorTelegram");
        Intrinsics.checkNotNullParameter(creatorOfficialMessage, "creatorOfficialMessage");
        return new CloudSystemConfig(id, model1Id, model1Name, model1QuotaLimit, model2Id, model2Name, model2QuotaLimit, cooldownHours, trialDays, creatorName, creatorTelegram, creatorOfficialMessage, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudSystemConfig)) {
            return false;
        }
        CloudSystemConfig cloudSystemConfig = (CloudSystemConfig) other;
        return Intrinsics.areEqual(this.id, cloudSystemConfig.id) && Intrinsics.areEqual(this.model1Id, cloudSystemConfig.model1Id) && Intrinsics.areEqual(this.model1Name, cloudSystemConfig.model1Name) && this.model1QuotaLimit == cloudSystemConfig.model1QuotaLimit && Intrinsics.areEqual(this.model2Id, cloudSystemConfig.model2Id) && Intrinsics.areEqual(this.model2Name, cloudSystemConfig.model2Name) && this.model2QuotaLimit == cloudSystemConfig.model2QuotaLimit && this.cooldownHours == cloudSystemConfig.cooldownHours && this.trialDays == cloudSystemConfig.trialDays && Intrinsics.areEqual(this.creatorName, cloudSystemConfig.creatorName) && Intrinsics.areEqual(this.creatorTelegram, cloudSystemConfig.creatorTelegram) && Intrinsics.areEqual(this.creatorOfficialMessage, cloudSystemConfig.creatorOfficialMessage) && Intrinsics.areEqual(this.updatedAt, cloudSystemConfig.updatedAt);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.id.hashCode() * 31) + this.model1Id.hashCode()) * 31) + this.model1Name.hashCode()) * 31) + Long.hashCode(this.model1QuotaLimit)) * 31) + this.model2Id.hashCode()) * 31) + this.model2Name.hashCode()) * 31) + Long.hashCode(this.model2QuotaLimit)) * 31) + Long.hashCode(this.cooldownHours)) * 31) + Long.hashCode(this.trialDays)) * 31) + this.creatorName.hashCode()) * 31) + this.creatorTelegram.hashCode()) * 31) + this.creatorOfficialMessage.hashCode()) * 31;
        Timestamp timestamp = this.updatedAt;
        return iHashCode + (timestamp == null ? 0 : timestamp.hashCode());
    }

    public String toString() {
        return "CloudSystemConfig(id=" + this.id + ", model1Id=" + this.model1Id + ", model1Name=" + this.model1Name + ", model1QuotaLimit=" + this.model1QuotaLimit + ", model2Id=" + this.model2Id + ", model2Name=" + this.model2Name + ", model2QuotaLimit=" + this.model2QuotaLimit + ", cooldownHours=" + this.cooldownHours + ", trialDays=" + this.trialDays + ", creatorName=" + this.creatorName + ", creatorTelegram=" + this.creatorTelegram + ", creatorOfficialMessage=" + this.creatorOfficialMessage + ", updatedAt=" + this.updatedAt + ")";
    }

    public CloudSystemConfig(String id, String model1Id, String model1Name, long j, String model2Id, String model2Name, long j2, long j3, long j4, String creatorName, String creatorTelegram, String creatorOfficialMessage, Timestamp timestamp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(model1Id, "model1Id");
        Intrinsics.checkNotNullParameter(model1Name, "model1Name");
        Intrinsics.checkNotNullParameter(model2Id, "model2Id");
        Intrinsics.checkNotNullParameter(model2Name, "model2Name");
        Intrinsics.checkNotNullParameter(creatorName, "creatorName");
        Intrinsics.checkNotNullParameter(creatorTelegram, "creatorTelegram");
        Intrinsics.checkNotNullParameter(creatorOfficialMessage, "creatorOfficialMessage");
        this.id = id;
        this.model1Id = model1Id;
        this.model1Name = model1Name;
        this.model1QuotaLimit = j;
        this.model2Id = model2Id;
        this.model2Name = model2Name;
        this.model2QuotaLimit = j2;
        this.cooldownHours = j3;
        this.trialDays = j4;
        this.creatorName = creatorName;
        this.creatorTelegram = creatorTelegram;
        this.creatorOfficialMessage = creatorOfficialMessage;
        this.updatedAt = timestamp;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CloudSystemConfig(String str, String str2, String str3, long j, String str4, String str5, long j2, long j3, long j4, String str6, String str7, String str8, Timestamp timestamp, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str9 = (i & 1) != 0 ? "radin_settings" : str;
        this(str9, (i & 2) != 0 ? "gemini-4-hydrogen" : str2, (i & 4) != 0 ? "Gemini 4 Hydrogen" : str3, (i & 8) != 0 ? 15L : j, (i & 16) != 0 ? "gemini-3.5-flash-lite" : str4, (i & 32) != 0 ? "Gemini 3.5 Flash-Lite" : str5, (i & 64) != 0 ? 25L : j2, (i & 128) != 0 ? 3L : j3, (i & 256) != 0 ? 5L : j4, (i & 512) != 0 ? RadinCreatorIdentity.DEFAULT_CREATOR_NAME : str6, (i & 1024) != 0 ? RadinCreatorIdentity.DEFAULT_CREATOR_TELEGRAM : str7, (i & 2048) != 0 ? RadinCreatorIdentity.DEFAULT_OFFICIAL_REPLY : str8, (i & 4096) != 0 ? null : timestamp);
    }

    public final String getId() {
        return this.id;
    }

    public final String getModel1Id() {
        return this.model1Id;
    }

    public final String getModel1Name() {
        return this.model1Name;
    }

    public final long getModel1QuotaLimit() {
        return this.model1QuotaLimit;
    }

    public final String getModel2Id() {
        return this.model2Id;
    }

    public final String getModel2Name() {
        return this.model2Name;
    }

    public final long getModel2QuotaLimit() {
        return this.model2QuotaLimit;
    }

    public final long getCooldownHours() {
        return this.cooldownHours;
    }

    public final long getTrialDays() {
        return this.trialDays;
    }

    public final String getCreatorName() {
        return this.creatorName;
    }

    public final String getCreatorTelegram() {
        return this.creatorTelegram;
    }

    public final String getCreatorOfficialMessage() {
        return this.creatorOfficialMessage;
    }

    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }
}
