package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzuq extends zzvi {
    private final int zza;
    private final int zzb;
    private final zzuo zzc;

    /* synthetic */ zzuq(int i, int i2, zzuo zzuoVar, zzup zzupVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = zzuoVar;
    }

    public static zzun zze() {
        return new zzun(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzuq)) {
            return false;
        }
        zzuq zzuqVar = (zzuq) obj;
        return zzuqVar.zza == this.zza && zzuqVar.zzd() == zzd() && zzuqVar.zzc == this.zzc;
    }

    public final int hashCode() {
        return Objects.hash(zzuq.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc);
    }

    public final String toString() {
        return "AES-CMAC Parameters (variant: " + String.valueOf(this.zzc) + ", " + this.zzb + "-byte tags, and " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zzc != zzuo.zzd;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        zzuo zzuoVar = this.zzc;
        if (zzuoVar == zzuo.zzd) {
            return this.zzb;
        }
        if (zzuoVar == zzuo.zza || zzuoVar == zzuo.zzb || zzuoVar == zzuo.zzc) {
            return this.zzb + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final zzuo zzf() {
        return this.zzc;
    }
}
