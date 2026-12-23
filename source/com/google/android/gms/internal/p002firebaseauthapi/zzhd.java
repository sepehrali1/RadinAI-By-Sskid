package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhd {
    public static final zzhd zza = new zzhd("ASSUME_AES_GCM");
    public static final zzhd zzb = new zzhd("ASSUME_XCHACHA20POLY1305");
    public static final zzhd zzc = new zzhd("ASSUME_CHACHA20POLY1305");
    public static final zzhd zzd = new zzhd("ASSUME_AES_CTR_HMAC");
    public static final zzhd zze = new zzhd("ASSUME_AES_EAX");
    public static final zzhd zzf = new zzhd("ASSUME_AES_GCM_SIV");
    private final String zzg;

    private zzhd(String str) {
        this.zzg = str;
    }

    public final String toString() {
        return this.zzg;
    }
}
