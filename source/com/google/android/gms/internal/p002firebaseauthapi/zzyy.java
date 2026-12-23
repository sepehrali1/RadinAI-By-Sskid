package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzyy extends zzaot implements zzapr {
    private static final zzyy zza;
    private int zzd;
    private zzaax zze;

    static {
        zzyy zzyyVar = new zzyy();
        zza = zzyyVar;
        zzaot.zzL(zzyy.class, zzyyVar);
    }

    private zzyy() {
    }

    public static zzyw zza() {
        return (zzyw) zza.zzt();
    }

    public static zzyy zzc() {
        return zza;
    }

    static /* synthetic */ void zze(zzyy zzyyVar, zzaax zzaaxVar) {
        Objects.requireNonNull(zzaaxVar);
        zzyyVar.zze = zzaaxVar;
        zzyyVar.zzd |= 1;
    }

    public final zzaax zzd() {
        zzaax zzaaxVar = this.zze;
        return zzaaxVar == null ? zzaax.zzd() : zzaaxVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzyy();
        }
        zzyx zzyxVar = null;
        if (i2 == 4) {
            return new zzyw(zzyxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
