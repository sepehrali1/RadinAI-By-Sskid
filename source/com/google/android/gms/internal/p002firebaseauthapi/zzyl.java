package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzyl extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzyl zzd;
    private int zze;
    private zzanp zzf = zzanp.zza;

    static {
        zzyl zzylVar = new zzyl();
        zzd = zzylVar;
        zzaot.zzL(zzyl.class, zzylVar);
    }

    private zzyl() {
    }

    public static zzyj zzb() {
        return (zzyj) zzd.zzt();
    }

    public static zzyl zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzyl) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzf(zzyl zzylVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzylVar.zzf = zzanpVar;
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
            return zzI(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzyl();
        }
        zzyk zzykVar = null;
        if (i2 == 4) {
            return new zzyj(zzykVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
