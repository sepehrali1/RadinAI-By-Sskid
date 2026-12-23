package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxk extends zzaot implements zzapr {
    private static final zzxk zza;
    private int zzd;
    private zzxn zze;
    private int zzf;

    static {
        zzxk zzxkVar = new zzxk();
        zza = zzxkVar;
        zzaot.zzL(zzxk.class, zzxkVar);
    }

    private zzxk() {
    }

    public static zzxi zzb() {
        return (zzxi) zza.zzt();
    }

    public static zzxk zzd() {
        return zza;
    }

    static /* synthetic */ void zzg(zzxk zzxkVar, zzxn zzxnVar) {
        Objects.requireNonNull(zzxnVar);
        zzxkVar.zze = zzxnVar;
        zzxkVar.zzd |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzxn zze() {
        zzxn zzxnVar = this.zze;
        return zzxnVar == null ? zzxn.zzd() : zzxnVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzxk();
        }
        zzxj zzxjVar = null;
        if (i2 == 4) {
            return new zzxi(zzxjVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
