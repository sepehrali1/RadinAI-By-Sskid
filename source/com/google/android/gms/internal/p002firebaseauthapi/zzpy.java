package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpy {
    public static zzbe zza(zzbt zzbtVar, zztk zztkVar) throws GeneralSecurityException {
        if (!zzuf.zza(zzbtVar)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        zzru zzruVar = (zzru) zzbtVar.zzb(zzru.class);
        zzrv zzrvVarZza = (zzruVar == null || zzruVar.zza()) ? zzry.zza : zzsf.zzb().zza().zza(zzbtVar, zzruVar, "hybrid_encrypt", "encrypt");
        zzbq zzbqVarZzd = ((zzbs) zzbtVar).zzd();
        return new zzpx(new zzpw((zzbe) zztkVar.zza(zzbqVarZzd), zzbqVarZzd.zzb()), zzrvVarZza);
    }
}
