package com.google.firebase.auth;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.zzbs;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzab extends zzbs {
    final /* synthetic */ boolean zza;
    final /* synthetic */ FirebaseUser zzb;
    final /* synthetic */ EmailAuthCredential zzc;
    final /* synthetic */ FirebaseAuth zzd;

    zzab(FirebaseAuth firebaseAuth, boolean z, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential) {
        this.zza = z;
        this.zzb = firebaseUser;
        this.zzc = emailAuthCredential;
        Objects.requireNonNull(firebaseAuth);
        this.zzd = firebaseAuth;
    }

    @Override // com.google.firebase.auth.internal.zzbs
    public final Task zza(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.i("FirebaseAuth", "Email link login/reauth with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login/reauth with email link");
        }
        boolean z = this.zza;
        FirebaseAuth firebaseAuth = this.zzd;
        if (!z) {
            EmailAuthCredential emailAuthCredential = this.zzc;
            return firebaseAuth.zzd.zzG(firebaseAuth.zzj, emailAuthCredential, str, new zzad(firebaseAuth));
        }
        FirebaseUser firebaseUser = this.zzb;
        return firebaseAuth.zzd.zzr(firebaseAuth.zzj, (FirebaseUser) Preconditions.checkNotNull(firebaseUser), this.zzc, str, new zzae(firebaseAuth));
    }
}
