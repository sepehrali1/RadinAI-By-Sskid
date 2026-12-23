package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaqh extends AbstractMap {
    private volatile zzaqf zzd;
    private boolean zzc = false;
    private Object[] zza = null;
    private int zzb = 0;
    private volatile boolean zze = true;

    zzaqh() {
    }

    private final int zzh(zzaoj zzaojVar) {
        int i = this.zzb - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            int iCompareTo = ((zzaqd) this.zza[i3]).zza().compareTo(zzaojVar);
            if (iCompareTo < 0) {
                i2 = i3 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return i3;
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi() {
        if (this.zzc) {
            throw new UnsupportedOperationException();
        }
    }

    private final void zzj(int i) {
        int length;
        Object[] objArr = this.zza;
        if (objArr == null || (length = objArr.length) == 0) {
            this.zza = new Object[Math.max(16, i)];
            return;
        }
        if (i > length) {
            if (!this.zze) {
                zzk();
                if (i <= this.zza.length) {
                    return;
                }
            }
            Object[] objArr2 = this.zza;
            int length2 = objArr2.length;
            int i2 = length2 + (length2 >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if ((-2147483639) + i > 0) {
                i = 2147483639;
            }
            this.zza = Arrays.copyOf(objArr2, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0043 A[Catch: all -> 0x005b, TryCatch #0 {, blocks: (B:8:0x000a, B:10:0x000e, B:12:0x0010, B:14:0x0015, B:16:0x0017, B:17:0x001e, B:19:0x0022, B:21:0x002a, B:23:0x003e, B:25:0x0049, B:24:0x0043, B:27:0x004e, B:28:0x0057, B:29:0x0059), top: B:35:0x000a }] */
    public final void zzk() {
        int i;
        if (this.zzc || this.zze) {
            return;
        }
        synchronized (this) {
            if (this.zze) {
                return;
            }
            int i2 = this.zzb;
            if (i2 <= 1) {
                return;
            }
            int i3 = 0;
            Arrays.sort(this.zza, 0, i2);
            int i4 = 0;
            while (true) {
                i = this.zzb;
                if (i3 >= i) {
                    break;
                }
                Object[] objArr = this.zza;
                zzaqd zzaqdVar = (zzaqd) objArr[i3];
                if (i4 > 0) {
                    int i5 = i4 - 1;
                    if (((zzaqd) objArr[i5]).zza().equals(zzaqdVar.zza())) {
                        this.zza[i5] = zzaqdVar;
                    } else {
                        this.zza[i4] = zzaqdVar;
                        i4++;
                    }
                } else {
                    this.zza[i4] = zzaqdVar;
                    i4++;
                }
                i3++;
            }
            if (i4 < i) {
                this.zzb = i4;
                Object[] objArr2 = this.zza;
                Arrays.fill(objArr2, i4, objArr2.length, (Object) null);
            }
            this.zze = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzi();
        if (this.zzb != 0) {
            this.zza = null;
            this.zzb = 0;
            this.zze = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        zzk();
        return zzh((zzaoj) obj) >= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        zzk();
        if (this.zzd == null) {
            this.zzd = new zzaqf(this, null);
        }
        return this.zzd;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaqh)) {
            return super.equals(obj);
        }
        zzaqh zzaqhVar = (zzaqh) obj;
        zzk();
        int i = this.zzb;
        zzaqhVar.zzk();
        if (i != zzaqhVar.zzb) {
            return false;
        }
        Object[] objArr = this.zza;
        Object[] objArr2 = zzaqhVar.zza;
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        zzk();
        int iZzh = zzh((zzaoj) obj);
        if (iZzh >= 0) {
            return ((zzaqd) this.zza[iZzh]).getValue();
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        zzk();
        int i = this.zzb;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.zza[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.zzb == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        zzb((zzaoj) obj, obj2);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        zzi();
        if (!(map instanceof zzaqh)) {
            zzj(this.zzb + map.size());
            for (Map.Entry entry : map.entrySet()) {
                zzb((zzaoj) entry.getKey(), entry.getValue());
            }
            return;
        }
        zzaqh zzaqhVar = (zzaqh) map;
        zzj(this.zzb + zzaqhVar.zzb);
        int i = this.zzb;
        int i2 = zzaqhVar.zzb + i;
        for (int i3 = i; i3 < i2; i3++) {
            zzaqd zzaqdVar = (zzaqd) zzaqhVar.zza[i3 - i];
            zzb(zzaqdVar.zza(), zzaqdVar.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        zzi();
        zzk();
        int iZzh = zzh((zzaoj) obj);
        if (iZzh < 0) {
            return null;
        }
        Object value = ((zzaqd) this.zza[iZzh]).getValue();
        Object[] objArr = this.zza;
        System.arraycopy(objArr, iZzh + 1, objArr, iZzh, (this.zzb - iZzh) - 1);
        Object[] objArr2 = this.zza;
        int i = this.zzb - 1;
        this.zzb = i;
        objArr2[i] = null;
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        zzk();
        return this.zzb;
    }

    public final Object zzb(zzaoj zzaojVar, Object obj) {
        zzi();
        Objects.requireNonNull(zzaojVar);
        boolean z = this.zze;
        int i = this.zzb;
        if (i > 0) {
            int iCompareTo = zzaojVar.compareTo(((zzaqd) this.zza[i - 1]).zza());
            if (iCompareTo < 0) {
                z = false;
            } else if (iCompareTo == 0) {
                ((zzaqd) this.zza[this.zzb - 1]).setValue(obj);
                return null;
            }
        }
        zzj(this.zzb + 1);
        Object[] objArr = this.zza;
        int i2 = this.zzb;
        this.zzb = i2 + 1;
        objArr[i2] = new zzaqd(this, zzaojVar, obj);
        this.zze = z;
        return null;
    }

    public final Map.Entry zzc(int i) {
        zzk();
        if (i < this.zzb) {
            return (zzaqd) this.zza[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    public final void zzf() {
        if (this.zzc) {
            return;
        }
        zzk();
        if (this.zza != null) {
            for (int i = 0; i < this.zzb; i++) {
                zzaqd zzaqdVar = (zzaqd) this.zza[i];
                if (zzaqdVar.zza().zze()) {
                    zzaqdVar.setValue(Collections.unmodifiableList((List) zzaqdVar.getValue()));
                }
            }
        }
        this.zzc = true;
    }
}
