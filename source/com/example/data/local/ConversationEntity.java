package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003Jo\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dÊ\u0001\f\b0\u0012\b\b1\u0012\u0004\b\b(2Ê\u0001\f\b3\u0012\b\b4\u0012\u0004\b\u0003\u0010\u0002¨\u0006/"}, d2 = {"Lcom/example/data/local/ConversationEntity;", "", "id", "", "userId", LinkHeader.Parameters.Title, "speedMode", "projectId", "personalityId", "category", "messageCount", "", "createdAt", "", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJ)V", "getId", "()Ljava/lang/String;", "Landroidx/room/PrimaryKey;", "getUserId", "getTitle", "getSpeedMode", "getProjectId", "getPersonalityId", "getCategory", "getMessageCount", "()I", "getCreatedAt", "()J", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "app", "Landroidx/room/Entity;", "tableName", "conversations", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class ConversationEntity {
    public static final int $stable = 0;
    private final String category;
    private final long createdAt;
    private final String id;
    private final int messageCount;
    private final String personalityId;
    private final String projectId;
    private final String speedMode;
    private final String title;
    private final long updatedAt;
    private final String userId;

    public static /* synthetic */ ConversationEntity copy$default(ConversationEntity conversationEntity, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, long j, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = conversationEntity.id;
        }
        if ((i2 & 2) != 0) {
            str2 = conversationEntity.userId;
        }
        if ((i2 & 4) != 0) {
            str3 = conversationEntity.title;
        }
        if ((i2 & 8) != 0) {
            str4 = conversationEntity.speedMode;
        }
        if ((i2 & 16) != 0) {
            str5 = conversationEntity.projectId;
        }
        if ((i2 & 32) != 0) {
            str6 = conversationEntity.personalityId;
        }
        if ((i2 & 64) != 0) {
            str7 = conversationEntity.category;
        }
        if ((i2 & 128) != 0) {
            i = conversationEntity.messageCount;
        }
        if ((i2 & 256) != 0) {
            j = conversationEntity.createdAt;
        }
        if ((i2 & 512) != 0) {
            j2 = conversationEntity.updatedAt;
        }
        long j3 = j2;
        long j4 = j;
        String str8 = str7;
        int i3 = i;
        String str9 = str5;
        String str10 = str6;
        return conversationEntity.copy(str, str2, str3, str4, str9, str10, str8, i3, j4, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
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
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getMessageCount() {
        return this.messageCount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final ConversationEntity copy(String id, String userId, String title, String speedMode, String projectId, String personalityId, String category, int messageCount, long createdAt, long updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        Intrinsics.checkNotNullParameter(personalityId, "personalityId");
        Intrinsics.checkNotNullParameter(category, "category");
        return new ConversationEntity(id, userId, title, speedMode, projectId, personalityId, category, messageCount, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationEntity)) {
            return false;
        }
        ConversationEntity conversationEntity = (ConversationEntity) other;
        return Intrinsics.areEqual(this.id, conversationEntity.id) && Intrinsics.areEqual(this.userId, conversationEntity.userId) && Intrinsics.areEqual(this.title, conversationEntity.title) && Intrinsics.areEqual(this.speedMode, conversationEntity.speedMode) && Intrinsics.areEqual(this.projectId, conversationEntity.projectId) && Intrinsics.areEqual(this.personalityId, conversationEntity.personalityId) && Intrinsics.areEqual(this.category, conversationEntity.category) && this.messageCount == conversationEntity.messageCount && this.createdAt == conversationEntity.createdAt && this.updatedAt == conversationEntity.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.title.hashCode()) * 31) + this.speedMode.hashCode()) * 31;
        String str = this.projectId;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.personalityId.hashCode()) * 31) + this.category.hashCode()) * 31) + Integer.hashCode(this.messageCount)) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.updatedAt);
    }

    public String toString() {
        return "ConversationEntity(id=" + this.id + ", userId=" + this.userId + ", title=" + this.title + ", speedMode=" + this.speedMode + ", projectId=" + this.projectId + ", personalityId=" + this.personalityId + ", category=" + this.category + ", messageCount=" + this.messageCount + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public ConversationEntity(String id, String userId, String title, String speedMode, String str, String personalityId, String category, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        Intrinsics.checkNotNullParameter(personalityId, "personalityId");
        Intrinsics.checkNotNullParameter(category, "category");
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.speedMode = speedMode;
        this.projectId = str;
        this.personalityId = personalityId;
        this.category = category;
        this.messageCount = i;
        this.createdAt = j;
        this.updatedAt = j2;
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

    public /* synthetic */ ConversationEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? "SMART" : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? "radin_default" : str6, (i2 & 64) != 0 ? "general" : str7, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? System.currentTimeMillis() : j, (i2 & 512) != 0 ? System.currentTimeMillis() : j2);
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

    public final String getCategory() {
        return this.category;
    }

    public final int getMessageCount() {
        return this.messageCount;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }
}
