package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzact implements zzax {
    private static final ThreadLocal zza = new zzacs();
    private final byte[] zzb;
    private final zzwk zzc;
    private final SecretKeySpec zzd;
    private final int zze;

    private zzact(byte[] bArr, int i, byte[] bArr2) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i != 12 && i != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.zze = i;
        int length = bArr.length;
        zzadw.zzb(length);
        this.zzd = new SecretKeySpec(bArr, "AES");
        this.zzc = zzadr.zzb(zzwi.zzc(zzwj.zzc(length), zzaeb.zzb(bArr, zzbf.zza())));
        this.zzb = bArr2;
    }

    public static zzax zzc(zzfc zzfcVar) throws GeneralSecurityException {
        if (zzkt.zza(1)) {
            return new zzact(zzfcVar.zzf().zzd(zzbf.zza()), zzfcVar.zze().zzb(), zzfcVar.zzc().zzc());
        }
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    private final byte[] zzd(int i, byte[] bArr, int i2, int i3) throws GeneralSecurityException {
        byte[] bArr2 = new byte[i3 + 16];
        bArr2[15] = (byte) i;
        System.arraycopy(bArr, i2, bArr2, 16, i3);
        return this.zzc.zza(bArr2, 16);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr.length;
        int length2 = bArr3.length;
        int i = this.zze;
        int i2 = ((length - length2) - i) - 16;
        if (i2 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!zzuf.zzb(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrZzd = zzd(0, bArr, length2, i);
        byte[] bArrZzd2 = zzd(1, new byte[0], 0, 0);
        byte[] bArrZzd3 = zzd(2, bArr, length2 + i, i2);
        int i3 = length - 16;
        byte b = 0;
        for (int i4 = 0; i4 < 16; i4++) {
            b = (byte) (b | (((bArr[i3 + i4] ^ bArrZzd2[i4]) ^ bArrZzd[i4]) ^ bArrZzd3[i4]));
        }
        if (b != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher = (Cipher) zza.get();
        cipher.init(1, this.zzd, new IvParameterSpec(bArrZzd));
        return cipher.doFinal(bArr, bArr3.length + i, i2);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr3.length;
        int i = this.zze;
        int length2 = bArr.length;
        if (length2 > ((Integer.MAX_VALUE - length) - i) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        int i2 = length + i;
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, i2 + length2 + 16);
        byte[] bArrZzb = zzty.zzb(i);
        System.arraycopy(bArrZzb, 0, bArrCopyOf, length, i);
        byte[] bArrZzd = zzd(0, bArrZzb, 0, bArrZzb.length);
        byte[] bArrZzd2 = zzd(1, new byte[0], 0, 0);
        Cipher cipher = (Cipher) zza.get();
        cipher.init(1, this.zzd, new IvParameterSpec(bArrZzd));
        cipher.doFinal(bArr, 0, length2, bArrCopyOf, i2);
        byte[] bArrZzd3 = zzd(2, bArrCopyOf, i2, length2);
        int i3 = length + length2 + i;
        for (int i4 = 0; i4 < 16; i4++) {
            bArrCopyOf[i3 + i4] = (byte) ((bArrZzd2[i4] ^ bArrZzd[i4]) ^ bArrZzd3[i4]);
        }
        return bArrCopyOf;
    }
}
