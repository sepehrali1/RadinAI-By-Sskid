package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzanf {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    static int zza(byte[] bArr, int i, zzane zzaneVar) throws zzape {
        int iZzd = zzd(bArr, i, bArr.length, zzaneVar);
        int i2 = zzaneVar.zza;
        if (i2 == 0) {
            zzaneVar.zzc = zzanp.zza;
            return iZzd;
        }
        zzaneVar.zzc = zzanp.zzl(bArr, iZzd, i2);
        return iZzd + i2;
    }

    static int zzb(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    static int zzc(zzaqb zzaqbVar, byte[] bArr, int i, int i2, int i3, zzane zzaneVar) throws IOException {
        Object objZze = zzaqbVar.zze();
        int iZzm = zzm(objZze, zzaqbVar, bArr, i, i2, i3, zzaneVar);
        zzaqbVar.zzf(objZze);
        zzaneVar.zzc = objZze;
        return iZzm;
    }

    static int zzd(byte[] bArr, int i, int i2, zzane zzaneVar) throws zzape {
        int iZzi = zzi(bArr, i, zzaneVar);
        int i3 = zzaneVar.zza;
        if (i3 < 0) {
            throw new zzape("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i3 <= i2 - iZzi) {
            return iZzi;
        }
        throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int zze(zzaqb zzaqbVar, byte[] bArr, int i, int i2, zzane zzaneVar) throws IOException {
        Object objZze = zzaqbVar.zze();
        int iZzn = zzn(objZze, zzaqbVar, bArr, i, i2, zzaneVar);
        zzaqbVar.zzf(objZze);
        zzaneVar.zzc = objZze;
        return iZzn;
    }

    static int zzf(zzaqb zzaqbVar, int i, byte[] bArr, int i2, int i3, zzaox zzaoxVar, zzane zzaneVar) throws IOException {
        int iZze = zze(zzaqbVar, bArr, i2, i3, zzaneVar);
        zzaoxVar.add(zzaneVar.zzc);
        while (iZze < i3) {
            int iZzi = zzi(bArr, iZze, zzaneVar);
            if (i != zzaneVar.zza) {
                break;
            }
            iZze = zze(zzaqbVar, bArr, iZzi, i3, zzaneVar);
            zzaoxVar.add(zzaneVar.zzc);
        }
        return iZze;
    }

    static int zzg(byte[] bArr, int i, zzaox zzaoxVar, zzane zzaneVar) throws IOException {
        zzaou zzaouVar = (zzaou) zzaoxVar;
        int iZzd = zzd(bArr, i, bArr.length, zzaneVar);
        int i2 = zzaneVar.zza + iZzd;
        while (iZzd < i2) {
            iZzd = zzi(bArr, iZzd, zzaneVar);
            zzaouVar.zzf(zzaneVar.zza);
        }
        if (iZzd == i2) {
            return iZzd;
        }
        throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int zzh(int i, byte[] bArr, int i2, int i3, zzaqp zzaqpVar, zzane zzaneVar) throws zzape {
        if ((i >>> 3) == 0) {
            throw new zzape("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzl = zzl(bArr, i2, zzaneVar);
            zzaqpVar.zzj(i, Long.valueOf(zzaneVar.zzb));
            return iZzl;
        }
        if (i4 == 1) {
            zzaqpVar.zzj(i, Long.valueOf(zzo(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzd = zzd(bArr, i2, bArr.length, zzaneVar);
            int i5 = zzaneVar.zza;
            if (i5 == 0) {
                zzaqpVar.zzj(i, zzanp.zza);
            } else {
                zzaqpVar.zzj(i, zzanp.zzl(bArr, iZzd, i5));
            }
            return iZzd + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzape("Protocol message contained an invalid tag (zero).");
            }
            zzaqpVar.zzj(i, Integer.valueOf(zzb(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzaqp zzaqpVarZzf = zzaqp.zzf();
        int i7 = zzaneVar.zze + 1;
        zzaneVar.zze = i7;
        zzp(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iZzi = zzi(bArr, i2, zzaneVar);
            int i9 = zzaneVar.zza;
            if (i9 == i6) {
                i8 = i9;
                i2 = iZzi;
                break;
            }
            i2 = zzh(i9, bArr, iZzi, i3, zzaqpVarZzf, zzaneVar);
            i8 = i9;
        }
        zzaneVar.zze--;
        if (i2 > i3 || i8 != i6) {
            throw new zzape("Failed to parse the message.");
        }
        zzaqpVar.zzj(i, zzaqpVarZzf);
        return i2;
    }

    static int zzi(byte[] bArr, int i, zzane zzaneVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzj(b, bArr, i2, zzaneVar);
        }
        zzaneVar.zza = b;
        return i2;
    }

    static int zzj(int i, byte[] bArr, int i2, zzane zzaneVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzaneVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzaneVar.zza = i5 | (b2 << Ascii.SO);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzaneVar.zza = i7 | (b3 << Ascii.NAK);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzaneVar.zza = i9 | (b4 << Ascii.FS);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzaneVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int zzk(int i, byte[] bArr, int i2, int i3, zzaox zzaoxVar, zzane zzaneVar) {
        zzaou zzaouVar = (zzaou) zzaoxVar;
        int iZzi = zzi(bArr, i2, zzaneVar);
        zzaouVar.zzf(zzaneVar.zza);
        while (iZzi < i3) {
            int iZzi2 = zzi(bArr, iZzi, zzaneVar);
            if (i != zzaneVar.zza) {
                break;
            }
            iZzi = zzi(bArr, iZzi2, zzaneVar);
            zzaouVar.zzf(zzaneVar.zza);
        }
        return iZzi;
    }

    static int zzl(byte[] bArr, int i, zzane zzaneVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzaneVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        zzaneVar.zzb = j2;
        return i3;
    }

    static int zzm(Object obj, zzaqb zzaqbVar, byte[] bArr, int i, int i2, int i3, zzane zzaneVar) throws IOException {
        int i4 = zzaneVar.zze + 1;
        zzaneVar.zze = i4;
        zzp(i4);
        int iZzc = ((zzapt) zzaqbVar).zzc(obj, bArr, i, i2, i3, zzaneVar);
        zzaneVar.zze--;
        zzaneVar.zzc = obj;
        return iZzc;
    }

    static int zzn(Object obj, zzaqb zzaqbVar, byte[] bArr, int i, int i2, zzane zzaneVar) throws IOException {
        int iZzd = zzd(bArr, i, i2, zzaneVar);
        int i3 = zzaneVar.zza;
        int i4 = zzaneVar.zze + 1;
        zzaneVar.zze = i4;
        zzp(i4);
        int i5 = i3 + iZzd;
        zzaqbVar.zzi(obj, bArr, iZzd, i5, zzaneVar);
        zzaneVar.zze--;
        zzaneVar.zzc = obj;
        return i5;
    }

    static long zzo(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    private static void zzp(int i) throws zzape {
        if (i >= zzb) {
            throw new zzape("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
