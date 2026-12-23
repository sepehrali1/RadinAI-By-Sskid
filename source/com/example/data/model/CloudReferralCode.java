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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003J{\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0014\u00100\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u000203HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004\u0092\u0002\u0002\b\"¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004\u0092\u0002\u0002\b\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!Ê\u0001\u0002\b6Ê\u0001\u0002\b7Ê\u0001\f\b8\u0012\b\b9\u0012\u0004\b\u0003\u0010\u0000¨\u00065"}, d2 = {"Lcom/example/data/model/CloudReferralCode;", "", "id", "", "label", "maskedHint", "grantsRole", "grantsPlan", "maxUses", "", "usedCount", "active", "", "createdBy", "createdAt", "Lcom/google/firebase/Timestamp;", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZLjava/lang/String;Lcom/google/firebase/Timestamp;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/DocumentId;", "getLabel", "getMaskedHint", "getGrantsRole", "getGrantsPlan", "getMaxUses", "()J", "getUsedCount", "getActive", "()Z", "getCreatedBy", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "Lcom/google/firebase/firestore/ServerTimestamp;", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/annotation/Keep;", "Lcom/google/firebase/firestore/IgnoreExtraProperties;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@IgnoreExtraProperties
public final /* data */ class CloudReferralCode {
    public static final int $stable = 8;
    private final boolean active;

    @ServerTimestamp
    private final Timestamp createdAt;
    private final String createdBy;
    private final String grantsPlan;
    private final String grantsRole;

    @DocumentId
    private final String id;
    private final String label;
    private final String maskedHint;
    private final long maxUses;

    @ServerTimestamp
    private final Timestamp updatedAt;
    private final long usedCount;

    public CloudReferralCode() {
        this(null, null, null, null, null, 0L, 0L, false, null, null, null, 2047, null);
    }

    public static /* synthetic */ CloudReferralCode copy$default(CloudReferralCode cloudReferralCode, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z, String str6, Timestamp timestamp, Timestamp timestamp2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cloudReferralCode.id;
        }
        return cloudReferralCode.copy(str, (i & 2) != 0 ? cloudReferralCode.label : str2, (i & 4) != 0 ? cloudReferralCode.maskedHint : str3, (i & 8) != 0 ? cloudReferralCode.grantsRole : str4, (i & 16) != 0 ? cloudReferralCode.grantsPlan : str5, (i & 32) != 0 ? cloudReferralCode.maxUses : j, (i & 64) != 0 ? cloudReferralCode.usedCount : j2, (i & 128) != 0 ? cloudReferralCode.active : z, (i & 256) != 0 ? cloudReferralCode.createdBy : str6, (i & 512) != 0 ? cloudReferralCode.createdAt : timestamp, (i & 1024) != 0 ? cloudReferralCode.updatedAt : timestamp2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMaskedHint() {
        return this.maskedHint;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGrantsRole() {
        return this.grantsRole;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGrantsPlan() {
        return this.grantsPlan;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getMaxUses() {
        return this.maxUses;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getUsedCount() {
        return this.usedCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCreatedBy() {
        return this.createdBy;
    }

    public final CloudReferralCode copy(String id, String label, String maskedHint, String grantsRole, String grantsPlan, long maxUses, long usedCount, boolean active, String createdBy, Timestamp createdAt, Timestamp updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(maskedHint, "maskedHint");
        Intrinsics.checkNotNullParameter(grantsRole, "grantsRole");
        Intrinsics.checkNotNullParameter(grantsPlan, "grantsPlan");
        Intrinsics.checkNotNullParameter(createdBy, "createdBy");
        return new CloudReferralCode(id, label, maskedHint, grantsRole, grantsPlan, maxUses, usedCount, active, createdBy, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudReferralCode)) {
            return false;
        }
        CloudReferralCode cloudReferralCode = (CloudReferralCode) other;
        return Intrinsics.areEqual(this.id, cloudReferralCode.id) && Intrinsics.areEqual(this.label, cloudReferralCode.label) && Intrinsics.areEqual(this.maskedHint, cloudReferralCode.maskedHint) && Intrinsics.areEqual(this.grantsRole, cloudReferralCode.grantsRole) && Intrinsics.areEqual(this.grantsPlan, cloudReferralCode.grantsPlan) && this.maxUses == cloudReferralCode.maxUses && this.usedCount == cloudReferralCode.usedCount && this.active == cloudReferralCode.active && Intrinsics.areEqual(this.createdBy, cloudReferralCode.createdBy) && Intrinsics.areEqual(this.createdAt, cloudReferralCode.createdAt) && Intrinsics.areEqual(this.updatedAt, cloudReferralCode.updatedAt);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + this.maskedHint.hashCode()) * 31) + this.grantsRole.hashCode()) * 31) + this.grantsPlan.hashCode()) * 31) + Long.hashCode(this.maxUses)) * 31) + Long.hashCode(this.usedCount)) * 31) + Boolean.hashCode(this.active)) * 31) + this.createdBy.hashCode()) * 31;
        Timestamp timestamp = this.createdAt;
        int iHashCode2 = (iHashCode + (timestamp == null ? 0 : timestamp.hashCode())) * 31;
        Timestamp timestamp2 = this.updatedAt;
        return iHashCode2 + (timestamp2 != null ? timestamp2.hashCode() : 0);
    }

    public String toString() {
        return "CloudReferralCode(id=" + this.id + ", label=" + this.label + ", maskedHint=" + this.maskedHint + ", grantsRole=" + this.grantsRole + ", grantsPlan=" + this.grantsPlan + ", maxUses=" + this.maxUses + ", usedCount=" + this.usedCount + ", active=" + this.active + ", createdBy=" + this.createdBy + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public CloudReferralCode(String id, String label, String maskedHint, String grantsRole, String grantsPlan, long j, long j2, boolean z, String createdBy, Timestamp timestamp, Timestamp timestamp2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(maskedHint, "maskedHint");
        Intrinsics.checkNotNullParameter(grantsRole, "grantsRole");
        Intrinsics.checkNotNullParameter(grantsPlan, "grantsPlan");
        Intrinsics.checkNotNullParameter(createdBy, "createdBy");
        this.id = id;
        this.label = label;
        this.maskedHint = maskedHint;
        this.grantsRole = grantsRole;
        this.grantsPlan = grantsPlan;
        this.maxUses = j;
        this.usedCount = j2;
        this.active = z;
        this.createdBy = createdBy;
        this.createdAt = timestamp;
        this.updatedAt = timestamp2;
    }

    public /* synthetic */ CloudReferralCode(String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z, String str6, Timestamp timestamp, Timestamp timestamp2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "user" : str4, (i & 16) != 0 ? "unlimited" : str5, (i & 32) != 0 ? 1L : j, (i & 64) != 0 ? 0L : j2, (i & 128) != 0 ? true : z, (i & 256) == 0 ? str6 : "", (i & 512) != 0 ? null : timestamp, (i & 1024) != 0 ? null : timestamp2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getMaskedHint() {
        return this.maskedHint;
    }

    public final String getGrantsRole() {
        return this.grantsRole;
    }

    public final String getGrantsPlan() {
        return this.grantsPlan;
    }

    public final long getMaxUses() {
        return this.maxUses;
    }

    public final long getUsedCount() {
        return this.usedCount;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final String getCreatedBy() {
        return this.createdBy;
    }

    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }
}
