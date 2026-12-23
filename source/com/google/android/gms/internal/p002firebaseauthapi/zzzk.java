package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzzk extends zzaot implements zzapr {
    public static final /* synthetic */ int zza = 0;
    private static final zzzk zzd;
    private int zze;
    private int zzf;
    private zzze zzg;
    private zzanp zzh;
    private zzanp zzi;

    static {
        zzzk zzzkVar = new zzzk();
        zzd = zzzkVar;
        zzaot.zzL(zzzk.class, zzzkVar);
    }

    private zzzk() {
        zzanp zzanpVar = zzanp.zza;
        this.zzh = zzanpVar;
        this.zzi = zzanpVar;
    }

    public static zzzi zzc() {
        return (zzzi) zzd.zzt();
    }

    public static zzzk zze() {
        return zzd;
    }

    public static zzzk zzf(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzzk) zzaot.zzz(zzd, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzj(zzzk zzzkVar, zzze zzzeVar) {
        Objects.requireNonNull(zzzeVar);
        zzzkVar.zzg = zzzeVar;
        zzzkVar.zze |= 1;
    }

    static /* synthetic */ void zzl(zzzk zzzkVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzzkVar.zzh = zzanpVar;
    }

    static /* synthetic */ void zzm(zzzk zzzkVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzzkVar.zzi = zzanpVar;
    }

    public final int zza() {
        return this.zzf;
    }

    public final zzze zzb() {
        zzze zzzeVar = this.zzg;
        return zzzeVar == null ? zzze.zze() : zzzeVar;
    }

    public final zzanp zzg() {
        return this.zzh;
    }

    public final zzanp zzh() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zzd, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzzk();
        }
        zzzj zzzjVar = null;
        if (i2 == 4) {
            return new zzzi(zzzjVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
