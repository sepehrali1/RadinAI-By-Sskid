package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zztf {
    private final Map zza;
    private final Map zzb;

    private zztf() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    public final zztf zza(zzte zzteVar) throws GeneralSecurityException {
        if (zzteVar == null) {
            throw new NullPointerException("primitive constructor must be non-null");
        }
        zztg zztgVar = new zztg(zzteVar.zzc(), zzteVar.zzd(), null);
        Map map = this.zza;
        if (!map.containsKey(zztgVar)) {
            map.put(zztgVar, zzteVar);
            return this;
        }
        zzte zzteVar2 = (zzte) map.get(zztgVar);
        if (zzteVar2.equals(zzteVar) && zzteVar.equals(zzteVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(zztgVar.toString()));
    }

    public final zztf zzb(zztj zztjVar) throws GeneralSecurityException {
        Map map = this.zzb;
        Class clsZza = zztjVar.zza();
        if (!map.containsKey(clsZza)) {
            map.put(clsZza, zztjVar);
            return this;
        }
        zztj zztjVar2 = (zztj) map.get(clsZza);
        if (zztjVar2.equals(zztjVar) && zztjVar.equals(zztjVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(clsZza.toString()));
    }

    /* synthetic */ zztf(zzth zzthVar) {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    /* synthetic */ zztf(zzti zztiVar, zzth zzthVar) {
        this.zza = new HashMap(zztiVar.zza);
        this.zzb = new HashMap(zztiVar.zzb);
    }
}
