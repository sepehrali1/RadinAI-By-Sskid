package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzoj {
    private static final byte[] zza = new byte[0];

    public static zzoi zza(zzmf zzmfVar) throws GeneralSecurityException {
        zzca zzcaVarZzb = zzmfVar.zzb();
        if (zzcaVarZzb instanceof zzfu) {
            return new zzog((zzfu) zzcaVarZzb);
        }
        if (zzcaVarZzb instanceof zzez) {
            return new zzof((zzez) zzcaVarZzb);
        }
        if (zzcaVarZzb instanceof zzlf) {
            return new zzoh((zzlf) zzcaVarZzb);
        }
        throw new GeneralSecurityException("Unsupported DEM parameters: ".concat(String.valueOf(String.valueOf(zzcaVarZzb))));
    }
}
