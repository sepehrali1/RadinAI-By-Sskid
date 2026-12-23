package com.google.firebase.appcheck.recaptcha.internal;

import com.google.firebase.FirebaseApp;
import dagger.BindsInstance;
import dagger.Component;
import dagger.Module;
import java.util.concurrent.Executor;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes5.dex */
@Component(modules = {MainModule.class})
@Singleton
public interface ProviderComponent {

    @Component.Builder
    public interface Builder {
        ProviderComponent build();

        @BindsInstance
        Builder setBlockingExecutor(Executor executor);

        @BindsInstance
        Builder setFirebaseApp(FirebaseApp firebaseApp);

        @BindsInstance
        Builder setLiteExecutor(Executor executor);
    }

    @Module
    public static abstract class MainModule {
    }

    ProviderMultiResourceComponent getMultiResourceComponent();
}
