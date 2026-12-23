package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.auth.internal.zzap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzafv implements zzajh {
    final /* synthetic */ UserProfileChangeRequest zza;
    final /* synthetic */ zzahz zzb;
    final /* synthetic */ zzaga zzc;

    zzafv(zzaga zzagaVar, UserProfileChangeRequest userProfileChangeRequest, zzahz zzahzVar) {
        this.zza = userProfileChangeRequest;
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
        zzalx zzalxVar = new zzalx();
        zzalxVar.zze(zzalhVar.zze());
        UserProfileChangeRequest userProfileChangeRequest = this.zza;
        if (userProfileChangeRequest.zzb() || userProfileChangeRequest.getDisplayName() != null) {
            zzalxVar.zzc(userProfileChangeRequest.getDisplayName());
        }
        if (userProfileChangeRequest.zzc() || userProfileChangeRequest.getPhotoUri() != null) {
            zzalxVar.zzh(userProfileChangeRequest.zza());
        }
        zzaga.zzf(this.zzc, this.zzb, zzalhVar, zzalxVar, this);
    }
}
