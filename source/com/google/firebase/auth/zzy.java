package com.google.firebase.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzalh;
import com.google.firebase.auth.internal.zzcg;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzy implements zzcg {
    final /* synthetic */ FirebaseAuth zza;

    zzy(FirebaseAuth firebaseAuth) {
        Objects.requireNonNull(firebaseAuth);
        this.zza = firebaseAuth;
    }

    @Override // com.google.firebase.auth.internal.zzk
    public final void zza(zzalh zzalhVar, FirebaseUser firebaseUser) {
        FirebaseAuth.zzP(this.zza, firebaseUser, zzalhVar, true, true);
    }

    @Override // com.google.firebase.auth.internal.zzav
    public final void zzb(Status status) {
        int statusCode = status.getStatusCode();
        if (statusCode == 17011 || statusCode == 17021 || statusCode == 17005) {
            this.zza.signOut();
        }
    }
}
