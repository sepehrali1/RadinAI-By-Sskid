package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.FrameMetricsAggregator;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;
import com.google.firebase.firestore.IgnoreExtraProperties;
import com.google.firebase.firestore.ServerTimestamp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jk\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004\u0092\u0002\u0002\b\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004\u0092\u0002\u0002\b\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019Ê\u0001\u0002\b-Ê\u0001\u0002\b.Ê\u0001\f\b/\u0012\b\b0\u0012\u0004\b\u0003\u0010\u0000¨\u0006,"}, d2 = {"Lcom/example/data/model/CloudUserProfile;", "", "id", "", "userId", "displayName", "email", "photoUrl", "preferredLanguage", "assistantName", "createdAt", "Lcom/google/firebase/Timestamp;", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/Timestamp;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/DocumentId;", "getUserId", "getDisplayName", "getEmail", "getPhotoUrl", "getPreferredLanguage", "getAssistantName", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "Lcom/google/firebase/firestore/ServerTimestamp;", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/annotation/Keep;", "Lcom/google/firebase/firestore/IgnoreExtraProperties;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@IgnoreExtraProperties
public final /* data */ class CloudUserProfile {
    public static final int $stable = 8;
    private final String assistantName;

    @ServerTimestamp
    private final Timestamp createdAt;
    private final String displayName;
    private final String email;

    @DocumentId
    private final String id;
    private final String photoUrl;
    private final String preferredLanguage;

    @ServerTimestamp
    private final Timestamp updatedAt;
    private final String userId;

    public CloudUserProfile() {
        this(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static /* synthetic */ CloudUserProfile copy$default(CloudUserProfile cloudUserProfile, String str, String str2, String str3, String str4, String str5, String str6, String str7, Timestamp timestamp, Timestamp timestamp2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cloudUserProfile.id;
        }
        if ((i & 2) != 0) {
            str2 = cloudUserProfile.userId;
        }
        if ((i & 4) != 0) {
            str3 = cloudUserProfile.displayName;
        }
        if ((i & 8) != 0) {
            str4 = cloudUserProfile.email;
        }
        if ((i & 16) != 0) {
            str5 = cloudUserProfile.photoUrl;
        }
        if ((i & 32) != 0) {
            str6 = cloudUserProfile.preferredLanguage;
        }
        if ((i & 64) != 0) {
            str7 = cloudUserProfile.assistantName;
        }
        if ((i & 128) != 0) {
            timestamp = cloudUserProfile.createdAt;
        }
        if ((i & 256) != 0) {
            timestamp2 = cloudUserProfile.updatedAt;
        }
        Timestamp timestamp3 = timestamp;
        Timestamp timestamp4 = timestamp2;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return cloudUserProfile.copy(str, str2, str11, str4, str10, str8, str9, timestamp3, timestamp4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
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
    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPreferredLanguage() {
        return this.preferredLanguage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAssistantName() {
        return this.assistantName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }

    public final CloudUserProfile copy(String id, String userId, String displayName, String email, String photoUrl, String preferredLanguage, String assistantName, Timestamp createdAt, Timestamp updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(preferredLanguage, "preferredLanguage");
        Intrinsics.checkNotNullParameter(assistantName, "assistantName");
        return new CloudUserProfile(id, userId, displayName, email, photoUrl, preferredLanguage, assistantName, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudUserProfile)) {
            return false;
        }
        CloudUserProfile cloudUserProfile = (CloudUserProfile) other;
        return Intrinsics.areEqual(this.id, cloudUserProfile.id) && Intrinsics.areEqual(this.userId, cloudUserProfile.userId) && Intrinsics.areEqual(this.displayName, cloudUserProfile.displayName) && Intrinsics.areEqual(this.email, cloudUserProfile.email) && Intrinsics.areEqual(this.photoUrl, cloudUserProfile.photoUrl) && Intrinsics.areEqual(this.preferredLanguage, cloudUserProfile.preferredLanguage) && Intrinsics.areEqual(this.assistantName, cloudUserProfile.assistantName) && Intrinsics.areEqual(this.createdAt, cloudUserProfile.createdAt) && Intrinsics.areEqual(this.updatedAt, cloudUserProfile.updatedAt);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.displayName.hashCode()) * 31;
        String str = this.email;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.photoUrl;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.preferredLanguage.hashCode()) * 31) + this.assistantName.hashCode()) * 31;
        Timestamp timestamp = this.createdAt;
        int iHashCode4 = (iHashCode3 + (timestamp == null ? 0 : timestamp.hashCode())) * 31;
        Timestamp timestamp2 = this.updatedAt;
        return iHashCode4 + (timestamp2 != null ? timestamp2.hashCode() : 0);
    }

    public String toString() {
        return "CloudUserProfile(id=" + this.id + ", userId=" + this.userId + ", displayName=" + this.displayName + ", email=" + this.email + ", photoUrl=" + this.photoUrl + ", preferredLanguage=" + this.preferredLanguage + ", assistantName=" + this.assistantName + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public CloudUserProfile(String id, String userId, String displayName, String str, String str2, String preferredLanguage, String assistantName, Timestamp timestamp, Timestamp timestamp2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(preferredLanguage, "preferredLanguage");
        Intrinsics.checkNotNullParameter(assistantName, "assistantName");
        this.id = id;
        this.userId = userId;
        this.displayName = displayName;
        this.email = str;
        this.photoUrl = str2;
        this.preferredLanguage = preferredLanguage;
        this.assistantName = assistantName;
        this.createdAt = timestamp;
        this.updatedAt = timestamp2;
    }

    public /* synthetic */ CloudUserProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, Timestamp timestamp, Timestamp timestamp2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? "fa" : str6, (i & 64) != 0 ? "RADIN BOT" : str7, (i & 128) != 0 ? null : timestamp, (i & 256) != 0 ? null : timestamp2);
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

    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    public final String getPreferredLanguage() {
        return this.preferredLanguage;
    }

    public final String getAssistantName() {
        return this.assistantName;
    }

    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }
}
