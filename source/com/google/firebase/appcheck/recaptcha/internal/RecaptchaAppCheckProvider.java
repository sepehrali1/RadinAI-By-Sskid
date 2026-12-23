package com.google.firebase.appcheck.recaptcha.internal;

import android.app.Application;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.AppCheckProvider;
import com.google.firebase.appcheck.AppCheckToken;
import com.google.firebase.appcheck.internal.AppCheckTokenResponse;
import com.google.firebase.appcheck.internal.DefaultAppCheckToken;
import com.google.firebase.appcheck.internal.NetworkClient;
import com.google.firebase.appcheck.internal.RetryManager;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class RecaptchaAppCheckProvider implements AppCheckProvider {
    private static final String TAG = "rCEAppCheckProvider";
    private Application application;
    private final Executor blockingExecutor;
    private final Executor liteExecutor;
    private final NetworkClient networkClient;
    private final RecaptchaAction recaptchaAction;
    private volatile Task<RecaptchaTasksClient> recaptchaTasksClientTask;
    private final RetryManager retryManager;
    private String siteKey;

    @AssistedInject
    public RecaptchaAppCheckProvider(FirebaseApp firebaseApp, @Assisted String str, Executor executor, Executor executor2) {
        this.recaptchaAction = RecaptchaAction.custom("fire_app_check");
        this.application = (Application) firebaseApp.getApplicationContext();
        this.siteKey = str;
        this.liteExecutor = executor;
        this.blockingExecutor = executor2;
        this.retryManager = new RetryManager();
        this.networkClient = new NetworkClient(firebaseApp);
    }

    RecaptchaAppCheckProvider(Executor executor, Executor executor2, RetryManager retryManager, NetworkClient networkClient, RecaptchaTasksClient recaptchaTasksClient) {
        this.recaptchaAction = RecaptchaAction.custom("fire_app_check");
        this.liteExecutor = executor;
        this.blockingExecutor = executor2;
        this.retryManager = retryManager;
        this.networkClient = networkClient;
        this.recaptchaTasksClientTask = Tasks.forResult(recaptchaTasksClient);
    }

    public void initializeRecaptchaClient() {
        if (this.recaptchaTasksClientTask == null) {
            synchronized (this) {
                if (this.recaptchaTasksClientTask == null) {
                    Log.d(TAG, "Initializing RecaptchaTasksClient for siteKey: " + this.siteKey);
                    this.recaptchaTasksClientTask = Recaptcha.fetchTaskClient(this.application, this.siteKey);
                }
            }
        }
    }

    @Override // com.google.firebase.appcheck.AppCheckProvider
    public Task<AppCheckToken> getToken() {
        return getToken(false);
    }

    @Override // com.google.firebase.appcheck.AppCheckProvider
    public Task<AppCheckToken> getLimitedUseToken() {
        return getToken(true);
    }

    private Task<AppCheckToken> getToken(final boolean z) {
        return getRecaptchaAttestation().addOnFailureListener(this.liteExecutor, new OnFailureListener() { // from class: com.google.firebase.appcheck.recaptcha.internal.RecaptchaAppCheckProvider$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                Log.w(RecaptchaAppCheckProvider.TAG, "Failed to obtain reCAPTCHA client", exc);
            }
        }).onSuccessTask(this.liteExecutor, new SuccessContinuation() { // from class: com.google.firebase.appcheck.recaptcha.internal.RecaptchaAppCheckProvider$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.f$0.m9017xde38c0e7(z, (String) obj);
            }
        }).addOnFailureListener(this.liteExecutor, new OnFailureListener() { // from class: com.google.firebase.appcheck.recaptcha.internal.RecaptchaAppCheckProvider$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                Log.w(RecaptchaAppCheckProvider.TAG, "Failed to exchange attestation for token", exc);
            }
        }).onSuccessTask(this.liteExecutor, new SuccessContinuation() { // from class: com.google.firebase.appcheck.recaptcha.internal.RecaptchaAppCheckProvider$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return Tasks.forResult(DefaultAppCheckToken.constructFromAppCheckTokenResponse((AppCheckTokenResponse) obj));
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getToken$2$com-google-firebase-appcheck-recaptcha-internal-RecaptchaAppCheckProvider, reason: not valid java name */
    /* synthetic */ Task m9017xde38c0e7(boolean z, String str) throws Exception {
        final ExchangeRecaptchaTokenRequest exchangeRecaptchaTokenRequest = new ExchangeRecaptchaTokenRequest(str, z);
        return Tasks.call(this.blockingExecutor, new Callable() { // from class: com.google.firebase.appcheck.recaptcha.internal.RecaptchaAppCheckProvider$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m9016xaa8a9626(exchangeRecaptchaTokenRequest);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getToken$1$com-google-firebase-appcheck-recaptcha-internal-RecaptchaAppCheckProvider, reason: not valid java name */
    /* synthetic */ AppCheckTokenResponse m9016xaa8a9626(ExchangeRecaptchaTokenRequest exchangeRecaptchaTokenRequest) throws Exception {
        return this.networkClient.exchangeAttestationForAppCheckToken(exchangeRecaptchaTokenRequest.toJsonString().getBytes(StandardCharsets.UTF_8), 4, this.retryManager);
    }

    private Task<String> getRecaptchaAttestation() {
        return this.recaptchaTasksClientTask.continueWithTask(this.blockingExecutor, new Continuation() { // from class: com.google.firebase.appcheck.recaptcha.internal.RecaptchaAppCheckProvider$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f$0.m9015x352cc3ac(task);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getRecaptchaAttestation$5$com-google-firebase-appcheck-recaptcha-internal-RecaptchaAppCheckProvider, reason: not valid java name */
    /* synthetic */ Task m9015x352cc3ac(Task task) throws Exception {
        if (task.isSuccessful()) {
            return ((RecaptchaTasksClient) task.getResult()).executeTask(this.recaptchaAction);
        }
        Log.w(TAG, "Recaptcha task failed", task.getException());
        return Tasks.forException((Exception) Objects.requireNonNull(task.getException()));
    }
}
