package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwv extends zzaot implements zzapr {
    private static final zzwv zza;
    private int zzd;
    private int zze;
    private zzwy zzf;

    static {
        zzwv zzwvVar = new zzwv();
        zza = zzwvVar;
        zzaot.zzL(zzwv.class, zzwvVar);
    }

    private zzwv() {
    }

    public static zzwt zzb() {
        return (zzwt) zza.zzt();
    }

    public static zzwv zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzwv) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzg(zzwv zzwvVar, zzwy zzwyVar) {
        Objects.requireNonNull(zzwyVar);
        zzwvVar.zzf = zzwyVar;
        zzwvVar.zzd |= 1;
    }

    public final int zza() {
        return this.zze;
    }

    public final zzwy zze() {
        zzwy zzwyVar = this.zzf;
        return zzwyVar == null ? zzwy.zzd() : zzwyVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzwv();
        }
        zzwu zzwuVar = null;
        if (i2 == 4) {
            return new zzwt(zzwuVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
