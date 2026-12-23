package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzacm extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzacm zzd;
    private int zze;
    private zzanp zzf = zzanp.zza;

    static {
        zzacm zzacmVar = new zzacm();
        zzd = zzacmVar;
        zzaot.zzL(zzacm.class, zzacmVar);
    }

    private zzacm() {
    }

    public static zzack zzb() {
        return (zzack) zzd.zzt();
    }

    public static zzacm zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzacm) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzf(zzacm zzacmVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzacmVar.zzf = zzanpVar;
    }

    public final int zza() {
        return this.zze;
    }

    public final zzanp zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzacm();
        }
        zzacl zzaclVar = null;
        if (i2 == 4) {
            return new zzack(zzaclVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
