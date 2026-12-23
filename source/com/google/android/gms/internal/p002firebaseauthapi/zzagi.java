package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.MultiFactorAssertion;
import com.google.firebase.auth.internal.zzk;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzagi extends zzajc {
    private final MultiFactorAssertion zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;

    public zzagi(MultiFactorAssertion multiFactorAssertion, String str, String str2, String str3) {
        super(2);
        this.zza = (MultiFactorAssertion) Preconditions.checkNotNull(multiFactorAssertion);
        this.zzb = Preconditions.checkNotEmpty(str);
        this.zzc = str2;
        this.zzd = str3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final String zza() {
        return "finalizeMfaEnrollment";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajc
    public final void zzb() {
        ((zzk) this.zzi).zza(this.zzn, zzahx.zzT(this.zzg, this.zzo));
        zzl(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final void zzc(TaskCompletionSource taskCompletionSource, zzaia zzaiaVar) {
        this.zzk = new zzajb(this, taskCompletionSource);
        zzaiaVar.zzh(this.zza, this.zzb, this.zzc, this.zzd, this.zzf);
    }
}
