package com.google.android.gms.internal.p002firebaseauthapi;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfm extends zzej {
    private final zzfu zza;
    private final zzaeb zzb;
    private final zzadz zzc;

    @Nullable
    private final Integer zzd;

    /* synthetic */ zzfm(zzfu zzfuVar, zzaeb zzaebVar, zzadz zzadzVar, Integer num, zzfl zzflVar) {
        this.zza = zzfuVar;
        this.zzb = zzaebVar;
        this.zzc = zzadzVar;
        this.zzd = num;
    }

    public static zzfk zzd() {
        return new zzfk(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzej, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    @Nullable
    public final Integer zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzej
    public final zzadz zzc() {
        return this.zzc;
    }

    public final zzfu zze() {
        return this.zza;
    }

    public final zzaeb zzf() {
        return this.zzb;
    }
}
