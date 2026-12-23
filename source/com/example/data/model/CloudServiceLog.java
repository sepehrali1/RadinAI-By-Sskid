package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;
import com.google.firebase.firestore.IgnoreExtraProperties;
import com.google.firebase.firestore.ServerTimestamp;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u001d\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016Ê\u0001\u0002\b'Ê\u0001\u0002\b(Ê\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0000¨\u0006&"}, d2 = {"Lcom/example/data/model/CloudServiceLog;", "", "id", "", "userId", "userEmail", "modelId", "severity", ContentType.Message.TYPE, "createdAt", "Lcom/google/firebase/Timestamp;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/DocumentId;", "getUserId", "getUserEmail", "getModelId", "getSeverity", "getMessage", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "Lcom/google/firebase/firestore/ServerTimestamp;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/annotation/Keep;", "Lcom/google/firebase/firestore/IgnoreExtraProperties;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@IgnoreExtraProperties
public final /* data */ class CloudServiceLog {
    public static final int $stable = 8;

    @ServerTimestamp
    private final Timestamp createdAt;

    @DocumentId
    private final String id;
    private final String message;
    private final String modelId;
    private final String severity;
    private final String userEmail;
    private final String userId;

    public CloudServiceLog() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ CloudServiceLog copy$default(CloudServiceLog cloudServiceLog, String str, String str2, String str3, String str4, String str5, String str6, Timestamp timestamp, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cloudServiceLog.id;
        }
        if ((i & 2) != 0) {
            str2 = cloudServiceLog.userId;
        }
        if ((i & 4) != 0) {
            str3 = cloudServiceLog.userEmail;
        }
        if ((i & 8) != 0) {
            str4 = cloudServiceLog.modelId;
        }
        if ((i & 16) != 0) {
            str5 = cloudServiceLog.severity;
        }
        if ((i & 32) != 0) {
            str6 = cloudServiceLog.message;
        }
        if ((i & 64) != 0) {
            timestamp = cloudServiceLog.createdAt;
        }
        String str7 = str6;
        Timestamp timestamp2 = timestamp;
        String str8 = str5;
        String str9 = str3;
        return cloudServiceLog.copy(str, str2, str9, str4, str8, str7, timestamp2);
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
    public final String getUserEmail() {
        return this.userEmail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final CloudServiceLog copy(String id, String userId, String userEmail, String modelId, String severity, String message, Timestamp createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(message, "message");
        return new CloudServiceLog(id, userId, userEmail, modelId, severity, message, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudServiceLog)) {
            return false;
        }
        CloudServiceLog cloudServiceLog = (CloudServiceLog) other;
        return Intrinsics.areEqual(this.id, cloudServiceLog.id) && Intrinsics.areEqual(this.userId, cloudServiceLog.userId) && Intrinsics.areEqual(this.userEmail, cloudServiceLog.userEmail) && Intrinsics.areEqual(this.modelId, cloudServiceLog.modelId) && Intrinsics.areEqual(this.severity, cloudServiceLog.severity) && Intrinsics.areEqual(this.message, cloudServiceLog.message) && Intrinsics.areEqual(this.createdAt, cloudServiceLog.createdAt);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.userId.hashCode()) * 31;
        String str = this.userEmail;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.modelId.hashCode()) * 31) + this.severity.hashCode()) * 31) + this.message.hashCode()) * 31;
        Timestamp timestamp = this.createdAt;
        return iHashCode2 + (timestamp != null ? timestamp.hashCode() : 0);
    }

    public String toString() {
        return "CloudServiceLog(id=" + this.id + ", userId=" + this.userId + ", userEmail=" + this.userEmail + ", modelId=" + this.modelId + ", severity=" + this.severity + ", message=" + this.message + ", createdAt=" + this.createdAt + ")";
    }

    public CloudServiceLog(String id, String userId, String str, String modelId, String severity, String message, Timestamp timestamp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(message, "message");
        this.id = id;
        this.userId = userId;
        this.userEmail = str;
        this.modelId = modelId;
        this.severity = severity;
        this.message = message;
        this.createdAt = timestamp;
    }

    public /* synthetic */ CloudServiceLog(String str, String str2, String str3, String str4, String str5, String str6, Timestamp timestamp, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "ERROR" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? null : timestamp);
    }

    public final String getId() {
        return this.id;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserEmail() {
        return this.userEmail;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getSeverity() {
        return this.severity;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }
}
