package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgf extends zzel {
    private final int zza;
    private final zzgd zzb;

    /* synthetic */ zzgf(int i, zzgd zzgdVar, zzge zzgeVar) {
        this.zza = i;
        this.zzb = zzgdVar;
    }

    public static zzgc zzc() {
        return new zzgc(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgf)) {
            return false;
        }
        zzgf zzgfVar = (zzgf) obj;
        return zzgfVar.zza == this.zza && zzgfVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzgf.class, Integer.valueOf(this.zza), this.zzb);
    }

    public final String toString() {
        return "AesGcmSiv Parameters (variant: " + String.valueOf(this.zzb) + ", " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zzb != zzgd.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzgd zzd() {
        return this.zzb;
    }
}
