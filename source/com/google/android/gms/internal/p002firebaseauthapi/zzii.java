package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzii extends zzel {
    private final zzih zza;

    private zzii(zzih zzihVar) {
        this.zza = zzihVar;
    }

    public static zzii zzc() {
        return new zzii(zzih.zzc);
    }

    public static zzii zzd(zzih zzihVar) {
        return new zzii(zzihVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzii) && ((zzii) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzii.class, this.zza);
    }

    public final String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.zza.toString() + ')';
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zza != zzih.zzc;
    }

    public final zzih zzb() {
        return this.zza;
    }
}
