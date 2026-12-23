package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsc {
    private static final zzsc zza = new zzsc();
    private final ConcurrentMap zzb = new ConcurrentHashMap();

    public static zzsc zza() {
        return zza;
    }

    public final void zzb(zzsb zzsbVar, Class cls) throws GeneralSecurityException {
        zzsb zzsbVar2 = (zzsb) this.zzb.putIfAbsent(cls, zzsbVar);
        if (zzsbVar2 != null && !zzsbVar2.equals(zzsbVar)) {
            throw new GeneralSecurityException("Different key creator for parameters class already inserted");
        }
    }
}
