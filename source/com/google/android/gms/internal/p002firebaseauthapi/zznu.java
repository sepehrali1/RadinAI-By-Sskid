package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zznu {
    static {
        int i = zzaca.zza;
        try {
            zza();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zznw.zzb();
        zzny.zzb();
        zzei.zza();
        zzlg.zza();
        if (zzku.zzb()) {
            return;
        }
        zzlx.zza(true);
        zzpo.zza(true);
    }
}
