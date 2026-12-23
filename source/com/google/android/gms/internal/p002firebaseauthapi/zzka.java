package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzka {
    public static zzax zza(zzbt zzbtVar, zztk zztkVar) throws GeneralSecurityException {
        zzrv zzrvVar;
        zzrv zzrvVarZza;
        zzadz zzadzVarZze;
        if (!zzuf.zza(zzbtVar)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        zzsx zzsxVar = new zzsx();
        for (int i = 0; i < zzbtVar.zza(); i++) {
            zzbq zzbqVarZzc = ((zzbs) zzbtVar).zzc(i);
            if (zzbqVarZzc.zze().equals(zzbi.zza)) {
                zzbg zzbgVarZzd = zzbqVarZzc.zzd();
                if (zzbgVarZzd instanceof zzej) {
                    zzadzVarZze = ((zzej) zzbgVarZzd).zzc();
                } else {
                    if (!(zzbgVarZzd instanceof zzrq)) {
                        throw new GeneralSecurityException("Cannot get output prefix for key of class " + zzbgVarZzd.getClass().getName() + " with parameters " + String.valueOf(zzbgVarZzd.zza()));
                    }
                    zzadzVarZze = ((zzrq) zzbgVarZzd).zze();
                }
                zzsxVar.zza(zzadzVarZze, new zzjx((zzax) zztkVar.zza(zzbqVarZzc), zzbqVarZzc.zzb()));
            }
        }
        zzru zzruVar = (zzru) zzbtVar.zzb(zzru.class);
        if (zzruVar == null || zzruVar.zza()) {
            zzrvVar = zzry.zza;
            zzrvVarZza = zzrvVar;
        } else {
            zzrw zzrwVarZza = zzsf.zzb().zza();
            zzrv zzrvVarZza2 = zzrwVarZza.zza(zzbtVar, zzruVar, "aead", "encrypt");
            zzrvVarZza = zzrwVarZza.zza(zzbtVar, zzruVar, "aead", "decrypt");
            zzrvVar = zzrvVarZza2;
        }
        zzbs zzbsVar = (zzbs) zzbtVar;
        return new zzjy(new zzjx((zzax) zztkVar.zza(zzbsVar.zzd()), zzbsVar.zzd().zzb()), zzsxVar.zzb(), zzrvVar, zzrvVarZza, null);
    }
}
