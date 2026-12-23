package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxz extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzxz zzd;
    private int zze;
    private zzanp zzf = zzanp.zza;

    static {
        zzxz zzxzVar = new zzxz();
        zzd = zzxzVar;
        zzaot.zzL(zzxz.class, zzxzVar);
    }

    private zzxz() {
    }

    public static zzxx zzb() {
        return (zzxx) zzd.zzt();
    }

    public static zzxz zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzxz) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzf(zzxz zzxzVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzxzVar.zzf = zzanpVar;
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
            return new zzxz();
        }
        zzxy zzxyVar = null;
        if (i2 == 4) {
            return new zzxx(zzxyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
