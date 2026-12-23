package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaqq extends zzaqo {
    zzaqq() {
    }

    static final void zzi(zzaqp zzaqpVar, int i, long j) {
        zzaqpVar.zzj(i << 3, Long.valueOf(j));
    }

    static final zzaqp zzj(Object obj) {
        zzaot zzaotVar = (zzaot) obj;
        zzaqp zzaqpVar = zzaotVar.zzc;
        if (zzaqpVar != zzaqp.zzc()) {
            return zzaqpVar;
        }
        zzaqp zzaqpVarZzf = zzaqp.zzf();
        zzaotVar.zzc = zzaqpVarZzf;
        return zzaqpVarZzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqo
    final /* synthetic */ Object zza() {
        return zzaqp.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqo
    final /* synthetic */ Object zzb(Object obj) {
        zzaqp zzaqpVar = (zzaqp) obj;
        zzaqpVar.zzh();
        return zzaqpVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqo
    final /* bridge */ /* synthetic */ void zzc(Object obj, int i, int i2) {
        ((zzaqp) obj).zzj((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqo
    final /* bridge */ /* synthetic */ void zzd(Object obj, int i, long j) {
        ((zzaqp) obj).zzj((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqo
    final /* bridge */ /* synthetic */ void zze(Object obj, int i, Object obj2) {
        ((zzaqp) obj).zzj((i << 3) | 3, (zzaqp) obj2);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqo
    final /* synthetic */ void zzf(Object obj, int i, zzanp zzanpVar) {
        ((zzaqp) obj).zzj((i << 3) | 2, zzanpVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqo
    final /* bridge */ /* synthetic */ void zzg(Object obj, int i, long j) {
        zzi((zzaqp) obj, i, j);
    }
}
