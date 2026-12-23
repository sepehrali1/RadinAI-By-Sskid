package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzzh extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzzh zzd;
    private int zze;
    private int zzf;
    private zzzk zzg;
    private zzanp zzh = zzanp.zza;

    static {
        zzzh zzzhVar = new zzzh();
        zzd = zzzhVar;
        zzaot.zzL(zzzh.class, zzzhVar);
    }

    private zzzh() {
    }

    public static zzzf zzb() {
        return (zzzf) zzd.zzt();
    }

    public static zzzh zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzzh) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzg(zzzh zzzhVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzzhVar.zzh = zzanpVar;
    }

    static /* synthetic */ void zzh(zzzh zzzhVar, zzzk zzzkVar) {
        Objects.requireNonNull(zzzkVar);
        zzzhVar.zzg = zzzkVar;
        zzzhVar.zze |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzzk zze() {
        zzzk zzzkVar = this.zzg;
        return zzzkVar == null ? zzzk.zze() : zzzkVar;
    }

    public final zzanp zzf() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzzh();
        }
        zzzg zzzgVar = null;
        if (i2 == 4) {
            return new zzzf(zzzgVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
