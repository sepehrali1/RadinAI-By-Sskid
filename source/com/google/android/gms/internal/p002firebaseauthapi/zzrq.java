package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrq extends zzbg {
    private final zzcf zza;

    public zzrq(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzf(zzcfVar, zzcnVar);
        this.zza = zzcfVar;
    }

    private static void zzf(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if ((zzcfVar.zza().equals(zzcd.zzb) || zzcfVar.zza().equals(zzcd.zzc)) && zzcnVar == null) {
            throw new GeneralSecurityException("SecretKeyAccess is required");
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final zzca zza() {
        zzcf zzcfVar = this.zza;
        return new zzro(zzcfVar.zzf(), zzcfVar.zzb(), null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    @Nullable
    public final Integer zzb() {
        return this.zza.zze();
    }

    public final zzbg zzc() throws GeneralSecurityException {
        zzcf zzcfVar = this.zza;
        String strZzf = zzcfVar.zzf();
        zzbh zzbhVarZzb = zzrd.zzc().zzb(strZzf);
        if (zzbhVarZzb instanceof zzcc) {
            zzaat zzaatVarZze = ((zzcc) zzbhVarZzb).zze(zzcfVar.zzd());
            return new zzrq(zzcf.zzc(zzaatVarZze.zze(), zzaatVarZze.zzd(), zztw.zzb(zzaatVarZze.zzh()), zzcfVar.zzb(), zzcfVar.zze()), null);
        }
        throw new GeneralSecurityException("manager for key type " + strZzf + " is not a PrivateKeyManager");
    }

    public final zzcf zzd(@Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzcf zzcfVar = this.zza;
        zzf(zzcfVar, zzcnVar);
        return zzcfVar;
    }

    public final zzadz zze() throws GeneralSecurityException {
        zzcf zzcfVar = this.zza;
        if (zzcfVar.zzb().equals(zzce.zzd)) {
            return zzadz.zzb(new byte[0]);
        }
        if (zzcfVar.zzb().equals(zzce.zzb)) {
            return zzsm.zzb(zzcfVar.zze().intValue());
        }
        if (zzcfVar.zzb().equals(zzce.zzc) || zzcfVar.zzb().equals(zzce.zze)) {
            return zzsm.zza(zzcfVar.zze().intValue());
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }
}
