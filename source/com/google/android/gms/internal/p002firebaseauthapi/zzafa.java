package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzafa implements zzajh {
    final /* synthetic */ zzajh zza;
    final /* synthetic */ zzalh zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzahz zzd;
    final /* synthetic */ zzafb zze;

    zzafa(zzafb zzafbVar, zzajh zzajhVar, zzalh zzalhVar, String str, zzahz zzahzVar) {
        this.zza = zzajhVar;
        this.zzb = zzalhVar;
        this.zzc = str;
        this.zzd = zzahzVar;
        Objects.requireNonNull(zzafbVar);
        this.zze = zzafbVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zzd.zzh(zzap.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        List listZzb = ((zzakx) obj).zzb();
        if (listZzb == null || listZzb.isEmpty()) {
            this.zza.zza("No users.");
            return;
        }
        zzaky zzakyVar = (zzaky) listZzb.get(0);
        zzalx zzalxVar = new zzalx();
        zzalh zzalhVar = this.zzb;
        zzalxVar.zze(zzalhVar.zze());
        zzalxVar.zzb(this.zzc);
        zzafb zzafbVar = this.zze;
        zzaga.zzg(zzafbVar.zzc, this.zzd, zzalhVar, zzakyVar, zzalxVar, this.zza);
    }
}
