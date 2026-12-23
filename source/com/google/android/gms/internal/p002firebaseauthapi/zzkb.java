package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzkb implements zzax {
    private final byte[] zza;
    private final int zzb;
    private final zzwk zzc;

    private zzkb(byte[] bArr, zzadz zzadzVar, int i) throws GeneralSecurityException {
        this.zzc = zzadr.zzb(zzwi.zzc(zzwj.zzc(bArr.length), zzaeb.zzb(bArr, zzbf.zza())));
        this.zza = zzadzVar.zzc();
        this.zzb = i;
    }

    public static zzax zzc(zzhw zzhwVar) throws GeneralSecurityException {
        return new zzkb(zzhwVar.zzf().zzd(zzbf.zza()), zzhwVar.zzc(), zzhwVar.zze().zzb());
    }

    private final byte[] zzd(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int length = bArr.length;
        if (length > 12 || length < 8) {
            throw new GeneralSecurityException("invalid salt size");
        }
        System.arraycopy(bArr, 0, bArr2, 4, length);
        System.arraycopy(bArr, 0, bArr3, 4, length);
        zzwk zzwkVar = this.zzc;
        byte[] bArr4 = new byte[32];
        System.arraycopy(zzwkVar.zza(bArr2, 16), 0, bArr4, 0, 16);
        System.arraycopy(zzwkVar.zza(bArr3, 16), 0, bArr4, 16, 16);
        return bArr4;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        byte[] bArr3 = this.zza;
        int i = this.zzb;
        int length = bArr.length;
        int length2 = bArr3.length;
        int i2 = i + length2;
        if (length < i2 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!zzuf.zzb(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrZzd = zzd(Arrays.copyOfRange(bArr, length2, i2));
        if (!zzkt.zza(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        int i3 = i2 + 12;
        return zzjn.zza(Arrays.copyOfRange(bArr, i2, i3), bArr, i3, null, zziu.zzc(bArrZzd));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("plaintext is null");
        }
        int i = this.zzb;
        int i2 = i + 12;
        byte[] bArrZzb = zzty.zzb(i2);
        byte[] bArrCopyOf = Arrays.copyOf(bArrZzb, i);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrZzb, i, i2);
        byte[] bArrZzd = zzd(bArrCopyOf);
        if (!zzkt.zza(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        SecretKey secretKeyZzc = zziu.zzc(bArrZzd);
        byte[] bArr3 = this.zza;
        int length = bArr3.length;
        int length2 = bArrCopyOfRange.length;
        int i3 = i + length + length2;
        if (length2 != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        AlgorithmParameterSpec algorithmParameterSpecZza = zziu.zza(bArrCopyOfRange, 0, 12);
        Cipher cipherZzb = zziu.zzb();
        cipherZzb.init(1, secretKeyZzc, algorithmParameterSpecZza);
        int length3 = bArr.length;
        int outputSize = cipherZzb.getOutputSize(length3);
        if (outputSize > Integer.MAX_VALUE - i3) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr4 = new byte[i3 + outputSize];
        if (cipherZzb.doFinal(bArr, 0, length3, bArr4, i3) != outputSize) {
            throw new GeneralSecurityException("not enough data written");
        }
        System.arraycopy(bArr3, 0, bArr4, 0, length);
        System.arraycopy(bArrZzb, 0, bArr4, length, bArrZzb.length);
        return bArr4;
    }
}
