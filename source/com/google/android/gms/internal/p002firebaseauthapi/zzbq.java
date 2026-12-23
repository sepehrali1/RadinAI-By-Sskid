package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbq {
    private static final zzbp zza = new zzbp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzbo
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbp
        public final void zza(zzbq zzbqVar) {
        }
    };
    private final zzbg zzb;
    private final zzbi zzc;
    private final int zzd;
    private final boolean zze;
    private final boolean zzf;
    private final zzbp zzg;
    private final int zzh;

    /* synthetic */ zzbq(zzbg zzbgVar, int i, int i2, boolean z, boolean z2, zzbp zzbpVar, zzbr zzbrVar) {
        this.zzb = zzbgVar;
        this.zzh = i;
        int i3 = i - 2;
        this.zzc = i3 != 1 ? i3 != 3 ? zzbi.zzb : zzbi.zzc : zzbi.zza;
        this.zzd = i2;
        this.zze = z;
        this.zzf = z2;
        this.zzg = zzbpVar;
    }

    public final int zzb() {
        return this.zzd;
    }

    public final zzbg zzd() {
        this.zzg.zza(this);
        return this.zzb;
    }

    public final zzbi zze() {
        return this.zzc;
    }

    public final boolean zzi() {
        return this.zze;
    }
}
