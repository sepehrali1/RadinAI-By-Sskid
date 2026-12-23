package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaab extends zzaot implements zzapr {
    private static final zzaab zza;
    private int zzd;
    private int zze;

    static {
        zzaab zzaabVar = new zzaab();
        zza = zzaabVar;
        zzaot.zzL(zzaab.class, zzaabVar);
    }

    private zzaab() {
    }

    public static zzzz zzc() {
        return (zzzz) zza.zzt();
    }

    public static zzaab zze() {
        return zza;
    }

    public final int zza() {
        return this.zze;
    }

    public final zzzs zzb() {
        zzzs zzzsVarZzb = zzzs.zzb(this.zzd);
        return zzzsVarZzb == null ? zzzs.UNRECOGNIZED : zzzsVarZzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzaab();
        }
        zzaaa zzaaaVar = null;
        if (i2 == 4) {
            return new zzzz(zzaaaVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
