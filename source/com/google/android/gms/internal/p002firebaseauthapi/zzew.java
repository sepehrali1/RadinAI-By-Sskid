package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzew {
    public static final zzew zza = new zzew("SHA1");
    public static final zzew zzb = new zzew("SHA224");
    public static final zzew zzc = new zzew("SHA256");
    public static final zzew zzd = new zzew("SHA384");
    public static final zzew zze = new zzew("SHA512");
    private final String zzf;

    private zzew(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
