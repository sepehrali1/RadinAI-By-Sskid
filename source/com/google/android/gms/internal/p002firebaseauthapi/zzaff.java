package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaff implements zzajh {
    final /* synthetic */ zzamc zza;
    final /* synthetic */ zzahz zzb;

    zzaff(zzaga zzagaVar, zzamc zzamcVar, zzahz zzahzVar) {
        this.zza = zzamcVar;
        this.zzb = zzahzVar;
        Objects.requireNonNull(zzagaVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zzb.zzh(zzap.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzamc zzamcVar = this.zza;
        zzamd zzamdVar = (zzamd) obj;
        if (zzamcVar instanceof zzamg) {
            this.zzb.zzb(zzamdVar.zzc());
            return;
        }
        if (zzamcVar instanceof zzami) {
            this.zzb.zzq(zzamdVar);
            return;
        }
        throw new IllegalArgumentException("startMfaEnrollmentRequest must be an instance of either StartPhoneMfaEnrollmentRequest or StartTotpMfaEnrollmentRequest but was " + zzamcVar.getClass().getName() + '.');
    }
}
