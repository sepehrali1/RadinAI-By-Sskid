package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeo {

    @Nullable
    private zzez zza = null;

    @Nullable
    private zzaeb zzb = null;

    @Nullable
    private zzaeb zzc = null;

    @Nullable
    private Integer zzd = null;

    private zzeo() {
    }

    /* synthetic */ zzeo(zzep zzepVar) {
    }

    public final zzeo zza(zzaeb zzaebVar) {
        this.zzb = zzaebVar;
        return this;
    }

    public final zzeo zzb(zzaeb zzaebVar) {
        this.zzc = zzaebVar;
        return this;
    }

    public final zzeo zzc(@Nullable Integer num) {
        this.zzd = num;
        return this;
    }

    public final zzeo zzd(zzez zzezVar) {
        this.zza = zzezVar;
        return this;
    }

    public final zzeq zze() throws GeneralSecurityException {
        zzadz zzadzVarZzb;
        zzez zzezVar = this.zza;
        if (zzezVar == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        zzaeb zzaebVar = this.zzb;
        if (zzaebVar == null || this.zzc == null) {
            throw new GeneralSecurityException("Cannot build without key material");
        }
        if (zzezVar.zzb() != zzaebVar.zza()) {
            throw new GeneralSecurityException("AES key size mismatch");
        }
        if (zzezVar.zzc() != this.zzc.zza()) {
            throw new GeneralSecurityException("HMAC key size mismatch");
        }
        if (this.zza.zza() && this.zzd == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zza() && this.zzd != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzh() == zzex.zzc) {
            zzadzVarZzb = zzsm.zza;
        } else if (this.zza.zzh() == zzex.zzb) {
            zzadzVarZzb = zzsm.zza(this.zzd.intValue());
        } else {
            if (this.zza.zzh() != zzex.zza) {
                throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzh()))));
            }
            zzadzVarZzb = zzsm.zzb(this.zzd.intValue());
        }
        return new zzeq(this.zza, this.zzb, this.zzc, zzadzVarZzb, this.zzd, null);
    }
}
