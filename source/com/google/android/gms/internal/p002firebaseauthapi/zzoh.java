package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzoh implements zzoi {
    private final zzlf zza;
    private final int zzb;

    zzoh(zzlf zzlfVar) {
        this.zza = zzlfVar;
        this.zzb = zzlfVar.zzb();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoi
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoi
    public final byte[] zzb(byte[] bArr, byte[] bArr2, int i) throws GeneralSecurityException {
        int length = bArr2.length;
        if (length < i) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, i, length);
        zzlf zzlfVar = this.zza;
        zzkv zzkvVarZzc = zzkx.zzc();
        zzkvVarZzc.zzc(zzlfVar);
        zzkvVarZzc.zzb(zzaeb.zzb(bArr, zzbf.zza()));
        return zzacw.zzb(zzkvVarZzc.zzd()).zza(bArrCopyOfRange, zzoj.zza);
    }
}
