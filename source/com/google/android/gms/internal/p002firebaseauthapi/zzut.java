package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzut {

    @Nullable
    private zzvf zza = null;

    @Nullable
    private zzaeb zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzut() {
    }

    /* synthetic */ zzut(zzuu zzuuVar) {
    }

    public final zzut zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzut zzb(zzaeb zzaebVar) {
        this.zzb = zzaebVar;
        return this;
    }

    public final zzut zzc(zzvf zzvfVar) {
        this.zza = zzvfVar;
        return this;
    }

    public final zzuv zzd() throws GeneralSecurityException {
        zzaeb zzaebVar;
        zzadz zzadzVarZza;
        zzvf zzvfVar = this.zza;
        if (zzvfVar == null || (zzaebVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzvfVar.zzc() != zzaebVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzvfVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzg() == zzvd.zzd) {
            zzadzVarZza = zzsm.zza;
        } else if (this.zza.zzg() == zzvd.zzc || this.zza.zzg() == zzvd.zzb) {
            zzadzVarZza = zzsm.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzg() != zzvd.zza) {
                throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzg()))));
            }
            zzadzVarZza = zzsm.zzb(this.zzc.intValue());
        }
        return new zzuv(this.zza, this.zzb, zzadzVarZza, this.zzc, null);
    }
}
