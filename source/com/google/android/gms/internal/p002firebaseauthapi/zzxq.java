package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxq extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzxq zzd;
    private int zze;
    private int zzf;
    private zzxw zzg;
    private zzanp zzh = zzanp.zza;

    static {
        zzxq zzxqVar = new zzxq();
        zzd = zzxqVar;
        zzaot.zzL(zzxq.class, zzxqVar);
    }

    private zzxq() {
    }

    public static zzxo zzb() {
        return (zzxo) zzd.zzt();
    }

    public static zzxq zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzxq) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzg(zzxq zzxqVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzxqVar.zzh = zzanpVar;
    }

    static /* synthetic */ void zzh(zzxq zzxqVar, zzxw zzxwVar) {
        Objects.requireNonNull(zzxwVar);
        zzxqVar.zzg = zzxwVar;
        zzxqVar.zze |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzxw zze() {
        zzxw zzxwVar = this.zzg;
        return zzxwVar == null ? zzxw.zzd() : zzxwVar;
    }

    public final zzanp zzf() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzxq();
        }
        zzxp zzxpVar = null;
        if (i2 == 4) {
            return new zzxo(zzxpVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
