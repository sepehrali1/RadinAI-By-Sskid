package com.google.android.gms.internal.p002firebaseauthapi;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaqt extends zzaqu {
    zzaqt(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqu
    public final double zza(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqu
    public final float zzb(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqu
    public final void zzc(Object obj, long j, boolean z) {
        if (zzaqv.zza) {
            zzaqv.zzi(obj, j, z);
        } else {
            zzaqv.zzj(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqu
    public final void zzd(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqu
    public final void zze(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqu
    public final boolean zzf(Object obj, long j) {
        return zzaqv.zza ? zzaqv.zzq(obj, j) : zzaqv.zzr(obj, j);
    }
}
