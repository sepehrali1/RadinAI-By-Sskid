package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgl extends zzel {
    private final zzgk zza;

    private zzgl(zzgk zzgkVar) {
        this.zza = zzgkVar;
    }

    public static zzgl zzc(zzgk zzgkVar) {
        return new zzgl(zzgkVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzgl) && ((zzgl) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzgl.class, this.zza);
    }

    public final String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.zza.toString() + ')';
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zza != zzgk.zzc;
    }

    public final zzgk zzb() {
        return this.zza;
    }
}
