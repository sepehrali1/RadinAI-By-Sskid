package com.google.firebase.auth.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzas implements Runnable {
    final /* synthetic */ zzat zza;
    private final String zzb;

    zzas(zzat zzatVar, String str) {
        Objects.requireNonNull(zzatVar);
        this.zza = zzatVar;
        this.zzb = Preconditions.checkNotEmpty(str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        FirebaseApp firebaseApp = FirebaseApp.getInstance(this.zzb);
        com.google.firebase.auth.zzaw zzawVarZze = com.google.firebase.auth.zzag.zzd(firebaseApp).zze();
        FirebaseAuth firebaseAuth = zzawVarZze == null ? FirebaseAuth.getInstance(firebaseApp) : FirebaseAuth.zzv(firebaseApp, zzawVarZze);
        if (firebaseAuth.zzS()) {
            Task accessToken = firebaseAuth.getAccessToken(true);
            zzat.zzf.v("Token refreshing started", new Object[0]);
            accessToken.addOnFailureListener(new zzar(this));
        }
    }
}
