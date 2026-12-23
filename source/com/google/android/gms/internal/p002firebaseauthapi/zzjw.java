package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzjw {
    public static byte[] zza(byte[] bArr, byte[] bArr2) {
        long jZzb = zzb(bArr, 0) & 67108863;
        int i = 3;
        long jZzb2 = zzb(bArr, 3) >> 2;
        long jZzb3 = zzb(bArr, 6) >> 4;
        long jZzb4 = zzb(bArr, 9) >> 6;
        long jZzb5 = zzb(bArr, 12) >> 8;
        byte[] bArr3 = new byte[17];
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        int i2 = 0;
        while (true) {
            int length = bArr2.length;
            if (i2 >= length) {
                long j6 = j + (j2 >> 26);
                long j7 = j6 & 67108863;
                long j8 = j3 + (j6 >> 26);
                long j9 = j8 & 67108863;
                long j10 = j4 + (j8 >> 26);
                long j11 = j10 & 67108863;
                long j12 = j5 + ((j10 >> 26) * 5);
                long j13 = j12 & 67108863;
                long j14 = j13 + 5;
                long j15 = (j2 & 67108863) + (j12 >> 26);
                long j16 = j15 + (j14 >> 26);
                long j17 = (j16 >> 26) + j7;
                long j18 = j9 + (j17 >> 26);
                long j19 = (j11 + (j18 >> 26)) - 67108864;
                long j20 = j19 >> 63;
                long j21 = ~j20;
                long j22 = (j15 & j20) | (j16 & 67108863 & j21);
                long j23 = (j7 & j20) | (j17 & 67108863 & j21);
                long j24 = (j9 & j20) | (j18 & 67108863 & j21);
                long j25 = (j11 & j20) | (j19 & j21);
                long jZzb6 = (((j14 & 67108863 & j21) | (j13 & j20) | (j22 << 26)) & 4294967295L) + zzb(bArr, 16);
                long jZzb7 = (((j22 >> 6) | (j23 << 20)) & 4294967295L) + zzb(bArr, 20);
                long jZzb8 = (((j24 << 14) | (j23 >> 12)) & 4294967295L) + zzb(bArr, 24);
                long jZzb9 = (((j24 >> 18) | (j25 << 8)) & 4294967295L) + zzb(bArr, 28);
                byte[] bArr4 = new byte[16];
                zzc(bArr4, jZzb6 & 4294967295L, 0);
                long j26 = jZzb7 + (jZzb6 >> 32);
                zzc(bArr4, j26 & 4294967295L, 4);
                long j27 = jZzb8 + (j26 >> 32);
                zzc(bArr4, j27 & 4294967295L, 8);
                zzc(bArr4, (jZzb9 + (j27 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
            int iMin = Math.min(16, length - i2);
            System.arraycopy(bArr2, i2, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, 17, (byte) 0);
            }
            long j28 = jZzb5 & 1048575;
            long j29 = jZzb4 & 66076671;
            long j30 = jZzb3 & 67092735;
            long j31 = jZzb2 & 67108611;
            long j32 = j28 * 5;
            long j33 = j29 * 5;
            long j34 = j30 * 5;
            long jZzb10 = j5 + (zzb(bArr3, 0) & 67108863);
            long jZzb11 = j2 + ((zzb(bArr3, i) >> 2) & 67108863);
            long jZzb12 = j + ((zzb(bArr3, 6) >> 4) & 67108863);
            long jZzb13 = j3 + (zzb(bArr3, 9) >> 6);
            long jZzb14 = j4 + ((zzb(bArr3, 12) >> 8) | ((long) (bArr3[16] << Ascii.CAN)));
            long j35 = (jZzb10 * jZzb) + (jZzb11 * j32) + (jZzb12 * j33) + (jZzb13 * j34) + (j31 * 5 * jZzb14);
            long j36 = (jZzb10 * j31) + (jZzb11 * jZzb) + (jZzb12 * j32) + (jZzb13 * j33) + (j34 * jZzb14) + (j35 >> 26);
            long j37 = (jZzb10 * j30) + (jZzb11 * j31) + (jZzb12 * jZzb) + (jZzb13 * j32) + (j33 * jZzb14) + (j36 >> 26);
            long j38 = j37 & 67108863;
            long j39 = (jZzb10 * j29) + (jZzb11 * j30) + (jZzb12 * j31) + (jZzb13 * jZzb) + (jZzb14 * j32) + (j37 >> 26);
            long j40 = (jZzb10 * j28) + (jZzb11 * j29) + (jZzb12 * j30) + (jZzb13 * j31) + (jZzb14 * jZzb) + (j39 >> 26);
            j4 = j40 & 67108863;
            long j41 = (j35 & 67108863) + ((j40 >> 26) * 5);
            j5 = j41 & 67108863;
            j2 = (j36 & 67108863) + (j41 >> 26);
            i2 += 16;
            j3 = j39 & 67108863;
            j = j38;
            jZzb2 = jZzb2;
            i = 3;
        }
    }

    private static long zzb(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((long) (((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16))) & 4294967295L;
    }

    private static void zzc(byte[] bArr, long j, int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i + i2] = (byte) (255 & j);
            j >>= 8;
        }
    }
}
