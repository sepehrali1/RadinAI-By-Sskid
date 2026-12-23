package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzzb extends zzaot implements zzapr {
    private static final zzzb zza;
    private int zzd;
    private zzze zze;

    static {
        zzzb zzzbVar = new zzzb();
        zza = zzzbVar;
        zzaot.zzL(zzzb.class, zzzbVar);
    }

    private zzzb() {
    }

    public static zzyz zza() {
        return (zzyz) zza.zzt();
    }

    public static zzzb zzc(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzzb) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zze(zzzb zzzbVar, zzze zzzeVar) {
        Objects.requireNonNull(zzzeVar);
        zzzbVar.zze = zzzeVar;
        zzzbVar.zzd |= 1;
    }

    public final zzze zzd() {
        zzze zzzeVar = this.zze;
        return zzzeVar == null ? zzze.zze() : zzzeVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzzb();
        }
        zzza zzzaVar = null;
        if (i2 == 4) {
            return new zzyz(zzzaVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
