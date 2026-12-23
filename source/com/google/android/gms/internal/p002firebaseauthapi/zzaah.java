package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaah extends zzaot implements zzapr {
    private static final zzaah zza;
    private int zzd;
    private zzaak zze;

    static {
        zzaah zzaahVar = new zzaah();
        zza = zzaahVar;
        zzaot.zzL(zzaah.class, zzaahVar);
    }

    private zzaah() {
    }

    public static zzaaf zza() {
        return (zzaaf) zza.zzt();
    }

    public static zzaah zzc(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzaah) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zze(zzaah zzaahVar, zzaak zzaakVar) {
        Objects.requireNonNull(zzaakVar);
        zzaahVar.zze = zzaakVar;
        zzaahVar.zzd |= 1;
    }

    public final zzaak zzd() {
        zzaak zzaakVar = this.zze;
        return zzaakVar == null ? zzaak.zzf() : zzaakVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzaah();
        }
        zzaag zzaagVar = null;
        if (i2 == 4) {
            return new zzaaf(zzaagVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
