package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrd {
    private static final Logger zza = Logger.getLogger(zzrd.class.getName());
    private static final zzrd zzb = new zzrd();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final ConcurrentMap zzd = new ConcurrentHashMap();

    public static zzrd zzc() {
        return zzb;
    }

    private final synchronized zzbh zzg(String str) throws GeneralSecurityException {
        ConcurrentMap concurrentMap;
        concurrentMap = this.zzc;
        if (!concurrentMap.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return (zzbh) concurrentMap.get(str);
    }

    private final synchronized void zzh(zzbh zzbhVar, boolean z, boolean z2) throws GeneralSecurityException {
        String strZzd = zzbhVar.zzd();
        if (z2) {
            ConcurrentMap concurrentMap = this.zzd;
            if (concurrentMap.containsKey(strZzd) && !((Boolean) concurrentMap.get(strZzd)).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(strZzd));
            }
        }
        ConcurrentMap concurrentMap2 = this.zzc;
        zzbh zzbhVar2 = (zzbh) concurrentMap2.get(strZzd);
        if (zzbhVar2 != null && !zzbhVar2.getClass().equals(zzbhVar.getClass())) {
            zza.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(strZzd));
            throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strZzd, zzbhVar2.getClass().getName(), zzbhVar.getClass().getName()));
        }
        concurrentMap2.putIfAbsent(strZzd, zzbhVar);
        this.zzd.put(strZzd, Boolean.valueOf(z2));
    }

    public final zzbh zza(String str, Class cls) throws GeneralSecurityException {
        zzbh zzbhVarZzg = zzg(str);
        if (zzbhVarZzg.zzb().equals(cls)) {
            return zzbhVarZzg;
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + String.valueOf(zzbhVarZzg.getClass()) + ", which only supports: " + zzbhVarZzg.zzb().toString());
    }

    public final zzbh zzb(String str) throws GeneralSecurityException {
        return zzg(str);
    }

    public final synchronized void zzd(zzbh zzbhVar, boolean z) throws GeneralSecurityException {
        zzf(zzbhVar, 1, z);
    }

    public final boolean zze(String str) {
        return ((Boolean) this.zzd.get(str)).booleanValue();
    }

    public final synchronized void zzf(zzbh zzbhVar, int i, boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(i)) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        zzh(zzbhVar, false, z);
    }
}
