package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzqd implements zzpg {
    private final zzpa zza;
    private final zzpz zzb;

    zzqd(zzpa zzpaVar) {
        zzpz zzqbVar;
        this.zza = zzpaVar;
        try {
            zzqbVar = zzqa.zzb();
        } catch (GeneralSecurityException unused) {
            zzqbVar = new zzqb(null);
        }
        this.zzb = zzqbVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpg
    public final byte[] zza(byte[] bArr, zzph zzphVar) throws GeneralSecurityException {
        byte[] bArrZza = this.zzb.zza(zzphVar.zza().zzc(), bArr);
        byte[] bArrZzb = zzacx.zzb(bArr, zzphVar.zzb().zzc());
        byte[] bArrZze = zzpp.zze(zzpp.zzb);
        zzpa zzpaVar = this.zza;
        return zzpaVar.zzb(null, bArrZza, "eae_prk", bArrZzb, "shared_secret", bArrZze, zzpaVar.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpg
    public final byte[] zzb() throws GeneralSecurityException {
        if (Arrays.equals(this.zza.zzc(), zzpp.zzf)) {
            return zzpp.zzb;
        }
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    }
}
