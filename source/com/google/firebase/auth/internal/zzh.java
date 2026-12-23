package com.google.firebase.auth.internal;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzaib;
import com.google.android.gms.internal.p002firebaseauthapi.zzaio;
import com.google.android.gms.internal.p002firebaseauthapi.zzajz;
import com.google.android.gms.internal.p002firebaseauthapi.zzald;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseAuthMissingActivityForRecaptchaException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzh {
    private static final String zza = "zzh";
    private static final zzh zzb = new zzh();
    private String zzc;

    private zzh() {
    }

    public static zzh zzb() {
        return zzb;
    }

    public static /* synthetic */ void zzd(zzh zzhVar, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, RecaptchaAction recaptchaAction, String str, Activity activity, boolean z, boolean z2, zzci zzciVar, Task task) {
        if (!task.isSuccessful()) {
            Log.e(zza, "Failed to initialize reCAPTCHA config: ".concat(String.valueOf(task.getException().getMessage())));
        }
        if (firebaseAuth.zzA() == null || !firebaseAuth.zzA().zzf("PHONE_PROVIDER")) {
            zzhVar.zzj(firebaseAuth, str, activity, z, z2, zzciVar, taskCompletionSource);
        } else {
            firebaseAuth.zzA().zzb(firebaseAuth.getTenantId(), false, recaptchaAction).addOnSuccessListener(new zzd(zzhVar, taskCompletionSource)).addOnFailureListener(new zzc(zzhVar, firebaseAuth, str, activity, z, z2, zzciVar, taskCompletionSource));
        }
    }

    public static /* synthetic */ void zze(zzh zzhVar, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, zzci zzciVar, Activity activity, Task task) {
        if (!task.isSuccessful() || task.getResult() == null || TextUtils.isEmpty(((IntegrityTokenResponse) task.getResult()).token())) {
            Log.e(zza, "Play Integrity Token fetch failed, falling back to Recaptcha".concat(String.valueOf(task.getException() == null ? "" : task.getException().getMessage())));
            zzhVar.zzi(firebaseAuth, zzciVar, activity, taskCompletionSource);
        } else {
            zzm zzmVar = new zzm();
            zzmVar.zza(((IntegrityTokenResponse) task.getResult()).token());
            taskCompletionSource.trySetResult(zzmVar.zzd());
        }
    }

    public static boolean zzh(Exception exc) {
        if (exc instanceof FirebaseAuthMissingActivityForRecaptchaException) {
            return true;
        }
        return (exc instanceof FirebaseAuthException) && ((FirebaseAuthException) exc).getErrorCode().endsWith("UNAUTHORIZED_DOMAIN");
    }

    private final void zzi(FirebaseAuth firebaseAuth, zzci zzciVar, Activity activity, TaskCompletionSource taskCompletionSource) {
        Task task;
        if (activity == null) {
            taskCompletionSource.trySetException(new FirebaseAuthMissingActivityForRecaptchaException());
            return;
        }
        zzciVar.zzg(firebaseAuth.getApp().getApplicationContext(), firebaseAuth);
        Preconditions.checkNotNull(activity);
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        if (zzbe.zza().zzg(activity, taskCompletionSource2)) {
            Intent intent = new Intent("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            intent.setClass(activity, RecaptchaActivity.class);
            intent.setPackage(activity.getPackageName());
            intent.putExtra("com.google.firebase.auth.KEY_API_KEY", firebaseAuth.getApp().getOptions().getApiKey());
            if (!TextUtils.isEmpty(firebaseAuth.getTenantId())) {
                intent.putExtra("com.google.firebase.auth.KEY_TENANT_ID", firebaseAuth.getTenantId());
            }
            intent.putExtra("com.google.firebase.auth.internal.CLIENT_VERSION", zzaio.zza().zzb());
            intent.putExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME", firebaseAuth.getApp().getName());
            intent.putExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN", firebaseAuth.getCustomAuthDomain());
            activity.startActivity(intent);
            task = taskCompletionSource2.getTask();
        } else {
            task = Tasks.forException(zzaib.zza(new Status(17057, "reCAPTCHA flow already in progress")));
        }
        task.addOnSuccessListener(new zzg(this, taskCompletionSource)).addOnFailureListener(new zzf(this, taskCompletionSource));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(final FirebaseAuth firebaseAuth, String str, final Activity activity, boolean z, boolean z2, final zzci zzciVar, final TaskCompletionSource taskCompletionSource) {
        if (!z || z2) {
            zzi(firebaseAuth, zzciVar, activity, taskCompletionSource);
        } else {
            (!TextUtils.isEmpty(this.zzc) ? Tasks.forResult(new zzald(this.zzc)) : firebaseAuth.zzc()).continueWithTask(firebaseAuth.zzH(), new zze(this, str, IntegrityManagerFactory.create(firebaseAuth.getApp().getApplicationContext()))).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.firebase.auth.internal.zzb
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    zzh.zze(this.zza, taskCompletionSource, firebaseAuth, zzciVar, activity, task);
                }
            });
        }
    }

    public final Task zza(final FirebaseAuth firebaseAuth, final String str, final Activity activity, final boolean z, boolean z2, boolean z3, final RecaptchaAction recaptchaAction) {
        zzad zzadVar = (zzad) firebaseAuth.getFirebaseAuthSettings();
        final zzci zzciVarZzc = zzci.zzc();
        if (zzajz.zzh(firebaseAuth.getApp()) || zzadVar.zze()) {
            return Tasks.forResult(new zzm().zzd());
        }
        String str2 = zza;
        Log.i(str2, "ForceRecaptchaV2Flow from phoneAuthOptions = " + z2 + ", ForceRecaptchav2Flow from firebaseSettings = " + zzadVar.zzc());
        boolean z4 = true;
        if (!z2 && !zzadVar.zzc()) {
            z4 = false;
        }
        boolean z5 = z4;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Task taskZzb = zzciVarZzc.zzb();
        if (taskZzb != null) {
            if (taskZzb.isSuccessful()) {
                zzm zzmVar = new zzm();
                zzmVar.zzc((String) taskZzb.getResult());
                return Tasks.forResult(zzmVar.zzd());
            }
            Log.e(str2, "Error in previous reCAPTCHAV2 flow: ".concat(String.valueOf(taskZzb.getException().getMessage())));
            Log.e(str2, "Continuing with application verification as normal");
        }
        if (z5 || z3) {
            zzj(firebaseAuth, str, activity, z, z5, zzciVarZzc, taskCompletionSource);
        } else {
            Task<Void> taskInitializeRecaptchaConfig = firebaseAuth.initializeRecaptchaConfig();
            final boolean z6 = false;
            OnCompleteListener<Void> onCompleteListener = new OnCompleteListener() { // from class: com.google.firebase.auth.internal.zza
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    zzh.zzd(this.zza, taskCompletionSource, firebaseAuth, recaptchaAction, str, activity, z, z6, zzciVarZzc, task);
                }
            };
            taskCompletionSource = taskCompletionSource;
            taskInitializeRecaptchaConfig.addOnCompleteListener(onCompleteListener);
        }
        return taskCompletionSource.getTask();
    }
}
