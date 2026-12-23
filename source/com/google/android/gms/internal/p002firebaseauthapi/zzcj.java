package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcj implements zzbb {
    zzcj() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbb
    public final Object zza(zzbt zzbtVar, Class cls) throws GeneralSecurityException {
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbb
    public final Object zzb(Class cls) {
        if (cls.equals(zzcg.class)) {
            return cls.cast(zzcm.zza);
        }
        if (!cls.equals(zzuc.class) || zzkr.zza.zza()) {
            return null;
        }
        return cls.cast(new zzci(this));
    }
}
