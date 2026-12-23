package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzada implements zzbe {
    static final zzra zza;
    static final zzra zzb;

    static {
        zzqy zzqyVarZza = zzra.zza();
        zzqyVarZza.zza(zzadc.NIST_P256, zzma.zza);
        zzqyVarZza.zza(zzadc.NIST_P384, zzma.zzb);
        zzqyVarZza.zza(zzadc.NIST_P521, zzma.zzc);
        zza = zzqyVarZza.zzb();
        zzqy zzqyVarZza2 = zzra.zza();
        zzqyVarZza2.zza(zzadd.UNCOMPRESSED, zzmc.zzb);
        zzqyVarZza2.zza(zzadd.COMPRESSED, zzmc.zza);
        zzqyVarZza2.zza(zzadd.DO_NOT_USE_CRUNCHY_UNCOMPRESSED, zzmc.zzc);
        zzb = zzqyVarZza2.zzb();
    }

    private zzada(ECPublicKey eCPublicKey, byte[] bArr, String str, zzadd zzaddVar, zzoi zzoiVar, byte[] bArr2) throws GeneralSecurityException {
        zzqx.zzf(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
    }

    public static zzbe zzb(zzmh zzmhVar) throws GeneralSecurityException {
        zzadc zzadcVar = (zzadc) zza.zzb(zzmhVar.zzc().zzd());
        byte[] byteArray = zzmhVar.zzh().getAffineX().toByteArray();
        byte[] byteArray2 = zzmhVar.zzh().getAffineY().toByteArray();
        ECParameterSpec eCParameterSpecZze = zzade.zze(zzadcVar);
        ECPoint eCPoint = new ECPoint(new BigInteger(1, byteArray), new BigInteger(1, byteArray2));
        zzqx.zzf(eCPoint, eCParameterSpecZze.getCurve());
        ECPublicKey eCPublicKey = (ECPublicKey) ((KeyFactory) zzadg.zze.zzb("EC", Collections.emptyList())).generatePublic(new ECPublicKeySpec(eCPoint, eCParameterSpecZze));
        byte[] bArrZzc = new byte[0];
        if (zzmhVar.zzc().zzh() != null) {
            bArrZzc = zzmhVar.zzc().zzh().zzc();
        }
        return new zzada(eCPublicKey, bArrZzc, zzc(zzmhVar.zzc().zze()), (zzadd) zzb.zzb(zzmhVar.zzc().zzf()), zzoj.zza(zzmhVar.zzc()), zzmhVar.zzf().zzc());
    }

    static final String zzc(zzmb zzmbVar) throws GeneralSecurityException {
        if (zzmbVar.equals(zzmb.zza)) {
            return "HmacSha1";
        }
        if (zzmbVar.equals(zzmb.zzb)) {
            return "HmacSha224";
        }
        if (zzmbVar.equals(zzmb.zzc)) {
            return "HmacSha256";
        }
        if (zzmbVar.equals(zzmb.zzd)) {
            return "HmacSha384";
        }
        if (zzmbVar.equals(zzmb.zze)) {
            return "HmacSha512";
        }
        throw new GeneralSecurityException("hash unsupported for EciesAeadHkdf: ".concat(String.valueOf(String.valueOf(zzmbVar))));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbe
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }
}
