package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzvf extends zzvi {
    private final int zza;
    private final int zzb;
    private final zzvd zzc;
    private final zzvc zzd;

    /* synthetic */ zzvf(int i, int i2, zzvd zzvdVar, zzvc zzvcVar, zzve zzveVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = zzvdVar;
        this.zzd = zzvcVar;
    }

    public static zzvb zze() {
        return new zzvb(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzvf)) {
            return false;
        }
        zzvf zzvfVar = (zzvf) obj;
        return zzvfVar.zza == this.zza && zzvfVar.zzd() == zzd() && zzvfVar.zzc == this.zzc && zzvfVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzvf.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc, this.zzd);
    }

    public final String toString() {
        zzvc zzvcVar = this.zzd;
        return "HMAC Parameters (variant: " + String.valueOf(this.zzc) + ", hashType: " + String.valueOf(zzvcVar) + ", " + this.zzb + "-byte tags, and " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zzc != zzvd.zzd;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        zzvd zzvdVar = this.zzc;
        if (zzvdVar == zzvd.zzd) {
            return this.zzb;
        }
        if (zzvdVar == zzvd.zza || zzvdVar == zzvd.zzb || zzvdVar == zzvd.zzc) {
            return this.zzb + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final zzvc zzf() {
        return this.zzd;
    }

    public final zzvd zzg() {
        return this.zzc;
    }
}
