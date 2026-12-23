package com.google.firebase.appcheck.recaptcha.internal;

import dagger.assisted.Assisted;
import dagger.assisted.AssistedFactory;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public final class ProviderMultiResourceComponent {
    private final Map<String, RecaptchaAppCheckProvider> instances = new ConcurrentHashMap();
    private final RecaptchaAppCheckProviderFactory providerFactory;

    @AssistedFactory
    interface RecaptchaAppCheckProviderFactory {
        RecaptchaAppCheckProvider create(@Assisted String str);
    }

    @Inject
    ProviderMultiResourceComponent(RecaptchaAppCheckProviderFactory recaptchaAppCheckProviderFactory) {
        this.providerFactory = recaptchaAppCheckProviderFactory;
    }

    public RecaptchaAppCheckProvider get(String str) {
        RecaptchaAppCheckProvider recaptchaAppCheckProviderCreate;
        RecaptchaAppCheckProvider recaptchaAppCheckProvider = this.instances.get(str);
        if (recaptchaAppCheckProvider != null) {
            return recaptchaAppCheckProvider;
        }
        synchronized (this.instances) {
            recaptchaAppCheckProviderCreate = this.instances.get(str);
            if (recaptchaAppCheckProviderCreate == null) {
                recaptchaAppCheckProviderCreate = this.providerFactory.create(str);
                this.instances.put(str, recaptchaAppCheckProviderCreate);
            }
        }
        return recaptchaAppCheckProviderCreate;
    }
}
