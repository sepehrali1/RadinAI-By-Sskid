package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzyo extends zzaot implements zzapr {
    private static final zzyo zza;
    private int zzd;
    private int zze;

    static {
        zzyo zzyoVar = new zzyo();
        zza = zzyoVar;
        zzaot.zzL(zzyo.class, zzyoVar);
    }

    private zzyo() {
    }

    public static zzym zzc() {
        return (zzym) zza.zzt();
    }

    public static zzyo zze(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzyo) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    public final int zza() {
        return this.zzd;
    }

    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzyo();
        }
        zzyn zzynVar = null;
        if (i2 == 4) {
            return new zzym(zzynVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
