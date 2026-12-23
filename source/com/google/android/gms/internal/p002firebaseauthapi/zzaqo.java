package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzaqo {
    private static volatile int zza = 100;

    zzaqo() {
    }

    abstract Object zza();

    abstract Object zzb(Object obj);

    abstract void zzc(Object obj, int i, int i2);

    abstract void zzd(Object obj, int i, long j);

    abstract void zze(Object obj, int i, Object obj2);

    abstract void zzf(Object obj, int i, zzanp zzanpVar);

    abstract void zzg(Object obj, int i, long j);

    final boolean zzh(Object obj, zzanu zzanuVar, int i) throws IOException {
        int iZzd = zzanuVar.zzd();
        int i2 = iZzd >>> 3;
        int i3 = iZzd & 7;
        if (i3 == 0) {
            zzg(obj, i2, zzanuVar.zzl());
            return true;
        }
        if (i3 == 1) {
            zzd(obj, i2, zzanuVar.zzk());
            return true;
        }
        if (i3 == 2) {
            zzf(obj, i2, zzanuVar.zzp());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                if (i != 0) {
                    return false;
                }
                throw new zzape("Protocol message end-group tag did not match expected tag.");
            }
            if (i3 != 5) {
                throw new zzapd("Protocol message tag had invalid wire type.");
            }
            zzc(obj, i2, zzanuVar.zzf());
            return true;
        }
        Object objZza = zza();
        int i4 = i2 << 3;
        int i5 = i + 1;
        if (i5 >= zza) {
            throw new zzape("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (zzanuVar.zzc() != Integer.MAX_VALUE && zzh(objZza, zzanuVar, i5)) {
        }
        if ((i4 | 4) != zzanuVar.zzd()) {
            throw new zzape("Protocol message end-group tag did not match expected tag.");
        }
        zze(obj, i2, zzb(objZza));
        return true;
    }
}
