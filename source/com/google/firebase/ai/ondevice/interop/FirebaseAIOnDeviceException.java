package com.google.firebase.ai.ondevice.interop;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import io.ktor.http.ContentType;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirebaseAIOnDeviceException.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b&\u0018\u0000 \t2\u00060\u0001j\u0002`\u0002:\u0001\tB\u001d\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", ContentType.Message.TYPE, "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Companion", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class FirebaseAIOnDeviceException extends RuntimeException {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseAIOnDeviceException(String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public /* synthetic */ FirebaseAIOnDeviceException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }

    /* JADX INFO: compiled from: FirebaseAIOnDeviceException.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b¨\u0006\t"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceException$Companion;", "", "<init>", "()V", "from", "Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceException;", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FirebaseAIOnDeviceException from(Exception cause) throws Exception {
            Intrinsics.checkNotNullParameter(cause, "cause");
            if (cause instanceof FirebaseAIOnDeviceException) {
                return (FirebaseAIOnDeviceException) cause;
            }
            if (cause instanceof CancellationException) {
                throw cause;
            }
            return new FirebaseAIOnDeviceUnknownException("Something unexpected happened.", cause);
        }
    }
}
