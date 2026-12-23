package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.FrameMetricsAggregator;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;
import com.google.firebase.firestore.IgnoreExtraProperties;
import com.google.firebase.firestore.ServerTimestamp;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003Jk\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004\u0092\u0002\u0002\b\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004\u0092\u0002\u0002\b\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bÊ\u0001\u0002\b/Ê\u0001\u0002\b0Ê\u0001\f\b1\u0012\b\b2\u0012\u0004\b\u0003\u0010\u0000¨\u0006."}, d2 = {"Lcom/example/data/model/CloudConversation;", "", "id", "", "userId", LinkHeader.Parameters.Title, "speedMode", "projectId", "personalityId", "messageCount", "", "createdAt", "Lcom/google/firebase/Timestamp;", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/google/firebase/Timestamp;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/DocumentId;", "getUserId", "getTitle", "getSpeedMode", "getProjectId", "getPersonalityId", "getMessageCount", "()J", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "Lcom/google/firebase/firestore/ServerTimestamp;", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/annotation/Keep;", "Lcom/google/firebase/firestore/IgnoreExtraProperties;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@IgnoreExtraProperties
public final /* data */ class CloudConversation {
    public static final int $stable = 8;

    @ServerTimestamp
    private final Timestamp createdAt;

    @DocumentId
    private final String id;
    private final long messageCount;
    private final String personalityId;
    private final String projectId;
    private final String speedMode;
    private final String title;

    @ServerTimestamp
    private final Timestamp updatedAt;
    private final String userId;

    public CloudConversation() {
        this(null, null, null, null, null, null, 0L, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static /* synthetic */ CloudConversation copy$default(CloudConversation cloudConversation, String str, String str2, String str3, String str4, String str5, String str6, long j, Timestamp timestamp, Timestamp timestamp2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cloudConversation.id;
        }
        if ((i & 2) != 0) {
            str2 = cloudConversation.userId;
        }
        if ((i & 4) != 0) {
            str3 = cloudConversation.title;
        }
        if ((i & 8) != 0) {
            str4 = cloudConversation.speedMode;
        }
        if ((i & 16) != 0) {
            str5 = cloudConversation.projectId;
        }
        if ((i & 32) != 0) {
            str6 = cloudConversation.personalityId;
        }
        if ((i & 64) != 0) {
            j = cloudConversation.messageCount;
        }
        if ((i & 128) != 0) {
            timestamp = cloudConversation.createdAt;
        }
        if ((i & 256) != 0) {
            timestamp2 = cloudConversation.updatedAt;
        }
        long j2 = j;
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        return cloudConversation.copy(str, str2, str9, str10, str7, str8, j2, timestamp, timestamp2);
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
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSpeedMode() {
        return this.speedMode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProjectId() {
        return this.projectId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPersonalityId() {
        return this.personalityId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getMessageCount() {
        return this.messageCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }

    public final CloudConversation copy(String id, String userId, String title, String speedMode, String projectId, String personalityId, long messageCount, Timestamp createdAt, Timestamp updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        return new CloudConversation(id, userId, title, speedMode, projectId, personalityId, messageCount, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudConversation)) {
            return false;
        }
        CloudConversation cloudConversation = (CloudConversation) other;
        return Intrinsics.areEqual(this.id, cloudConversation.id) && Intrinsics.areEqual(this.userId, cloudConversation.userId) && Intrinsics.areEqual(this.title, cloudConversation.title) && Intrinsics.areEqual(this.speedMode, cloudConversation.speedMode) && Intrinsics.areEqual(this.projectId, cloudConversation.projectId) && Intrinsics.areEqual(this.personalityId, cloudConversation.personalityId) && this.messageCount == cloudConversation.messageCount && Intrinsics.areEqual(this.createdAt, cloudConversation.createdAt) && Intrinsics.areEqual(this.updatedAt, cloudConversation.updatedAt);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.title.hashCode()) * 31) + this.speedMode.hashCode()) * 31;
        String str = this.projectId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.personalityId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.messageCount)) * 31;
        Timestamp timestamp = this.createdAt;
        int iHashCode4 = (iHashCode3 + (timestamp == null ? 0 : timestamp.hashCode())) * 31;
        Timestamp timestamp2 = this.updatedAt;
        return iHashCode4 + (timestamp2 != null ? timestamp2.hashCode() : 0);
    }

    public String toString() {
        return "CloudConversation(id=" + this.id + ", userId=" + this.userId + ", title=" + this.title + ", speedMode=" + this.speedMode + ", projectId=" + this.projectId + ", personalityId=" + this.personalityId + ", messageCount=" + this.messageCount + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public CloudConversation(String id, String userId, String title, String speedMode, String str, String str2, long j, Timestamp timestamp, Timestamp timestamp2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.speedMode = speedMode;
        this.projectId = str;
        this.personalityId = str2;
        this.messageCount = j;
        this.createdAt = timestamp;
        this.updatedAt = timestamp2;
    }

    public /* synthetic */ CloudConversation(String str, String str2, String str3, String str4, String str5, String str6, long j, Timestamp timestamp, Timestamp timestamp2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? SpeedMode.SMART.getId() : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? 0L : j, (i & 128) != 0 ? null : timestamp, (i & 256) != 0 ? null : timestamp2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSpeedMode() {
        return this.speedMode;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getPersonalityId() {
        return this.personalityId;
    }

    public final long getMessageCount() {
        return this.messageCount;
    }

    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }
}
