package com.google.firebase.auth;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.zzbs;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzm extends zzbs {
    final /* synthetic */ FirebaseUser zza;
    final /* synthetic */ EmailAuthCredential zzb;
    final /* synthetic */ FirebaseAuth zzc;

    zzm(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential) {
        this.zza = firebaseUser;
        this.zzb = emailAuthCredential;
        Objects.requireNonNull(firebaseAuth);
        this.zzc = firebaseAuth;
    }

    @Override // com.google.firebase.auth.internal.zzbs
    public final Task zza(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.i("FirebaseAuth", "Linking email account with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for linking email account");
        }
        FirebaseAuth firebaseAuth = this.zzc;
        FirebaseUser firebaseUser = this.zza;
        EmailAuthCredential emailAuthCredential = this.zzb;
        return firebaseAuth.zzd.zzn(firebaseAuth.zzj, firebaseUser, emailAuthCredential, str, new zzae(firebaseAuth));
    }
}
