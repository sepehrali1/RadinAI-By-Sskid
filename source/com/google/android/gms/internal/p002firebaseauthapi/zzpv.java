package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpv {
    public static zzbd zza(zzbt zzbtVar, zztk zztkVar) throws GeneralSecurityException {
        zzadz zzadzVarZze;
        if (!zzuf.zza(zzbtVar)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        zzsx zzsxVar = new zzsx();
        for (int i = 0; i < zzbtVar.zza(); i++) {
            zzbq zzbqVarZzc = ((zzbs) zzbtVar).zzc(i);
            if (zzbqVarZzc.zze().equals(zzbi.zza)) {
                zzbd zzbdVar = (zzbd) zztkVar.zza(zzbqVarZzc);
                zzbg zzbgVarZzd = zzbqVarZzc.zzd();
                if (zzbgVarZzd instanceof zzob) {
                    zzadzVarZze = ((zzob) zzbgVarZzd).zzh().zzf();
                } else {
                    if (!(zzbgVarZzd instanceof zzrq)) {
                        throw new GeneralSecurityException("Cannot get output prefix for key of class " + zzbgVarZzd.getClass().getName() + " with parameters " + String.valueOf(zzbgVarZzd.zza()));
                    }
                    zzadzVarZze = ((zzrq) zzbgVarZzd).zze();
                }
                zzsxVar.zza(zzadzVarZze, new zzpt(zzbdVar, zzbqVarZzc.zzb()));
            }
        }
        zzru zzruVar = (zzru) zzbtVar.zzb(zzru.class);
        return new zzpu(zzsxVar.zzb(), (zzruVar == null || zzruVar.zza()) ? zzry.zza : zzsf.zzb().zza().zza(zzbtVar, zzruVar, "hybrid_decrypt", "decrypt"));
    }
}
