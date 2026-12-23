package com.google.firebase.auth.internal;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.FirebaseApp;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzat {
    private static final Logger zzf = new Logger("TokenRefresher", "FirebaseAuth:");
    volatile long zza;
    volatile long zzb;
    final HandlerThread zzc;
    final Handler zzd;
    final Runnable zze;
    private final FirebaseApp zzg;

    public zzat(FirebaseApp firebaseApp) {
        zzf.v("Initializing TokenRefresher", new Object[0]);
        FirebaseApp firebaseApp2 = (FirebaseApp) Preconditions.checkNotNull(firebaseApp);
        this.zzg = firebaseApp2;
        HandlerThread handlerThread = new HandlerThread("TokenRefresher", 10);
        this.zzc = handlerThread;
        handlerThread.start();
        this.zzd = new com.google.android.gms.internal.p002firebaseauthapi.zzc(handlerThread.getLooper());
        this.zze = new zzas(this, firebaseApp2.getName());
    }

    static long zza(FirebaseApp firebaseApp) {
        return com.google.firebase.auth.zzag.zzd(firebaseApp).zze() == null ? 300000L : 60000L;
    }

    public final void zzc() {
        this.zzd.removeCallbacks(this.zze);
    }

    public final void zzd() {
        FirebaseApp firebaseApp = this.zzg;
        zzf.v("Scheduling refresh for " + (this.zza - zza(firebaseApp)), new Object[0]);
        zzc();
        this.zzb = Math.max((this.zza - DefaultClock.getInstance().currentTimeMillis()) - zza(firebaseApp), 0L) / 1000;
        this.zzd.postDelayed(this.zze, this.zzb * 1000);
    }

    final void zze() {
        long j;
        int i = (int) this.zzb;
        if (i == 30 || i == 60 || i == 120 || i == 240 || i == 480) {
            long j2 = this.zzb;
            j = j2 + j2;
        } else {
            j = i != 960 ? 30L : 960L;
        }
        this.zzb = j;
        this.zza = DefaultClock.getInstance().currentTimeMillis() + (this.zzb * 1000);
        zzf.v("Scheduling refresh for " + this.zza, new Object[0]);
        this.zzd.postDelayed(this.zze, this.zzb * 1000);
    }
}
