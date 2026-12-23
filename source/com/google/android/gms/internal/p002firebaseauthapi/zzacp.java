package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzacp extends zzaot implements zzapr {
    private static final zzacp zza;
    private int zzd;

    static {
        zzacp zzacpVar = new zzacp();
        zza = zzacpVar;
        zzaot.zzL(zzacp.class, zzacpVar);
    }

    private zzacp() {
    }

    public static zzacp zzc() {
        return zza;
    }

    public static zzacp zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzacp) zzaot.zzz(zza, zzanpVar, zzaofVar);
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
            return new zzacp();
        }
        zzaco zzacoVar = null;
        if (i2 == 4) {
            return new zzacn(zzacoVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
