package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzadf implements zzax {
    private final zzado zza;
    private final zzbz zzb;
    private final int zzc;
    private final byte[] zzd;

    private zzadf(zzado zzadoVar, zzbz zzbzVar, int i, byte[] bArr) {
        this.zza = zzadoVar;
        this.zzb = zzbzVar;
        this.zzc = i;
        this.zzd = bArr;
    }

    public static zzax zzc(zzeq zzeqVar) throws GeneralSecurityException {
        zzacr zzacrVar = new zzacr(zzeqVar.zzf().zzd(zzbf.zza()), zzeqVar.zze().zzd());
        String strValueOf = String.valueOf(String.valueOf(zzeqVar.zze().zzg()));
        return new zzadf(zzacrVar, new zzadu(new zzadt("HMAC".concat(strValueOf), new SecretKeySpec(zzeqVar.zzg().zzd(zzbf.zza()), "HMAC")), zzeqVar.zze().zze()), zzeqVar.zze().zze(), zzeqVar.zzc().zzc());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzd;
        int length = bArr.length;
        int i = this.zzc;
        int length2 = bArr3.length;
        if (length < i + length2) {
            throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
        }
        if (!zzuf.zzb(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        int i2 = length - i;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i2);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i2, length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArrCopyOf = Arrays.copyOf(ByteBuffer.allocate(8).putLong(0L).array(), 8);
        if (MessageDigest.isEqual(((zzadu) this.zzb).zza(zzacx.zzb(bArr2, bArrCopyOfRange, bArrCopyOf)), bArrCopyOfRange2)) {
            return this.zza.zza(bArrCopyOfRange);
        }
        throw new GeneralSecurityException("invalid MAC");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrZzb = this.zza.zzb(bArr);
        return zzacx.zzb(this.zzd, bArrZzb, this.zzb.zza(zzacx.zzb(new byte[0], bArrZzb, Arrays.copyOf(ByteBuffer.allocate(8).putLong(0L).array(), 8))));
    }
}
