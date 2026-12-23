package com.google.android.gms.internal.p002firebaseauthapi;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzuv extends zzvh {
    private final zzvf zza;
    private final zzaeb zzb;
    private final zzadz zzc;

    @Nullable
    private final Integer zzd;

    /* synthetic */ zzuv(zzvf zzvfVar, zzaeb zzaebVar, zzadz zzadzVar, Integer num, zzuu zzuuVar) {
        this.zza = zzvfVar;
        this.zzb = zzaebVar;
        this.zzc = zzadzVar;
        this.zzd = num;
    }

    public static zzut zzc() {
        return new zzut(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzvh, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    @Nullable
    public final Integer zzb() {
        return this.zzd;
    }

    public final zzvf zzd() {
        return this.zza;
    }

    public final zzadz zze() {
        return this.zzc;
    }

    public final zzaeb zzf() {
        return this.zzb;
    }
}
