package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaej implements zzajh {
    final /* synthetic */ zzajg zza;
    final /* synthetic */ zzahz zzb;
    final /* synthetic */ zzalh zzc;
    final /* synthetic */ zzalx zzd;
    final /* synthetic */ zzaga zze;

    zzaej(zzaga zzagaVar, zzajg zzajgVar, zzahz zzahzVar, zzalh zzalhVar, zzalx zzalxVar) {
        this.zza = zzajgVar;
        this.zzb = zzahzVar;
        this.zzc = zzalhVar;
        this.zzd = zzalxVar;
        Objects.requireNonNull(zzagaVar);
        this.zze = zzagaVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        List listZzb = ((zzakx) obj).zzb();
        if (listZzb == null || listZzb.isEmpty()) {
            this.zza.zza("No users");
        } else {
            zzaga.zzg(this.zze, this.zzb, this.zzc, (zzaky) listZzb.get(0), this.zzd, this.zza);
        }
    }
}
