package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabn extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzabn zzd;
    private int zze;
    private int zzf;
    private zzabq zzg;

    static {
        zzabn zzabnVar = new zzabn();
        zzd = zzabnVar;
        zzaot.zzL(zzabn.class, zzabnVar);
    }

    private zzabn() {
    }

    public static zzabl zzb() {
        return (zzabl) zzd.zzt();
    }

    public static zzabn zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzabn) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzf(zzabn zzabnVar, zzabq zzabqVar) {
        Objects.requireNonNull(zzabqVar);
        zzabnVar.zzg = zzabqVar;
        zzabnVar.zze |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzabq zze() {
        zzabq zzabqVar = this.zzg;
        return zzabqVar == null ? zzabq.zzc() : zzabqVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzabn();
        }
        zzabm zzabmVar = null;
        if (i2 == 4) {
            return new zzabl(zzabmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
