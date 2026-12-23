package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaaq extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzaaq zzd;
    private int zze;
    private int zzf;
    private zzaak zzg;
    private zzanp zzh = zzanp.zza;

    static {
        zzaaq zzaaqVar = new zzaaq();
        zzd = zzaaqVar;
        zzaot.zzL(zzaaq.class, zzaaqVar);
    }

    private zzaaq() {
    }

    public static zzaao zzc() {
        return (zzaao) zzd.zzt();
    }

    public static zzaaq zze() {
        return zzd;
    }

    public static zzaaq zzf(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzaaq) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzh(zzaaq zzaaqVar, zzaak zzaakVar) {
        Objects.requireNonNull(zzaakVar);
        zzaaqVar.zzg = zzaakVar;
        zzaaqVar.zze |= 1;
    }

    static /* synthetic */ void zzj(zzaaq zzaaqVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzaaqVar.zzh = zzanpVar;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzaak zzb() {
        zzaak zzaakVar = this.zzg;
        return zzaakVar == null ? zzaak.zzf() : zzaakVar;
    }

    public final zzanp zzg() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzaaq();
        }
        zzaap zzaapVar = null;
        if (i2 == 4) {
            return new zzaao(zzaapVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
