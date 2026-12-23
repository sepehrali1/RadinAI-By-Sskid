package com.google.firebase.appcheck.debug.internal;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.AppCheckProvider;
import com.google.firebase.appcheck.AppCheckToken;
import com.google.firebase.appcheck.debug.InternalDebugSecretProvider;
import com.google.firebase.appcheck.internal.AppCheckTokenResponse;
import com.google.firebase.appcheck.internal.DefaultAppCheckToken;
import com.google.firebase.appcheck.internal.NetworkClient;
import com.google.firebase.appcheck.internal.RetryManager;
import com.google.firebase.inject.Provider;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class DebugAppCheckProvider implements AppCheckProvider {
    private static final String TAG = "com.google.firebase.appcheck.debug.internal.DebugAppCheckProvider";
    private static final String UTF_8 = "UTF-8";
    private final Executor blockingExecutor;
    private final Task<String> debugSecretTask;
    private final Executor liteExecutor;
    private final NetworkClient networkClient;
    private final RetryManager retryManager;

    public DebugAppCheckProvider(FirebaseApp firebaseApp, Provider<InternalDebugSecretProvider> provider, Executor executor, Executor executor2, Executor executor3) {
        Task<String> taskForResult;
        Preconditions.checkNotNull(firebaseApp);
        this.networkClient = new NetworkClient(firebaseApp);
        this.liteExecutor = executor;
        this.blockingExecutor = executor3;
        this.retryManager = new RetryManager();
        String debugSecret = provider.get() != null ? provider.get().getDebugSecret() : null;
        if (debugSecret == null) {
            taskForResult = determineDebugSecret(firebaseApp, executor2);
        } else {
            taskForResult = Tasks.forResult(debugSecret);
        }
        this.debugSecretTask = taskForResult;
        taskForResult.addOnSuccessListener(executor, new OnSuccessListener() { // from class: com.google.firebase.appcheck.debug.internal.DebugAppCheckProvider$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f$0.logDebugSecret((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logDebugSecret(String str) {
        Log.d(TAG, String.format("Firebase App Check debug token: %s%n%nTo use this token for app debugging, register it with your project.%n%nYou can do so in the Firebase Console: %n%s%n%nOr using the Firebase CLI: %nfirebase appcheck:debugtokens:create %s --project %s --app %s%n%nNote: To keep your project secure, please revoke and delete this token using the %nFirebase Console or the CLI (`firebase appcheck:debugtokens:delete`) when you finish debugging.%n%nWarning: This debug token is a secret and should not be shared or uploaded to source code.%n%nDebug Token Guide: https://firebase.google.com/docs/app-check/ios/debug-provider%nFirebase CLI install instructions: https://firebase.google.com/docs/cli", str, getConsoleUrl(), str, this.networkClient.getProjectId(), this.networkClient.getAppId()));
    }

    DebugAppCheckProvider(String str, NetworkClient networkClient, Executor executor, Executor executor2, RetryManager retryManager) {
        this.networkClient = networkClient;
        this.liteExecutor = executor;
        this.blockingExecutor = executor2;
        this.retryManager = retryManager;
        this.debugSecretTask = Tasks.forResult(str);
    }

    static Task<String> determineDebugSecret(final FirebaseApp firebaseApp, Executor executor) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        executor.execute(new Runnable() { // from class: com.google.firebase.appcheck.debug.internal.DebugAppCheckProvider$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                DebugAppCheckProvider.lambda$determineDebugSecret$0(firebaseApp, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    static /* synthetic */ void lambda$determineDebugSecret$0(FirebaseApp firebaseApp, TaskCompletionSource taskCompletionSource) {
        StorageHelper storageHelper = new StorageHelper(firebaseApp.getApplicationContext(), firebaseApp.getPersistenceKey());
        String strRetrieveDebugSecret = storageHelper.retrieveDebugSecret();
        if (strRetrieveDebugSecret == null) {
            strRetrieveDebugSecret = UUID.randomUUID().toString();
            storageHelper.saveDebugSecret(strRetrieveDebugSecret);
        }
        taskCompletionSource.setResult(strRetrieveDebugSecret);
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
        return this.debugSecretTask.onSuccessTask(this.liteExecutor, new SuccessContinuation() { // from class: com.google.firebase.appcheck.debug.internal.DebugAppCheckProvider$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return this.f$0.m9005x8738f428(z, (String) obj);
            }
        }).onSuccessTask(this.liteExecutor, new SuccessContinuation() { // from class: com.google.firebase.appcheck.debug.internal.DebugAppCheckProvider$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return Tasks.forResult(DefaultAppCheckToken.constructFromAppCheckTokenResponse((AppCheckTokenResponse) obj));
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getToken$3$com-google-firebase-appcheck-debug-internal-DebugAppCheckProvider, reason: not valid java name */
    /* synthetic */ Task m9005x8738f428(boolean z, final String str) throws Exception {
        final ExchangeDebugTokenRequest exchangeDebugTokenRequest = new ExchangeDebugTokenRequest(str, z);
        return Tasks.call(this.blockingExecutor, new Callable() { // from class: com.google.firebase.appcheck.debug.internal.DebugAppCheckProvider$$ExternalSyntheticLambda4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m9003xcfb5fca6(exchangeDebugTokenRequest);
            }
        }).addOnFailureListener(this.liteExecutor, new OnFailureListener() { // from class: com.google.firebase.appcheck.debug.internal.DebugAppCheckProvider$$ExternalSyntheticLambda5
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.f$0.m9004xab777867(str, exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getToken$1$com-google-firebase-appcheck-debug-internal-DebugAppCheckProvider, reason: not valid java name */
    /* synthetic */ AppCheckTokenResponse m9003xcfb5fca6(ExchangeDebugTokenRequest exchangeDebugTokenRequest) throws Exception {
        return this.networkClient.exchangeAttestationForAppCheckToken(exchangeDebugTokenRequest.toJsonString().getBytes(UTF_8), 2, this.retryManager);
    }

    /* JADX INFO: renamed from: lambda$getToken$2$com-google-firebase-appcheck-debug-internal-DebugAppCheckProvider, reason: not valid java name */
    /* synthetic */ void m9004xab777867(String str, Exception exc) {
        logDebugTokenExchangeError(str);
    }

    private void logDebugTokenExchangeError(String str) {
        String consoleUrl = getConsoleUrl();
        if (consoleUrl != null) {
            Log.w(TAG, "Failed to exchange debug token (" + str + "). If you haven't registered it, you can do so in the Firebase Console: " + consoleUrl);
        }
    }

    private String getConsoleUrl() {
        String projectId = this.networkClient.getProjectId();
        String appId = this.networkClient.getAppId();
        if (isNullOrEmpty(projectId) || isNullOrEmpty(appId)) {
            return null;
        }
        return "https://console.firebase.google.com/project/" + projectId + "/appcheck/apps?selectedAppId=" + appId;
    }

    private static boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }
}
