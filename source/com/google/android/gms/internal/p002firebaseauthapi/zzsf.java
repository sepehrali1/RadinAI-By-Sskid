package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsf {
    private static final zzsf zza = new zzsf();
    private static final zzsd zzb = new zzsd(null);
    private final AtomicReference zzc = new AtomicReference();

    public static zzsf zzb() {
        return zza;
    }

    public final zzrw zza() {
        zzrw zzrwVar = (zzrw) this.zzc.get();
        return zzrwVar == null ? zzb : zzrwVar;
    }
}
