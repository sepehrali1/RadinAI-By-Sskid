package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.firebase.auth.internal.zzap;
import io.ktor.http.auth.AuthScheme;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzafc implements zzajh {
    final /* synthetic */ zzahz zza;
    final /* synthetic */ zzafd zzb;

    zzafc(zzafd zzafdVar, zzahz zzahzVar) {
        this.zza = zzahzVar;
        Objects.requireNonNull(zzafdVar);
        this.zzb = zzafdVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zza.zzh(zzap.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzamx zzamxVar = (zzamx) obj;
        if (TextUtils.isEmpty(zzamxVar.zzb()) || TextUtils.isEmpty(zzamxVar.zzc())) {
            this.zza.zzh(zzap.zza("INTERNAL_SUCCESS_SIGN_OUT"));
            return;
        }
        zzalh zzalhVar = new zzalh(zzamxVar.zzc(), zzamxVar.zzb(), Long.valueOf(zzalj.zza(zzamxVar.zzb())), AuthScheme.Bearer);
        zzafd zzafdVar = this.zzb;
        zzafdVar.zzd.zzS(zzalhVar, null, null, false, null, this.zza, this);
    }
}
