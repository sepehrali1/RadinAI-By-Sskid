package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzacw implements zzbc, zzlt {
    private static final byte[] zza = new byte[16];
    private static final byte[] zzb = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};
    private static final ThreadLocal zzc = new zzacv();
    private final zzwk zzd;
    private final byte[] zze;
    private final byte[] zzf;

    private zzacw(byte[] bArr, zzadz zzadzVar) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        int length = bArr.length;
        if (length != 32 && length != 64) {
            throw new InvalidKeyException("invalid key size: " + length + " bytes; key must have 32 or 64 bytes");
        }
        int i = length >> 1;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i);
        this.zze = Arrays.copyOfRange(bArr, i, length);
        this.zzd = zzadr.zzb(zzwi.zzc(zzwj.zzc(bArrCopyOfRange.length), zzaeb.zzb(bArrCopyOfRange, zzbf.zza())));
        this.zzf = zzadzVar.zzc();
    }

    public static zzlt zzb(zzkx zzkxVar) throws GeneralSecurityException {
        return new zzacw(zzkxVar.zzf().zzd(zzbf.zza()), zzkxVar.zze());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbc
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length;
        byte[] bArrZzc;
        byte[] bArrZza;
        byte[][] bArr3 = {bArr2};
        byte[] bArr4 = this.zzf;
        int length2 = bArr4.length;
        int length3 = bArr.length;
        int i = length2 + 16;
        if (length3 < i) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        if (!zzuf.zzb(bArr4, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        Cipher cipher = (Cipher) zzc.get();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i);
        byte[] bArr5 = (byte[]) bArrCopyOfRange.clone();
        bArr5[8] = (byte) (bArr5[8] & 127);
        bArr5[12] = (byte) (bArr5[12] & 127);
        cipher.init(2, new SecretKeySpec(this.zze, "AES"), new IvParameterSpec(bArr5));
        int i2 = length3 - i;
        byte[] bArrDoFinal = cipher.doFinal(bArr, i, i2);
        if (i2 == 0 && bArrDoFinal == null && zzadv.zza()) {
            bArrDoFinal = new byte[0];
        }
        byte[][] bArr6 = (byte[][]) Arrays.copyOf(bArr3, 2);
        bArr6[1] = bArrDoFinal;
        int length4 = bArr6.length;
        zzwk zzwkVar = this.zzd;
        if (length4 == 0) {
            bArrZza = zzwkVar.zza(zzb, 16);
        } else {
            byte[] bArrZza2 = zzwkVar.zza(zza, 16);
            int i3 = 0;
            while (true) {
                length = bArr6.length - 1;
                if (i3 >= length) {
                    break;
                }
                byte[] bArr7 = bArr6[i3];
                if (bArr7 == null) {
                    bArr7 = new byte[0];
                }
                bArrZza2 = zzacx.zzc(zzvy.zzb(bArrZza2), zzwkVar.zza(bArr7, 16));
                i3++;
            }
            byte[] bArr8 = bArr6[length];
            int length5 = bArr8.length;
            if (length5 >= 16) {
                int length6 = bArrZza2.length;
                if (length5 < length6) {
                    throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
                }
                bArrZzc = Arrays.copyOf(bArr8, length5);
                for (int i4 = 0; i4 < bArrZza2.length; i4++) {
                    int i5 = (length5 - length6) + i4;
                    bArrZzc[i5] = (byte) (bArrZzc[i5] ^ bArrZza2[i4]);
                }
            } else {
                bArrZzc = zzacx.zzc(zzvy.zza(bArr8), zzvy.zzb(bArrZza2));
            }
            bArrZza = zzwkVar.zza(bArrZzc, 16);
        }
        if (MessageDigest.isEqual(bArrCopyOfRange, bArrZza)) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }
}
