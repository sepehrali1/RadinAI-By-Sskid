package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.FirebaseApp;
import com.google.firebase.ai.ondevice.interop.FirebaseAIOnDeviceGenerativeModelFactory;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.inject.Provider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirebaseAIMultiResourceComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00128\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/ai/FirebaseAIMultiResourceComponent;", "", "app", "Lcom/google/firebase/FirebaseApp;", "blockingDispatcher", "Lkotlin/coroutines/CoroutineContext;", "appCheckProvider", "Lcom/google/firebase/inject/Provider;", "Lcom/google/firebase/appcheck/interop/InteropAppCheckTokenProvider;", "internalAuthProvider", "Lcom/google/firebase/auth/internal/InternalAuthProvider;", "onDeviceFactoryProvider", "Lcom/google/firebase/ai/ondevice/interop/FirebaseAIOnDeviceGenerativeModelFactory;", "<init>", "(Lcom/google/firebase/FirebaseApp;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/inject/Provider;Lcom/google/firebase/inject/Provider;Lcom/google/firebase/inject/Provider;)V", "getBlockingDispatcher", "()Lkotlin/coroutines/CoroutineContext;", "instances", "", "Lcom/google/firebase/ai/InstanceKey;", "Lcom/google/firebase/ai/FirebaseAI;", "get", "key", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class FirebaseAIMultiResourceComponent {
    private final FirebaseApp app;
    private final Provider<InteropAppCheckTokenProvider> appCheckProvider;
    private final CoroutineContext blockingDispatcher;
    private final Map<InstanceKey, FirebaseAI> instances;
    private final Provider<InternalAuthProvider> internalAuthProvider;
    private final Provider<FirebaseAIOnDeviceGenerativeModelFactory> onDeviceFactoryProvider;

    public FirebaseAIMultiResourceComponent(FirebaseApp app, @Blocking CoroutineContext blockingDispatcher, Provider<InteropAppCheckTokenProvider> appCheckProvider, Provider<InternalAuthProvider> internalAuthProvider, Provider<FirebaseAIOnDeviceGenerativeModelFactory> onDeviceFactoryProvider) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter(appCheckProvider, "appCheckProvider");
        Intrinsics.checkNotNullParameter(internalAuthProvider, "internalAuthProvider");
        Intrinsics.checkNotNullParameter(onDeviceFactoryProvider, "onDeviceFactoryProvider");
        this.app = app;
        this.blockingDispatcher = blockingDispatcher;
        this.appCheckProvider = appCheckProvider;
        this.internalAuthProvider = internalAuthProvider;
        this.onDeviceFactoryProvider = onDeviceFactoryProvider;
        this.instances = new LinkedHashMap();
    }

    public final CoroutineContext getBlockingDispatcher() {
        return this.blockingDispatcher;
    }

    public final FirebaseAI get(InstanceKey key) {
        FirebaseAI firebaseAI;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this) {
            Map<InstanceKey, FirebaseAI> map = this.instances;
            FirebaseAI firebaseAI2 = map.get(key);
            if (firebaseAI2 == null) {
                FirebaseAI firebaseAI3 = new FirebaseAI(this.app, key.getBackend(), this.blockingDispatcher, this.appCheckProvider, this.internalAuthProvider, this.onDeviceFactoryProvider, key.getUseLimitedUseAppCheckTokens());
                map.put(key, firebaseAI3);
                firebaseAI2 = firebaseAI3;
            }
            firebaseAI = firebaseAI2;
        }
        return firebaseAI;
    }
}
