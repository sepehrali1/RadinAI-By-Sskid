package com.google.firebase.ai.java;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.concurrent.futures.SuspendToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.ai.LiveGenerativeModel;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveModelFutures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \b2\u00020\u0001:\u0002\u0007\bB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\t"}, d2 = {"Lcom/google/firebase/ai/java/LiveModelFutures;", "", "<init>", "()V", "connect", "Lcom/google/common/util/concurrent/ListenableFuture;", "Lcom/google/firebase/ai/java/LiveSessionFutures;", "FuturesImpl", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class LiveModelFutures {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final LiveModelFutures from(LiveGenerativeModel liveGenerativeModel) {
        return INSTANCE.from(liveGenerativeModel);
    }

    public abstract ListenableFuture<LiveSessionFutures> connect();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LiveModelFutures.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/google/firebase/ai/java/LiveModelFutures$FuturesImpl;", "Lcom/google/firebase/ai/java/LiveModelFutures;", "model", "Lcom/google/firebase/ai/LiveGenerativeModel;", "<init>", "(Lcom/google/firebase/ai/LiveGenerativeModel;)V", "connect", "Lcom/google/common/util/concurrent/ListenableFuture;", "Lcom/google/firebase/ai/java/LiveSessionFutures;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final class FuturesImpl extends LiveModelFutures {
        private final LiveGenerativeModel model;

        public FuturesImpl(LiveGenerativeModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.model = model;
        }

        @Override // com.google.firebase.ai.java.LiveModelFutures
        public ListenableFuture<LiveSessionFutures> connect() {
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new LiveModelFutures$FuturesImpl$connect$1(this, null), 3, null);
        }
    }

    /* JADX INFO: compiled from: LiveModelFutures.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ai/java/LiveModelFutures$Companion;", "", "<init>", "()V", "from", "Lcom/google/firebase/ai/java/LiveModelFutures;", "model", "Lcom/google/firebase/ai/LiveGenerativeModel;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final LiveModelFutures from(LiveGenerativeModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            return new FuturesImpl(model);
        }
    }
}
