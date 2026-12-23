package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import io.ktor.http.auth.AuthScheme;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzafe implements zzajh {
    final /* synthetic */ zzahz zza;
    final /* synthetic */ zzaga zzb;

    zzafe(zzaga zzagaVar, zzahz zzahzVar) {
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
        zzamr zzamrVar = (zzamr) obj;
        this.zzb.zzS(new zzalh(zzamrVar.zzd(), zzamrVar.zzc(), Long.valueOf(zzamrVar.zzb()), AuthScheme.Bearer), null, null, Boolean.valueOf(zzamrVar.zze()), null, this.zza, this);
    }
}
