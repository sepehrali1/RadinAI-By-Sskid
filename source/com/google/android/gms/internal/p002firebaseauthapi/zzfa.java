package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfa {

    @Nullable
    private zzfj zza = null;

    @Nullable
    private zzaeb zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzfa() {
    }

    /* synthetic */ zzfa(zzfb zzfbVar) {
    }

    public final zzfa zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzfa zzb(zzaeb zzaebVar) {
        this.zzb = zzaebVar;
        return this;
    }

    public final zzfa zzc(zzfj zzfjVar) {
        this.zza = zzfjVar;
        return this;
    }

    public final zzfc zzd() throws GeneralSecurityException {
        zzaeb zzaebVar;
        zzadz zzadzVarZzb;
        zzfj zzfjVar = this.zza;
        if (zzfjVar == null || (zzaebVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzfjVar.zzc() != zzaebVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzfjVar.zza() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zze() == zzfh.zzc) {
            zzadzVarZzb = zzsm.zza;
        } else if (this.zza.zze() == zzfh.zzb) {
            zzadzVarZzb = zzsm.zza(this.zzc.intValue());
        } else {
            if (this.zza.zze() != zzfh.zza) {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zze()))));
            }
            zzadzVarZzb = zzsm.zzb(this.zzc.intValue());
        }
        return new zzfc(this.zza, this.zzb, zzadzVarZzb, this.zzc, null);
    }
}
