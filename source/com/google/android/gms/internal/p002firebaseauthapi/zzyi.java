package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzyi extends zzaot implements zzapr {
    private static final zzyi zza;
    private int zzd;
    private int zze;

    static {
        zzyi zzyiVar = new zzyi();
        zza = zzyiVar;
        zzaot.zzL(zzyi.class, zzyiVar);
    }

    private zzyi() {
    }

    public static zzyg zzc() {
        return (zzyg) zza.zzt();
    }

    public static zzyi zze(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzyi) zzaot.zzz(zza, zzanpVar, zzaofVar);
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
            return zzI(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zze", "zzd"});
        }
        if (i2 == 3) {
            return new zzyi();
        }
        zzyh zzyhVar = null;
        if (i2 == 4) {
            return new zzyg(zzyhVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
