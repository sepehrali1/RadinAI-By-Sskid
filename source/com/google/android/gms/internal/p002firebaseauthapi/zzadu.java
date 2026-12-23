package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzadu implements zzbz {
    private static final byte[] zza = {0};
    private final zzwk zzb;
    private final int zzc;
    private final byte[] zzd;
    private final byte[] zze;

    private zzadu(zzui zzuiVar) throws GeneralSecurityException {
        this.zzb = zzadr.zzb(zzwi.zzc(zzwj.zzc(zzuiVar.zzd().zzc()), zzuiVar.zzf()));
        this.zzc = zzuiVar.zzd().zzb();
        this.zzd = zzuiVar.zze().zzc();
        if (zzuiVar.zzd().zzf().equals(zzuo.zzc)) {
            this.zze = Arrays.copyOf(zza, 1);
        } else {
            this.zze = new byte[0];
        }
    }

    public static zzbz zzb(zzui zzuiVar) throws GeneralSecurityException {
        return new zzadu(zzuiVar);
    }

    public static zzbz zzc(zzuv zzuvVar) throws GeneralSecurityException {
        return new zzadu(zzuvVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbz
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = this.zze;
        int length = bArr2.length;
        byte[] bArr3 = this.zzd;
        return length > 0 ? zzacx.zzb(bArr3, this.zzb.zza(zzacx.zzb(bArr, bArr2), this.zzc)) : zzacx.zzb(bArr3, this.zzb.zza(bArr, this.zzc));
    }

    private zzadu(zzuv zzuvVar) throws GeneralSecurityException {
        String strValueOf = String.valueOf(String.valueOf(zzuvVar.zzd().zzf()));
        this.zzb = new zzadt("HMAC".concat(strValueOf), new SecretKeySpec(zzuvVar.zzf().zzd(zzbf.zza()), "HMAC"));
        this.zzc = zzuvVar.zzd().zzb();
        this.zzd = zzuvVar.zze().zzc();
        if (zzuvVar.zzd().zzg().equals(zzvd.zzc)) {
            this.zze = Arrays.copyOf(zza, 1);
        } else {
            this.zze = new byte[0];
        }
    }

    public zzadu(zzwk zzwkVar, int i) throws GeneralSecurityException {
        this.zzb = zzwkVar;
        this.zzc = i;
        this.zzd = new byte[0];
        this.zze = new byte[0];
        zzwkVar.zza(new byte[0], i);
    }
}
