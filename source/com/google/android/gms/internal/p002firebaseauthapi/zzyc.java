package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzyc extends zzaot implements zzapr {
    private static final zzyc zza;
    private int zzd;
    private int zze;

    static {
        zzyc zzycVar = new zzyc();
        zza = zzycVar;
        zzaot.zzL(zzyc.class, zzycVar);
    }

    private zzyc() {
    }

    public static zzya zzc() {
        return (zzya) zza.zzt();
    }

    public static zzyc zze(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzyc) zzaot.zzz(zza, zzanpVar, zzaofVar);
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
            return zzI(zza, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzyc();
        }
        zzyb zzybVar = null;
        if (i2 == 4) {
            return new zzya(zzybVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
