package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaey implements zzajh {
    final /* synthetic */ zzamn zza;
    final /* synthetic */ zzahz zzb;
    final /* synthetic */ zzaga zzc;

    zzaey(zzaga zzagaVar, zzamn zzamnVar, zzahz zzahzVar) {
        this.zza = zzamnVar;
        this.zzb = zzahzVar;
        Objects.requireNonNull(zzagaVar);
        this.zzc = zzagaVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zzb.zzh(zzap.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzamn zzamnVar = this.zza;
        zzamnVar.zzd(true);
        zzamnVar.zzc(((zzalh) obj).zze());
        this.zzc.zza.zzu(zzamnVar, new zzaex(this, this.zzb, this));
    }
}
