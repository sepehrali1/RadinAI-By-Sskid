package com.google.firebase.ai.ondevice.interop;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadStatusInterop.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop;", "", "<init>", "()V", "DownloadStarted", "DownloadInProgress", "DownloadFailed", "DownloadCompleted", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public class DownloadStatusInterop {

    /* JADX INFO: compiled from: DownloadStatusInterop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop$DownloadCompleted;", "Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop;", "<init>", "()V", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class DownloadCompleted extends DownloadStatusInterop {
    }

    /* JADX INFO: compiled from: DownloadStatusInterop.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop$DownloadStarted;", "Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop;", "bytesToDownload", "", "<init>", "(J)V", "getBytesToDownload", "()J", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class DownloadStarted extends DownloadStatusInterop {
        private final long bytesToDownload;

        public DownloadStarted(long j) {
            this.bytesToDownload = j;
        }

        public final long getBytesToDownload() {
            return this.bytesToDownload;
        }
    }

    /* JADX INFO: compiled from: DownloadStatusInterop.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop$DownloadInProgress;", "Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop;", "totalBytesDownloaded", "", "<init>", "(J)V", "getTotalBytesDownloaded", "()J", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class DownloadInProgress extends DownloadStatusInterop {
        private final long totalBytesDownloaded;

        public DownloadInProgress(long j) {
            this.totalBytesDownloaded = j;
        }

        public final long getTotalBytesDownloaded() {
            return this.totalBytesDownloaded;
        }
    }

    /* JADX INFO: compiled from: DownloadStatusInterop.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop$DownloadFailed;", "Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop;", "exception", "Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceException;", "<init>", "(Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceException;)V", "getException", "()Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceException;", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class DownloadFailed extends DownloadStatusInterop {
        private final FirebaseAIOnDeviceException exception;

        public DownloadFailed(FirebaseAIOnDeviceException exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        public final FirebaseAIOnDeviceException getException() {
            return this.exception;
        }
    }
}
