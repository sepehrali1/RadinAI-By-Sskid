package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import io.ktor.http.auth.AuthScheme;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzafg implements zzajh {
    final /* synthetic */ zzahz zza;
    final /* synthetic */ zzafh zzb;

    zzafg(zzafh zzafhVar, zzahz zzahzVar) {
        this.zza = zzahzVar;
        Objects.requireNonNull(zzafhVar);
        this.zzb = zzafhVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zza.zzh(zzap.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzakm zzakmVar = (zzakm) obj;
        this.zzb.zzc.zzS(new zzalh(zzakmVar.zzc(), zzakmVar.zzb(), Long.valueOf(zzalj.zza(zzakmVar.zzb())), AuthScheme.Bearer), null, null, false, null, this.zza, this);
    }
}
