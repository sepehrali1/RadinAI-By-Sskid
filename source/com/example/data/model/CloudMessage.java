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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u001d\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016Ê\u0001\u0002\b'Ê\u0001\u0002\b(Ê\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0000¨\u0006&"}, d2 = {"Lcom/example/data/model/CloudMessage;", "", "id", "", "userId", "role", ContentType.Text.TYPE, "speedMode", "attachmentName", "createdAt", "Lcom/google/firebase/Timestamp;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/DocumentId;", "getUserId", "getRole", "getText", "getSpeedMode", "getAttachmentName", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "Lcom/google/firebase/firestore/ServerTimestamp;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/annotation/Keep;", "Lcom/google/firebase/firestore/IgnoreExtraProperties;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@IgnoreExtraProperties
public final /* data */ class CloudMessage {
    public static final int $stable = 8;
    private final String attachmentName;

    @ServerTimestamp
    private final Timestamp createdAt;

    @DocumentId
    private final String id;
    private final String role;
    private final String speedMode;
    private final String text;
    private final String userId;

    public CloudMessage() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ CloudMessage copy$default(CloudMessage cloudMessage, String str, String str2, String str3, String str4, String str5, String str6, Timestamp timestamp, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cloudMessage.id;
        }
        if ((i & 2) != 0) {
            str2 = cloudMessage.userId;
        }
        if ((i & 4) != 0) {
            str3 = cloudMessage.role;
        }
        if ((i & 8) != 0) {
            str4 = cloudMessage.text;
        }
        if ((i & 16) != 0) {
            str5 = cloudMessage.speedMode;
        }
        if ((i & 32) != 0) {
            str6 = cloudMessage.attachmentName;
        }
        if ((i & 64) != 0) {
            timestamp = cloudMessage.createdAt;
        }
        String str7 = str6;
        Timestamp timestamp2 = timestamp;
        String str8 = str5;
        String str9 = str3;
        return cloudMessage.copy(str, str2, str9, str4, str8, str7, timestamp2);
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
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSpeedMode() {
        return this.speedMode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAttachmentName() {
        return this.attachmentName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final CloudMessage copy(String id, String userId, String role, String text, String speedMode, String attachmentName, Timestamp createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        return new CloudMessage(id, userId, role, text, speedMode, attachmentName, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudMessage)) {
            return false;
        }
        CloudMessage cloudMessage = (CloudMessage) other;
        return Intrinsics.areEqual(this.id, cloudMessage.id) && Intrinsics.areEqual(this.userId, cloudMessage.userId) && Intrinsics.areEqual(this.role, cloudMessage.role) && Intrinsics.areEqual(this.text, cloudMessage.text) && Intrinsics.areEqual(this.speedMode, cloudMessage.speedMode) && Intrinsics.areEqual(this.attachmentName, cloudMessage.attachmentName) && Intrinsics.areEqual(this.createdAt, cloudMessage.createdAt);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.role.hashCode()) * 31) + this.text.hashCode()) * 31) + this.speedMode.hashCode()) * 31;
        String str = this.attachmentName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Timestamp timestamp = this.createdAt;
        return iHashCode2 + (timestamp != null ? timestamp.hashCode() : 0);
    }

    public String toString() {
        return "CloudMessage(id=" + this.id + ", userId=" + this.userId + ", role=" + this.role + ", text=" + this.text + ", speedMode=" + this.speedMode + ", attachmentName=" + this.attachmentName + ", createdAt=" + this.createdAt + ")";
    }

    public CloudMessage(String id, String userId, String role, String text, String speedMode, String str, Timestamp timestamp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        this.id = id;
        this.userId = userId;
        this.role = role;
        this.text = text;
        this.speedMode = speedMode;
        this.attachmentName = str;
        this.createdAt = timestamp;
    }

    public /* synthetic */ CloudMessage(String str, String str2, String str3, String str4, String str5, String str6, Timestamp timestamp, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "user" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? SpeedMode.SMART.getId() : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : timestamp);
    }

    public final String getId() {
        return this.id;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getText() {
        return this.text;
    }

    public final String getSpeedMode() {
        return this.speedMode;
    }

    public final String getAttachmentName() {
        return this.attachmentName;
    }

    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }
}
