package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzanq extends zzant {
    private final byte[] zzf;
    private final int zzg;
    private int zzh;
    private int zzi;
    private final int zzj;
    private int zzk;
    private int zzl;

    /* synthetic */ zzanq(byte[] bArr, int i, int i2, boolean z, zzans zzansVar) {
        super(null);
        this.zzl = Integer.MAX_VALUE;
        this.zzf = bArr;
        int i3 = i2 + i;
        this.zzg = i3;
        this.zzh = i3;
        this.zzi = i;
        this.zzj = i;
    }

    private final void zzC(int i) {
        this.zzl = i;
        int i2 = this.zzg;
        if (i > i2) {
            i = i2;
        }
        this.zzh = i;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final boolean zzA() throws IOException {
        return this.zzi == this.zzh;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final boolean zzB() throws IOException {
        return zzr() != 0;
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
        int i = this.zzl;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.zzi;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzd() {
        return this.zzi - this.zzj;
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
        int i = this.zzi;
        if (this.zzh - i < 4) {
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.zzf;
        this.zzi = i + 4;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0070 A[PHI: r4
  0x0070: PHI (r4v5 int) = (r4v4 int), (r4v9 int), (r4v11 int) binds: [B:17:0x0043, B:21:0x004f, B:25:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zzj() throws IOException {
        try {
            int i = this.zzi;
            byte[] bArr = this.zzf;
            int i2 = i + 1;
            int i3 = bArr[i];
            if (i3 < 0) {
                int i4 = i + 2;
                int i5 = (bArr[i2] << 7) ^ i3;
                if (i5 < 0) {
                    i3 = (i5 == true ? 1 : 0) ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (i5 == true ? 1 : 0) ^ (bArr[i4] << 14);
                    if (i7 >= 0) {
                        int i8 = i7 ^ 16256;
                        i2 = i6;
                        i3 = i8;
                    } else {
                        i4 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            i3 = i9 ^ (-2080896);
                        } else {
                            int i10 = i + 5;
                            int i11 = bArr[i4];
                            int i12 = (i9 ^ (i11 << 28)) ^ 266354560;
                            if (i11 < 0) {
                                i4 = i + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i + 7;
                                    if (bArr[i4] < 0) {
                                        i4 = i + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i + 9;
                                            if (bArr[i4] < 0) {
                                                int i13 = i + 10;
                                                if (bArr[i10] < 0) {
                                                    throw new zzape("CodedInputStream encountered a malformed varint.");
                                                }
                                                i3 = i12;
                                                i2 = i13;
                                            } else {
                                                int i14 = i10;
                                                i3 = i12;
                                                i2 = i14;
                                            }
                                        }
                                    } else {
                                        int i15 = i10;
                                        i3 = i12;
                                        i2 = i15;
                                    }
                                }
                                i3 = i12;
                            } else {
                                int i16 = i10;
                                i3 = i12;
                                i2 = i16;
                            }
                        }
                    }
                }
                i2 = i4;
            }
            this.zzi = i2;
            if (i2 <= this.zzh) {
                return i3;
            }
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (zzape e) {
            if (this.zzi > this.zzh) {
                throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            throw e;
        } catch (IndexOutOfBoundsException unused) {
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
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
        int i = this.zzi;
        if (this.zzh - i < 8) {
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.zzf;
        this.zzi = i + 8;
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
        if (iZzj > 0) {
            int i = this.zzh;
            int i2 = this.zzi;
            if (iZzj <= i - i2) {
                zzanp zzanpVarZzm = zzanp.zzm(this.zzf, i2, iZzj, false);
                this.zzi += iZzj;
                return zzanpVarZzm;
            }
        }
        if (iZzj == 0) {
            return zzanp.zza;
        }
        if (iZzj > 0) {
            int i3 = this.zzh;
            int i4 = this.zzi;
            if (iZzj <= i3 - i4) {
                int i5 = iZzj + i4;
                this.zzi = i5;
                return zzanp.zzn(Arrays.copyOfRange(this.zzf, i4, i5), false);
            }
        }
        if (iZzj <= 0) {
            throw new zzape("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final String zzw() throws IOException {
        int iZzj = zzj();
        if (iZzj > 0) {
            int i = this.zzh;
            int i2 = this.zzi;
            if (iZzj <= i - i2) {
                String str = new String(this.zzf, i2, iZzj, StandardCharsets.UTF_8);
                this.zzi += iZzj;
                return str;
            }
        }
        if (iZzj == 0) {
            return "";
        }
        if (iZzj < 0) {
            throw new zzape("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final String zzx() throws IOException {
        int iZzj = zzj();
        if (iZzj > 0) {
            int i = this.zzh;
            int i2 = this.zzi;
            if (iZzj <= i - i2) {
                String strZzc = zzara.zzc(this.zzf, i2, iZzj);
                this.zzi += iZzj;
                return strZzc;
            }
        }
        if (iZzj == 0) {
            return "";
        }
        if (iZzj <= 0) {
            throw new zzape("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final void zzy(int i) throws zzape {
        if (this.zzk != 0) {
            throw new zzape("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final void zzz(int i) {
        zzC(i);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzant
    public final int zze(int i) throws zzape {
        if (i < 0) {
            throw new zzape("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = this.zzi;
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
            if (i > Integer.MAX_VALUE - (i2 - this.zzj)) {
                throw new zzape("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
        }
        int i4 = this.zzl;
        if (i3 > i4) {
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        zzC(i3);
        return i4;
    }

    public final long zzr() throws IOException {
        long j;
        long j2;
        long j3;
        int i = this.zzi;
        int i2 = this.zzh;
        long j4 = 0;
        if (i2 != i) {
            byte[] bArr = this.zzf;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.zzi = i3;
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
                            j = (-2080896) ^ i9;
                            i4 = i8;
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
                                j = j3 ^ j6;
                            }
                        }
                    }
                    i4 = i6;
                }
                this.zzi = i4;
                return j;
            }
        }
        for (int i12 = 0; i12 < 64; i12 += 7) {
            int i13 = this.zzi;
            if (i13 == this.zzh) {
                throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            byte[] bArr2 = this.zzf;
            this.zzi = i13 + 1;
            byte b3 = bArr2[i13];
            j4 |= ((long) (b3 & 127)) << i12;
            if ((b3 & 128) == 0) {
                return j4;
            }
        }
        throw new zzape("CodedInputStream encountered a malformed varint.");
    }
}
