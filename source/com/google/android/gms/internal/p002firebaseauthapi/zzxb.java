package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxb extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzxb zzd;
    private int zze;
    private int zzf;
    private zzxh zzg;
    private zzzv zzh;

    static {
        zzxb zzxbVar = new zzxb();
        zzd = zzxbVar;
        zzaot.zzL(zzxb.class, zzxbVar);
    }

    private zzxb() {
    }

    public static zzwz zzb() {
        return (zzwz) zzd.zzt();
    }

    public static zzxb zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzxb) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzg(zzxb zzxbVar, zzxh zzxhVar) {
        Objects.requireNonNull(zzxhVar);
        zzxbVar.zzg = zzxhVar;
        zzxbVar.zze |= 1;
    }

    static /* synthetic */ void zzh(zzxb zzxbVar, zzzv zzzvVar) {
        Objects.requireNonNull(zzzvVar);
        zzxbVar.zzh = zzzvVar;
        zzxbVar.zze |= 2;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzxh zze() {
        zzxh zzxhVar = this.zzg;
        return zzxhVar == null ? zzxh.zzd() : zzxhVar;
    }

    public final zzzv zzf() {
        zzzv zzzvVar = this.zzh;
        return zzzvVar == null ? zzzv.zzd() : zzzvVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzxb();
        }
        zzxa zzxaVar = null;
        if (i2 == 4) {
            return new zzwz(zzxaVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
