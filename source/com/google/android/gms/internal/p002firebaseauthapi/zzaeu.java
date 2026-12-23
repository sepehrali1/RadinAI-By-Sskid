package com.google.android.gms.internal.p002firebaseauthapi;

import io.ktor.http.auth.AuthScheme;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaeu implements zzajh {
    final /* synthetic */ zzahz zza;
    final /* synthetic */ zzajg zzb;
    final /* synthetic */ zzaga zzc;

    zzaeu(zzaga zzagaVar, zzahz zzahzVar, zzajg zzajgVar) {
        this.zza = zzahzVar;
        this.zzb = zzajgVar;
        Objects.requireNonNull(zzagaVar);
        this.zzc = zzagaVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zzb.zza(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzamb zzambVar = (zzamb) obj;
        this.zzc.zzS(new zzalh(zzambVar.zzd(), zzambVar.zzc(), Long.valueOf(zzambVar.zzb()), AuthScheme.Bearer), null, "password", false, null, this.zza, this);
    }
}
