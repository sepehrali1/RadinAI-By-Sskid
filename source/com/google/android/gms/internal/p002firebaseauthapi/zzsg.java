package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsg {
    private static final zzsg zza = new zzsg();
    private final Map zzb = new HashMap();

    zzsg() {
    }

    public static zzsg zza() {
        return zza;
    }

    public final synchronized void zzb(String str, zzca zzcaVar) throws GeneralSecurityException {
        Map map = this.zzb;
        if (!map.containsKey(str)) {
            map.put(str, zzcaVar);
            return;
        }
        if (((zzca) map.get(str)).equals(zzcaVar)) {
            return;
        }
        throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + String.valueOf(map.get(str)) + "), cannot insert " + String.valueOf(zzcaVar));
    }

    public final synchronized void zzc(Map map) throws GeneralSecurityException {
        for (Map.Entry entry : map.entrySet()) {
            zzb((String) entry.getKey(), (zzca) entry.getValue());
        }
    }
}
