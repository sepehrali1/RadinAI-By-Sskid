package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpe implements zzbe {
    private zzpe(zzadz zzadzVar, zzpg zzpgVar, zzpf zzpfVar, zzpb zzpbVar, zzadz zzadzVar2) {
        zzadzVar.zzc();
        zzadzVar2.zzc();
    }

    public static zzbe zzb(zzmy zzmyVar) throws GeneralSecurityException {
        zzmp zzmpVarZzc = zzmyVar.zzc();
        return zzmpVarZzc.zze() == zzmm.zzg ? zzqj.zzb(zzmyVar) : new zzpe(zzmyVar.zze(), zzpk.zzc(zzmpVarZzc.zze()), zzpk.zzb(zzmpVarZzc.zzd()), zzpk.zza(zzmpVarZzc.zzb()), zzmyVar.zzf());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbe
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }
}
