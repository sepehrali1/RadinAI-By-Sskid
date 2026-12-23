package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzof implements zzoi {
    private final zzez zza;
    private final int zzb;

    zzof(zzez zzezVar) {
        this.zza = zzezVar;
        this.zzb = zzezVar.zzb() + zzezVar.zzc();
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
        zzez zzezVar = this.zza;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, zzezVar.zzb());
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, zzezVar.zzb(), zzezVar.zzb() + zzezVar.zzc());
        zzeo zzeoVarZzd = zzeq.zzd();
        zzeoVarZzd.zzd(zzezVar);
        zzeoVarZzd.zza(zzaeb.zzb(bArrCopyOf, zzbf.zza()));
        zzeoVarZzd.zzb(zzaeb.zzb(bArrCopyOfRange2, zzbf.zza()));
        return zzadf.zzc(zzeoVarZzd.zze()).zza(bArrCopyOfRange, zzoj.zza);
    }
}
