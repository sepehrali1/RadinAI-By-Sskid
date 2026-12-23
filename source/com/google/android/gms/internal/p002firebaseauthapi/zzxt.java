package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxt extends zzaot implements zzapr {
    private static final zzxt zza;
    private int zzd;
    private zzxw zze;
    private int zzf;

    static {
        zzxt zzxtVar = new zzxt();
        zza = zzxtVar;
        zzaot.zzL(zzxt.class, zzxtVar);
    }

    private zzxt() {
    }

    public static zzxr zzb() {
        return (zzxr) zza.zzt();
    }

    public static zzxt zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzxt) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzg(zzxt zzxtVar, zzxw zzxwVar) {
        Objects.requireNonNull(zzxwVar);
        zzxtVar.zze = zzxwVar;
        zzxtVar.zzd |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzxw zze() {
        zzxw zzxwVar = this.zze;
        return zzxwVar == null ? zzxw.zzd() : zzxwVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzxt();
        }
        zzxs zzxsVar = null;
        if (i2 == 4) {
            return new zzxr(zzxsVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
