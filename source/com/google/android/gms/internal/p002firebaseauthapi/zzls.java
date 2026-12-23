package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzls implements zzbc {
    private zzls(zzbc zzbcVar, int i, byte[] bArr) {
    }

    public static zzbc zzb(zzrq zzrqVar) throws GeneralSecurityException {
        zzcf zzcfVarZzd = zzrqVar.zzd(zzbf.zza());
        zzbc zzbcVar = (zzbc) zzrd.zzc().zza(zzcfVarZzd.zzf(), zzbc.class).zzc(zzcfVarZzd.zzd());
        zzce zzceVarZzb = zzcfVarZzd.zzb();
        return new zzls(zzbcVar, zztw.zze(zzceVarZzb), zztw.zza(zzceVarZzb, zzrqVar.zzb()).zzc());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbc
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }
}
