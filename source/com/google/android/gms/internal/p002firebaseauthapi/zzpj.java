package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpj {
    public static zzmq zza(zzmp zzmpVar, @Nullable Integer num) throws GeneralSecurityException {
        zzadc zzadcVar;
        byte[] bArr;
        zzadz zzadzVarZzb;
        zzaeb zzaebVarZzb;
        if (zzmpVar.zze().equals(zzmm.zzf)) {
            byte[] bArrZzb = zzty.zzb(32);
            bArrZzb[0] = (byte) (bArrZzb[0] | 7);
            int i = bArrZzb[31] & 63;
            bArrZzb[31] = (byte) i;
            bArrZzb[31] = (byte) (i | 128);
            zzaebVarZzb = zzaeb.zzb(bArrZzb, zzbf.zza());
            zzadzVarZzb = zzadz.zzb(zzadx.zzb(bArrZzb));
        } else if (zzmpVar.zze().equals(zzmm.zza) || zzmpVar.zze().equals(zzmm.zzb) || zzmpVar.zze().equals(zzmm.zzc)) {
            zzmm zzmmVarZze = zzmpVar.zze();
            byte[] bArr2 = zzpp.zza;
            if (zzmmVarZze == zzmm.zza) {
                zzadcVar = zzadc.NIST_P256;
            } else if (zzmmVarZze == zzmm.zzb) {
                zzadcVar = zzadc.NIST_P384;
            } else {
                if (zzmmVarZze != zzmm.zzc) {
                    throw new GeneralSecurityException("Unrecognized NIST HPKE KEM identifier");
                }
                zzadcVar = zzadc.NIST_P521;
            }
            KeyPair keyPairZzb = zzade.zzb(zzade.zze(zzadcVar));
            zzadd zzaddVar = zzadd.UNCOMPRESSED;
            ECPoint w = ((ECPublicKey) keyPairZzb.getPublic()).getW();
            EllipticCurve curve = zzade.zze(zzadcVar).getCurve();
            zzqx.zzf(w, curve);
            int iZza = zzade.zza(curve) + 7;
            int iOrdinal = zzaddVar.ordinal();
            int i2 = iZza / 8;
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    int i3 = i2 + 1;
                    bArr = new byte[i3];
                    byte[] bArrZza = zzqt.zza(w.getAffineX());
                    int length = bArrZza.length;
                    System.arraycopy(bArrZza, 0, bArr, i3 - length, length);
                    bArr[0] = true == w.getAffineY().testBit(0) ? (byte) 3 : (byte) 2;
                } else {
                    if (iOrdinal != 2) {
                        throw new GeneralSecurityException("invalid format:".concat(zzaddVar.toString()));
                    }
                    int i4 = i2 + i2;
                    bArr = new byte[i4];
                    byte[] bArrZza2 = zzqt.zza(w.getAffineX());
                    int length2 = bArrZza2.length;
                    if (length2 > i2) {
                        bArrZza2 = Arrays.copyOfRange(bArrZza2, length2 - i2, length2);
                    }
                    byte[] bArrZza3 = zzqt.zza(w.getAffineY());
                    int length3 = bArrZza3.length;
                    if (length3 > i2) {
                        bArrZza3 = Arrays.copyOfRange(bArrZza3, length3 - i2, length3);
                    }
                    int length4 = bArrZza3.length;
                    System.arraycopy(bArrZza3, 0, bArr, i4 - length4, length4);
                    int length5 = bArrZza2.length;
                    System.arraycopy(bArrZza2, 0, bArr, i2 - length5, length5);
                }
            } else {
                int i5 = i2 + 1;
                int i6 = i2 + i2 + 1;
                bArr = new byte[i6];
                byte[] bArrZza4 = zzqt.zza(w.getAffineX());
                byte[] bArrZza5 = zzqt.zza(w.getAffineY());
                int length6 = bArrZza5.length;
                System.arraycopy(bArrZza5, 0, bArr, i6 - length6, length6);
                int length7 = bArrZza4.length;
                System.arraycopy(bArrZza4, 0, bArr, i5 - length7, length7);
                bArr[0] = 4;
            }
            zzadzVarZzb = zzadz.zzb(bArr);
            zzaebVarZzb = zzaeb.zzb(zzqt.zzb(((ECPrivateKey) keyPairZzb.getPrivate()).getS(), zzpp.zzb(zzmpVar.zze())), zzbf.zza());
        } else {
            if (!zzmpVar.zze().equals(zzmm.zzg)) {
                throw new GeneralSecurityException("Unknown KEM ID");
            }
            Provider providerZza = zzqu.zza();
            if (providerZza == null) {
                throw new GeneralSecurityException("Can't generate X-Wing key as Conscrypt is not available");
            }
            try {
                KeyPair keyPairGenerateKeyPair = KeyPairGenerator.getInstance("XWING", providerZza).generateKeyPair();
                KeyFactory keyFactory = KeyFactory.getInstance("XWING", providerZza);
                zzadz zzadzVarZzb2 = zzadz.zzb(((zzpi) keyFactory.getKeySpec(keyPairGenerateKeyPair.getPublic(), zzpi.class)).getEncoded());
                zzaebVarZzb = zzaeb.zzb(((zzpi) keyFactory.getKeySpec(keyPairGenerateKeyPair.getPrivate(), zzpi.class)).getEncoded(), zzbf.zza());
                zzadzVarZzb = zzadzVarZzb2;
            } catch (Exception e) {
                throw new GeneralSecurityException("Can't generate X-Wing key", e);
            }
        }
        return zzmq.zze(zzmy.zzd(zzmpVar, zzadzVarZzb, num), zzaebVarZzb);
    }
}
