package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzsu {
    private final Class zza;

    public static zzsu zzb(zzss zzssVar, Class cls) {
        return new zzsr(cls, zzch.class, zzssVar);
    }

    public abstract zzch zza(zzca zzcaVar) throws GeneralSecurityException;

    public final Class zzc() {
        return this.zza;
    }
}
