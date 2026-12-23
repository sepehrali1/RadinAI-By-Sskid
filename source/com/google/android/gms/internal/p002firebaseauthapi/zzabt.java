package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabt extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzabt zzd;
    private int zze;
    private int zzf;
    private zzabw zzg;

    static {
        zzabt zzabtVar = new zzabt();
        zzd = zzabtVar;
        zzaot.zzL(zzabt.class, zzabtVar);
    }

    private zzabt() {
    }

    public static zzabr zzb() {
        return (zzabr) zzd.zzt();
    }

    public static zzabt zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzabt) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzf(zzabt zzabtVar, zzabw zzabwVar) {
        Objects.requireNonNull(zzabwVar);
        zzabtVar.zzg = zzabwVar;
        zzabtVar.zze |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzabw zze() {
        zzabw zzabwVar = this.zzg;
        return zzabwVar == null ? zzabw.zzd() : zzabwVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzabt();
        }
        zzabs zzabsVar = null;
        if (i2 == 4) {
            return new zzabr(zzabsVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
