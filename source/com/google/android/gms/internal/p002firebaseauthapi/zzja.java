package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzja implements zzax {
    private static final byte[] zza = zzadn.zzb("7a806c");
    private static final byte[] zzb = zzadn.zzb("46bb91c3c5");
    private static final byte[] zzc = zzadn.zzb("36864200e0eaf5284d884a0e77d31646");
    private static final byte[] zzd = zzadn.zzb("bae8e37fc83441b16034566b");
    private static final byte[] zze = zzadn.zzb("af60eb711bd85bc1e4d3e0a462e074eea428a8");
    private final SecretKey zzf;
    private final byte[] zzg;

    private zzja(byte[] bArr, byte[] bArr2, zzkn zzknVar) throws GeneralSecurityException {
        this.zzg = bArr2;
        zzadw.zzb(bArr.length);
        this.zzf = new SecretKeySpec(bArr, "AES");
    }

    public static boolean zzc(Cipher cipher) {
        try {
            byte[] bArr = zzd;
            cipher.init(2, new SecretKeySpec(zzc, "AES"), new GCMParameterSpec(128, bArr, 0, bArr.length));
            cipher.updateAAD(zzb);
            byte[] bArr2 = zze;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), zza);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public static zzax zzd(zzfx zzfxVar, zzkn zzknVar) throws GeneralSecurityException {
        if (zzc(zzkp.zzd())) {
            return new zzja(zzfxVar.zzf().zzd(zzbf.zza()), zzfxVar.zzc().zzc(), zzknVar);
        }
        throw new IllegalStateException("Cipher does not implement AES GCM SIV.");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.zzg;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!zzuf.zzb(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipherZzd = zzkp.zzd();
        cipherZzd.init(2, this.zzf, new GCMParameterSpec(128, bArr, length2, 12));
        return cipherZzd.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher cipherZzd = zzkp.zzd();
        int length = bArr.length;
        byte[] bArr3 = this.zzg;
        int length2 = bArr3.length;
        if (length > 2147483619 - length2) {
            throw new GeneralSecurityException("plaintext too long");
        }
        int i = length2 + 12;
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, i + length + 16);
        byte[] bArrZzb = zzty.zzb(12);
        System.arraycopy(bArrZzb, 0, bArrCopyOf, length2, 12);
        cipherZzd.init(1, this.zzf, new GCMParameterSpec(128, bArrZzb, 0, bArrZzb.length));
        int iDoFinal = cipherZzd.doFinal(bArr, 0, length, bArrCopyOf, i);
        if (iDoFinal == length + 16) {
            return bArrCopyOf;
        }
        throw new GeneralSecurityException(String.format("encryption failed; AES-GCM-SIV tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - length)));
    }
}
