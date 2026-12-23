package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzacu implements zzax {
    private final SecretKey zza;
    private final byte[] zzb;

    private zzacu(byte[] bArr, zzadz zzadzVar) throws GeneralSecurityException {
        if (!zzkt.zza(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.zza = zziu.zzc(bArr);
        this.zzb = zzadzVar.zzc();
    }

    public static zzax zzc(zzfm zzfmVar) throws GeneralSecurityException {
        return new zzacu(zzfmVar.zzf().zzd(zzbf.zza()), zzfmVar.zzc());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        byte[] bArr3 = this.zzb;
        int length = bArr.length;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!zzuf.zzb(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        AlgorithmParameterSpec algorithmParameterSpecZza = zziu.zza(bArr, length2, 12);
        SecretKey secretKey = this.zza;
        Cipher cipherZzb = zziu.zzb();
        cipherZzb.init(2, secretKey, algorithmParameterSpecZza);
        return cipherZzb.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArrZzb = zzty.zzb(12);
        AlgorithmParameterSpec algorithmParameterSpecZza = zziu.zza(bArrZzb, 0, bArrZzb.length);
        SecretKey secretKey = this.zza;
        Cipher cipherZzb = zziu.zzb();
        cipherZzb.init(1, secretKey, algorithmParameterSpecZza);
        int length = bArr.length;
        int outputSize = cipherZzb.getOutputSize(length);
        byte[] bArr3 = this.zzb;
        int length2 = bArr3.length;
        if (outputSize > 2147483635 - length2) {
            throw new GeneralSecurityException("plaintext too long");
        }
        int i = length2 + 12;
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, i + outputSize);
        System.arraycopy(bArrZzb, 0, bArrCopyOf, length2, 12);
        if (cipherZzb.doFinal(bArr, 0, length, bArrCopyOf, i) == outputSize) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }
}
