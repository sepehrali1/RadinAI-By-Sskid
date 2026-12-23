package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzzr extends zzaot implements zzapr {
    private static final zzzr zza;
    private int zzd;
    private zzanp zze = zzanp.zza;
    private zzabk zzf;

    static {
        zzzr zzzrVar = new zzzr();
        zza = zzzrVar;
        zzaot.zzL(zzzr.class, zzzrVar);
    }

    private zzzr() {
    }

    public static zzzp zza() {
        return (zzzp) zza.zzt();
    }

    public static zzzr zzc(InputStream inputStream, zzaof zzaofVar) throws IOException {
        return (zzzr) zzaot.zzA(zza, inputStream, zzaofVar);
    }

    static /* synthetic */ void zze(zzzr zzzrVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzzrVar.zze = zzanpVar;
    }

    static /* synthetic */ void zzf(zzzr zzzrVar, zzabk zzabkVar) {
        Objects.requireNonNull(zzabkVar);
        zzzrVar.zzf = zzabkVar;
        zzzrVar.zzd |= 1;
    }

    public final zzanp zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003ဉ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzzr();
        }
        zzzq zzzqVar = null;
        if (i2 == 4) {
            return new zzzp(zzzqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
