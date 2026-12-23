package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzrh {
    private final String zza;

    public static zzrh zzb(zzrf zzrfVar, String str) {
        return new zzre(str, zzrfVar);
    }

    public abstract zzbg zza(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException;

    public final String zzc() {
        return this.zza;
    }
}
