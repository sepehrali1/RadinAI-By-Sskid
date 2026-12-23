package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmk {
    private zzmm zza = null;
    private zzml zzb = null;
    private zzmi zzc = null;
    private zzmn zzd = zzmn.zzc;

    private zzmk() {
    }

    /* synthetic */ zzmk(zzmo zzmoVar) {
    }

    public final zzmk zza(zzmi zzmiVar) {
        this.zzc = zzmiVar;
        return this;
    }

    public final zzmk zzb(zzml zzmlVar) {
        this.zzb = zzmlVar;
        return this;
    }

    public final zzmk zzc(zzmm zzmmVar) {
        this.zza = zzmmVar;
        return this;
    }

    public final zzmk zzd(zzmn zzmnVar) {
        this.zzd = zzmnVar;
        return this;
    }

    public final zzmp zze() throws GeneralSecurityException {
        zzmm zzmmVar = this.zza;
        if (zzmmVar == null) {
            throw new GeneralSecurityException("HPKE KEM parameter is not set");
        }
        if (this.zzb == null) {
            throw new GeneralSecurityException("HPKE KDF parameter is not set");
        }
        if (this.zzc == null) {
            throw new GeneralSecurityException("HPKE AEAD parameter is not set");
        }
        if (this.zzd == null) {
            throw new GeneralSecurityException("HPKE variant is not set");
        }
        if (!zzmmVar.equals(zzmm.zzg) || this.zzb.equals(zzml.zza)) {
            return new zzmp(this.zza, this.zzb, this.zzc, this.zzd, null);
        }
        throw new GeneralSecurityException("Only SHA256 KDF is supported with X-Wing KEM");
    }
}
