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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013Ê\u0001\u0002\b$Ê\u0001\u0002\b%Ê\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0000¨\u0006#"}, d2 = {"Lcom/example/data/model/CloudProject;", "", "id", "", "userId", "name", "description", "createdAt", "Lcom/google/firebase/Timestamp;", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/Timestamp;Lcom/google/firebase/Timestamp;)V", "getId", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/DocumentId;", "getUserId", "getName", "getDescription", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "Lcom/google/firebase/firestore/ServerTimestamp;", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/annotation/Keep;", "Lcom/google/firebase/firestore/IgnoreExtraProperties;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@IgnoreExtraProperties
public final /* data */ class CloudProject {
    public static final int $stable = 8;

    @ServerTimestamp
    private final Timestamp createdAt;
    private final String description;

    @DocumentId
    private final String id;
    private final String name;

    @ServerTimestamp
    private final Timestamp updatedAt;
    private final String userId;

    public CloudProject() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CloudProject copy$default(CloudProject cloudProject, String str, String str2, String str3, String str4, Timestamp timestamp, Timestamp timestamp2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cloudProject.id;
        }
        if ((i & 2) != 0) {
            str2 = cloudProject.userId;
        }
        if ((i & 4) != 0) {
            str3 = cloudProject.name;
        }
        if ((i & 8) != 0) {
            str4 = cloudProject.description;
        }
        if ((i & 16) != 0) {
            timestamp = cloudProject.createdAt;
        }
        if ((i & 32) != 0) {
            timestamp2 = cloudProject.updatedAt;
        }
        Timestamp timestamp3 = timestamp;
        Timestamp timestamp4 = timestamp2;
        return cloudProject.copy(str, str2, str3, str4, timestamp3, timestamp4);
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
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }

    public final CloudProject copy(String id, String userId, String name, String description, Timestamp createdAt, Timestamp updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(name, "name");
        return new CloudProject(id, userId, name, description, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudProject)) {
            return false;
        }
        CloudProject cloudProject = (CloudProject) other;
        return Intrinsics.areEqual(this.id, cloudProject.id) && Intrinsics.areEqual(this.userId, cloudProject.userId) && Intrinsics.areEqual(this.name, cloudProject.name) && Intrinsics.areEqual(this.description, cloudProject.description) && Intrinsics.areEqual(this.createdAt, cloudProject.createdAt) && Intrinsics.areEqual(this.updatedAt, cloudProject.updatedAt);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Timestamp timestamp = this.createdAt;
        int iHashCode3 = (iHashCode2 + (timestamp == null ? 0 : timestamp.hashCode())) * 31;
        Timestamp timestamp2 = this.updatedAt;
        return iHashCode3 + (timestamp2 != null ? timestamp2.hashCode() : 0);
    }

    public String toString() {
        return "CloudProject(id=" + this.id + ", userId=" + this.userId + ", name=" + this.name + ", description=" + this.description + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public CloudProject(String id, String userId, String name, String str, Timestamp timestamp, Timestamp timestamp2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.description = str;
        this.createdAt = timestamp;
        this.updatedAt = timestamp2;
    }

    public /* synthetic */ CloudProject(String str, String str2, String str3, String str4, Timestamp timestamp, Timestamp timestamp2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : timestamp, (i & 32) != 0 ? null : timestamp2);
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

    public final String getDescription() {
        return this.description;
    }

    public final Timestamp getCreatedAt() {
        return this.createdAt;
    }

    public final Timestamp getUpdatedAt() {
        return this.updatedAt;
    }
}
