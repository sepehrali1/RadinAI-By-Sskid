package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzacg extends zzaot implements zzapr {
    private static final zzacg zza;
    private int zzd;
    private int zze;
    private zzacj zzf;

    static {
        zzacg zzacgVar = new zzacg();
        zza = zzacgVar;
        zzaot.zzL(zzacg.class, zzacgVar);
    }

    private zzacg() {
    }

    public static zzace zzb() {
        return (zzace) zza.zzt();
    }

    public static zzacg zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzacg) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzf(zzacg zzacgVar, zzacj zzacjVar) {
        Objects.requireNonNull(zzacjVar);
        zzacgVar.zzf = zzacjVar;
        zzacgVar.zzd |= 1;
    }

    public final int zza() {
        return this.zze;
    }

    public final zzacj zze() {
        zzacj zzacjVar = this.zzf;
        return zzacjVar == null ? zzacj.zzd() : zzacjVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003ဉ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzacg();
        }
        zzacf zzacfVar = null;
        if (i2 == 4) {
            return new zzace(zzacfVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
