package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzsq {
    private final String zza;

    public static zzsq zzb(zzso zzsoVar, String str) {
        return new zzsn(str, zzsoVar);
    }

    public abstract zzca zza(zzch zzchVar) throws GeneralSecurityException;

    public final String zzc() {
        return this.zza;
    }
}
