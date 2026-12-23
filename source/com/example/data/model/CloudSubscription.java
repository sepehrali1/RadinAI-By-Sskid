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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BË\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u0018J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010<\u001a\u00020\fHÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010?\u001a\u00020\fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010A\u001a\u00020\fHÆ\u0003J\t\u0010B\u001a\u00020\fHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\nHÆ\u0003JÍ\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000f\u001a\u00020\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010H\u001a\u0002012\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010J\u001a\u00020KHÖ\u0081\u0004J\n\u0010L\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u0092\u0002\u0002\b.¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u0092\u0002\u0002\b.¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0011\u00100\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b0\u00102R\u0011\u00103\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b3\u00102R\u0011\u00104\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b4\u00102Ê\u0001\u0002\bNÊ\u0001\u0002\bOÊ\u0001\f\bP\u0012\b\bQ\u0012\u0004\b\u0003\u0010\u0000¨\u0006M"}, d2 = {"Lcom/example/data/model/CloudSubscription;", "", "id", "", "userId", "displayName", "email", "role", "plan", "trialStartedAt", "Lcom/google/firebase/Timestamp;", "trialExtendedDays", "", "model1Used", "model1CooldownUntil", "model2Used", "model2CooldownUntil", "totalMessagesUsed", "totalApiErrors", "redeemedCodeHash", "lastServerSyncAt", "createdAt", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/Timestamp;JJLcom/google/firebase/Timestamp;JLcom/google/firebase/Timestamp;JJLjava/lang/String;Lcom/google/firebase/Timestamp;Lcom/google/firebase/Timestamp;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/DocumentId;", "getUserId", "getDisplayName", "getEmail", "getRole", "getPlan", "getTrialStartedAt", "()Lcom/google/firebase/Timestamp;", "getTrialExtendedDays", "()J", "getModel1Used", "getModel1CooldownUntil", "getModel2Used", "getModel2CooldownUntil", "getTotalMessagesUsed", "getTotalApiErrors", "getRedeemedCodeHash", "getLastServerSyncAt", "getCreatedAt", "Lcom/google/firebase/firestore/ServerTimestamp;", "getUpdatedAt", "isAdmin", "", "()Z", "isUnlimited", "isSuspended", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/annotation/Keep;", "Lcom/google/firebase/firestore/IgnoreExtraProperties;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@IgnoreExtraProperties
public final /* data */ class CloudSubscription {
    public static final int $stable = 8;

    @ServerTimestamp
    private final Timestamp createdAt;
    private final String displayName;
    private final String email;

    @DocumentId
    private final String id;
    private final Timestamp lastServerSyncAt;
    private final Timestamp model1CooldownUntil;
    private final long model1Used;
    private final Timestamp model2CooldownUntil;
    private final long model2Used;
    private final String plan;
    private final String redeemedCodeHash;
    private final String role;
    private final long totalApiErrors;
    private final long totalMessagesUsed;
    private final long trialExtendedDays;
    private final Timestamp trialStartedAt;

    @ServerTimestamp
    private final Timestamp updatedAt;
    private final String userId;

    public CloudSubscription() {
        this(null, null, null, null, null, null, null, 0L, 0L, null, 0L, null, 0L, 0L, null, null, null, null, 262143, null);
    }

    public static /* synthetic */ CloudSubscription copy$default(CloudSubscription cloudSubscription, String str, String str2, String str3, String str4, String str5, String str6, Timestamp timestamp, long j, long j2, Timestamp timestamp2, long j3, Timestamp timestamp3, long j4, long j5, String str7, Timestamp timestamp4, Timestamp timestamp5, Timestamp timestamp6, int i, Object obj) {
        Timestamp timestamp7;
        Timestamp timestamp8;
        String str8 = (i & 1) != 0 ? cloudSubscription.id : str;
        String str9 = (i & 2) != 0 ? cloudSubscription.userId : str2;
        String str10 = (i & 4) != 0 ? cloudSubscription.displayName : str3;
        String str11 = (i & 8) != 0 ? cloudSubscription.email : str4;
        String str12 = (i & 16) != 0 ? cloudSubscription.role : str5;
        String str13 = (i & 32) != 0 ? cloudSubscription.plan : str6;
        Timestamp timestamp9 = (i & 64) != 0 ? cloudSubscription.trialStartedAt : timestamp;
        long j6 = (i & 128) != 0 ? cloudSubscription.trialExtendedDays : j;
        long j7 = (i & 256) != 0 ? cloudSubscription.model1Used : j2;
        Timestamp timestamp10 = (i & 512) != 0 ? cloudSubscription.model1CooldownUntil : timestamp2;
        long j8 = (i & 1024) != 0 ? cloudSubscription.model2Used : j3;
        String str14 = str8;
        Timestamp timestamp11 = (i & 2048) != 0 ? cloudSubscription.model2CooldownUntil : timestamp3;
        String str15 = str9;
        long j9 = (i & 4096) != 0 ? cloudSubscription.totalMessagesUsed : j4;
        long j10 = (i & 8192) != 0 ? cloudSubscription.totalApiErrors : j5;
        String str16 = (i & 16384) != 0 ? cloudSubscription.redeemedCodeHash : str7;
        Timestamp timestamp12 = (32768 & i) != 0 ? cloudSubscription.lastServerSyncAt : timestamp4;
        Timestamp timestamp13 = (i & 65536) != 0 ? cloudSubscription.createdAt : timestamp5;
        if ((i & 131072) != 0) {
            timestamp8 = timestamp13;
            timestamp7 = cloudSubscription.updatedAt;
        } else {
            timestamp7 = timestamp6;
            timestamp8 = timestamp13;
        }
        return cloudSubscription.copy(str14, str15, str10, str11, str12, str13, timestamp9, j6, j7, timestamp10, j8, timestamp11, j9, j10, str16, timestamp12, timestamp8, timestamp7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Timestamp getModel1CooldownUntil() {
        return this.model1CooldownUntil;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getModel2Used() {
        return this.model2Used;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Timestamp getModel2CooldownUntil() {
        return this.model2CooldownUntil;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getTotalMessagesUsed() {
        return this.totalMessagesUsed;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final long getTotalApiErrors() {
        return this.totalApiErrors;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRedeemedCodeHash() {
        return this.redeemedCodeHash;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Timestamp getLastServerSyncAt() {
        return this.lastServerSyncAt;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPlan() {
        return this.plan;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Timestamp getTrialStartedAt() {
        return this.trialStartedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getTrialExtendedDays() {
        return this.trialExtendedDays;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getModel1Used() {
        return this.model1Used;
    }

    public final CloudSubscription copy(String id, String userId, String displayName, String email, String role, String plan, Timestamp trialStartedAt, long trialExtendedDays, long model1Used, Timestamp model1CooldownUntil, long model2Used, Timestamp model2CooldownUntil, long totalMessagesUsed, long totalApiErrors, String redeemedCodeHash, Timestamp lastServerSyncAt, Timestamp createdAt, Timestamp updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(plan, "plan");
        return new CloudSubscription(id, userId, displayName, email, role, plan, trialStartedAt, trialExtendedDays, model1Used, model1CooldownUntil, model2Used, model2CooldownUntil, totalMessagesUsed, totalApiErrors, redeemedCodeHash, lastServerSyncAt, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudSubscription)) {
            return false;
        }
        CloudSubscription cloudSubscription = (CloudSubscription) other;
        return Intrinsics.areEqual(this.id, cloudSubscription.id) && Intrinsics.areEqual(this.userId, cloudSubscription.userId) && Intrinsics.areEqual(this.displayName, cloudSubscription.displayName) && Intrinsics.areEqual(this.email, cloudSubscription.email) && Intrinsics.areEqual(this.role, cloudSubscription.role) && Intrinsics.areEqual(this.plan, cloudSubscription.plan) && Intrinsics.areEqual(this.trialStartedAt, cloudSubscription.trialStartedAt) && this.trialExtendedDays == cloudSubscription.trialExtendedDays && this.model1Used == cloudSubscription.model1Used && Intrinsics.areEqual(this.model1CooldownUntil, cloudSubscription.model1CooldownUntil) && this.model2Used == cloudSubscription.model2Used && Intrinsics.areEqual(this.model2CooldownUntil, cloudSubscription.model2CooldownUntil) && this.totalMessagesUsed == cloudSubscription.totalMessagesUsed && this.totalApiErrors == cloudSubscription.totalApiErrors && Intrinsics.areEqual(this.redeemedCodeHash, cloudSubscription.redeemedCodeHash) && Intrinsics.areEqual(this.lastServerSyncAt, cloudSubscription.lastServerSyncAt) && Intrinsics.areEqual(this.createdAt, cloudSubscription.createdAt) && Intrinsics.areEqual(this.updatedAt, cloudSubscription.updatedAt);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.displayName.hashCode()) * 31;
        String str = this.email;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.role.hashCode()) * 31) + this.plan.hashCode()) * 31;
        Timestamp timestamp = this.trialStartedAt;
        int iHashCode3 = (((((iHashCode2 + (timestamp == null ? 0 : timestamp.hashCode())) * 31) + Long.hashCode(this.trialExtendedDays)) * 31) + Long.hashCode(this.model1Used)) * 31;
        Timestamp timestamp2 = this.model1CooldownUntil;
        int iHashCode4 = (((iHashCode3 + (timestamp2 == null ? 0 : timestamp2.hashCode())) * 31) + Long.hashCode(this.model2Used)) * 31;
        Timestamp timestamp3 = this.model2CooldownUntil;
        int iHashCode5 = (((((iHashCode4 + (timestamp3 == null ? 0 : timestamp3.hashCode())) * 31) + Long.hashCode(this.totalMessagesUsed)) * 31) + Long.hashCode(this.totalApiErrors)) * 31;
        String str2 = this.redeemedCodeHash;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Timestamp timestamp4 = this.lastServerSyncAt;
        int iHashCode7 = (iHashCode6 + (timestamp4 == null ? 0 : timestamp4.hashCode())) * 31;
        Timestamp timestamp5 = this.createdAt;
        int iHashCode8 = (iHashCode7 + (timestamp5 == null ? 0 : timestamp5.hashCode())) * 31;
        Timestamp timestamp6 = this.updatedAt;
        return iHashCode8 + (timestamp6 != null ? timestamp6.hashCode() : 0);
    }

    public String toString() {
        return "CloudSubscription(id=" + this.id + ", userId=" + this.userId + ", displayName=" + this.displayName + ", email=" + this.email + ", role=" + this.role + ", plan=" + this.plan + ", trialStartedAt=" + this.trialStartedAt + ", trialExtendedDays=" + this.trialExtendedDays + ", model1Used=" + this.model1Used + ", model1CooldownUntil=" + this.model1CooldownUntil + ", model2Used=" + this.model2Used + ", model2CooldownUntil=" + this.model2CooldownUntil + ", totalMessagesUsed=" + this.totalMessagesUsed + ", totalApiErrors=" + this.totalApiErrors + ", redeemedCodeHash=" + this.redeemedCodeHash + ", lastServerSyncAt=" + this.lastServerSyncAt + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public CloudSubscription(String id, String userId, String displayName, String str, String role, String plan, Timestamp timestamp, long j, long j2, Timestamp timestamp2, long j3, Timestamp timestamp3, long j4, long j5, String str2, Timestamp timestamp4, Timestamp timestamp5, Timestamp timestamp6) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(plan, "plan");
        this.id = id;
        this.userId = userId;
        this.displayName = displayName;
        this.email = str;
        this.role = role;
        this.plan = plan;
        this.trialStartedAt = timestamp;
        this.trialExtendedDays = j;
        this.model1Used = j2;
        this.model1CooldownUntil = timestamp2;
        this.model2Used = j3;
        this.model2CooldownUntil = timestamp3;
        this.totalMessagesUsed = j4;
        this.totalApiErrors = j5;
        this.redeemedCodeHash = str2;
        this.lastServerSyncAt = timestamp4;
        this.createdAt = timestamp5;
        this.updatedAt = timestamp6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CloudSubscription(String str, String str2, String str3, String str4, String str5, String str6, Timestamp timestamp, long j, long j2, Timestamp timestamp2, long j3, Timestamp timestamp3, long j4, long j5, String str7, Timestamp timestamp4, Timestamp timestamp5, Timestamp timestamp6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8 = (i & 1) != 0 ? "" : str;
        String str9 = (i & 2) != 0 ? "" : str2;
        String str10 = (i & 4) == 0 ? str3 : "";
        String str11 = (i & 8) != 0 ? null : str4;
        String str12 = (i & 16) != 0 ? "user" : str5;
        String str13 = (i & 32) != 0 ? "trial" : str6;
        Timestamp timestamp7 = (i & 64) != 0 ? null : timestamp;
        long j6 = (i & 128) != 0 ? 0L : j;
        long j7 = (i & 256) != 0 ? 0L : j2;
        this(str8, str9, str10, str11, str12, str13, timestamp7, j6, j7, (i & 512) != 0 ? null : timestamp2, (i & 1024) != 0 ? 0L : j3, (i & 2048) != 0 ? null : timestamp3, (i & 4096) != 0 ? 0L : j4, (i & 8192) != 0 ? 0L : j5, (i & 16384) != 0 ? null : str7, (i & 32768) != 0 ? null : timestamp4, (i & 65536) != 0 ? null : timestamp5, (i & 131072) != 0 ? null : timestamp6);
    }

    public final String getId() {
        return this.id;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getPlan() {
        return this.plan;
    }

    public final Timestamp getTrialStartedAt() {
        return this.trialStartedAt;
    }

    public final long getTrialExtendedDays() {
        return this.trialExtendedDays;
    }

    public final long getModel1Used() {
        return this.model1Used;
    }

    public final Timestamp getModel1CooldownUntil() {
        return this.model1CooldownUntil;
    }

    public final long getModel2Used() {
        return this.model2Used;
    }

    public final Timestamp getModel2CooldownUntil() {
        return this.model2CooldownUntil;
    }

    public final long getTotalMessagesUsed() {
        return this.totalMessagesUsed;
    }

    public final long getTotalApiErrors() {
        return this.totalApiErrors;
    }

    public final String getRedeemedCodeHash() {
        return this.redeemedCodeHash;
    }

    public final Timestamp getLastServerSyncAt() {
        return this.lastServerSyncAt;
    }

    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }

    public final boolean isAdmin() {
        return Intrinsics.areEqual(this.role, "admin");
    }

    public final boolean isUnlimited() {
        return isAdmin() || Intrinsics.areEqual(this.plan, "unlimited");
    }

    public final boolean isSuspended() {
        return Intrinsics.areEqual(this.plan, "suspended");
    }
}
