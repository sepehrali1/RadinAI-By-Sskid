package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzug {

    @Nullable
    private zzuq zza = null;

    @Nullable
    private zzaeb zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzug() {
    }

    /* synthetic */ zzug(zzuh zzuhVar) {
    }

    public final zzug zza(zzaeb zzaebVar) throws GeneralSecurityException {
        this.zzb = zzaebVar;
        return this;
    }

    public final zzug zzb(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzug zzc(zzuq zzuqVar) {
        this.zza = zzuqVar;
        return this;
    }

    public final zzui zzd() throws GeneralSecurityException {
        zzaeb zzaebVar;
        zzadz zzadzVarZza;
        zzuq zzuqVar = this.zza;
        if (zzuqVar == null || (zzaebVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzuqVar.zzc() != zzaebVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzuqVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzf() == zzuo.zzd) {
            zzadzVarZza = zzsm.zza;
        } else if (this.zza.zzf() == zzuo.zzc || this.zza.zzf() == zzuo.zzb) {
            zzadzVarZza = zzsm.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzf() != zzuo.zza) {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzf()))));
            }
            zzadzVarZza = zzsm.zzb(this.zzc.intValue());
        }
        return new zzui(this.zza, this.zzb, zzadzVarZza, this.zzc, null);
    }
}
