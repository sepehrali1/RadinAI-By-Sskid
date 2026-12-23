package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzanp implements Iterable, Serializable {
    public static final zzanp zza = new zzann(zzaoy.zza);
    private int zzb = 0;

    static {
        int i = zzand.zza;
    }

    zzanp() {
    }

    public static zzanp zzl(byte[] bArr, int i, int i2) {
        try {
            return zzm(bArr, i, i2, false);
        } catch (zzape e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    static zzanp zzm(byte[] bArr, int i, int i2, boolean z) throws zzape {
        if (i2 == 0) {
            return zza;
        }
        zzk(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new zzann(bArr2);
    }

    static zzanp zzn(byte[] bArr, boolean z) throws zzape {
        return bArr.length == 0 ? zza : new zzann(bArr);
    }

    static /* bridge */ /* synthetic */ boolean zzo(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        zzk(i, i4, bArr.length);
        zzk(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzanp)) {
            return false;
        }
        zzanp zzanpVar = (zzanp) obj;
        int iZzd = zzd();
        if (iZzd != zzanpVar.zzd()) {
            return false;
        }
        if (iZzd == 0) {
            return true;
        }
        int i = this.zzb;
        int i2 = zzanpVar.zzb;
        if (i == 0 || i2 == 0 || i == i2) {
            return zzi(zzanpVar);
        }
        return false;
    }

    public final int hashCode() {
        int iZzc = this.zzb;
        if (iZzc == 0) {
            int iZzd = zzd();
            iZzc = zzc(iZzd, 0, iZzd);
            if (iZzc == 0) {
                iZzc = 1;
            }
            this.zzb = iZzc;
        }
        return iZzc;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzani(this);
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        Integer numValueOf = Integer.valueOf(zzd());
        if (zzd() <= 50) {
            int i = zzaqj.zza;
            strConcat = zzaqj.zza(zzp());
        } else {
            zzanp zzanpVarZze = zze(0, 47);
            int i2 = zzaqj.zza;
            strConcat = zzaqj.zza(zzanpVarZze.zzp()).concat("...");
        }
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, numValueOf, strConcat);
    }

    abstract byte zza(int i);

    protected abstract int zzc(int i, int i2, int i3);

    public abstract int zzd();

    public abstract zzanp zze(int i, int i2);

    public abstract zzant zzf();

    protected abstract void zzg(byte[] bArr, int i, int i2, int i3);

    abstract void zzh(zzanh zzanhVar) throws IOException;

    protected abstract boolean zzi(zzanp zzanpVar);

    public final byte[] zzp() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return zzaoy.zza;
        }
        byte[] bArr = new byte[iZzd];
        zzg(bArr, 0, 0, iZzd);
        return bArr;
    }

    static int zzk(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i + " < 0");
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i + ", " + i2);
        }
        throw new IndexOutOfBoundsException("End index: " + i2 + " >= " + i3);
    }
}
