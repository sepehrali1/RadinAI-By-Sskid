package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzze extends zzaot implements zzapr {
    private static final zzze zza;
    private int zzd;
    private zzzn zze;
    private zzyy zzf;
    private int zzg;

    static {
        zzze zzzeVar = new zzze();
        zza = zzzeVar;
        zzaot.zzL(zzze.class, zzzeVar);
    }

    private zzze() {
    }

    public static zzzc zzc() {
        return (zzzc) zza.zzt();
    }

    public static zzze zze() {
        return zza;
    }

    static /* synthetic */ void zzg(zzze zzzeVar, zzyy zzyyVar) {
        Objects.requireNonNull(zzyyVar);
        zzzeVar.zzf = zzyyVar;
        zzzeVar.zzd |= 2;
    }

    static /* synthetic */ void zzj(zzze zzzeVar, zzzn zzznVar) {
        Objects.requireNonNull(zzznVar);
        zzzeVar.zze = zzznVar;
        zzzeVar.zzd |= 1;
    }

    public final zzyv zza() {
        zzyv zzyvVar;
        int i = this.zzg;
        if (i == 0) {
            zzyvVar = zzyv.UNKNOWN_FORMAT;
        } else if (i == 1) {
            zzyvVar = zzyv.UNCOMPRESSED;
        } else if (i != 2) {
            zzyvVar = i != 3 ? null : zzyv.DO_NOT_USE_CRUNCHY_UNCOMPRESSED;
        } else {
            zzyvVar = zzyv.COMPRESSED;
        }
        return zzyvVar == null ? zzyv.UNRECOGNIZED : zzyvVar;
    }

    public final zzyy zzb() {
        zzyy zzyyVar = this.zzf;
        return zzyyVar == null ? zzyy.zzc() : zzyyVar;
    }

    public final zzzn zzf() {
        zzzn zzznVar = this.zze;
        return zzznVar == null ? zzzn.zzc() : zzznVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzze();
        }
        zzzd zzzdVar = null;
        if (i2 == 4) {
            return new zzzc(zzzdVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
