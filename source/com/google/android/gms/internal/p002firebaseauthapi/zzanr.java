package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzanr extends zzant {
    private final InputStream zzf;
    private final byte[] zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    /* synthetic */ zzanr(InputStream inputStream, int i, zzans zzansVar) {
        super(null);
        this.zzm = Integer.MAX_VALUE;
        this.zzf = inputStream;
        this.zzg = new byte[4096];
        this.zzh = 0;
        this.zzj = 0;
        this.zzl = 0;
    }

    private final List zzG(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    int i3 = this.zzf.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    this.zzl += i3;
                    i2 += i3;
                } catch (zzape e) {
                    e.zza();
                    throw e;
                }
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private final void zzH() {
        int i = this.zzh + this.zzi;
        this.zzh = i;
        int i2 = this.zzl + i;
        int i3 = this.zzm;
        if (i2 <= i3) {
            this.zzi = 0;
            return;
        }
        int i4 = i2 - i3;
        this.zzi = i4;
        this.zzh = i - i4;
    }

    private final void zzI(int i) throws IOException {
        if (zzK(i)) {
            return;
        }
        if (!zzJ(this.zzl + this.zzj, i, Integer.MAX_VALUE)) {
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzape("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    private static boolean zzJ(int i, int i2, int i3) {
        return i3 < i || i2 > i3 - i;
    }

    private final boolean zzK(int i) throws IOException {
        int i2 = this.zzj;
        int i3 = i2 + i;
        int i4 = this.zzh;
        if (i3 <= i4) {
            throw new IllegalStateException("refillBuffer() called when " + i + " bytes were already available in buffer");
        }
        int i5 = this.zzl + i2;
        if (zzJ(i5, i, Integer.MAX_VALUE) || zzJ(i5, i, this.zzm)) {
            return false;
        }
        if (i2 > 0) {
            if (i4 > i2) {
                byte[] bArr = this.zzg;
                System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
            }
            this.zzl += i2;
            this.zzh -= i2;
            this.zzj = 0;
        }
        while (true) {
            int i6 = this.zzh;
            if (i6 >= i) {
                return true;
            }
            int i7 = (Integer.MAX_VALUE - this.zzl) - i6;
            if (i7 <= 0) {
                return false;
            }
            try {
                int i8 = this.zzf.read(this.zzg, this.zzh, Math.min(4096 - i6, i7));
                if (i8 == 0 || i8 < -1 || i8 > 4096) {
                    throw new IllegalStateException(String.valueOf(this.zzf.getClass()) + "#read(byte[]) returned invalid result: " + i8 + "\nThe InputStream implementation is buggy.");
                }
                if (i8 <= 0) {
                    return false;
                }
                this.zzh += i8;
                zzH();
            } catch (zzape e) {
                e.zza();
                throw e;
            }
        }
    }

    private final byte[] zzL(int i, boolean z) throws IOException {
        byte[] bArrZzM = zzM(i);
        if (bArrZzM != null) {
            return bArrZzM;
        }
        int i2 = this.zzj;
        int i3 = this.zzh;
        int i4 = i3 - i2;
        this.zzl += i3;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> listZzG = zzG(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.zzg, i2, bArr, 0, i4);
        for (byte[] bArr2 : listZzG) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    private final byte[] zzM(int i) throws IOException {
        if (i == 0) {
            return zzaoy.zza;
        }
        int i2 = this.zzl;
        int i3 = this.zzj;
        int i4 = i2 + i3;
        if (zzJ(i4, i, Integer.MAX_VALUE)) {
            throw new zzape("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i5 = this.zzm;
        if (zzJ(i4, i, i5)) {
            if (i5 >= i4) {
                zzD(i5 - i4);
            }
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = this.zzh - i3;
        int i7 = i - i6;
        if (i7 >= 4096) {
            try {
                if (i7 > this.zzf.available()) {
                    return null;
                }
            } catch (zzape e) {
                e.zza();
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.zzg, this.zzj, bArr, 0, i6);
        this.zzl += this.zzh;
        this.zzj = 0;
        this.zzh = 0;
        while (i6 < i) {
            try {
                int i8 = this.zzf.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzl += i8;
                i6 += i8;
            } catch (zzape e2) {
                e2.zza();
                throw e2;
            }
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final boolean zzA() throws IOException {
        return this.zzj == this.zzh && !zzK(1);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final boolean zzB() throws IOException {
        return zzr() != 0;
    }

    final long zzC() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.zzj == this.zzh) {
                zzI(1);
            }
            byte[] bArr = this.zzg;
            int i2 = this.zzj;
            this.zzj = i2 + 1;
            byte b = bArr[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw new zzape("CodedInputStream encountered a malformed varint.");
    }

    public final void zzD(int i) throws IOException {
        int i2 = this.zzh;
        int i3 = this.zzj;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.zzj = i3 + i;
            return;
        }
        if (i < 0) {
            throw new zzape("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i5 = this.zzl + i3;
        if (zzJ(i5, i, Integer.MAX_VALUE)) {
            throw new zzape("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i6 = this.zzm;
        if (zzJ(i5, i, i6)) {
            if (i6 >= i5) {
                zzD(i6 - i5);
            }
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzl = i5;
        this.zzh = 0;
        this.zzj = 0;
        while (i4 < i) {
            try {
                long j = i - i4;
                try {
                    long jSkip = this.zzf.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(String.valueOf(this.zzf.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (zzape e) {
                    e.zza();
                    throw e;
                }
            } catch (Throwable th) {
                this.zzl += i4;
                zzH();
                throw th;
            }
        }
        this.zzl += i4;
        zzH();
        if (i4 >= i) {
            return;
        }
        int i7 = this.zzh;
        int i8 = i7 - this.zzj;
        this.zzj = i7;
        zzI(1);
        while (true) {
            int i9 = i - i8;
            int i10 = this.zzh;
            if (i9 <= i10) {
                this.zzj = i9;
                return;
            } else {
                i8 += i10;
                this.zzj = i10;
                zzI(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzq());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzc() {
        int i = this.zzm;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.zzl + this.zzj);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzd() {
        return this.zzl + this.zzj;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzf() throws IOException {
        return zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzg() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzh() throws IOException {
        return zzj();
    }

    public final int zzi() throws IOException {
        int i = this.zzj;
        if (this.zzh - i < 4) {
            zzI(4);
            i = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i + 4;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzk() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzl() throws IOException {
        int iZzj = zzj();
        return (-(iZzj & 1)) ^ (iZzj >>> 1);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzm() throws IOException {
        if (zzA()) {
            this.zzk = 0;
            return 0;
        }
        int iZzj = zzj();
        this.zzk = iZzj;
        if ((iZzj >>> 3) != 0) {
            return iZzj;
        }
        throw new zzape("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzn() throws IOException {
        return zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final long zzo() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final long zzp() throws IOException {
        return zzr();
    }

    public final long zzq() throws IOException {
        int i = this.zzj;
        if (this.zzh - i < 8) {
            zzI(8);
            i = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i + 8;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        return ((((long) bArr[i + 6]) & 255) << 48) | (j & 255) | j2 | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final long zzs() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final long zzt() throws IOException {
        long jZzr = zzr();
        return (-(jZzr & 1)) ^ (jZzr >>> 1);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final long zzu() throws IOException {
        return zzr();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final zzanp zzv() throws IOException {
        int iZzj = zzj();
        int i = this.zzh;
        int i2 = this.zzj;
        if (iZzj <= i - i2 && iZzj > 0) {
            zzanp zzanpVarZzm = zzanp.zzm(this.zzg, i2, iZzj, false);
            this.zzj += iZzj;
            return zzanpVarZzm;
        }
        if (iZzj == 0) {
            return zzanp.zza;
        }
        if (iZzj < 0) {
            throw new zzape("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrZzM = zzM(iZzj);
        if (bArrZzM != null) {
            return zzanp.zzm(bArrZzM, 0, bArrZzM.length, false);
        }
        int i3 = this.zzj;
        int i4 = this.zzh;
        int i5 = i4 - i3;
        this.zzl += i4;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> listZzG = zzG(iZzj - i5);
        byte[] bArr = new byte[iZzj];
        System.arraycopy(this.zzg, i3, bArr, 0, i5);
        for (byte[] bArr2 : listZzG) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i5, length);
            i5 += length;
        }
        zzanp zzanpVar = zzanp.zza;
        try {
            return zzanp.zzn(bArr, false);
        } catch (zzape e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final String zzw() throws IOException {
        int iZzj = zzj();
        if (iZzj > 0) {
            int i = this.zzh;
            int i2 = this.zzj;
            if (iZzj <= i - i2) {
                String str = new String(this.zzg, i2, iZzj, StandardCharsets.UTF_8);
                this.zzj += iZzj;
                return str;
            }
        }
        if (iZzj == 0) {
            return "";
        }
        if (iZzj < 0) {
            throw new zzape("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iZzj > this.zzh) {
            return new String(zzL(iZzj, false), StandardCharsets.UTF_8);
        }
        zzI(iZzj);
        String str2 = new String(this.zzg, this.zzj, iZzj, StandardCharsets.UTF_8);
        this.zzj += iZzj;
        return str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final String zzx() throws IOException {
        byte[] bArrZzL;
        int iZzj = zzj();
        int i = this.zzj;
        int i2 = this.zzh;
        if (iZzj <= i2 - i && iZzj > 0) {
            bArrZzL = this.zzg;
            this.zzj = i + iZzj;
        } else {
            if (iZzj == 0) {
                return "";
            }
            if (iZzj < 0) {
                throw new zzape("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i = 0;
            if (iZzj <= i2) {
                zzI(iZzj);
                bArrZzL = this.zzg;
                this.zzj = iZzj;
            } else {
                bArrZzL = zzL(iZzj, false);
            }
        }
        return zzara.zzc(bArrZzL, i, iZzj);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final void zzy(int i) throws zzape {
        if (this.zzk != 0) {
            throw new zzape("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final void zzz(int i) {
        this.zzm = i;
        zzH();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zze(int i) throws zzape {
        if (i < 0) {
            throw new zzape("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = this.zzl + this.zzj;
        if (i > Integer.MAX_VALUE - i2) {
            throw new zzape("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i3 = this.zzm;
        if (zzJ(i2, i, i3)) {
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzm = i2 + i;
        zzH();
        return i3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzj() throws IOException {
        int i;
        int i2 = this.zzj;
        int i3 = this.zzh;
        if (i3 != i2) {
            byte[] bArr = this.zzg;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzj = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << Ascii.SO) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << Ascii.NAK);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << Ascii.FS)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.zzj = i5;
                return i;
            }
        }
        return (int) zzC();
    }

    public final long zzr() throws IOException {
        long j;
        long j2;
        long j3;
        int i = this.zzj;
        int i2 = this.zzh;
        if (i2 != i) {
            byte[] bArr = this.zzg;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.zzj = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << Ascii.SO) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << Ascii.NAK);
                        if (i9 < 0) {
                            long j4 = (-2080896) ^ i9;
                            i4 = i8;
                            j = j4;
                        } else {
                            i6 = i + 5;
                            long j5 = (((long) bArr[i8]) << 28) ^ ((long) i9);
                            if (j5 >= 0) {
                                j = j5 ^ 266354560;
                            } else {
                                i4 = i + 6;
                                long j6 = (((long) bArr[i6]) << 35) ^ j5;
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    int i10 = i + 7;
                                    long j7 = j6 ^ (((long) bArr[i4]) << 42);
                                    if (j7 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i4 = i + 8;
                                        j6 = j7 ^ (((long) bArr[i10]) << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i10 = i + 9;
                                            j7 = j6 ^ (((long) bArr[i4]) << 56);
                                            if (j7 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                byte b2 = bArr[i10];
                                                long j8 = j7 ^ (((long) b2) << 63);
                                                if (j8 >= 0) {
                                                    int i11 = i + 10;
                                                    if (b2 >= 0) {
                                                        j = j8 ^ (-9151873028817141888L);
                                                        i4 = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    j = j7 ^ j2;
                                    i4 = i10;
                                }
                                j = j6 ^ j3;
                            }
                        }
                    }
                    i4 = i6;
                }
                this.zzj = i4;
                return j;
            }
        }
        return zzC();
    }
}
