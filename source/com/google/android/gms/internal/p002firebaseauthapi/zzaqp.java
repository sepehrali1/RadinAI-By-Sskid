package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaqp {
    private static final zzaqp zza = new zzaqp(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzaqp() {
        this(0, new int[8], new Object[8], true);
    }

    private zzaqp(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzaqp zzc() {
        return zza;
    }

    static zzaqp zze(zzaqp zzaqpVar, zzaqp zzaqpVar2) {
        int i = zzaqpVar.zzb + zzaqpVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzaqpVar.zzc, i);
        System.arraycopy(zzaqpVar2.zzc, 0, iArrCopyOf, zzaqpVar.zzb, zzaqpVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzaqpVar.zzd, i);
        System.arraycopy(zzaqpVar2.zzd, 0, objArrCopyOf, zzaqpVar.zzb, zzaqpVar2.zzb);
        return new zzaqp(i, iArrCopyOf, objArrCopyOf, true);
    }

    static zzaqp zzf() {
        return new zzaqp(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzaqp)) {
            return false;
        }
        zzaqp zzaqpVar = (zzaqp) obj;
        int i = this.zzb;
        if (i == zzaqpVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzaqpVar.zzc;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzaqpVar.zzd;
            int i3 = this.zzb;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = i + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.zzd;
        int i6 = this.zzb;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final int zza() {
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iNumberOfLeadingZeros3;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.zzd[i3]).longValue();
                    iNumberOfLeadingZeros3 = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzanp zzanpVar = (zzanp) this.zzd[i3];
                    int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i7) * 9;
                    int iZzd = zzanpVar.zzd();
                    iNumberOfLeadingZeros3 = ((352 - iNumberOfLeadingZeros4) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(iZzd) * 9)) >>> 6) + iZzd;
                } else if (i6 == 3) {
                    int iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i5 << 3) * 9;
                    iNumberOfLeadingZeros2 = ((zzaqp) this.zzd[i3]).zza();
                    int i8 = (352 - iNumberOfLeadingZeros5) >>> 6;
                    iNumberOfLeadingZeros = i8 + i8;
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new zzapd("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.zzd[i3]).intValue();
                    iNumberOfLeadingZeros3 = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 4;
                }
                i2 += iNumberOfLeadingZeros3;
            } else {
                int i9 = i5 << 3;
                long jLongValue = ((Long) this.zzd[i3]).longValue();
                iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i9) * 9)) >>> 6;
                iNumberOfLeadingZeros2 = (640 - (Long.numberOfLeadingZeros(jLongValue) * 9)) >>> 6;
            }
            iNumberOfLeadingZeros3 = iNumberOfLeadingZeros + iNumberOfLeadingZeros2;
            i2 += iNumberOfLeadingZeros3;
        }
        this.zze = i2;
        return i2;
    }

    public final int zzb() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2] >>> 3;
            zzanp zzanpVar = (zzanp) this.zzd[i2];
            int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(8) * 9;
            int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(16) * 9;
            int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i3) * 9;
            int iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(24) * 9;
            int iZzd = zzanpVar.zzd();
            int i4 = (352 - iNumberOfLeadingZeros2) >>> 6;
            iNumberOfLeadingZeros += i4 + i4 + ((352 - iNumberOfLeadingZeros3) >>> 6) + ((352 - iNumberOfLeadingZeros4) >>> 6) + ((352 - iNumberOfLeadingZeros5) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(iZzd) * 9)) >>> 6) + iZzd;
        }
        this.zze = iNumberOfLeadingZeros;
        return iNumberOfLeadingZeros;
    }

    final zzaqp zzd(zzaqp zzaqpVar) {
        if (zzaqpVar.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzaqpVar.zzb;
        zzm(i);
        System.arraycopy(zzaqpVar.zzc, 0, this.zzc, this.zzb, zzaqpVar.zzb);
        System.arraycopy(zzaqpVar.zzd, 0, this.zzd, this.zzb, zzaqpVar.zzb);
        this.zzb = i;
        return this;
    }

    final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    final void zzi(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzaps.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    final void zzj(int i, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    final void zzk(zzaob zzaobVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzaobVar.zzw(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzl(zzaob zzaobVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    zzaobVar.zzt(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzaobVar.zzm(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzaobVar.zzd(i3, (zzanp) obj);
                } else if (i4 == 3) {
                    zzaobVar.zzF(i3);
                    ((zzaqp) obj).zzl(zzaobVar);
                    zzaobVar.zzh(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(new zzapd("Protocol message tag had invalid wire type."));
                    }
                    zzaobVar.zzk(i3, ((Integer) obj).intValue());
                }
            }
        }
    }
}
