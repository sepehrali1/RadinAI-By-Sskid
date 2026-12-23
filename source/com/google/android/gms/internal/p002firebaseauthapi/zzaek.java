package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaek implements zzajh {
    final /* synthetic */ zzalx zza;
    final /* synthetic */ zzaky zzb;
    final /* synthetic */ zzahz zzc;
    final /* synthetic */ zzalh zzd;
    final /* synthetic */ zzajg zze;

    zzaek(zzaga zzagaVar, zzalx zzalxVar, zzaky zzakyVar, zzahz zzahzVar, zzalh zzalhVar, zzajg zzajgVar) {
        this.zza = zzalxVar;
        this.zzb = zzakyVar;
        this.zzc = zzahzVar;
        this.zzd = zzalhVar;
        this.zze = zzajgVar;
        Objects.requireNonNull(zzagaVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zze.zza(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzalx zzalxVar = this.zza;
        zzaly zzalyVar = (zzaly) obj;
        if (zzalxVar.zzn("EMAIL")) {
            this.zzb.zzh(null);
        } else if (zzalxVar.zzk() != null) {
            this.zzb.zzh(zzalxVar.zzk());
        }
        if (zzalxVar.zzn("DISPLAY_NAME")) {
            this.zzb.zzg(null);
        } else if (zzalxVar.zzj() != null) {
            this.zzb.zzg(zzalxVar.zzj());
        }
        if (zzalxVar.zzn("PHOTO_URL")) {
            this.zzb.zzk(null);
        } else if (zzalxVar.zzm() != null) {
            this.zzb.zzk(zzalxVar.zzm());
        }
        if (!TextUtils.isEmpty(zzalxVar.zzl())) {
            Preconditions.checkNotEmpty(Base64Utils.encode("redacted".getBytes()));
        }
        if (zzalxVar.zzn("delete_passkey")) {
            this.zzb.zzj(zzah.zzh());
        }
        List listZzf = zzalyVar.zzf();
        if (listZzf == null) {
            listZzf = new ArrayList();
        }
        zzaky zzakyVar = this.zzb;
        zzakyVar.zzl(listZzf);
        zzahz zzahzVar = this.zzc;
        zzalh zzalhVar = this.zzd;
        Preconditions.checkNotNull(zzalhVar);
        Preconditions.checkNotNull(zzalyVar);
        String strZzd = zzalyVar.zzd();
        String strZze = zzalyVar.zze();
        if (!TextUtils.isEmpty(strZzd) && !TextUtils.isEmpty(strZze)) {
            zzalhVar = new zzalh(strZze, strZzd, Long.valueOf(zzalyVar.zzb()), zzalhVar.zzg());
        }
        zzahzVar.zzk(zzalhVar, zzakyVar);
    }
}
