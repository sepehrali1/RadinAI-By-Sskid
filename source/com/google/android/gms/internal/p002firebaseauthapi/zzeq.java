package com.google.android.gms.internal.p002firebaseauthapi;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeq extends zzej {
    private final zzez zza;
    private final zzaeb zzb;
    private final zzaeb zzc;
    private final zzadz zzd;

    @Nullable
    private final Integer zze;

    /* synthetic */ zzeq(zzez zzezVar, zzaeb zzaebVar, zzaeb zzaebVar2, zzadz zzadzVar, Integer num, zzep zzepVar) {
        this.zza = zzezVar;
        this.zzb = zzaebVar;
        this.zzc = zzaebVar2;
        this.zzd = zzadzVar;
        this.zze = num;
    }

    public static zzeo zzd() {
        return new zzeo(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzej, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    @Nullable
    public final Integer zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzej
    public final zzadz zzc() {
        return this.zzd;
    }

    public final zzez zze() {
        return this.zza;
    }

    public final zzaeb zzf() {
        return this.zzb;
    }

    public final zzaeb zzg() {
        return this.zzc;
    }
}
