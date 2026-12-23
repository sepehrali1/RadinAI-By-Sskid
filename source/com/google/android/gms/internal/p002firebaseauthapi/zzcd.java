package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcd {
    public static final zzcd zza = new zzcd("UNKNOWN_KEYMATERIAL");
    public static final zzcd zzb = new zzcd("SYMMETRIC");
    public static final zzcd zzc = new zzcd("ASYMMETRIC_PRIVATE");
    public static final zzcd zzd = new zzcd("ASYMMETRIC_PUBLIC");
    public static final zzcd zze = new zzcd("REMOTE");
    private final String zzf;

    private zzcd(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
