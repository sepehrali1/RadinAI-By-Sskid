package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbu {
    private final zzabb zza;

    private zzbu(zzabb zzabbVar) {
        this.zza = zzabbVar;
    }

    public static zzbu zzb(zzbs zzbsVar) {
        try {
            return new zzbu((zzabb) zzbsVar.zzi(zzcm.zza()).zzv());
        } catch (GeneralSecurityException e) {
            throw new IllegalArgumentException("Cannot create KeysetManager: key cannot be serialized", e);
        }
    }

    public final synchronized zzbs zza() throws GeneralSecurityException {
        return zzbs.zzf((zzabf) this.zza.zzh(), zzcm.zza());
    }
}
