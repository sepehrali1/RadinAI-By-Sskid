package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzzv extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzzv zzd;
    private int zze;
    private int zzf;
    private zzaab zzg;
    private zzanp zzh = zzanp.zza;

    static {
        zzzv zzzvVar = new zzzv();
        zzd = zzzvVar;
        zzaot.zzL(zzzv.class, zzzvVar);
    }

    private zzzv() {
    }

    public static zzzt zzb() {
        return (zzzt) zzd.zzt();
    }

    public static zzzv zzd() {
        return zzd;
    }

    public static zzzv zze(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzzv) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzh(zzzv zzzvVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzzvVar.zzh = zzanpVar;
    }

    static /* synthetic */ void zzj(zzzv zzzvVar, zzaab zzaabVar) {
        Objects.requireNonNull(zzaabVar);
        zzzvVar.zzg = zzaabVar;
        zzzvVar.zze |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzaab zzf() {
        zzaab zzaabVar = this.zzg;
        return zzaabVar == null ? zzaab.zze() : zzaabVar;
    }

    public final zzanp zzg() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzzv();
        }
        zzzu zzzuVar = null;
        if (i2 == 4) {
            return new zzzt(zzzuVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
