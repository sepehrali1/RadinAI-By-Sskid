package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaet implements zzajh {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzahz zze;
    final /* synthetic */ zzaga zzf;

    zzaet(zzaga zzagaVar, String str, String str2, String str3, String str4, zzahz zzahzVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = zzahzVar;
        Objects.requireNonNull(zzagaVar);
        this.zzf = zzagaVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zze.zzh(zzap.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        String strZze = ((zzalh) obj).zze();
        zzaga.zze(this.zzf, this.zze, new zzama(this.zza, this.zzb, null, this.zzc, this.zzd, strZze), this);
    }
}
