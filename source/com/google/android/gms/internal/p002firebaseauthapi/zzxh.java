package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxh extends zzaot implements zzapr {
    private static final zzxh zza;
    private int zzd;
    private int zze;
    private zzxn zzf;
    private zzanp zzg = zzanp.zza;

    static {
        zzxh zzxhVar = new zzxh();
        zza = zzxhVar;
        zzaot.zzL(zzxh.class, zzxhVar);
    }

    private zzxh() {
    }

    public static zzxf zzb() {
        return (zzxf) zza.zzt();
    }

    public static zzxh zzd() {
        return zza;
    }

    static /* synthetic */ void zzg(zzxh zzxhVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzxhVar.zzg = zzanpVar;
    }

    static /* synthetic */ void zzh(zzxh zzxhVar, zzxn zzxnVar) {
        Objects.requireNonNull(zzxnVar);
        zzxhVar.zzf = zzxnVar;
        zzxhVar.zzd |= 1;
    }

    public final int zza() {
        return this.zze;
    }

    public final zzxn zze() {
        zzxn zzxnVar = this.zzf;
        return zzxnVar == null ? zzxn.zzd() : zzxnVar;
    }

    public final zzanp zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzxh();
        }
        zzxg zzxgVar = null;
        if (i2 == 4) {
            return new zzxf(zzxgVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
