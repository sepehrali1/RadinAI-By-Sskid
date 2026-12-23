package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabk extends zzaot implements zzapr {
    private static final zzabk zza;
    private int zzd;
    private zzaox zze = zzD();

    static {
        zzabk zzabkVar = new zzabk();
        zza = zzabkVar;
        zzaot.zzL(zzabk.class, zzabkVar);
    }

    private zzabk() {
    }

    public static zzabg zza() {
        return (zzabg) zza.zzt();
    }

    static /* synthetic */ void zzc(zzabk zzabkVar, zzabi zzabiVar) {
        Objects.requireNonNull(zzabiVar);
        zzaox zzaoxVar = zzabkVar.zze;
        if (!zzaoxVar.zzc()) {
            zzabkVar.zze = zzaot.zzE(zzaoxVar);
        }
        zzabkVar.zze.add(zzabiVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzd", "zze", zzabi.class});
        }
        if (i2 == 3) {
            return new zzabk();
        }
        zzabj zzabjVar = null;
        if (i2 == 4) {
            return new zzabg(zzabjVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
