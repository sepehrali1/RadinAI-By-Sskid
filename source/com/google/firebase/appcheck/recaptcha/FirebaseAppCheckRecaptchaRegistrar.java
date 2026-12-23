package com.google.firebase.appcheck.recaptcha;

import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.appcheck.recaptcha.internal.DaggerProviderComponent;
import com.google.firebase.appcheck.recaptcha.internal.ProviderMultiResourceComponent;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseAppCheckRecaptchaRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-app-check-recaptcha";

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        final Qualified qualified = Qualified.qualified(Lightweight.class, Executor.class);
        final Qualified qualified2 = Qualified.qualified(Blocking.class, Executor.class);
        return Arrays.asList(Component.builder(ProviderMultiResourceComponent.class).name(LIBRARY_NAME).add(Dependency.required((Class<?>) FirebaseApp.class)).add(Dependency.required((Qualified<?>) qualified)).add(Dependency.required((Qualified<?>) qualified2)).factory(new ComponentFactory() { // from class: com.google.firebase.appcheck.recaptcha.FirebaseAppCheckRecaptchaRegistrar$$ExternalSyntheticLambda0
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return DaggerProviderComponent.builder().setFirebaseApp((FirebaseApp) componentContainer.get(FirebaseApp.class)).setLiteExecutor((Executor) componentContainer.get(qualified)).setBlockingExecutor((Executor) componentContainer.get(qualified2)).build().getMultiResourceComponent();
            }
        }).build(), LibraryVersionComponent.create(LIBRARY_NAME, "20.0.0"));
    }
}
