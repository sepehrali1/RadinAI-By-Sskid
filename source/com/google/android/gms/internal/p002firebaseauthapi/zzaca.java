package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class zzaca extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzaca zzd;
    private String zze = "";
    private zzaox zzf = zzD();

    static {
        zzaca zzacaVar = new zzaca();
        zzd = zzacaVar;
        zzaot.zzL(zzaca.class, zzacaVar);
    }

    private zzaca() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zze", "zzf", zzaba.class});
        }
        if (i2 == 3) {
            return new zzaca();
        }
        zzabz zzabzVar = null;
        if (i2 == 4) {
            return new zzaby(zzabzVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
