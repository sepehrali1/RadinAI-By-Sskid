package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsh {
    private static final zzsh zza = new zzsh();
    private final AtomicReference zzb = new AtomicReference(new zzti(new zztf(null), null));

    zzsh() {
    }

    public static zzsh zza() {
        return zza;
    }

    public final Object zzb(zzbg zzbgVar, Class cls) throws GeneralSecurityException {
        return ((zzti) this.zzb.get()).zza(zzbgVar, cls);
    }

    public final synchronized void zzc(zzte zzteVar) throws GeneralSecurityException {
        AtomicReference atomicReference = this.zzb;
        zztf zztfVar = new zztf((zzti) atomicReference.get(), null);
        zztfVar.zza(zzteVar);
        atomicReference.set(new zzti(zztfVar, null));
    }

    public final synchronized void zzd(zztj zztjVar) throws GeneralSecurityException {
        AtomicReference atomicReference = this.zzb;
        zztf zztfVar = new zztf((zzti) atomicReference.get(), null);
        zztfVar.zzb(zztjVar);
        atomicReference.set(new zzti(zztfVar, null));
    }
}
