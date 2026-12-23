package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.internal.zzae;
import com.google.firebase.auth.internal.zzk;
import com.google.firebase.auth.internal.zzy;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzagu extends zzajc {
    private final zzakj zza;

    public zzagu(EmailAuthCredential emailAuthCredential, String str) {
        super(2);
        Preconditions.checkNotNull(emailAuthCredential, "credential cannot be null or empty");
        this.zza = new zzakj(emailAuthCredential, null, str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final String zza() {
        return "reauthenticateWithEmailLinkWithData";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajc
    public final void zzb() {
        zzae zzaeVarZzT = zzahx.zzT(this.zzg, this.zzo);
        if (!this.zzh.getUid().equalsIgnoreCase(zzaeVarZzT.getUid())) {
            zzk(new Status(FirebaseError.ERROR_USER_MISMATCH));
        } else {
            ((zzk) this.zzi).zza(this.zzn, zzaeVarZzT);
            zzl(new zzy(zzaeVarZzT));
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final void zzc(TaskCompletionSource taskCompletionSource, zzaia zzaiaVar) {
        this.zzk = new zzajb(this, taskCompletionSource);
        zzaiaVar.zzA(this.zza, this.zzf);
    }
}
