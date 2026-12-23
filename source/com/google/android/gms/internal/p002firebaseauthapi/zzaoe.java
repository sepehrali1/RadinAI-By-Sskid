package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaoe {
    private final Object zza;
    private final int zzb;

    zzaoe(Object obj, int i) {
        this.zza = obj;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzaoe)) {
            return false;
        }
        zzaoe zzaoeVar = (zzaoe) obj;
        return this.zza == zzaoeVar.zza && this.zzb == zzaoeVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
