package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceException;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.http.ContentType;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b&\u0018\u0000 \t2\u00060\u0001j\u0002`\u0002:\u0001\tB\u001d\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/google/firebase/ai/type/FirebaseAIException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", ContentType.Message.TYPE, "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class FirebaseAIException extends RuntimeException {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseAIException(String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public /* synthetic */ FirebaseAIException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }

    /* JADX INFO: compiled from: Exceptions.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ4\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0080@¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/google/firebase/ai/type/FirebaseAIException$Companion;", "", "<init>", "()V", "from", "Lcom/google/firebase/ai/type/FirebaseAIException;", "cause", "", "from$com_google_firebase_ai_logic_firebase_ai", "catchAsync", ExifInterface.GPS_DIRECTION_TRUE, "callback", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "catchAsync$com_google_firebase_ai_logic_firebase_ai", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "catch", "Lkotlin/Function0;", "catch$com_google_firebase_ai_logic_firebase_ai", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FirebaseAIException from$com_google_firebase_ai_logic_firebase_ai(Throwable cause) throws Throwable {
            Intrinsics.checkNotNullParameter(cause, "cause");
            if (cause instanceof FirebaseAIException) {
                return (FirebaseAIException) cause;
            }
            if (cause instanceof FirebaseAIOnDeviceException) {
                FirebaseAIOnDeviceException firebaseAIOnDeviceException = (FirebaseAIOnDeviceException) cause;
                if (firebaseAIOnDeviceException instanceof com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceNotAvailableException) {
                    return new FirebaseAIOnDeviceNotAvailableException((com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceNotAvailableException) cause);
                }
                if (firebaseAIOnDeviceException instanceof com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceInvalidRequestException) {
                    return new FirebaseAIOnDeviceInvalidRequestException((com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceInvalidRequestException) cause);
                }
                return new FirebaseAIOnDeviceUnknownException(firebaseAIOnDeviceException);
            }
            if (cause instanceof HttpRequestTimeoutException) {
                return new RequestTimeoutException("The request failed to complete in the allotted time.", null, null, 6, null);
            }
            if (cause instanceof CancellationException) {
                throw cause;
            }
            return new UnknownException("Something unexpected happened.", cause);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final <T> Object catchAsync$com_google_firebase_ai_logic_firebase_ai(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
            FirebaseAIException$Companion$catchAsync$1 firebaseAIException$Companion$catchAsync$1;
            if (continuation instanceof FirebaseAIException$Companion$catchAsync$1) {
                firebaseAIException$Companion$catchAsync$1 = (FirebaseAIException$Companion$catchAsync$1) continuation;
                if ((firebaseAIException$Companion$catchAsync$1.label & Integer.MIN_VALUE) != 0) {
                    firebaseAIException$Companion$catchAsync$1.label -= Integer.MIN_VALUE;
                } else {
                    firebaseAIException$Companion$catchAsync$1 = new FirebaseAIException$Companion$catchAsync$1(this, continuation);
                }
            } else {
                firebaseAIException$Companion$catchAsync$1 = new FirebaseAIException$Companion$catchAsync$1(this, continuation);
            }
            Object obj = firebaseAIException$Companion$catchAsync$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = firebaseAIException$Companion$catchAsync$1.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                firebaseAIException$Companion$catchAsync$1.label = 1;
                Object objInvoke = function1.invoke(firebaseAIException$Companion$catchAsync$1);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            } catch (Exception e) {
                throw from$com_google_firebase_ai_logic_firebase_ai(e);
            }
        }

        public final <T> T catch$com_google_firebase_ai_logic_firebase_ai(Function0<? extends T> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            try {
                return callback.invoke();
            } catch (Exception e) {
                throw from$com_google_firebase_ai_logic_firebase_ai(e);
            }
        }
    }
}
