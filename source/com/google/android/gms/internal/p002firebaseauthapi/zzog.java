package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzog implements zzoi {
    private final int zza;

    zzog(zzfu zzfuVar) throws GeneralSecurityException {
        if (zzfuVar.zzd() != zzfs.zzc) {
            throw new GeneralSecurityException("invalid variant");
        }
        this.zza = zzfuVar.zzb();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoi
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoi
    public final byte[] zzb(byte[] bArr, byte[] bArr2, int i) throws GeneralSecurityException {
        int length = bArr2.length;
        if (length < i) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (bArr.length != this.zza) {
            throw new GeneralSecurityException("invalid key size");
        }
        SecretKey secretKeyZzc = zziu.zzc(bArr);
        if (length < i + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecZza = zziu.zza(bArr2, i, 12);
        Cipher cipherZzb = zziu.zzb();
        cipherZzb.init(2, secretKeyZzc, algorithmParameterSpecZza);
        return cipherZzb.doFinal(bArr2, i + 12, (length - i) - 12);
    }
}
