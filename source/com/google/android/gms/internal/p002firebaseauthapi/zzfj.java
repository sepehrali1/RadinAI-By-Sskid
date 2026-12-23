package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfj extends zzel {
    private final int zza;
    private final int zzb;
    private final int zzc = 16;
    private final zzfh zzd;

    /* synthetic */ zzfj(int i, int i2, int i3, zzfh zzfhVar, zzfi zzfiVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzd = zzfhVar;
    }

    public static zzfg zzd() {
        return new zzfg(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzfj)) {
            return false;
        }
        zzfj zzfjVar = (zzfj) obj;
        if (zzfjVar.zza == this.zza && zzfjVar.zzb == this.zzb) {
            int i = zzfjVar.zzc;
            if (zzfjVar.zzd == this.zzd) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(zzfj.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd);
    }

    public final String toString() {
        return "AesEax Parameters (variant: " + String.valueOf(this.zzd) + ", " + this.zzb + "-byte IV, 16-byte tag, and " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zzd != zzfh.zzc;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzfh zze() {
        return this.zzd;
    }
}
