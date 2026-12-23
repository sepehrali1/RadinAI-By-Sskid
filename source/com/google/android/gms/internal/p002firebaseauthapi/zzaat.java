package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaat extends zzaot implements zzapr {
    private static final zzaat zza;
    private String zzd = "";
    private zzanp zze = zzanp.zza;
    private int zzf;

    static {
        zzaat zzaatVar = new zzaat();
        zza = zzaatVar;
        zzaot.zzL(zzaat.class, zzaatVar);
    }

    private zzaat() {
    }

    public static zzaar zza() {
        return (zzaar) zza.zzt();
    }

    public static zzaat zzc() {
        return zza;
    }

    static /* synthetic */ void zzf(zzaat zzaatVar, String str) {
        Objects.requireNonNull(str);
        zzaatVar.zzd = str;
    }

    static /* synthetic */ void zzg(zzaat zzaatVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzaatVar.zze = zzanpVar;
    }

    public final zzanp zzd() {
        return this.zze;
    }

    public final String zze() {
        return this.zzd;
    }

    public final int zzh() {
        int i = this.zzf;
        int i2 = 2;
        if (i != 0) {
            if (i == 1) {
                i2 = 3;
            } else if (i == 2) {
                i2 = 4;
            } else if (i != 3) {
                i2 = i != 4 ? 0 : 6;
            } else {
                i2 = 5;
            }
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzaat();
        }
        zzaas zzaasVar = null;
        if (i2 == 4) {
            return new zzaar(zzaasVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
