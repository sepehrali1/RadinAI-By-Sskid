package com.google.firebase.appcheck.recaptcha.internal;

import dagger.internal.InstanceFactory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ProviderMultiResourceComponent_RecaptchaAppCheckProviderFactory_Impl implements ProviderMultiResourceComponent.RecaptchaAppCheckProviderFactory {
    private final RecaptchaAppCheckProvider_Factory delegateFactory;

    ProviderMultiResourceComponent_RecaptchaAppCheckProviderFactory_Impl(RecaptchaAppCheckProvider_Factory recaptchaAppCheckProvider_Factory) {
        this.delegateFactory = recaptchaAppCheckProvider_Factory;
    }

    @Override // com.google.firebase.appcheck.recaptcha.internal.ProviderMultiResourceComponent.RecaptchaAppCheckProviderFactory
    public RecaptchaAppCheckProvider create(String str) {
        return this.delegateFactory.get(str);
    }

    public static Provider<ProviderMultiResourceComponent.RecaptchaAppCheckProviderFactory> create(RecaptchaAppCheckProvider_Factory recaptchaAppCheckProvider_Factory) {
        return InstanceFactory.create(new ProviderMultiResourceComponent_RecaptchaAppCheckProviderFactory_Impl(recaptchaAppCheckProvider_Factory));
    }

    public static dagger.internal.Provider<ProviderMultiResourceComponent.RecaptchaAppCheckProviderFactory> createFactoryProvider(RecaptchaAppCheckProvider_Factory recaptchaAppCheckProvider_Factory) {
        return InstanceFactory.create(new ProviderMultiResourceComponent_RecaptchaAppCheckProviderFactory_Impl(recaptchaAppCheckProvider_Factory));
    }
}
