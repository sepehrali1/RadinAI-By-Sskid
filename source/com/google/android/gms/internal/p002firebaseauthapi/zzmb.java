package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmb {
    public static final zzmb zza = new zzmb("SHA1");
    public static final zzmb zzb = new zzmb("SHA224");
    public static final zzmb zzc = new zzmb("SHA256");
    public static final zzmb zzd = new zzmb("SHA384");
    public static final zzmb zze = new zzmb("SHA512");
    private final String zzf;

    private zzmb(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
