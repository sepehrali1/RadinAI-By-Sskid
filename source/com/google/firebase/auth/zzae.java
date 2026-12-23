package com.google.firebase.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzalh;
import com.google.firebase.auth.internal.zzcg;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzae implements zzcg {
    final /* synthetic */ FirebaseAuth zza;

    zzae(FirebaseAuth firebaseAuth) {
        Objects.requireNonNull(firebaseAuth);
        this.zza = firebaseAuth;
    }

    @Override // com.google.firebase.auth.internal.zzk
    public final void zza(zzalh zzalhVar, FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(zzalhVar);
        Preconditions.checkNotNull(firebaseUser);
        firebaseUser.zzi(zzalhVar);
        FirebaseAuth.zzP(this.zza, firebaseUser, zzalhVar, true, true);
    }

    @Override // com.google.firebase.auth.internal.zzav
    public final void zzb(Status status) {
        if (status.getStatusCode() == 17011 || status.getStatusCode() == 17021 || status.getStatusCode() == 17005 || status.getStatusCode() == 17091) {
            this.zza.signOut();
        }
    }
}
