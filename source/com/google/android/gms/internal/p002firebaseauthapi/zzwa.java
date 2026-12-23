package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.Provider;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwa implements zzur {
    public zzwa(zzui zzuiVar) {
    }

    public static zzur zza(zzui zzuiVar) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
        }
        Provider providerZza = zzqu.zza();
        if (providerZza != null) {
            try {
                return zzvz.zza(zzuiVar, providerZza);
            } catch (GeneralSecurityException unused) {
            }
        }
        return new zzwa(zzuiVar);
    }
}
