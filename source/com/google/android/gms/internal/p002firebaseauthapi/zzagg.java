package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.internal.zzau;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzagg extends zzajc {
    public zzagg() {
        super(5);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final String zza() {
        return "delete";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajc
    public final void zzb() {
        ((zzau) this.zzi).zza();
        zzl(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final void zzc(TaskCompletionSource taskCompletionSource, zzaia zzaiaVar) {
        this.zzk = new zzajb(this, taskCompletionSource);
        zzaiaVar.zzg(this.zzh.zzf(), this.zzf);
    }
}
