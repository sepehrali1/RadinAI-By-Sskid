package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlz {
    private zzma zza = null;
    private zzmb zzb = null;
    private zzmc zzc = null;
    private zzca zzd = null;
    private zzmd zze = zzmd.zzc;

    @Nullable
    private zzadz zzf = null;

    private zzlz() {
    }

    /* synthetic */ zzlz(zzme zzmeVar) {
    }

    public final zzlz zza(zzma zzmaVar) {
        this.zza = zzmaVar;
        return this;
    }

    public final zzlz zzb(zzca zzcaVar) throws GeneralSecurityException {
        if (zzmf.zzb.contains(zzcaVar)) {
            this.zzd = zzcaVar;
            return this;
        }
        throw new GeneralSecurityException("Invalid DEM parameters " + zzcaVar.toString() + "; only AES128_GCM_RAW, AES256_GCM_RAW, AES128_CTR_HMAC_SHA256_RAW, AES256_CTR_HMAC_SHA256_RAW XCHACHA20_POLY1305_RAW and AES256_SIV_RAW are currently supported.");
    }

    public final zzlz zzc(zzmb zzmbVar) {
        this.zzb = zzmbVar;
        return this;
    }

    public final zzlz zzd(zzmc zzmcVar) {
        this.zzc = zzmcVar;
        return this;
    }

    public final zzlz zze(zzadz zzadzVar) {
        if (zzadzVar.zza() == 0) {
            zzadzVar = null;
        }
        this.zzf = zzadzVar;
        return this;
    }

    public final zzlz zzf(zzmd zzmdVar) {
        this.zze = zzmdVar;
        return this;
    }

    public final zzmf zzg() throws GeneralSecurityException {
        zzma zzmaVar = this.zza;
        if (zzmaVar == null) {
            throw new GeneralSecurityException("Elliptic curve type is not set");
        }
        if (this.zzb == null) {
            throw new GeneralSecurityException("Hash type is not set");
        }
        if (this.zzd == null) {
            throw new GeneralSecurityException("DEM parameters are not set");
        }
        if (this.zze == null) {
            throw new GeneralSecurityException("Variant is not set");
        }
        zzma zzmaVar2 = zzma.zzd;
        if (zzmaVar != zzmaVar2 && this.zzc == null) {
            throw new GeneralSecurityException("Point format is not set");
        }
        if (zzmaVar != zzmaVar2 || this.zzc == null) {
            return new zzmf(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
        }
        throw new GeneralSecurityException("For Curve25519 point format must not be set");
    }
}
