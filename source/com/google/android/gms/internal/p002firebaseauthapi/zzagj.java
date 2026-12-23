package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.MultiFactorAssertion;
import com.google.firebase.auth.internal.zzae;
import com.google.firebase.auth.internal.zzk;
import com.google.firebase.auth.internal.zzy;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzagj extends zzajc {
    private final MultiFactorAssertion zza;
    private final String zzb;
    private final String zzc;

    public zzagj(MultiFactorAssertion multiFactorAssertion, String str, String str2) {
        super(2);
        this.zza = (MultiFactorAssertion) Preconditions.checkNotNull(multiFactorAssertion);
        this.zzb = Preconditions.checkNotEmpty(str);
        this.zzc = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final String zza() {
        return "finalizeMfaSignIn";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajc
    public final void zzb() {
        zzae zzaeVarZzT = zzahx.zzT(this.zzg, this.zzo);
        FirebaseUser firebaseUser = this.zzh;
        if (firebaseUser != null && !firebaseUser.getUid().equalsIgnoreCase(zzaeVarZzT.getUid())) {
            zzk(new Status(FirebaseError.ERROR_USER_MISMATCH));
        } else {
            ((zzk) this.zzi).zza(this.zzn, zzaeVarZzT);
            zzl(new zzy(zzaeVarZzT));
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final void zzc(TaskCompletionSource taskCompletionSource, zzaia zzaiaVar) {
        this.zzk = new zzajb(this, taskCompletionSource);
        zzaiaVar.zzi(this.zzb, this.zza, this.zzc, this.zzf);
    }
}
