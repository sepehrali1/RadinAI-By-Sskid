package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzzy extends zzaot implements zzapr {
    private static final zzzy zza;
    private int zzd;
    private zzaab zze;
    private int zzf;
    private int zzg;

    static {
        zzzy zzzyVar = new zzzy();
        zza = zzzyVar;
        zzaot.zzL(zzzy.class, zzzyVar);
    }

    private zzzy() {
    }

    public static zzzw zzc() {
        return (zzzw) zza.zzt();
    }

    public static zzzy zze() {
        return zza;
    }

    public static zzzy zzf(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzzy) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzj(zzzy zzzyVar, zzaab zzaabVar) {
        Objects.requireNonNull(zzaabVar);
        zzzyVar.zze = zzaabVar;
        zzzyVar.zzd |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final int zzb() {
        return this.zzg;
    }

    public final zzaab zzg() {
        zzaab zzaabVar = this.zze;
        return zzaabVar == null ? zzaab.zze() : zzaabVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzzy();
        }
        zzzx zzzxVar = null;
        if (i2 == 4) {
            return new zzzw(zzzxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
