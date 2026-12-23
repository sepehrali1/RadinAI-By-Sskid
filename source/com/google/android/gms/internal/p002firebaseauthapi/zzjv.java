package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzjv implements zzax {
    private final zzax zza;
    private final byte[] zzb;

    private zzjv(zzax zzaxVar, byte[] bArr) {
        this.zza = zzaxVar;
        int length = bArr.length;
        if (length != 0 && length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.zzb = bArr;
    }

    public static zzax zzc(zzrq zzrqVar) throws GeneralSecurityException {
        zzcf zzcfVarZzd = zzrqVar.zzd(zzbf.zza());
        return new zzjv((zzax) zzrd.zzc().zza(zzcfVarZzd.zzf(), zzax.class).zzc(zzcfVarZzd.zzd()), zztw.zza(zzcfVarZzd.zzb(), zzrqVar.zzb()).zzc());
    }

    public static zzax zzd(zzax zzaxVar, zzadz zzadzVar) {
        return new zzjv(zzaxVar, zzadzVar.zzc());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        if (bArr3.length == 0) {
            return this.zza.zza(bArr, null);
        }
        if (zzuf.zzb(bArr3, bArr)) {
            return this.zza.zza(Arrays.copyOfRange(bArr, 5, bArr.length), null);
        }
        throw new GeneralSecurityException("wrong prefix");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr3.length;
        zzax zzaxVar = this.zza;
        return length == 0 ? zzaxVar.zzb(bArr, null) : zzacx.zzb(bArr3, zzaxVar.zzb(bArr, null));
    }
}
