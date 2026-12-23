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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\f¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010Ê\u0001\u0002\b\u001eÊ\u0001\u0002\b\u001fÊ\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001d"}, d2 = {"Lcom/example/data/model/CloudMemory;", "", "id", "", "userId", "content", "createdAt", "Lcom/google/firebase/Timestamp;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/DocumentId;", "getUserId", "getContent", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "Lcom/google/firebase/firestore/ServerTimestamp;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/annotation/Keep;", "Lcom/google/firebase/firestore/IgnoreExtraProperties;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@IgnoreExtraProperties
public final /* data */ class CloudMemory {
    public static final int $stable = 8;
    private final String content;

    @ServerTimestamp
    private final Timestamp createdAt;

    @DocumentId
    private final String id;
    private final String userId;

    public CloudMemory() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CloudMemory copy$default(CloudMemory cloudMemory, String str, String str2, String str3, Timestamp timestamp, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cloudMemory.id;
        }
        if ((i & 2) != 0) {
            str2 = cloudMemory.userId;
        }
        if ((i & 4) != 0) {
            str3 = cloudMemory.content;
        }
        if ((i & 8) != 0) {
            timestamp = cloudMemory.createdAt;
        }
        return cloudMemory.copy(str, str2, str3, timestamp);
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
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final CloudMemory copy(String id, String userId, String content, Timestamp createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(content, "content");
        return new CloudMemory(id, userId, content, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudMemory)) {
            return false;
        }
        CloudMemory cloudMemory = (CloudMemory) other;
        return Intrinsics.areEqual(this.id, cloudMemory.id) && Intrinsics.areEqual(this.userId, cloudMemory.userId) && Intrinsics.areEqual(this.content, cloudMemory.content) && Intrinsics.areEqual(this.createdAt, cloudMemory.createdAt);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.content.hashCode()) * 31;
        Timestamp timestamp = this.createdAt;
        return iHashCode + (timestamp == null ? 0 : timestamp.hashCode());
    }

    public String toString() {
        return "CloudMemory(id=" + this.id + ", userId=" + this.userId + ", content=" + this.content + ", createdAt=" + this.createdAt + ")";
    }

    public CloudMemory(String id, String userId, String content, Timestamp timestamp) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(content, "content");
        this.id = id;
        this.userId = userId;
        this.content = content;
        this.createdAt = timestamp;
    }

    public /* synthetic */ CloudMemory(String str, String str2, String str3, Timestamp timestamp, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : timestamp);
    }

    public final String getId() {
        return this.id;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getContent() {
        return this.content;
    }

    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }
}
