package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzjn {
    public static final byte[] zza(byte[] bArr, byte[] bArr2, int i, byte[] bArr3, SecretKey secretKey) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        int length = bArr2.length;
        if (length < i + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecZza = zziu.zza(bArr, 0, 12);
        Cipher cipherZzb = zziu.zzb();
        cipherZzb.init(2, secretKey, algorithmParameterSpecZza);
        return cipherZzb.doFinal(bArr2, i, length - i);
    }
}
