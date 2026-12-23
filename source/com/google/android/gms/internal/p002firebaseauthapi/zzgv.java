package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgv extends zzel {
    private final String zza;
    private final zzgu zzb;

    private zzgv(String str, zzgu zzguVar) {
        this.zza = str;
        this.zzb = zzguVar;
    }

    public static zzgv zzc(String str, zzgu zzguVar) {
        return new zzgv(str, zzguVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgv)) {
            return false;
        }
        zzgv zzgvVar = (zzgv) obj;
        return zzgvVar.zza.equals(this.zza) && zzgvVar.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Objects.hash(zzgv.class, this.zza, this.zzb);
    }

    public final String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.zza + ", variant: " + this.zzb.toString() + ')';
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zzb != zzgu.zzb;
    }

    public final zzgu zzb() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zza;
    }
}
