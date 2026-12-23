package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabw extends zzaot implements zzapr {
    private static final zzabw zza;
    private int zzd;
    private String zze = "";
    private zzaax zzf;

    static {
        zzabw zzabwVar = new zzabw();
        zza = zzabwVar;
        zzaot.zzL(zzabw.class, zzabwVar);
    }

    private zzabw() {
    }

    public static zzabu zzb() {
        return (zzabu) zza.zzt();
    }

    public static zzabw zzd() {
        return zza;
    }

    public static zzabw zze(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzabw) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzg(zzabw zzabwVar, zzaax zzaaxVar) {
        Objects.requireNonNull(zzaaxVar);
        zzabwVar.zzf = zzaaxVar;
        zzabwVar.zzd |= 1;
    }

    static /* synthetic */ void zzh(zzabw zzabwVar, String str) {
        Objects.requireNonNull(str);
        zzabwVar.zze = str;
    }

    public final zzaax zza() {
        zzaax zzaaxVar = this.zzf;
        return zzaaxVar == null ? zzaax.zzd() : zzaaxVar;
    }

    public final String zzf() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzabw();
        }
        zzabv zzabvVar = null;
        if (i2 == 4) {
            return new zzabu(zzabvVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
