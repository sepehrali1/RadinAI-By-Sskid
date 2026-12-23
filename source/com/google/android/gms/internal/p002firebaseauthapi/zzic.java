package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzic extends zzej {
    private final zzii zza;
    private final zzaeb zzb;
    private final zzadz zzc;

    @Nullable
    private final Integer zzd;

    private zzic(zzii zziiVar, zzaeb zzaebVar, zzadz zzadzVar, @Nullable Integer num) {
        this.zza = zziiVar;
        this.zzb = zzaebVar;
        this.zzc = zzadzVar;
        this.zzd = num;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzej, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    @Nullable
    public final Integer zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzej
    public final zzadz zzc() {
        return this.zzc;
    }

    public final zzii zze() {
        return this.zza;
    }

    public final zzaeb zzf() {
        return this.zzb;
    }

    public static zzic zzd(zzih zzihVar, zzaeb zzaebVar, @Nullable Integer num) throws GeneralSecurityException {
        zzadz zzadzVarZzb;
        zzih zzihVar2 = zzih.zzc;
        if (zzihVar != zzihVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + zzihVar.toString() + " the value of idRequirement must be non-null");
        }
        if (zzihVar == zzihVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzaebVar.zza() != 32) {
            throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + zzaebVar.zza());
        }
        zzii zziiVarZzd = zzii.zzd(zzihVar);
        if (zziiVarZzd.zzb() == zzihVar2) {
            zzadzVarZzb = zzsm.zza;
        } else if (zziiVarZzd.zzb() == zzih.zzb) {
            zzadzVarZzb = zzsm.zza(num.intValue());
        } else {
            if (zziiVarZzd.zzb() != zzih.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zziiVarZzd.zzb().toString()));
            }
            zzadzVarZzb = zzsm.zzb(num.intValue());
        }
        return new zzic(zziiVarZzd, zzaebVar, zzadzVarZzb, num);
    }
}
