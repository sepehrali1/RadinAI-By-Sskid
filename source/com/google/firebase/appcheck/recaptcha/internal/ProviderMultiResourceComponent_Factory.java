package com.google.firebase.appcheck.recaptcha.internal;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ProviderMultiResourceComponent_Factory implements Factory<ProviderMultiResourceComponent> {
    private final Provider<ProviderMultiResourceComponent.RecaptchaAppCheckProviderFactory> providerFactoryProvider;

    private ProviderMultiResourceComponent_Factory(Provider<ProviderMultiResourceComponent.RecaptchaAppCheckProviderFactory> provider) {
        this.providerFactoryProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ProviderMultiResourceComponent get() {
        return newInstance(this.providerFactoryProvider.get());
    }

    public static ProviderMultiResourceComponent_Factory create(Provider<ProviderMultiResourceComponent.RecaptchaAppCheckProviderFactory> provider) {
        return new ProviderMultiResourceComponent_Factory(provider);
    }

    public static ProviderMultiResourceComponent newInstance(Object obj) {
        return new ProviderMultiResourceComponent((ProviderMultiResourceComponent.RecaptchaAppCheckProviderFactory) obj);
    }
}
