package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzws extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzws zzd;
    private int zze;
    private int zzf;
    private zzanp zzg = zzanp.zza;
    private zzwy zzh;

    static {
        zzws zzwsVar = new zzws();
        zzd = zzwsVar;
        zzaot.zzL(zzws.class, zzwsVar);
    }

    private zzws() {
    }

    public static zzwq zzb() {
        return (zzwq) zzd.zzt();
    }

    public static zzws zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzws) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzg(zzws zzwsVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzwsVar.zzg = zzanpVar;
    }

    static /* synthetic */ void zzh(zzws zzwsVar, zzwy zzwyVar) {
        Objects.requireNonNull(zzwyVar);
        zzwsVar.zzh = zzwyVar;
        zzwsVar.zze |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzwy zze() {
        zzwy zzwyVar = this.zzh;
        return zzwyVar == null ? zzwy.zzd() : zzwyVar;
    }

    public final zzanp zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzws();
        }
        zzwr zzwrVar = null;
        if (i2 == 4) {
            return new zzwq(zzwrVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
