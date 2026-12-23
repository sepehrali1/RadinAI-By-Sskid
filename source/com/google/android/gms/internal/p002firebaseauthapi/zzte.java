package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzte {
    private final Class zza;
    private final Class zzb;

    /* synthetic */ zzte(Class cls, Class cls2, zztd zztdVar) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public static zzte zzb(zztc zztcVar, Class cls, Class cls2) {
        return new zztb(cls, cls2, zztcVar);
    }

    public abstract Object zza(zzbg zzbgVar) throws GeneralSecurityException;

    public final Class zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
