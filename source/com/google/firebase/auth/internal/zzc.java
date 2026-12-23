package com.google.firebase.auth.internal;

import android.app.Activity;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzc implements OnFailureListener {
    final /* synthetic */ FirebaseAuth zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Activity zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ zzci zzf;
    final /* synthetic */ TaskCompletionSource zzg;
    final /* synthetic */ zzh zzh;

    zzc(zzh zzhVar, FirebaseAuth firebaseAuth, String str, Activity activity, boolean z, boolean z2, zzci zzciVar, TaskCompletionSource taskCompletionSource) {
        this.zza = firebaseAuth;
        this.zzb = str;
        this.zzc = activity;
        this.zzd = z;
        this.zze = z2;
        this.zzf = zzciVar;
        this.zzg = taskCompletionSource;
        Objects.requireNonNull(zzhVar);
        this.zzh = zzhVar;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e(zzh.zza, "Failed to get reCAPTCHA enterprise token: " + exc.getMessage() + "\n\n Using fallback methods.");
        FirebaseAuth firebaseAuth = this.zza;
        if (firebaseAuth.zzA().zze("PHONE_PROVIDER")) {
            this.zzh.zzj(firebaseAuth, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
        } else {
            this.zzg.trySetResult(new zzm().zzd());
        }
    }
}
