package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfk {

    @Nullable
    private zzfu zza = null;

    @Nullable
    private zzaeb zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzfk() {
    }

    /* synthetic */ zzfk(zzfl zzflVar) {
    }

    public final zzfk zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzfk zzb(zzaeb zzaebVar) {
        this.zzb = zzaebVar;
        return this;
    }

    public final zzfk zzc(zzfu zzfuVar) {
        this.zza = zzfuVar;
        return this;
    }

    public final zzfm zzd() throws GeneralSecurityException {
        zzaeb zzaebVar;
        zzadz zzadzVarZzb;
        zzfu zzfuVar = this.zza;
        if (zzfuVar == null || (zzaebVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzfuVar.zzb() != zzaebVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzfuVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzd() == zzfs.zzc) {
            zzadzVarZzb = zzsm.zza;
        } else if (this.zza.zzd() == zzfs.zzb) {
            zzadzVarZzb = zzsm.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzd() != zzfs.zza) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzd()))));
            }
            zzadzVarZzb = zzsm.zzb(this.zzc.intValue());
        }
        return new zzfm(this.zza, this.zzb, zzadzVarZzb, this.zzc, null);
    }
}
