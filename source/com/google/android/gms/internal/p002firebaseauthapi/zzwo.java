package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwo implements zzwk {
    private static final ThreadLocal zza = new zzwn();
    private final SecretKey zzb;
    private final byte[] zzc;
    private final byte[] zzd;

    private zzwo(byte[] bArr) throws GeneralSecurityException {
        zzadw.zzb(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.zzb = secretKeySpec;
        Cipher cipherZzc = zzc();
        cipherZzc.init(1, secretKeySpec);
        byte[] bArrZzb = zzvy.zzb(cipherZzc.doFinal(new byte[16]));
        this.zzc = bArrZzb;
        this.zzd = zzvy.zzb(bArrZzb);
    }

    public static zzwk zzb(zzwi zzwiVar) throws GeneralSecurityException {
        return new zzwo(zzwiVar.zzd().zzd(zzbf.zza()));
    }

    private static Cipher zzc() throws GeneralSecurityException {
        if (zzkt.zza(1)) {
            return (Cipher) zza.get();
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    private static void zzd(byte[] bArr, byte[] bArr2, int i, byte[] bArr3) {
        for (int i2 = 0; i2 < 16; i2++) {
            bArr3[i2] = (byte) (bArr[i2] ^ bArr2[i2 + i]);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzwk
    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        SecretKey secretKey = this.zzb;
        Cipher cipherZzc = zzc();
        cipherZzc.init(1, secretKey);
        int length = bArr.length;
        int i2 = length != 0 ? 1 + ((length - 1) >> 4) : 1;
        int i3 = i2 - 1;
        int i4 = i3 * 16;
        byte[] bArrZzd = i2 * 16 == length ? zzacx.zzd(bArr, i4, this.zzc, 0, 16) : zzacx.zzc(zzvy.zza(Arrays.copyOfRange(bArr, i4, length)), this.zzd);
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i5 = 0; i5 < i3; i5++) {
            zzd(bArr2, bArr, i5 * 16, bArr3);
            if (cipherZzc.doFinal(bArr3, 0, 16, bArr2) != 16) {
                throw new IllegalStateException("Cipher didn't write full block");
            }
        }
        zzd(bArr2, bArrZzd, 0, bArr3);
        if (cipherZzc.doFinal(bArr3, 0, 16, bArr2) == 16) {
            return i == 16 ? bArr2 : Arrays.copyOf(bArr2, i);
        }
        throw new IllegalStateException("Cipher didn't write full block");
    }
}
