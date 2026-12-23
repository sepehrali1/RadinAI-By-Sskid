package com.google.android.gms.internal.p002firebaseauthapi;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzkx extends zzlh {
    private final zzlf zza;
    private final zzaeb zzb;
    private final zzadz zzc;

    @Nullable
    private final Integer zzd;

    /* synthetic */ zzkx(zzlf zzlfVar, zzaeb zzaebVar, zzadz zzadzVar, Integer num, zzkw zzkwVar) {
        this.zza = zzlfVar;
        this.zzb = zzaebVar;
        this.zzc = zzadzVar;
        this.zzd = num;
    }

    public static zzkv zzc() {
        return new zzkv(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzlh, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    @Nullable
    public final Integer zzb() {
        return this.zzd;
    }

    public final zzlf zzd() {
        return this.zza;
    }

    public final zzadz zze() {
        return this.zzc;
    }

    public final zzaeb zzf() {
        return this.zzb;
    }
}
