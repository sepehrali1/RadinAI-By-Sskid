package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzyf extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzyf zzd;
    private int zze;
    private zzanp zzf = zzanp.zza;

    static {
        zzyf zzyfVar = new zzyf();
        zzd = zzyfVar;
        zzaot.zzL(zzyf.class, zzyfVar);
    }

    private zzyf() {
    }

    public static zzyd zzb() {
        return (zzyd) zzd.zzt();
    }

    public static zzyf zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzyf) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzf(zzyf zzyfVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzyfVar.zzf = zzanpVar;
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
            return new zzyf();
        }
        zzye zzyeVar = null;
        if (i2 == 4) {
            return new zzyd(zzyeVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
