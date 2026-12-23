package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpq implements zzbd {
    private final zzbd zza;
    private final byte[] zzb;

    private zzpq(zzbd zzbdVar, byte[] bArr) {
        this.zza = zzbdVar;
        this.zzb = bArr;
    }

    public static zzbd zzb(zzrq zzrqVar) throws GeneralSecurityException {
        zzcf zzcfVarZzd = zzrqVar.zzd(zzbf.zza());
        return new zzpq((zzbd) zzrd.zzc().zza(zzcfVarZzd.zzf(), zzbd.class).zzc(zzcfVarZzd.zzd()), zztw.zza(zzcfVarZzd.zzb(), zzrqVar.zzb()).zzc());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbd
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr3.length;
        if (length == 0) {
            return this.zza.zza(bArr, null);
        }
        if (!zzuf.zzb(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        return this.zza.zza(Arrays.copyOfRange(bArr, length, bArr.length), null);
    }
}
