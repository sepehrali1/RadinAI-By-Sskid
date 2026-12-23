package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzma {
    public static final zzma zza = new zzma("NIST_P256");
    public static final zzma zzb = new zzma("NIST_P384");
    public static final zzma zzc = new zzma("NIST_P521");
    public static final zzma zzd = new zzma("X25519");
    private final String zze;

    private zzma(String str) {
        this.zze = str;
    }

    public final String toString() {
        return this.zze;
    }
}
