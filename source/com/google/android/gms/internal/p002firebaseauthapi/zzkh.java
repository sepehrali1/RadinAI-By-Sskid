package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzkh implements zzax {
    private final byte[] zza;
    private final byte[] zzb;
    private final Provider zzc;

    private zzkh(byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.zza = bArr;
        this.zzb = bArr2;
        this.zzc = provider;
    }

    public static zzax zzc(zzic zzicVar) throws GeneralSecurityException {
        return new zzkh(zzicVar.zzf().zzd(zzbf.zza()), zzicVar.zzc().zzc(), zzjg.zzd().getProvider());
    }

    static byte[] zzd(byte[] bArr) {
        byte[] bArr2 = new byte[12];
        System.arraycopy(bArr, 16, bArr2, 4, 8);
        return bArr2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        byte[] bArr3 = this.zzb;
        int length = bArr.length;
        int length2 = bArr3.length;
        if (length < length2 + 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!zzuf.zzb(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArr4 = new byte[24];
        System.arraycopy(bArr, length2, bArr4, 0, 24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(zzjm.zzd(this.zza, bArr4), "ChaCha20");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(zzd(bArr4));
        Provider provider = this.zzc;
        int i = zzjg.zza;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", provider);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr, length2 + 24, (length - length2) - 24);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        byte[] bArr3 = this.zza;
        byte[] bArrZzb = zzty.zzb(24);
        SecretKeySpec secretKeySpec = new SecretKeySpec(zzjm.zzd(bArr3, bArrZzb), "ChaCha20");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(zzd(bArrZzb));
        Provider provider = this.zzc;
        int i = zzjg.zza;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", provider);
        cipher.init(1, secretKeySpec, ivParameterSpec);
        int length = bArr.length;
        int outputSize = cipher.getOutputSize(length);
        byte[] bArr4 = this.zzb;
        int length2 = bArr4.length;
        if (outputSize > 2147483623 - length2) {
            throw new GeneralSecurityException("plaintext too long");
        }
        int i2 = length2 + 24;
        byte[] bArrCopyOf = Arrays.copyOf(bArr4, i2 + outputSize);
        System.arraycopy(bArrZzb, 0, bArrCopyOf, length2, 24);
        if (cipher.doFinal(bArr, 0, length, bArrCopyOf, i2) == outputSize) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException("not enough data written");
    }
}
