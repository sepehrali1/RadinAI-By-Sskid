package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class zzaba extends zzaot implements zzapr {
    private static final zzaba zza;
    private int zzf;
    private boolean zzg;
    private String zzd = "";
    private String zze = "";
    private String zzh = "";

    static {
        zzaba zzabaVar = new zzaba();
        zza = zzabaVar;
        zzaot.zzL(zzaba.class, zzabaVar);
    }

    private zzaba() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzaba();
        }
        zzaaz zzaazVar = null;
        if (i2 == 4) {
            return new zzaay(zzaazVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
