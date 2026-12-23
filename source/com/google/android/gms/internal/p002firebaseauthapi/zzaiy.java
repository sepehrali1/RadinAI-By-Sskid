package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.PhoneAuthProvider;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaiy implements Runnable {
    final /* synthetic */ zzaja zza;
    final /* synthetic */ zzaiz zzb;

    zzaiy(zzaiz zzaizVar, zzaja zzajaVar) {
        this.zza = zzajaVar;
        Objects.requireNonNull(zzaizVar);
        this.zzb = zzaizVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.zzb.zza.zzl;
        synchronized (list) {
            if (!list.isEmpty()) {
                this.zza.zza((PhoneAuthProvider.OnVerificationStateChangedCallbacks) list.get(0), new Object[0]);
            }
        }
    }
}
