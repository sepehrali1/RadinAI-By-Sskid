package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import com.google.firebase.ai.ondevice.interop.OnDeviceModelStatusInterop;
import com.google.firebase.firestore.model.Values;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnDeviceConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/google/firebase/ai/OnDeviceModelStatus;", "", Values.VECTOR_MAP_VECTORS_KEY, "", "<init>", "(Ljava/lang/String;)V", "toString", "equals", "", "other", "hashCode", "", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class OnDeviceModelStatus {
    private final String value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final OnDeviceModelStatus UNAVAILABLE = new OnDeviceModelStatus("UNAVAILABLE");
    public static final OnDeviceModelStatus DOWNLOADABLE = new OnDeviceModelStatus("DOWNLOADABLE");
    public static final OnDeviceModelStatus DOWNLOADING = new OnDeviceModelStatus("DOWNLOADING");
    public static final OnDeviceModelStatus AVAILABLE = new OnDeviceModelStatus("AVAILABLE");

    private OnDeviceModelStatus(String str) {
        this.value = str;
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        return (other instanceof OnDeviceModelStatus) && Intrinsics.areEqual(this.value, ((OnDeviceModelStatus) other).value);
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    /* JADX INFO: compiled from: OnDeviceConfig.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/google/firebase/ai/OnDeviceModelStatus$Companion;", "", "<init>", "()V", "UNAVAILABLE", "Lcom/google/firebase/ai/OnDeviceModelStatus;", "DOWNLOADABLE", "DOWNLOADING", "AVAILABLE", "fromInterop", NotificationCompat.CATEGORY_STATUS, "Lcom/google/firebase/ai/ondevice/interop/OnDeviceModelStatusInterop;", "fromInterop$com_google_firebase_ai_logic_firebase_ai", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OnDeviceModelStatus fromInterop$com_google_firebase_ai_logic_firebase_ai(OnDeviceModelStatusInterop status) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (Intrinsics.areEqual(status, OnDeviceModelStatusInterop.UNAVAILABLE)) {
                return OnDeviceModelStatus.UNAVAILABLE;
            }
            if (Intrinsics.areEqual(status, OnDeviceModelStatusInterop.DOWNLOADABLE)) {
                return OnDeviceModelStatus.DOWNLOADABLE;
            }
            if (Intrinsics.areEqual(status, OnDeviceModelStatusInterop.DOWNLOADING)) {
                return OnDeviceModelStatus.DOWNLOADING;
            }
            return Intrinsics.areEqual(status, OnDeviceModelStatusInterop.AVAILABLE) ? OnDeviceModelStatus.AVAILABLE : OnDeviceModelStatus.UNAVAILABLE;
        }
    }
}
