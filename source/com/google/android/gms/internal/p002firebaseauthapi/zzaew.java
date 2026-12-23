package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaew implements zzajh {
    final /* synthetic */ zzamu zza;
    final /* synthetic */ zzahz zzb;
    final /* synthetic */ zzaga zzc;

    zzaew(zzaga zzagaVar, zzamu zzamuVar, zzahz zzahzVar) {
        this.zza = zzamuVar;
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
        String strZze = ((zzalh) obj).zze();
        zzamu zzamuVar = this.zza;
        zzamuVar.zzd(strZze);
        this.zzc.zza.zzx(zzamuVar, new zzaev(this, this.zzb, this));
    }
}
