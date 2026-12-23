package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpp {
    public static final byte[] zza = zzd(1, 0);
    public static final byte[] zzb;
    public static final byte[] zzc;
    public static final byte[] zzd;
    public static final byte[] zze;
    public static final byte[] zzf;
    public static final byte[] zzg;
    public static final byte[] zzh;
    public static final byte[] zzi;
    public static final byte[] zzj;
    public static final byte[] zzk;
    public static final byte[] zzl;
    private static final byte[] zzm;
    private static final byte[] zzn;
    private static final byte[] zzo;

    static {
        zzd(1, 2);
        zzb = zzd(2, 32);
        zzc = zzd(2, 16);
        zzd = zzd(2, 17);
        zze = zzd(2, 18);
        zzd(2, 25722);
        zzf = zzd(2, 1);
        zzg = zzd(2, 2);
        zzh = zzd(2, 3);
        zzi = zzd(2, 1);
        zzj = zzd(2, 2);
        zzk = zzd(2, 3);
        zzl = new byte[0];
        zzm = "KEM".getBytes(zzuf.zza);
        zzn = "HPKE".getBytes(zzuf.zza);
        zzo = "HPKE-v1".getBytes(zzuf.zza);
    }

    public static int zza(zzmm zzmmVar) {
        if (zzmmVar == zzmm.zzf) {
            return 32;
        }
        if (zzmmVar == zzmm.zza) {
            return 65;
        }
        if (zzmmVar == zzmm.zzb) {
            return 97;
        }
        if (zzmmVar == zzmm.zzc) {
            return 133;
        }
        if (zzmmVar == zzmm.zzg) {
            return 1120;
        }
        throw new IllegalArgumentException("Unable to determine KEM-encoding length for ".concat(String.valueOf(String.valueOf(zzmmVar))));
    }

    public static int zzb(zzmm zzmmVar) throws GeneralSecurityException {
        if (zzmmVar == zzmm.zzf || zzmmVar == zzmm.zza) {
            return 32;
        }
        if (zzmmVar == zzmm.zzb) {
            return 48;
        }
        if (zzmmVar == zzmm.zzc) {
            return 66;
        }
        if (zzmmVar == zzmm.zzg) {
            return 32;
        }
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }

    static byte[] zzc(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        return zzacx.zzb(zzn, bArr, bArr2, bArr3);
    }

    public static byte[] zzd(int i, int i2) {
        if (i2 < 0 || i2 >= (1 << (i * 8))) {
            throw new IllegalArgumentException("value too large");
        }
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ((i2 >> (((i - i3) - 1) * 8)) & 255);
        }
        return bArr;
    }

    static byte[] zze(byte[] bArr) throws GeneralSecurityException {
        return zzacx.zzb(zzm, bArr);
    }

    static byte[] zzf(String str, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return zzacx.zzb(zzo, bArr2, str.getBytes(zzuf.zza), bArr);
    }

    static byte[] zzg(String str, byte[] bArr, byte[] bArr2, int i) throws GeneralSecurityException {
        return zzacx.zzb(zzd(2, i), zzo, bArr2, str.getBytes(zzuf.zza), bArr);
    }
}
