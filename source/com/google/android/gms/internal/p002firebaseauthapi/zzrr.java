package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrr extends zzca {
    private final zzch zza;

    public zzrr(zzch zzchVar) {
        this.zza = zzchVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzrr)) {
            return false;
        }
        zzch zzchVar = ((zzrr) obj).zza;
        zzch zzchVar2 = this.zza;
        return zzchVar2.zza().equals(zzchVar.zza()) && zzchVar2.zzd().equals(zzchVar.zzd()) && zzchVar2.zzc().equals(zzchVar.zzc());
    }

    public final int hashCode() {
        zzch zzchVar = this.zza;
        return Objects.hash(zzchVar.zzd(), zzchVar.zzc(), zzchVar.zza());
    }

    public final String toString() {
        zzch zzchVar = this.zza;
        return String.format("(typeUrl=%s, outputPrefixType=%s)", zzchVar.zzd(), zzchVar.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return !this.zza.zza().equals(zzce.zzd);
    }

    public final zzch zzb() {
        return this.zza;
    }
}
