package com.google.firebase.appcheck.recaptcha.internal;

import com.google.firebase.FirebaseApp;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class DaggerProviderComponent {
    private DaggerProviderComponent() {
    }

    public static ProviderComponent.Builder builder() {
        return new Builder();
    }

    private static final class Builder implements ProviderComponent.Builder {
        private Executor setBlockingExecutor;
        private FirebaseApp setFirebaseApp;
        private Executor setLiteExecutor;

        private Builder() {
        }

        @Override // com.google.firebase.appcheck.recaptcha.internal.ProviderComponent.Builder
        public Builder setFirebaseApp(FirebaseApp firebaseApp) {
            this.setFirebaseApp = (FirebaseApp) Preconditions.checkNotNull(firebaseApp);
            return this;
        }

        @Override // com.google.firebase.appcheck.recaptcha.internal.ProviderComponent.Builder
        public Builder setLiteExecutor(Executor executor) {
            this.setLiteExecutor = (Executor) Preconditions.checkNotNull(executor);
            return this;
        }

        @Override // com.google.firebase.appcheck.recaptcha.internal.ProviderComponent.Builder
        public Builder setBlockingExecutor(Executor executor) {
            this.setBlockingExecutor = (Executor) Preconditions.checkNotNull(executor);
            return this;
        }

        @Override // com.google.firebase.appcheck.recaptcha.internal.ProviderComponent.Builder
        public ProviderComponent build() {
            Preconditions.checkBuilderRequirement(this.setFirebaseApp, FirebaseApp.class);
            Preconditions.checkBuilderRequirement(this.setLiteExecutor, Executor.class);
            Preconditions.checkBuilderRequirement(this.setBlockingExecutor, Executor.class);
            return new ProviderComponentImpl(this.setFirebaseApp, this.setLiteExecutor, this.setBlockingExecutor);
        }
    }

    private static final class ProviderComponentImpl implements ProviderComponent {
        private final ProviderComponentImpl providerComponentImpl = this;
        Provider<ProviderMultiResourceComponent> providerMultiResourceComponentProvider;
        RecaptchaAppCheckProvider_Factory recaptchaAppCheckProvider;
        Provider<ProviderMultiResourceComponent.RecaptchaAppCheckProviderFactory> recaptchaAppCheckProviderFactoryProvider;
        Provider<Executor> setBlockingExecutorProvider;
        Provider<FirebaseApp> setFirebaseAppProvider;
        Provider<Executor> setLiteExecutorProvider;

        ProviderComponentImpl(FirebaseApp firebaseApp, Executor executor, Executor executor2) {
            initialize(firebaseApp, executor, executor2);
        }

        private void initialize(FirebaseApp firebaseApp, Executor executor, Executor executor2) {
            this.setFirebaseAppProvider = InstanceFactory.create(firebaseApp);
            this.setLiteExecutorProvider = InstanceFactory.create(executor);
            Factory factoryCreate = InstanceFactory.create(executor2);
            this.setBlockingExecutorProvider = factoryCreate;
            RecaptchaAppCheckProvider_Factory recaptchaAppCheckProvider_FactoryCreate = RecaptchaAppCheckProvider_Factory.create(this.setFirebaseAppProvider, this.setLiteExecutorProvider, factoryCreate);
            this.recaptchaAppCheckProvider = recaptchaAppCheckProvider_FactoryCreate;
            Provider<ProviderMultiResourceComponent.RecaptchaAppCheckProviderFactory> providerCreateFactoryProvider = ProviderMultiResourceComponent_RecaptchaAppCheckProviderFactory_Impl.createFactoryProvider(recaptchaAppCheckProvider_FactoryCreate);
            this.recaptchaAppCheckProviderFactoryProvider = providerCreateFactoryProvider;
            this.providerMultiResourceComponentProvider = DoubleCheck.provider((Provider) ProviderMultiResourceComponent_Factory.create(providerCreateFactoryProvider));
        }

        @Override // com.google.firebase.appcheck.recaptcha.internal.ProviderComponent
        public ProviderMultiResourceComponent getMultiResourceComponent() {
            return this.providerMultiResourceComponentProvider.get();
        }
    }
}
