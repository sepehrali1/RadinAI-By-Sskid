package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqn {
    public static final /* synthetic */ int zza = 0;
    private static final Object zzb = new Object();
    private static final String zzc = "zzqn";
    private final zzbu zzd;

    /* synthetic */ zzqn(zzql zzqlVar, zzqm zzqmVar) {
        new zzqs(zzqlVar.zza, zzqlVar.zzb, zzqlVar.zzc);
        this.zzd = zzqlVar.zzh;
    }

    public final synchronized zzbs zza() throws GeneralSecurityException {
        return this.zzd.zza();
    }
}
