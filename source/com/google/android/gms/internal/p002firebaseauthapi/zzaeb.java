package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaeb {
    private final zzadz zza;

    private zzaeb(zzadz zzadzVar) {
        this.zza = zzadzVar;
    }

    public static zzaeb zzb(byte[] bArr, zzcn zzcnVar) {
        return new zzaeb(zzadz.zzb(bArr));
    }

    public static zzaeb zzc(int i) {
        return new zzaeb(zzadz.zzb(zzty.zzb(i)));
    }

    public final int zza() {
        return this.zza.zza();
    }

    public final byte[] zzd(zzcn zzcnVar) {
        return this.zza.zzc();
    }
}
