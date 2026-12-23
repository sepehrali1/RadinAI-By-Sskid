package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, d2 = {"Lcom/example/data/model/PendingAttachment;", "", "uriString", "", "displayName", "mimeType", "sizeBytes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getUriString", "()Ljava/lang/String;", "getDisplayName", "getMimeType", "getSizeBytes", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class PendingAttachment {
    public static final int $stable = 0;
    private final String displayName;
    private final String mimeType;
    private final long sizeBytes;
    private final String uriString;

    public static /* synthetic */ PendingAttachment copy$default(PendingAttachment pendingAttachment, String str, String str2, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pendingAttachment.uriString;
        }
        if ((i & 2) != 0) {
            str2 = pendingAttachment.displayName;
        }
        if ((i & 4) != 0) {
            str3 = pendingAttachment.mimeType;
        }
        if ((i & 8) != 0) {
            j = pendingAttachment.sizeBytes;
        }
        String str4 = str3;
        return pendingAttachment.copy(str, str2, str4, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUriString() {
        return this.uriString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public final PendingAttachment copy(String uriString, String displayName, String mimeType, long sizeBytes) {
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        return new PendingAttachment(uriString, displayName, mimeType, sizeBytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingAttachment)) {
            return false;
        }
        PendingAttachment pendingAttachment = (PendingAttachment) other;
        return Intrinsics.areEqual(this.uriString, pendingAttachment.uriString) && Intrinsics.areEqual(this.displayName, pendingAttachment.displayName) && Intrinsics.areEqual(this.mimeType, pendingAttachment.mimeType) && this.sizeBytes == pendingAttachment.sizeBytes;
    }

    public int hashCode() {
        return (((((this.uriString.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + Long.hashCode(this.sizeBytes);
    }

    public String toString() {
        return "PendingAttachment(uriString=" + this.uriString + ", displayName=" + this.displayName + ", mimeType=" + this.mimeType + ", sizeBytes=" + this.sizeBytes + ")";
    }

    public PendingAttachment(String uriString, String displayName, String mimeType, long j) {
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.uriString = uriString;
        this.displayName = displayName;
        this.mimeType = mimeType;
        this.sizeBytes = j;
    }

    public /* synthetic */ PendingAttachment(String str, String str2, String str3, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? 0L : j);
    }

    public final String getUriString() {
        return this.uriString;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }
}
