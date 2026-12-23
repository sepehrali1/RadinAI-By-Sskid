package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.internal.zzap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaeh implements zzajh {
    final /* synthetic */ EmailAuthCredential zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzahz zzc;
    final /* synthetic */ zzaga zzd;

    zzaeh(zzaga zzagaVar, EmailAuthCredential emailAuthCredential, String str, zzahz zzahzVar) {
        this.zza = emailAuthCredential;
        this.zzb = str;
        this.zzc = zzahzVar;
        Objects.requireNonNull(zzagaVar);
        this.zzd = zzagaVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajg
    public final void zza(String str) {
        this.zzc.zzh(zzap.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzd.zzR(new zzakj(this.zza, ((zzalh) obj).zze(), this.zzb), this.zzc);
    }
}
