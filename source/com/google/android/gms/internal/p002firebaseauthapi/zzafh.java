package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzafh implements zzajh {
    final /* synthetic */ zzakl zza;
    final /* synthetic */ zzahz zzb;
    final /* synthetic */ zzaga zzc;

    zzafh(zzaga zzagaVar, zzakl zzaklVar, zzahz zzahzVar) {
        this.zza = zzaklVar;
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
        zzakl zzaklVar = this.zza;
        zzaklVar.zzb(strZze);
        this.zzc.zza.zze(zzaklVar, new zzafg(this, this.zzb));
    }
}
