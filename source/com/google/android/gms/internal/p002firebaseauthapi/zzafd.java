package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzafd implements zzajh {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzahz zzc;
    final /* synthetic */ zzaga zzd;

    zzafd(zzaga zzagaVar, String str, String str2, zzahz zzahzVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzahzVar;
        Objects.requireNonNull(zzagaVar);
        this.zzd = zzagaVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zzc.zzh(zzap.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzd.zza.zzy(new zzamw(((zzalh) obj).zze(), this.zza, this.zzb), new zzafc(this, this.zzc));
    }
}
