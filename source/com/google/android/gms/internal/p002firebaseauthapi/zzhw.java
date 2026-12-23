package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhw extends zzej {
    private final zzib zza;
    private final zzaeb zzb;
    private final zzadz zzc;

    @Nullable
    private final Integer zzd;

    private zzhw(zzib zzibVar, zzaeb zzaebVar, zzadz zzadzVar, @Nullable Integer num) {
        this.zza = zzibVar;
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

    public final zzib zze() {
        return this.zza;
    }

    public final zzaeb zzf() {
        return this.zzb;
    }

    public static zzhw zzd(zzib zzibVar, zzaeb zzaebVar, @Nullable Integer num) throws GeneralSecurityException {
        zzadz zzadzVarZzb;
        zzia zziaVarZzc = zzibVar.zzc();
        zzia zziaVar = zzia.zzb;
        if (zziaVarZzc != zziaVar && num == null) {
            throw new GeneralSecurityException("For given Variant " + zzibVar.zzc().toString() + " the value of idRequirement must be non-null");
        }
        if (zzibVar.zzc() == zziaVar && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzaebVar.zza() != 32) {
            throw new GeneralSecurityException("XAesGcmKey key must be constructed with key of length 32 bytes, not " + zzaebVar.zza());
        }
        if (zzibVar.zzc() == zziaVar) {
            zzadzVarZzb = zzsm.zza;
        } else {
            if (zzibVar.zzc() != zzia.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzibVar.zzc().toString()));
            }
            zzadzVarZzb = zzsm.zzb(num.intValue());
        }
        return new zzhw(zzibVar, zzaebVar, zzadzVarZzb, num);
    }
}
