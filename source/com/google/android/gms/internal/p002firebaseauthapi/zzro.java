package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzro extends zzca {
    private final String zza;
    private final zzce zzb;

    /* synthetic */ zzro(String str, zzce zzceVar, zzrp zzrpVar) {
        this.zza = str;
        this.zzb = zzceVar;
    }

    public final String toString() {
        return String.format("(typeUrl=%s, outputPrefixType=%s)", this.zza, this.zzb.toString());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zzb != zzce.zzd;
    }
}
