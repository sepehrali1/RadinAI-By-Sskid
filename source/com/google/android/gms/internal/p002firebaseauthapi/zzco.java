package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzco {
    public static zzca zza(byte[] bArr, zzbb zzbbVar) throws GeneralSecurityException {
        zzcg zzcgVar = (zzcg) zzbbVar.zzb(zzcg.class);
        if (zzcgVar == null) {
            throw new GeneralSecurityException("Provided configuration cannot be used to parse ProtoParametersFormat.");
        }
        try {
            zzaax zzaaxVarZze = zzaax.zze(bArr, zzaof.zza());
            return zzcgVar.zzb(zzch.zzb(zzaaxVarZze.zzg(), zztw.zzc(zzaaxVarZze.zzk()), zzaaxVarZze.zzf()));
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }

    public static byte[] zzb(zzca zzcaVar, zzbb zzbbVar) throws GeneralSecurityException {
        zzcg zzcgVar = (zzcg) zzbbVar.zzb(zzcg.class);
        if (zzcgVar == null) {
            throw new GeneralSecurityException("Provided configuration cannot be used to serialize in ProtoParametersFormat.");
        }
        zzch zzchVarZzd = zzcgVar.zzd(zzcaVar);
        zzaav zzaavVarZza = zzaax.zza();
        zzaavVarZza.zza(zzchVarZzd.zzd());
        zzaavVarZza.zzb(zzchVarZzd.zzc());
        zzaavVarZza.zzc(zztw.zze(zzchVarZzd.zza()));
        return ((zzaax) zzaavVarZza.zzh()).zzq();
    }
}
