package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgg extends zzej {
    private final zzgl zza;
    private final zzaeb zzb;
    private final zzadz zzc;

    @Nullable
    private final Integer zzd;

    private zzgg(zzgl zzglVar, zzaeb zzaebVar, zzadz zzadzVar, @Nullable Integer num) {
        this.zza = zzglVar;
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

    public final zzgl zze() {
        return this.zza;
    }

    public final zzaeb zzf() {
        return this.zzb;
    }

    public static zzgg zzd(zzgk zzgkVar, zzaeb zzaebVar, @Nullable Integer num) throws GeneralSecurityException {
        zzadz zzadzVarZzb;
        zzgk zzgkVar2 = zzgk.zzc;
        if (zzgkVar != zzgkVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + zzgkVar.toString() + " the value of idRequirement must be non-null");
        }
        if (zzgkVar == zzgkVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzaebVar.zza() != 32) {
            throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + zzaebVar.zza());
        }
        zzgl zzglVarZzc = zzgl.zzc(zzgkVar);
        if (zzglVarZzc.zzb() == zzgkVar2) {
            zzadzVarZzb = zzsm.zza;
        } else if (zzglVarZzc.zzb() == zzgk.zzb) {
            zzadzVarZzb = zzsm.zza(num.intValue());
        } else {
            if (zzglVarZzc.zzb() != zzgk.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzglVarZzc.zzb().toString()));
            }
            zzadzVarZzb = zzsm.zzb(num.intValue());
        }
        return new zzgg(zzglVarZzc, zzaebVar, zzadzVarZzb, num);
    }
}
