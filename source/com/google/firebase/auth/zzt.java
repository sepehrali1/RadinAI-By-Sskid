package com.google.firebase.auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzamd;
import com.google.android.gms.internal.p002firebaseauthapi.zzamj;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.internal.zzcf;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzt implements Continuation {
    final /* synthetic */ FirebaseAuth zza;

    zzt(FirebaseAuth firebaseAuth) {
        Objects.requireNonNull(firebaseAuth);
        this.zza = firebaseAuth;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* bridge */ /* synthetic */ Object then(Task task) throws Exception {
        if (!task.isSuccessful()) {
            return Tasks.forException((Exception) Preconditions.checkNotNull(task.getException()));
        }
        zzamd zzamdVar = (zzamd) task.getResult();
        if (zzamdVar instanceof zzamj) {
            zzamj zzamjVar = (zzamj) zzamdVar;
            return Tasks.forResult(new zzcf(Preconditions.checkNotEmpty(zzamjVar.zzi()), Preconditions.checkNotEmpty(zzamjVar.zzh()), zzamjVar.zze(), zzamjVar.zzd(), zzamjVar.zzf(), Preconditions.checkNotEmpty(zzamjVar.zzc()), this.zza));
        }
        throw new IllegalArgumentException("Response should be an instance of StartTotpMfaEnrollmentResponse but was " + zzamdVar.getClass().getName() + '.');
    }
}
