package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzkv {

    @Nullable
    private zzlf zza = null;

    @Nullable
    private zzaeb zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzkv() {
    }

    /* synthetic */ zzkv(zzkw zzkwVar) {
    }

    public final zzkv zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzkv zzb(zzaeb zzaebVar) {
        this.zzb = zzaebVar;
        return this;
    }

    public final zzkv zzc(zzlf zzlfVar) {
        this.zza = zzlfVar;
        return this;
    }

    public final zzkx zzd() throws GeneralSecurityException {
        zzaeb zzaebVar;
        zzadz zzadzVarZzb;
        zzlf zzlfVar = this.zza;
        if (zzlfVar == null || (zzaebVar = this.zzb) == null) {
            throw new IllegalArgumentException("Cannot build without parameters and/or key material");
        }
        if (zzlfVar.zzb() != zzaebVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzlfVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzd() == zzld.zzc) {
            zzadzVarZzb = zzsm.zza;
        } else if (this.zza.zzd() == zzld.zzb) {
            zzadzVarZzb = zzsm.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzd() != zzld.zza) {
                throw new IllegalStateException("Unknown AesSivParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzd()))));
            }
            zzadzVarZzb = zzsm.zzb(this.zzc.intValue());
        }
        return new zzkx(this.zza, this.zzb, zzadzVarZzb, this.zzc, null);
    }
}
