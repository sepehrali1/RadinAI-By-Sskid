package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzacj extends zzaot implements zzapr {
    private static final zzacj zza;
    private int zzd;

    static {
        zzacj zzacjVar = new zzacj();
        zza = zzacjVar;
        zzaot.zzL(zzacj.class, zzacjVar);
    }

    private zzacj() {
    }

    public static zzach zzb() {
        return (zzach) zza.zzt();
    }

    public static zzacj zzd() {
        return zza;
    }

    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzacj();
        }
        zzaci zzaciVar = null;
        if (i2 == 4) {
            return new zzach(zzaciVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
