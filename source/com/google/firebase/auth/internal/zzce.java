package com.google.firebase.auth.internal;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.internal.p002firebaseauthapi.zzalh;
import com.google.firebase.FirebaseApp;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzce {
    private volatile int zza;
    private final zzat zzb;
    private volatile boolean zzc;

    public zzce(FirebaseApp firebaseApp) {
        Context applicationContext = firebaseApp.getApplicationContext();
        zzat zzatVar = new zzat(firebaseApp);
        this.zzc = false;
        this.zza = 0;
        this.zzb = zzatVar;
        BackgroundDetector.initialize((Application) applicationContext.getApplicationContext());
        BackgroundDetector.getInstance().addListener(new zzcd(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzg() {
        return this.zza > 0 && !this.zzc;
    }

    public final void zzc() {
        this.zzb.zzc();
    }

    public final void zzd(int i) {
        if (i > 0 && this.zza == 0) {
            this.zza = i;
            if (zzg()) {
                this.zzb.zzd();
            }
        } else if (i == 0 && this.zza != 0) {
            this.zzb.zzc();
        }
        this.zza = i;
    }

    public final void zze(zzalh zzalhVar) {
        if (zzalhVar == null) {
            return;
        }
        long jZzb = zzalhVar.zzb();
        if (jZzb <= 0) {
            jZzb = 3600;
        }
        long jZzc = zzalhVar.zzc() + (jZzb * 1000);
        zzat zzatVar = this.zzb;
        zzatVar.zza = jZzc;
        zzatVar.zzb = -1L;
        if (zzg()) {
            zzatVar.zzd();
        }
    }
}
