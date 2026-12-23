package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u0010HÆ\u0003J}\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0014\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u00020\fHÖ\u0081\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!Ê\u0001\f\b3\u0012\b\b4\u0012\u0004\b\b(5Ê\u0001\f\b6\u0012\b\b7\u0012\u0004\b\u0003\u0010\u0002¨\u00062"}, d2 = {"Lcom/example/data/local/MessageEntity;", "", "id", "", "conversationId", "role", ContentType.Text.TYPE, "speedMode", "attachmentName", "attachmentMime", "attachmentLocalPath", "reaction", "", "isError", "", "createdAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZJ)V", "getId", "()Ljava/lang/String;", "Landroidx/room/PrimaryKey;", "getConversationId", "getRole", "getText", "getSpeedMode", "getAttachmentName", "getAttachmentMime", "getAttachmentLocalPath", "getReaction", "()I", "()Z", "getCreatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "app", "Landroidx/room/Entity;", "tableName", "messages", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class MessageEntity {
    public static final int $stable = 0;
    private final String attachmentLocalPath;
    private final String attachmentMime;
    private final String attachmentName;
    private final String conversationId;
    private final long createdAt;
    private final String id;
    private final boolean isError;
    private final int reaction;
    private final String role;
    private final String speedMode;
    private final String text;

    public static /* synthetic */ MessageEntity copy$default(MessageEntity messageEntity, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, boolean z, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = messageEntity.id;
        }
        if ((i2 & 2) != 0) {
            str2 = messageEntity.conversationId;
        }
        if ((i2 & 4) != 0) {
            str3 = messageEntity.role;
        }
        if ((i2 & 8) != 0) {
            str4 = messageEntity.text;
        }
        if ((i2 & 16) != 0) {
            str5 = messageEntity.speedMode;
        }
        if ((i2 & 32) != 0) {
            str6 = messageEntity.attachmentName;
        }
        if ((i2 & 64) != 0) {
            str7 = messageEntity.attachmentMime;
        }
        if ((i2 & 128) != 0) {
            str8 = messageEntity.attachmentLocalPath;
        }
        if ((i2 & 256) != 0) {
            i = messageEntity.reaction;
        }
        if ((i2 & 512) != 0) {
            z = messageEntity.isError;
        }
        if ((i2 & 1024) != 0) {
            j = messageEntity.createdAt;
        }
        long j2 = j;
        int i3 = i;
        boolean z2 = z;
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return messageEntity.copy(str, str2, str3, str4, str11, str12, str9, str10, i3, z2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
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
    public final String getAttachmentMime() {
        return this.attachmentMime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAttachmentLocalPath() {
        return this.attachmentLocalPath;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getReaction() {
        return this.reaction;
    }

    public final MessageEntity copy(String id, String conversationId, String role, String text, String speedMode, String attachmentName, String attachmentMime, String attachmentLocalPath, int reaction, boolean isError, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        return new MessageEntity(id, conversationId, role, text, speedMode, attachmentName, attachmentMime, attachmentLocalPath, reaction, isError, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageEntity)) {
            return false;
        }
        MessageEntity messageEntity = (MessageEntity) other;
        return Intrinsics.areEqual(this.id, messageEntity.id) && Intrinsics.areEqual(this.conversationId, messageEntity.conversationId) && Intrinsics.areEqual(this.role, messageEntity.role) && Intrinsics.areEqual(this.text, messageEntity.text) && Intrinsics.areEqual(this.speedMode, messageEntity.speedMode) && Intrinsics.areEqual(this.attachmentName, messageEntity.attachmentName) && Intrinsics.areEqual(this.attachmentMime, messageEntity.attachmentMime) && Intrinsics.areEqual(this.attachmentLocalPath, messageEntity.attachmentLocalPath) && this.reaction == messageEntity.reaction && this.isError == messageEntity.isError && this.createdAt == messageEntity.createdAt;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.role.hashCode()) * 31) + this.text.hashCode()) * 31) + this.speedMode.hashCode()) * 31;
        String str = this.attachmentName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.attachmentMime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.attachmentLocalPath;
        return ((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.reaction)) * 31) + Boolean.hashCode(this.isError)) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "MessageEntity(id=" + this.id + ", conversationId=" + this.conversationId + ", role=" + this.role + ", text=" + this.text + ", speedMode=" + this.speedMode + ", attachmentName=" + this.attachmentName + ", attachmentMime=" + this.attachmentMime + ", attachmentLocalPath=" + this.attachmentLocalPath + ", reaction=" + this.reaction + ", isError=" + this.isError + ", createdAt=" + this.createdAt + ")";
    }

    public MessageEntity(String id, String conversationId, String role, String text, String speedMode, String str, String str2, String str3, int i, boolean z, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        this.id = id;
        this.conversationId = conversationId;
        this.role = role;
        this.text = text;
        this.speedMode = speedMode;
        this.attachmentName = str;
        this.attachmentMime = str2;
        this.attachmentLocalPath = str3;
        this.reaction = i;
        this.isError = z;
        this.createdAt = j;
    }

    public final String getId() {
        return this.id;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getText() {
        return this.text;
    }

    public /* synthetic */ MessageEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, boolean z, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? "SMART" : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8, (i2 & 256) != 0 ? 0 : i, (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? System.currentTimeMillis() : j);
    }

    public final String getSpeedMode() {
        return this.speedMode;
    }

    public final String getAttachmentName() {
        return this.attachmentName;
    }

    public final String getAttachmentMime() {
        return this.attachmentMime;
    }

    public final String getAttachmentLocalPath() {
        return this.attachmentLocalPath;
    }

    public final int getReaction() {
        return this.reaction;
    }

    public final boolean isError() {
        return this.isError;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }
}
