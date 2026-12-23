package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfv {

    @Nullable
    private zzgf zza = null;

    @Nullable
    private zzaeb zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzfv() {
    }

    /* synthetic */ zzfv(zzfw zzfwVar) {
    }

    public final zzfv zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzfv zzb(zzaeb zzaebVar) {
        this.zzb = zzaebVar;
        return this;
    }

    public final zzfv zzc(zzgf zzgfVar) {
        this.zza = zzgfVar;
        return this;
    }

    public final zzfx zzd() throws GeneralSecurityException {
        zzaeb zzaebVar;
        zzadz zzadzVarZzb;
        zzgf zzgfVar = this.zza;
        if (zzgfVar == null || (zzaebVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzgfVar.zzb() != zzaebVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzgfVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzd() == zzgd.zzc) {
            zzadzVarZzb = zzsm.zza;
        } else if (this.zza.zzd() == zzgd.zzb) {
            zzadzVarZzb = zzsm.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzd() != zzgd.zza) {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzd()))));
            }
            zzadzVarZzb = zzsm.zzb(this.zzc.intValue());
        }
        return new zzfx(this.zza, this.zzb, zzadzVarZzb, this.zzc, null);
    }
}
