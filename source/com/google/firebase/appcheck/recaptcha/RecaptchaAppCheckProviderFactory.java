package com.google.firebase.appcheck.recaptcha;

import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.AppCheckProvider;
import com.google.firebase.appcheck.AppCheckProviderFactory;
import com.google.firebase.appcheck.recaptcha.internal.ProviderMultiResourceComponent;
import com.google.firebase.appcheck.recaptcha.internal.RecaptchaAppCheckProvider;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RecaptchaAppCheckProviderFactory implements AppCheckProviderFactory {
    private volatile RecaptchaAppCheckProvider provider;
    private final String siteKey;

    private RecaptchaAppCheckProviderFactory(String str) {
        this.siteKey = str;
    }

    public static RecaptchaAppCheckProviderFactory getInstance(String str) {
        Objects.requireNonNull(str, "siteKey cannot be null");
        return new RecaptchaAppCheckProviderFactory(str);
    }

    @Override // com.google.firebase.appcheck.AppCheckProviderFactory
    public AppCheckProvider create(FirebaseApp firebaseApp) {
        if (this.provider == null) {
            synchronized (this) {
                if (this.provider == null) {
                    this.provider = ((ProviderMultiResourceComponent) firebaseApp.get(ProviderMultiResourceComponent.class)).get(this.siteKey);
                    this.provider.initializeRecaptchaClient();
                }
            }
        }
        return this.provider;
    }
}
