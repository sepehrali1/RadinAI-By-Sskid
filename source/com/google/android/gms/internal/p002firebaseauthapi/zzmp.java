package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmp extends zzoa {
    private final zzmm zza;
    private final zzml zzb;
    private final zzmi zzc;
    private final zzmn zzd;

    /* synthetic */ zzmp(zzmm zzmmVar, zzml zzmlVar, zzmi zzmiVar, zzmn zzmnVar, zzmo zzmoVar) {
        this.zza = zzmmVar;
        this.zzb = zzmlVar;
        this.zzc = zzmiVar;
        this.zzd = zzmnVar;
    }

    public static zzmk zzc() {
        return new zzmk(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzmp)) {
            return false;
        }
        zzmp zzmpVar = (zzmp) obj;
        return this.zza == zzmpVar.zza && this.zzb == zzmpVar.zzb && this.zzc == zzmpVar.zzc && this.zzd == zzmpVar.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzmp.class, this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final String toString() {
        zzmi zzmiVar = this.zzc;
        zzml zzmlVar = this.zzb;
        zzmm zzmmVar = this.zza;
        return "HPKE Parameters (Variant: " + String.valueOf(this.zzd) + ", KemId: " + String.valueOf(zzmmVar) + ", KdfId: " + String.valueOf(zzmlVar) + ", AeadId: " + String.valueOf(zzmiVar) + ')';
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zzd != zzmn.zzc;
    }

    public final zzmi zzb() {
        return this.zzc;
    }

    public final zzml zzd() {
        return this.zzb;
    }

    public final zzmm zze() {
        return this.zza;
    }

    public final zzmn zzf() {
        return this.zzd;
    }
}
