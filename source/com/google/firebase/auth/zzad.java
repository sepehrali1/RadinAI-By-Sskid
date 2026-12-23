package com.google.firebase.auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzalh;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
class zzad implements com.google.firebase.auth.internal.zzk {
    final /* synthetic */ FirebaseAuth zza;

    zzad(FirebaseAuth firebaseAuth) {
        Objects.requireNonNull(firebaseAuth);
        this.zza = firebaseAuth;
    }

    @Override // com.google.firebase.auth.internal.zzk
    public final void zza(zzalh zzalhVar, FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(zzalhVar);
        Preconditions.checkNotNull(firebaseUser);
        firebaseUser.zzi(zzalhVar);
        FirebaseAuth.zzP(this.zza, firebaseUser, zzalhVar, true, false);
    }
}
