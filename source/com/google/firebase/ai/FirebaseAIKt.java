package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.Firebase;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseKt;
import com.google.firebase.ai.type.GenerativeBackend;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirebaseAI.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000b"}, d2 = {"ai", "Lcom/google/firebase/ai/FirebaseAI;", "Lcom/google/firebase/Firebase;", "getAi", "(Lcom/google/firebase/Firebase;)Lcom/google/firebase/ai/FirebaseAI;", "app", "Lcom/google/firebase/FirebaseApp;", "backend", "Lcom/google/firebase/ai/type/GenerativeBackend;", "useLimitedUseAppCheckTokens", "", "com.google.firebase-ai-logic-firebase-ai"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class FirebaseAIKt {
    public static final FirebaseAI getAi(Firebase firebase2) {
        Intrinsics.checkNotNullParameter(firebase2, "<this>");
        return FirebaseAI.INSTANCE.getInstance();
    }

    public static /* synthetic */ FirebaseAI ai$default(Firebase firebase2, FirebaseApp firebaseApp, GenerativeBackend generativeBackend, int i, Object obj) {
        if ((i & 1) != 0) {
            firebaseApp = FirebaseKt.getApp(Firebase.INSTANCE);
        }
        if ((i & 2) != 0) {
            generativeBackend = GenerativeBackend.INSTANCE.googleAI();
        }
        return ai(firebase2, firebaseApp, generativeBackend);
    }

    public static final FirebaseAI ai(Firebase firebase2, FirebaseApp app, GenerativeBackend backend) {
        Intrinsics.checkNotNullParameter(firebase2, "<this>");
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(backend, "backend");
        return FirebaseAI.INSTANCE.getInstance(app, backend);
    }

    public static /* synthetic */ FirebaseAI ai$default(Firebase firebase2, FirebaseApp firebaseApp, GenerativeBackend generativeBackend, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            firebaseApp = FirebaseKt.getApp(Firebase.INSTANCE);
        }
        if ((i & 2) != 0) {
            generativeBackend = GenerativeBackend.INSTANCE.googleAI();
        }
        return ai(firebase2, firebaseApp, generativeBackend, z);
    }

    public static final FirebaseAI ai(Firebase firebase2, FirebaseApp app, GenerativeBackend backend, boolean z) {
        Intrinsics.checkNotNullParameter(firebase2, "<this>");
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(backend, "backend");
        return FirebaseAI.INSTANCE.getInstance(app, backend, z);
    }
}
