package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzrl {
    private final Class zza;

    public static zzrl zzb(zzrj zzrjVar, Class cls) {
        return new zzri(cls, zzrjVar);
    }

    public abstract zzcf zza(zzbg zzbgVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException;

    public final Class zzc() {
        return this.zza;
    }
}
