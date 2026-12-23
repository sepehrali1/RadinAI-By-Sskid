package com.google.firebase.auth;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.zzbs;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzac extends zzbs {
    final /* synthetic */ boolean zza;
    final /* synthetic */ FirebaseUser zzb;
    final /* synthetic */ EmailAuthCredential zzc;
    final /* synthetic */ FirebaseAuth zzd;

    zzac(FirebaseAuth firebaseAuth, boolean z, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential) {
        this.zza = z;
        this.zzb = firebaseUser;
        this.zzc = emailAuthCredential;
        Objects.requireNonNull(firebaseAuth);
        this.zzd = firebaseAuth;
    }

    @Override // com.google.firebase.auth.internal.zzbs
    public final Task zza(String str) {
        if (this.zza) {
            if (TextUtils.isEmpty(str)) {
                Log.i("FirebaseAuth", " Email link reauth with empty reCAPTCHA token");
            } else {
                Log.i("FirebaseAuth", "Got reCAPTCHA token for reauth with email link");
            }
            FirebaseAuth firebaseAuth = this.zzd;
            return firebaseAuth.zzd.zzq(firebaseAuth.zzj, this.zzb, this.zzc, str, new zzae(firebaseAuth));
        }
        EmailAuthCredential emailAuthCredential = this.zzc;
        String strZzd = emailAuthCredential.zzd();
        String strZze = emailAuthCredential.zze();
        if (TextUtils.isEmpty(str)) {
            Log.i("FirebaseAuth", "Reauthenticating " + strZzd + " with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for reauth with ".concat(String.valueOf(strZzd)));
        }
        FirebaseAuth firebaseAuth2 = this.zzd;
        FirebaseUser firebaseUser = this.zzb;
        return firebaseAuth2.zzd.zzs(firebaseAuth2.zzj, firebaseUser, strZzd, Preconditions.checkNotEmpty(strZze), firebaseUser.getTenantId(), str, new zzae(firebaseAuth2));
    }
}
