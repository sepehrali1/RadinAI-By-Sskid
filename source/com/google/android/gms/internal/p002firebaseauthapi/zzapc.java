package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzapc {
    protected volatile zzapq zza;
    private final zzapq zzb;
    private final zzaof zzc;
    private volatile zzanp zzd;
    private volatile boolean zze;

    zzapc(zzapq zzapqVar) {
        if (zzapqVar == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.zza = zzapqVar;
        this.zzb = zzapqVar.zzR();
        int i = zzaof.zzb;
        int i2 = zzand.zza;
        this.zzc = zzaof.zza;
        this.zzd = null;
        this.zze = false;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzapc)) {
            return zzc().equals(obj);
        }
        zzapc zzapcVar = (zzapc) obj;
        if (this.zzd == null || zzapcVar.zzd == null || this.zzc != zzapcVar.zzc || !this.zzd.equals(zzapcVar.zzd)) {
            return zzc().equals(zzapcVar.zzc());
        }
        return true;
    }

    public final int hashCode() {
        return zzc().hashCode();
    }

    public final String toString() {
        return zzc().toString();
    }

    final int zza(int i) {
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
        int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
        int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i) * 9;
        int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
        int iZzd = this.zzd != null ? this.zzd.zzd() : this.zza.zzs();
        int i2 = (352 - iNumberOfLeadingZeros) >>> 6;
        return i2 + i2 + ((352 - iNumberOfLeadingZeros2) >>> 6) + ((352 - iNumberOfLeadingZeros3) >>> 6) + ((352 - iNumberOfLeadingZeros4) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(iZzd) * 9)) >>> 6) + iZzd;
    }

    final zzanp zzb() {
        if (this.zzd != null) {
            return this.zzd;
        }
        synchronized (this) {
            if (this.zzd != null) {
                return this.zzd;
            }
            this.zzd = this.zza.zzo();
            return this.zzd;
        }
    }

    final zzapq zzc() {
        try {
            return this.zza;
        } catch (zzape unused) {
            this.zzc.zzc();
            return this.zzb;
        }
    }
}
