package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabq extends zzaot implements zzapr {
    private static final zzabq zza;
    private String zzd = "";

    static {
        zzabq zzabqVar = new zzabq();
        zza = zzabqVar;
        zzaot.zzL(zzabq.class, zzabqVar);
    }

    private zzabq() {
    }

    public static zzabo zza() {
        return (zzabo) zza.zzt();
    }

    public static zzabq zzc() {
        return zza;
    }

    public static zzabq zzd(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzabq) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzf(zzabq zzabqVar, String str) {
        Objects.requireNonNull(str);
        zzabqVar.zzd = str;
    }

    public final String zze() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzabq();
        }
        zzabp zzabpVar = null;
        if (i2 == 4) {
            return new zzabo(zzabpVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
