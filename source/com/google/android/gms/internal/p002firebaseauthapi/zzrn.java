package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzrn implements zzbh {
    final String zza;
    final Class zzb;
    final int zzc;

    zzrn(String str, Class cls, int i, zzapx zzapxVar) {
        this.zza = str;
        this.zzb = cls;
        this.zzc = i;
    }

    public static zzcc zzf(String str, Class cls, zzapx zzapxVar) {
        return new zzrm(str, cls, zzapxVar);
    }

    public static zzbh zzg(String str, Class cls, int i, zzapx zzapxVar) {
        return new zzrn(str, cls, i, zzapxVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbh
    public final zzaat zza(zzanp zzanpVar) throws GeneralSecurityException {
        zzcf zzcfVarZzc = zzsl.zze().zzc(zzsa.zzb().zza(zzsl.zze().zzb(zzch.zzb(this.zza, zzce.zzd, zzanpVar)), null), zzbf.zza());
        zzaar zzaarVarZza = zzaat.zza();
        zzaarVarZza.zza(zzcfVarZzc.zzf());
        zzaarVarZza.zzb(zzcfVarZzc.zzd());
        zzaarVarZza.zzc(zztw.zzd(zzcfVarZzc.zza()));
        return (zzaat) zzaarVarZza.zzh();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbh
    public final Class zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbh
    public final Object zzc(zzanp zzanpVar) throws GeneralSecurityException {
        return zzsh.zza().zzb(zzsl.zze().zza(zzcf.zzc(this.zza, zzanpVar, zztw.zzb(this.zzc), zztw.zzc(5), null), zzbf.zza()), this.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbh
    public final String zzd() {
        return this.zza;
    }
}
