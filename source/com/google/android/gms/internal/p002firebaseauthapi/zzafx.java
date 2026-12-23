package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzafx implements zzajh {
    final /* synthetic */ String zza;
    final /* synthetic */ zzahz zzb;
    final /* synthetic */ zzaga zzc;

    zzafx(zzaga zzagaVar, String str, zzahz zzahzVar) {
        this.zza = str;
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
        zzalh zzalhVar = (zzalh) obj;
        String strZze = zzalhVar.zze();
        zzalx zzalxVar = new zzalx();
        zzalxVar.zze(strZze);
        zzalxVar.zzg(this.zza);
        zzaga.zzf(this.zzc, this.zzb, zzalhVar, zzalxVar, this);
    }
}
