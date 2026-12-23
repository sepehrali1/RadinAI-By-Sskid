package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.GenerativeBackend;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirebaseAIMultiResourceComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/google/firebase/ai/InstanceKey;", "", "backend", "Lcom/google/firebase/ai/type/GenerativeBackend;", "useLimitedUseAppCheckTokens", "", "<init>", "(Lcom/google/firebase/ai/type/GenerativeBackend;Z)V", "getBackend", "()Lcom/google/firebase/ai/type/GenerativeBackend;", "getUseLimitedUseAppCheckTokens", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class InstanceKey {
    private final GenerativeBackend backend;
    private final boolean useLimitedUseAppCheckTokens;

    public static /* synthetic */ InstanceKey copy$default(InstanceKey instanceKey, GenerativeBackend generativeBackend, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            generativeBackend = instanceKey.backend;
        }
        if ((i & 2) != 0) {
            z = instanceKey.useLimitedUseAppCheckTokens;
        }
        return instanceKey.copy(generativeBackend, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GenerativeBackend getBackend() {
        return this.backend;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUseLimitedUseAppCheckTokens() {
        return this.useLimitedUseAppCheckTokens;
    }

    public final InstanceKey copy(GenerativeBackend backend, boolean useLimitedUseAppCheckTokens) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        return new InstanceKey(backend, useLimitedUseAppCheckTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstanceKey)) {
            return false;
        }
        InstanceKey instanceKey = (InstanceKey) other;
        return Intrinsics.areEqual(this.backend, instanceKey.backend) && this.useLimitedUseAppCheckTokens == instanceKey.useLimitedUseAppCheckTokens;
    }

    public int hashCode() {
        return (this.backend.hashCode() * 31) + Boolean.hashCode(this.useLimitedUseAppCheckTokens);
    }

    public String toString() {
        return "InstanceKey(backend=" + this.backend + ", useLimitedUseAppCheckTokens=" + this.useLimitedUseAppCheckTokens + ')';
    }

    public InstanceKey(GenerativeBackend backend, boolean z) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.backend = backend;
        this.useLimitedUseAppCheckTokens = z;
    }

    public final GenerativeBackend getBackend() {
        return this.backend;
    }

    public final boolean getUseLimitedUseAppCheckTokens() {
        return this.useLimitedUseAppCheckTokens;
    }
}
