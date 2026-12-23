package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabd extends zzaot implements zzapr {
    private static final zzabd zza;
    private int zzd;
    private zzaat zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zzabd zzabdVar = new zzabd();
        zza = zzabdVar;
        zzaot.zzL(zzabd.class, zzabdVar);
    }

    private zzabd() {
    }

    public static zzabc zzc() {
        return (zzabc) zza.zzt();
    }

    static /* synthetic */ void zze(zzabd zzabdVar, zzaat zzaatVar) {
        Objects.requireNonNull(zzaatVar);
        zzabdVar.zze = zzaatVar;
        zzabdVar.zzd |= 1;
    }

    public final int zza() {
        return this.zzg;
    }

    public final zzaat zzb() {
        zzaat zzaatVar = this.zze;
        return zzaatVar == null ? zzaat.zzc() : zzaatVar;
    }

    public final int zzg() {
        int i = this.zzf;
        int i2 = 2;
        if (i != 0) {
            if (i == 1) {
                i2 = 3;
            } else if (i != 2) {
                i2 = i != 3 ? 0 : 5;
            } else {
                i2 = 4;
            }
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final int zzh() {
        int iZza = zzabx.zza(this.zzh);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzabd();
        }
        zzabe zzabeVar = null;
        if (i2 == 4) {
            return new zzabc(zzabeVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
