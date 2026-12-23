package com.google.firebase.appcheck.recaptcha.internal;

import com.google.firebase.FirebaseApp;
import dagger.internal.Provider;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class RecaptchaAppCheckProvider_Factory {
    private final Provider<Executor> blockingExecutorProvider;
    private final Provider<FirebaseApp> firebaseAppProvider;
    private final Provider<Executor> liteExecutorProvider;

    private RecaptchaAppCheckProvider_Factory(Provider<FirebaseApp> provider, Provider<Executor> provider2, Provider<Executor> provider3) {
        this.firebaseAppProvider = provider;
        this.liteExecutorProvider = provider2;
        this.blockingExecutorProvider = provider3;
    }

    public RecaptchaAppCheckProvider get(String str) {
        return newInstance(this.firebaseAppProvider.get(), str, this.liteExecutorProvider.get(), this.blockingExecutorProvider.get());
    }

    public static RecaptchaAppCheckProvider_Factory create(Provider<FirebaseApp> provider, Provider<Executor> provider2, Provider<Executor> provider3) {
        return new RecaptchaAppCheckProvider_Factory(provider, provider2, provider3);
    }

    public static RecaptchaAppCheckProvider newInstance(FirebaseApp firebaseApp, String str, Executor executor, Executor executor2) {
        return new RecaptchaAppCheckProvider(firebaseApp, str, executor, executor2);
    }
}
