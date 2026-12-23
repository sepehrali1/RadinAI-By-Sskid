package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzoe implements zzpb {
    zzoe() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpb
    public final int zza() {
        return 32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpb
    public final byte[] zzb() {
        return zzpp.zzk;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzpb
    public final byte[] zzc(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != 32) {
            throw new InvalidAlgorithmParameterException("Unexpected key length: 32");
        }
        if (zzjg.zze()) {
            return zzjs.zza(bArr).zzb(bArr2, bArr3, i, bArr4);
        }
        return new zzjq(bArr).zzd(bArr2, Arrays.copyOfRange(bArr3, i, bArr3.length), bArr4);
    }
}
