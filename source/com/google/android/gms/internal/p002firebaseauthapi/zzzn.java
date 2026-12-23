package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzzn extends zzaot implements zzapr {
    private static final zzzn zza;
    private int zzd;
    private int zze;
    private zzanp zzf = zzanp.zza;

    static {
        zzzn zzznVar = new zzzn();
        zza = zzznVar;
        zzaot.zzL(zzzn.class, zzznVar);
    }

    private zzzn() {
    }

    public static zzzl zza() {
        return (zzzl) zza.zzt();
    }

    public static zzzn zzc() {
        return zza;
    }

    static /* synthetic */ void zzj(zzzn zzznVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzznVar.zzf = zzanpVar;
    }

    public final zzzo zzd() {
        zzzo zzzoVar;
        int i = this.zzd;
        if (i == 0) {
            zzzoVar = zzzo.UNKNOWN_CURVE;
        } else if (i == 2) {
            zzzoVar = zzzo.NIST_P256;
        } else if (i == 3) {
            zzzoVar = zzzo.NIST_P384;
        } else if (i != 4) {
            zzzoVar = i != 5 ? null : zzzo.CURVE25519;
        } else {
            zzzoVar = zzzo.NIST_P521;
        }
        return zzzoVar == null ? zzzo.UNRECOGNIZED : zzzoVar;
    }

    public final zzzs zze() {
        zzzs zzzsVarZzb = zzzs.zzb(this.zze);
        return zzzsVarZzb == null ? zzzs.UNRECOGNIZED : zzzsVarZzb;
    }

    public final zzanp zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzzn();
        }
        zzzm zzzmVar = null;
        if (i2 == 4) {
            return new zzzl(zzzmVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
