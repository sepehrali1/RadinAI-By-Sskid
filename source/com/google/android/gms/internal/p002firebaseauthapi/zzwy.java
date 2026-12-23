package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwy extends zzaot implements zzapr {
    private static final zzwy zza;
    private int zzd;

    static {
        zzwy zzwyVar = new zzwy();
        zza = zzwyVar;
        zzaot.zzL(zzwy.class, zzwyVar);
    }

    private zzwy() {
    }

    public static zzww zzb() {
        return (zzww) zza.zzt();
    }

    public static zzwy zzd() {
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
            return new zzwy();
        }
        zzwx zzwxVar = null;
        if (i2 == 4) {
            return new zzww(zzwxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
