package com.google.firebase.auth;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzj implements OnCompleteListener {
    final /* synthetic */ PhoneAuthOptions zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ FirebaseAuth zzc;

    zzj(FirebaseAuth firebaseAuth, PhoneAuthOptions phoneAuthOptions, String str) {
        this.zza = phoneAuthOptions;
        this.zzb = str;
        Objects.requireNonNull(firebaseAuth);
        this.zzc = firebaseAuth;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        String strZzd;
        String strZzb;
        String strZzc;
        if (task.isSuccessful()) {
            strZzd = ((com.google.firebase.auth.internal.zzj) task.getResult()).zzd();
            strZzb = ((com.google.firebase.auth.internal.zzj) task.getResult()).zzb();
            strZzc = ((com.google.firebase.auth.internal.zzj) task.getResult()).zzc();
        } else {
            Exception exception = task.getException();
            Log.e("FirebaseAuth", exception != null ? "Error while validating application identity: ".concat(String.valueOf(exception.getMessage())) : "Error while validating application identity: ");
            if (exception != null && com.google.firebase.auth.internal.zzh.zzh(exception)) {
                FirebaseAuth.zzU((FirebaseException) exception, this.zza, this.zzb);
                return;
            }
            Log.e("FirebaseAuth", "Proceeding without any application identifier.");
            strZzc = null;
            strZzd = null;
            strZzb = null;
        }
        PhoneAuthOptions phoneAuthOptions = this.zza;
        long jLongValue = phoneAuthOptions.zzg().longValue();
        FirebaseAuth firebaseAuth = this.zzc;
        PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacksZzY = firebaseAuth.zzY(phoneAuthOptions.zzh(), phoneAuthOptions.zze());
        if (TextUtils.isEmpty(strZzd)) {
            onVerificationStateChangedCallbacksZzY = firebaseAuth.zzy(phoneAuthOptions, onVerificationStateChangedCallbacksZzY, (com.google.firebase.auth.internal.zzj) task.getResult());
        }
        PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks = onVerificationStateChangedCallbacksZzY;
        com.google.firebase.auth.internal.zzan zzanVar = (com.google.firebase.auth.internal.zzan) Preconditions.checkNotNull(phoneAuthOptions.zzc());
        if (com.google.android.gms.internal.p002firebaseauthapi.zzx.zzd(strZzc) && firebaseAuth.zzA() != null && firebaseAuth.zzA().zze("PHONE_PROVIDER")) {
            strZzc = "NO_RECAPTCHA";
        }
        String str = strZzc;
        if (zzanVar.zzf()) {
            firebaseAuth.zzd.zzI(zzanVar, (String) Preconditions.checkNotNull(phoneAuthOptions.zzh()), firebaseAuth.zzn, jLongValue, phoneAuthOptions.zzd() != null, phoneAuthOptions.zzm(), strZzd, strZzb, str, firebaseAuth.zzT(), onVerificationStateChangedCallbacks, phoneAuthOptions.zzi(), phoneAuthOptions.zza());
        } else {
            firebaseAuth.zzd.zzK(zzanVar, (PhoneMultiFactorInfo) Preconditions.checkNotNull(phoneAuthOptions.zzf()), firebaseAuth.zzn, jLongValue, phoneAuthOptions.zzd() != null, phoneAuthOptions.zzm(), strZzd, strZzb, str, firebaseAuth.zzT(), onVerificationStateChangedCallbacks, phoneAuthOptions.zzi(), phoneAuthOptions.zza());
        }
    }
}
