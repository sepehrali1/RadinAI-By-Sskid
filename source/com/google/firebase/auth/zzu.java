package com.google.firebase.auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzu implements Continuation {
    final /* synthetic */ String zza;
    final /* synthetic */ FirebaseAuth zzb;

    zzu(FirebaseAuth firebaseAuth, String str) {
        this.zza = str;
        Objects.requireNonNull(firebaseAuth);
        this.zzb = firebaseAuth;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* bridge */ /* synthetic */ Object then(Task task) throws Exception {
        if (!task.isSuccessful()) {
            return Tasks.forException((Exception) Preconditions.checkNotNull(task.getException()));
        }
        FirebaseAuth firebaseAuth = this.zzb;
        return firebaseAuth.zzd.zzx(this.zza, (String) Preconditions.checkNotNull(((GetTokenResult) task.getResult()).getToken()), "apple.com", firebaseAuth.zzp);
    }
}
