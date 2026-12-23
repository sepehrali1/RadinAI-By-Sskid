package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaex implements zzajh {
    final /* synthetic */ zzahz zza;
    final /* synthetic */ zzajh zzb;
    final /* synthetic */ zzaey zzc;

    zzaex(zzaey zzaeyVar, zzahz zzahzVar, zzajh zzajhVar) {
        this.zza = zzahzVar;
        this.zzb = zzajhVar;
        Objects.requireNonNull(zzaeyVar);
        this.zzc = zzaeyVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zzb.zza(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzahz zzahzVar = this.zza;
        zzaga.zzd(this.zzc.zzc, (zzamp) obj, zzahzVar, this);
    }
}
