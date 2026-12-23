package com.google.firebase.auth.internal;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzaib;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzbs {
    static /* synthetic */ Task zzc(RecaptchaAction recaptchaAction, FirebaseAuth firebaseAuth, String str, Continuation continuation, Task task) throws Exception {
        if (task.isSuccessful()) {
            return Tasks.forResult(task.getResult());
        }
        Exception exc = (Exception) Preconditions.checkNotNull(task.getException());
        int i = zzaib.zzb;
        if ((exc instanceof FirebaseAuthException) && ((FirebaseAuthException) exc).getErrorCode().endsWith("MISSING_RECAPTCHA_TOKEN")) {
            if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
                Log.i("RecaptchaCallWrapper", "Falling back to recaptcha enterprise flow for action ".concat(String.valueOf(String.valueOf(recaptchaAction))));
            }
            if (firebaseAuth.zzA() == null) {
                firebaseAuth.zzM(new zzbw(firebaseAuth.getApp(), firebaseAuth));
            }
            return zzd(firebaseAuth.zzA(), recaptchaAction, str, continuation);
        }
        Log.e("RecaptchaCallWrapper", "Initial task failed for action " + String.valueOf(recaptchaAction) + "with exception - " + exc.getMessage());
        return Tasks.forException(exc);
    }

    private static Task zzd(zzbw zzbwVar, RecaptchaAction recaptchaAction, String str, Continuation continuation) {
        Task taskZzb = zzbwVar.zzb(str, false, recaptchaAction);
        return taskZzb.continueWithTask(continuation).continueWithTask(new zzbr(str, zzbwVar, recaptchaAction, continuation));
    }

    public abstract Task zza(String str);

    public final Task zzb(final FirebaseAuth firebaseAuth, final String str, final RecaptchaAction recaptchaAction, String str2) {
        final Continuation continuation = new Continuation() { // from class: com.google.firebase.auth.internal.zzbq
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                zzbs zzbsVar = this.zza;
                if (task.isSuccessful()) {
                    return zzbsVar.zza((String) task.getResult());
                }
                Log.e("RecaptchaCallWrapper", "Failed to get Recaptcha token, error - " + ((Exception) Preconditions.checkNotNull(task.getException())).getMessage() + "\n\n Failing open with a fake token.");
                return zzbsVar.zza("NO_RECAPTCHA");
            }
        };
        zzbw zzbwVarZzA = firebaseAuth.zzA();
        return (zzbwVarZzA == null || !zzbwVarZzA.zzf("EMAIL_PASSWORD_PROVIDER")) ? zza(null).continueWithTask(new Continuation() { // from class: com.google.firebase.auth.internal.zzbp
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return zzbs.zzc(recaptchaAction, firebaseAuth, str, continuation, task);
            }
        }) : zzd(zzbwVarZzA, recaptchaAction, str, continuation);
    }
}
