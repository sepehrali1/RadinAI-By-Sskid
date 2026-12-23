package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzrm extends zzrn implements zzcc {
    zzrm(String str, Class cls, zzapx zzapxVar) {
        super(str, cls, 4, zzapxVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcc
    public final zzaat zze(zzanp zzanpVar) throws GeneralSecurityException {
        Object objZza = zzsl.zze().zza(zzcf.zzc(this.zza, zzanpVar, zztw.zzb(this.zzc), zztw.zzc(5), null), zzbf.zza());
        if (!(objZza instanceof zzcb)) {
            throw new GeneralSecurityException("Key not private key");
        }
        zzcf zzcfVarZzc = zzsl.zze().zzc(((zzcb) objZza).zzc(), zzbf.zza());
        zzaar zzaarVarZza = zzaat.zza();
        zzaarVarZza.zza(zzcfVarZzc.zzf());
        zzaarVarZza.zzb(zzcfVarZzc.zzd());
        zzaarVarZza.zzc(zztw.zzd(zzcfVarZzc.zza()));
        return (zzaat) zzaarVarZza.zzh();
    }
}
