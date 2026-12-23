package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbx {
    private static final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public static zzbw zza(String str) throws GeneralSecurityException {
        for (zzbw zzbwVar : zza) {
            if (zzbwVar.zzb(str)) {
                return zzbwVar;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}
