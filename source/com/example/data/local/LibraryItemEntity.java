package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003J]\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018Ê\u0001\f\b)\u0012\b\b*\u0012\u0004\b\b(+Ê\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0002¨\u0006("}, d2 = {"Lcom/example/data/local/LibraryItemEntity;", "", "id", "", "userId", "type", LinkHeader.Parameters.Title, "promptOrSummary", "filePath", "mimeType", "createdAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "Landroidx/room/PrimaryKey;", "getUserId", "getType", "getTitle", "getPromptOrSummary", "getFilePath", "getMimeType", "getCreatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/room/Entity;", "tableName", "library_items", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class LibraryItemEntity {
    public static final int $stable = 0;
    private final long createdAt;
    private final String filePath;
    private final String id;
    private final String mimeType;
    private final String promptOrSummary;
    private final String title;
    private final String type;
    private final String userId;

    public static /* synthetic */ LibraryItemEntity copy$default(LibraryItemEntity libraryItemEntity, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = libraryItemEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = libraryItemEntity.userId;
        }
        if ((i & 4) != 0) {
            str3 = libraryItemEntity.type;
        }
        if ((i & 8) != 0) {
            str4 = libraryItemEntity.title;
        }
        if ((i & 16) != 0) {
            str5 = libraryItemEntity.promptOrSummary;
        }
        if ((i & 32) != 0) {
            str6 = libraryItemEntity.filePath;
        }
        if ((i & 64) != 0) {
            str7 = libraryItemEntity.mimeType;
        }
        if ((i & 128) != 0) {
            j = libraryItemEntity.createdAt;
        }
        long j2 = j;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return libraryItemEntity.copy(str, str2, str11, str4, str10, str8, str9, j2);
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
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPromptOrSummary() {
        return this.promptOrSummary;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final LibraryItemEntity copy(String id, String userId, String type, String title, String promptOrSummary, String filePath, String mimeType, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(promptOrSummary, "promptOrSummary");
        return new LibraryItemEntity(id, userId, type, title, promptOrSummary, filePath, mimeType, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryItemEntity)) {
            return false;
        }
        LibraryItemEntity libraryItemEntity = (LibraryItemEntity) other;
        return Intrinsics.areEqual(this.id, libraryItemEntity.id) && Intrinsics.areEqual(this.userId, libraryItemEntity.userId) && Intrinsics.areEqual(this.type, libraryItemEntity.type) && Intrinsics.areEqual(this.title, libraryItemEntity.title) && Intrinsics.areEqual(this.promptOrSummary, libraryItemEntity.promptOrSummary) && Intrinsics.areEqual(this.filePath, libraryItemEntity.filePath) && Intrinsics.areEqual(this.mimeType, libraryItemEntity.mimeType) && this.createdAt == libraryItemEntity.createdAt;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.type.hashCode()) * 31) + this.title.hashCode()) * 31) + this.promptOrSummary.hashCode()) * 31;
        String str = this.filePath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mimeType;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "LibraryItemEntity(id=" + this.id + ", userId=" + this.userId + ", type=" + this.type + ", title=" + this.title + ", promptOrSummary=" + this.promptOrSummary + ", filePath=" + this.filePath + ", mimeType=" + this.mimeType + ", createdAt=" + this.createdAt + ")";
    }

    public LibraryItemEntity(String id, String userId, String type, String title, String promptOrSummary, String str, String str2, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(promptOrSummary, "promptOrSummary");
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.title = title;
        this.promptOrSummary = promptOrSummary;
        this.filePath = str;
        this.mimeType = str2;
        this.createdAt = j;
    }

    public final String getId() {
        return this.id;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getType() {
        return this.type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getPromptOrSummary() {
        return this.promptOrSummary;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public /* synthetic */ LibraryItemEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? System.currentTimeMillis() : j);
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }
}
