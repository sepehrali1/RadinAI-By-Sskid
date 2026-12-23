package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzck implements zzcg {
    private zzck() {
        throw null;
    }

    /* synthetic */ zzck(zzcl zzclVar) {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzbg zza(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzsl zzslVarZze = zzsl.zze();
        return !zzslVarZze.zzj(zzcfVar) ? new zzrq(zzcfVar, zzcnVar) : zzslVarZze.zza(zzcfVar, zzcnVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzca zzb(zzch zzchVar) throws GeneralSecurityException {
        zzsl zzslVarZze = zzsl.zze();
        return !zzslVarZze.zzk(zzchVar) ? new zzrr(zzchVar) : zzslVarZze.zzb(zzchVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzcf zzc(zzbg zzbgVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        return zzsl.zze().zzc(zzbgVar, zzcnVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzch zzd(zzca zzcaVar) throws GeneralSecurityException {
        return zzsl.zze().zzd(zzcaVar);
    }
}
