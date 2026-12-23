package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabi extends zzaot implements zzapr {
    private static final zzabi zza;
    private String zzd = "";
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzabi zzabiVar = new zzabi();
        zza = zzabiVar;
        zzaot.zzL(zzabi.class, zzabiVar);
    }

    private zzabi() {
    }

    public static zzabh zza() {
        return (zzabh) zza.zzt();
    }

    static /* synthetic */ void zzd(zzabi zzabiVar, String str) {
        Objects.requireNonNull(str);
        zzabiVar.zzd = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzabi();
        }
        zzabj zzabjVar = null;
        if (i2 == 4) {
            return new zzabh(zzabjVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
