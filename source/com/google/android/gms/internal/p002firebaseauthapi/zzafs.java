package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzafs implements zzajh {
    final /* synthetic */ zzahz zza;
    final /* synthetic */ zzaga zzb;

    zzafs(zzaga zzagaVar, zzahz zzahzVar) {
        this.zza = zzahzVar;
        Objects.requireNonNull(zzagaVar);
        this.zzb = zzagaVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zza.zzh(zzap.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzamp zzampVar = (zzamp) obj;
        if (zzampVar.zzm()) {
            this.zza.zzf(new zzaee(zzampVar.zzg(), zzampVar.zzl(), zzampVar.zzc()));
        } else {
            zzaga.zzd(this.zzb, zzampVar, this.zza, this);
        }
    }
}
