package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzce {
    public static final zzce zza = new zzce("UNKNOWN_PREFIX");
    public static final zzce zzb = new zzce("TINK");
    public static final zzce zzc = new zzce("LEGACY");
    public static final zzce zzd = new zzce("RAW");
    public static final zzce zze = new zzce("CRUNCHY");
    public static final zzce zzf = new zzce("WITH_ID_REQUIREMENT");
    private final String zzg;

    private zzce(String str) {
        this.zzg = str;
    }

    public final String toString() {
        return this.zzg;
    }
}
