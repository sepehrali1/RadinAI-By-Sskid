package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwh implements zzbz {
    private zzwh(zzbz zzbzVar, int i, byte[] bArr) {
    }

    public static zzbz zzb(zzrq zzrqVar) throws GeneralSecurityException {
        zzcf zzcfVarZzd = zzrqVar.zzd(zzbf.zza());
        zzbz zzbzVar = (zzbz) zzrd.zzc().zza(zzcfVarZzd.zzf(), zzbz.class).zzc(zzcfVarZzd.zzd());
        zzce zzceVarZzb = zzcfVarZzd.zzb();
        return new zzwh(zzbzVar, zztw.zze(zzceVarZzb), zztw.zza(zzceVarZzb, zzrqVar.zzb()).zzc());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbz
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
