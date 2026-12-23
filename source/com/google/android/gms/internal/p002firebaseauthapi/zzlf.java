package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlf extends zzli {
    private final int zza;
    private final zzld zzb;

    /* synthetic */ zzlf(int i, zzld zzldVar, zzle zzleVar) {
        this.zza = i;
        this.zzb = zzldVar;
    }

    public static zzlc zzc() {
        return new zzlc(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzlf)) {
            return false;
        }
        zzlf zzlfVar = (zzlf) obj;
        return zzlfVar.zza == this.zza && zzlfVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzlf.class, Integer.valueOf(this.zza), this.zzb);
    }

    public final String toString() {
        return "AesSiv Parameters (variant: " + String.valueOf(this.zzb) + ", " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zzb != zzld.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzld zzd() {
        return this.zzb;
    }
}
