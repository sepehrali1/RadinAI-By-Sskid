package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzvc {
    public static final zzvc zza = new zzvc("SHA1");
    public static final zzvc zzb = new zzvc("SHA224");
    public static final zzvc zzc = new zzvc("SHA256");
    public static final zzvc zzd = new zzvc("SHA384");
    public static final zzvc zze = new zzvc("SHA512");
    private final String zzf;

    private zzvc(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
