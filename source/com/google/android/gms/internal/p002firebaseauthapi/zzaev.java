package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.PhoneAuthCredential;
import io.ktor.http.auth.AuthScheme;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaev implements zzajh {
    final /* synthetic */ zzahz zza;
    final /* synthetic */ zzajh zzb;
    final /* synthetic */ zzaew zzc;

    zzaev(zzaew zzaewVar, zzahz zzahzVar, zzajh zzajhVar) {
        this.zza = zzahzVar;
        this.zzb = zzajhVar;
        Objects.requireNonNull(zzaewVar);
        this.zzc = zzaewVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zzb.zza(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzamv zzamvVar = (zzamv) obj;
        if (!TextUtils.isEmpty(zzamvVar.zzf())) {
            this.zza.zzg(new Status(FirebaseError.ERROR_CREDENTIAL_ALREADY_IN_USE), PhoneAuthCredential.zzd(zzamvVar.zzd(), zzamvVar.zzf()));
            return;
        }
        zzalh zzalhVar = new zzalh(zzamvVar.zze(), zzamvVar.zzc(), Long.valueOf(zzamvVar.zzb()), AuthScheme.Bearer);
        zzaew zzaewVar = this.zzc;
        zzaewVar.zzc.zzS(zzalhVar, null, "phone", Boolean.valueOf(zzamvVar.zzg()), null, this.zza, this.zzb);
    }
}
