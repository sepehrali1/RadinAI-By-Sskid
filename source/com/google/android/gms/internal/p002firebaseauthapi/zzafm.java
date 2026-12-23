package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzafm implements zzajh {
    final /* synthetic */ zzajh zza;
    final /* synthetic */ zzahz zzb;
    final /* synthetic */ zzalh zzc;

    zzafm(zzafn zzafnVar, zzajh zzajhVar, zzahz zzahzVar, zzalh zzalhVar) {
        this.zza = zzajhVar;
        this.zzb = zzahzVar;
        this.zzc = zzalhVar;
        Objects.requireNonNull(zzafnVar);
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
            this.zzb.zzk(this.zzc, (zzaky) listZzb.get(0));
        }
    }
}
