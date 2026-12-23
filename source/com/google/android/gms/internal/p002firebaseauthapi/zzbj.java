package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbj {

    @Nullable
    private final zzca zza;

    private zzbj(zzca zzcaVar) {
        this.zza = zzcaVar;
    }

    public static zzbj zza(zzca zzcaVar) throws GeneralSecurityException {
        return new zzbj(zzcaVar);
    }

    public final zzca zzb() throws GeneralSecurityException {
        return this.zza;
    }
}
