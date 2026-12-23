package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.firebase.auth.zzd;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzael implements zzajh {
    final /* synthetic */ zzajg zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ Boolean zzd;
    final /* synthetic */ zzd zze;
    final /* synthetic */ zzahz zzf;
    final /* synthetic */ zzalh zzg;

    zzael(zzaga zzagaVar, zzajg zzajgVar, String str, String str2, Boolean bool, zzd zzdVar, zzahz zzahzVar, zzalh zzalhVar) {
        this.zza = zzajgVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bool;
        this.zze = zzdVar;
        this.zzf = zzahzVar;
        this.zzg = zzalhVar;
        Objects.requireNonNull(zzagaVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        List listZzb = ((zzakx) obj).zzb();
        if (listZzb == null || listZzb.isEmpty()) {
            this.zza.zza("No users.");
            return;
        }
        zzaky zzakyVar = (zzaky) listZzb.get(0);
        zzalo zzaloVarZzm = zzakyVar.zzm();
        List listZzc = zzaloVarZzm != null ? zzaloVarZzm.zzc() : null;
        if (listZzc != null && !listZzc.isEmpty()) {
            String str = this.zzb;
            if (TextUtils.isEmpty(str)) {
                ((zzaln) listZzc.get(0)).zzh(this.zzc);
            } else {
                for (int i = 0; i < listZzc.size(); i++) {
                    if (((zzaln) listZzc.get(i)).zzf().equals(str)) {
                        ((zzaln) listZzc.get(i)).zzh(this.zzc);
                        break;
                    }
                }
            }
        }
        zzakyVar.zzi(this.zzd.booleanValue());
        zzakyVar.zzf(this.zze);
        this.zzf.zzk(this.zzg, zzakyVar);
    }
}
