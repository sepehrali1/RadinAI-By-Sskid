package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhb extends zzej {
    private final zzhg zza;
    private final zzadz zzb;

    @Nullable
    private final Integer zzc;

    private zzhb(zzhg zzhgVar, zzadz zzadzVar, @Nullable Integer num) {
        this.zza = zzhgVar;
        this.zzb = zzadzVar;
        this.zzc = num;
    }

    public static zzhb zzd(zzhg zzhgVar, @Nullable Integer num) throws GeneralSecurityException {
        zzadz zzadzVarZzb;
        if (zzhgVar.zzc() == zzhe.zzb) {
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            zzadzVarZzb = zzsm.zza;
        } else {
            if (zzhgVar.zzc() != zzhe.zza) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(String.valueOf(zzhgVar.zzc()))));
            }
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            zzadzVarZzb = zzsm.zzb(num.intValue());
        }
        return new zzhb(zzhgVar, zzadzVarZzb, num);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzej, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final Integer zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzej
    public final zzadz zzc() {
        return this.zzb;
    }

    public final zzhg zze() {
        return this.zza;
    }
}
