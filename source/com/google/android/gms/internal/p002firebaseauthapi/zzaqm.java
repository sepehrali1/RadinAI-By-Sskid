package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaqm extends zzaot implements zzapr {
    private static final zzaqm zza;
    private long zzd;
    private int zze;

    static {
        zzaqm zzaqmVar = new zzaqm();
        zza = zzaqmVar;
        zzaot.zzL(zzaqm.class, zzaqmVar);
    }

    private zzaqm() {
    }

    public static zzaqk zzc() {
        return (zzaqk) zza.zzt();
    }

    public final int zza() {
        return this.zze;
    }

    public final long zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new zzaqa(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzaqm();
        }
        zzaql zzaqlVar = null;
        if (i2 == 4) {
            return new zzaqk(zzaqlVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
