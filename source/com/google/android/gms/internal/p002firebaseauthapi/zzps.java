package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzps implements zzpg {
    private final zzadc zza;
    private final zzpa zzb;

    private zzps(zzpa zzpaVar, zzadc zzadcVar) {
        this.zzb = zzpaVar;
        this.zza = zzadcVar;
    }

    static zzps zzc(zzadc zzadcVar) throws GeneralSecurityException {
        int iOrdinal = zzadcVar.ordinal();
        if (iOrdinal == 0) {
            return new zzps(new zzpa("HmacSha256"), zzadc.NIST_P256);
        }
        if (iOrdinal == 1) {
            return new zzps(new zzpa("HmacSha384"), zzadc.NIST_P384);
        }
        if (iOrdinal == 2) {
            return new zzps(new zzpa("HmacSha512"), zzadc.NIST_P521);
        }
        throw new GeneralSecurityException("invalid curve type: ".concat(zzadcVar.toString()));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpg
    public final byte[] zza(byte[] bArr, zzph zzphVar) throws GeneralSecurityException {
        byte[] bArrZzc = zzphVar.zza().zzc();
        zzadc zzadcVar = this.zza;
        byte[] bArrZzg = zzade.zzg(zzade.zzc(zzadcVar, bArrZzc), zzade.zzd(zzade.zze(zzadcVar), zzadd.UNCOMPRESSED, bArr));
        byte[] bArrZzb = zzacx.zzb(bArr, zzphVar.zzb().zzc());
        byte[] bArrZze = zzpp.zze(zzb());
        zzpa zzpaVar = this.zzb;
        return zzpaVar.zzb(null, bArrZzg, "eae_prk", bArrZzb, "shared_secret", bArrZze, zzpaVar.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpg
    public final byte[] zzb() throws GeneralSecurityException {
        int iOrdinal = this.zza.ordinal();
        if (iOrdinal == 0) {
            return zzpp.zzc;
        }
        if (iOrdinal == 1) {
            return zzpp.zzd;
        }
        if (iOrdinal == 2) {
            return zzpp.zze;
        }
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    }
}
