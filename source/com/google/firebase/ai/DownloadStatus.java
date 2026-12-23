package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import com.google.firebase.ai.ondevice.interop.DownloadStatusInterop;
import com.google.firebase.ai.type.FirebaseAIException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnDeviceConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b'\u0018\u0000 \b2\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/google/firebase/ai/DownloadStatus;", "", "<init>", "()V", "DownloadStarted", "DownloadInProgress", "DownloadFailed", "DownloadCompleted", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class DownloadStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: OnDeviceConfig.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/ai/DownloadStatus$DownloadStarted;", "Lcom/google/firebase/ai/DownloadStatus;", "bytesToDownload", "", "<init>", "(J)V", "getBytesToDownload", "()J", "equals", "", "other", "", "hashCode", "", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class DownloadStarted extends DownloadStatus {
        private final long bytesToDownload;

        public DownloadStarted(long j) {
            this.bytesToDownload = j;
        }

        public final long getBytesToDownload() {
            return this.bytesToDownload;
        }

        public boolean equals(Object other) {
            return (other instanceof DownloadStarted) && this.bytesToDownload == ((DownloadStarted) other).bytesToDownload;
        }

        public int hashCode() {
            return Long.hashCode(this.bytesToDownload);
        }
    }

    /* JADX INFO: compiled from: OnDeviceConfig.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/ai/DownloadStatus$DownloadInProgress;", "Lcom/google/firebase/ai/DownloadStatus;", "totalBytesDownloaded", "", "<init>", "(J)V", "getTotalBytesDownloaded", "()J", "equals", "", "other", "", "hashCode", "", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class DownloadInProgress extends DownloadStatus {
        private final long totalBytesDownloaded;

        public DownloadInProgress(long j) {
            this.totalBytesDownloaded = j;
        }

        public final long getTotalBytesDownloaded() {
            return this.totalBytesDownloaded;
        }

        public boolean equals(Object other) {
            return (other instanceof DownloadInProgress) && this.totalBytesDownloaded == ((DownloadInProgress) other).totalBytesDownloaded;
        }

        public int hashCode() {
            return Long.hashCode(this.totalBytesDownloaded);
        }
    }

    /* JADX INFO: compiled from: OnDeviceConfig.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/ai/DownloadStatus$DownloadFailed;", "Lcom/google/firebase/ai/DownloadStatus;", "exception", "Lcom/google/firebase/ai/type/FirebaseAIException;", "<init>", "(Lcom/google/firebase/ai/type/FirebaseAIException;)V", "getException", "()Lcom/google/firebase/ai/type/FirebaseAIException;", "equals", "", "other", "", "hashCode", "", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class DownloadFailed extends DownloadStatus {
        private final FirebaseAIException exception;

        public DownloadFailed(FirebaseAIException exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        public final FirebaseAIException getException() {
            return this.exception;
        }

        public boolean equals(Object other) {
            return (other instanceof DownloadFailed) && Intrinsics.areEqual(this.exception, ((DownloadFailed) other).exception);
        }

        public int hashCode() {
            return this.exception.hashCode();
        }
    }

    /* JADX INFO: compiled from: OnDeviceConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/firebase/ai/DownloadStatus$DownloadCompleted;", "Lcom/google/firebase/ai/DownloadStatus;", "<init>", "()V", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class DownloadCompleted extends DownloadStatus {
        public static final DownloadCompleted INSTANCE = new DownloadCompleted();

        private DownloadCompleted() {
        }
    }

    /* JADX INFO: compiled from: OnDeviceConfig.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/firebase/ai/DownloadStatus$Companion;", "", "<init>", "()V", "fromInterop", "Lcom/google/firebase/ai/DownloadStatus;", NotificationCompat.CATEGORY_STATUS, "Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop;", "fromInterop$com_google_firebase_ai_logic_firebase_ai", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DownloadStatus fromInterop$com_google_firebase_ai_logic_firebase_ai(DownloadStatusInterop status) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (status instanceof DownloadStatusInterop.DownloadStarted) {
                return new DownloadStarted(((DownloadStatusInterop.DownloadStarted) status).getBytesToDownload());
            }
            if (status instanceof DownloadStatusInterop.DownloadInProgress) {
                return new DownloadInProgress(((DownloadStatusInterop.DownloadInProgress) status).getTotalBytesDownloaded());
            }
            if (status instanceof DownloadStatusInterop.DownloadCompleted) {
                return DownloadCompleted.INSTANCE;
            }
            if (status instanceof DownloadStatusInterop.DownloadFailed) {
                return new DownloadFailed(FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(((DownloadStatusInterop.DownloadFailed) status).getException()));
            }
            return new DownloadFailed(FirebaseAIException.INSTANCE.from$com_google_firebase_ai_logic_firebase_ai(new IllegalStateException("Unknown download status")));
        }
    }
}
