package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzyu extends zzaot implements zzapr {
    private static final zzyu zza;

    static {
        zzyu zzyuVar = new zzyu();
        zza = zzyuVar;
        zzaot.zzL(zzyu.class, zzyuVar);
    }

    private zzyu() {
    }

    public static zzyu zzb() {
        return zza;
    }

    public static zzyu zzc(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzyu) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        zzyt zzytVar = null;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0000", null);
        }
        if (i2 == 3) {
            return new zzyu();
        }
        if (i2 == 4) {
            return new zzys(zzytVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
