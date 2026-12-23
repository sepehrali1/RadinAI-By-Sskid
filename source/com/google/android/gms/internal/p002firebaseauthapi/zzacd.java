package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzacd extends zzaot implements zzapr {
    private static final zzacd zza;
    private int zzd;
    private int zze;
    private zzacj zzf;
    private zzanp zzg = zzanp.zza;

    static {
        zzacd zzacdVar = new zzacd();
        zza = zzacdVar;
        zzaot.zzL(zzacd.class, zzacdVar);
    }

    private zzacd() {
    }

    public static zzacb zzb() {
        return (zzacb) zza.zzt();
    }

    public static zzacd zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzacd) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzg(zzacd zzacdVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzacdVar.zzg = zzanpVar;
    }

    static /* synthetic */ void zzh(zzacd zzacdVar, zzacj zzacjVar) {
        Objects.requireNonNull(zzacjVar);
        zzacdVar.zzf = zzacjVar;
        zzacdVar.zzd |= 1;
    }

    public final int zza() {
        return this.zze;
    }

    public final zzacj zze() {
        zzacj zzacjVar = this.zzf;
        return zzacjVar == null ? zzacj.zzd() : zzacjVar;
    }

    public final zzanp zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzacd();
        }
        zzacc zzaccVar = null;
        if (i2 == 4) {
            return new zzacb(zzaccVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
