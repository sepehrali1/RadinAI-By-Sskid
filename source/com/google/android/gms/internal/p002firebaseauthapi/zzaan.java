package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaan extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzaan zzd;
    private int zze;
    private int zzf;
    private zzaaq zzg;
    private zzanp zzh = zzanp.zza;

    static {
        zzaan zzaanVar = new zzaan();
        zzd = zzaanVar;
        zzaot.zzL(zzaan.class, zzaanVar);
    }

    private zzaan() {
    }

    public static zzaal zzb() {
        return (zzaal) zzd.zzt();
    }

    public static zzaan zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzaan) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzg(zzaan zzaanVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzaanVar.zzh = zzanpVar;
    }

    static /* synthetic */ void zzh(zzaan zzaanVar, zzaaq zzaaqVar) {
        Objects.requireNonNull(zzaaqVar);
        zzaanVar.zzg = zzaaqVar;
        zzaanVar.zze |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzaaq zze() {
        zzaaq zzaaqVar = this.zzg;
        return zzaaqVar == null ? zzaaq.zze() : zzaaqVar;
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
            return new zzaan();
        }
        zzaam zzaamVar = null;
        if (i2 == 4) {
            return new zzaal(zzaamVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
