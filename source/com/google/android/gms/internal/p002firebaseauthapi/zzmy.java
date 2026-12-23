package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.spec.EllipticCurve;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmy extends zzoc {
    private final zzmp zza;
    private final zzadz zzb;
    private final zzadz zzc;

    @Nullable
    private final Integer zzd;

    private zzmy(zzmp zzmpVar, zzadz zzadzVar, zzadz zzadzVar2, @Nullable Integer num) {
        this.zza = zzmpVar;
        this.zzb = zzadzVar;
        this.zzc = zzadzVar2;
        this.zzd = num;
    }

    public static zzmy zzd(zzmp zzmpVar, zzadz zzadzVar, @Nullable Integer num) throws GeneralSecurityException {
        EllipticCurve curve;
        zzadz zzadzVarZzb;
        zzmn zzmnVarZzf = zzmpVar.zzf();
        zzmn zzmnVar = zzmn.zzc;
        if (!zzmnVarZzf.equals(zzmnVar) && num == null) {
            throw new GeneralSecurityException("'idRequirement' must be non-null for " + String.valueOf(zzmnVarZzf) + " variant.");
        }
        if (zzmnVarZzf.equals(zzmnVar) && num != null) {
            throw new GeneralSecurityException("'idRequirement' must be null for NO_PREFIX variant.");
        }
        zzmm zzmmVarZze = zzmpVar.zze();
        int iZza = zzadzVar.zza();
        String str = "Encoded public key byte length for " + String.valueOf(zzmmVarZze) + " must be %d, not " + iZza;
        zzmm zzmmVar = zzmm.zza;
        if (zzmmVarZze == zzmmVar) {
            if (iZza != 65) {
                throw new GeneralSecurityException(String.format(str, 65));
            }
        } else if (zzmmVarZze == zzmm.zzb) {
            if (iZza != 97) {
                throw new GeneralSecurityException(String.format(str, 97));
            }
        } else if (zzmmVarZze == zzmm.zzc) {
            if (iZza != 133) {
                throw new GeneralSecurityException(String.format(str, 133));
            }
        } else if (zzmmVarZze == zzmm.zzf) {
            if (iZza != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else {
            if (zzmmVarZze != zzmm.zzg) {
                throw new GeneralSecurityException("Unable to validate public key length for ".concat(String.valueOf(String.valueOf(zzmmVarZze))));
            }
            if (iZza != 1216) {
                throw new GeneralSecurityException(String.format(str, 1216));
            }
        }
        if (zzmmVarZze == zzmmVar || zzmmVarZze == zzmm.zzb || zzmmVarZze == zzmm.zzc) {
            if (zzmmVarZze == zzmmVar) {
                curve = zzqx.zza.getCurve();
            } else if (zzmmVarZze == zzmm.zzb) {
                curve = zzqx.zzb.getCurve();
            } else {
                if (zzmmVarZze != zzmm.zzc) {
                    throw new IllegalArgumentException("Unable to determine NIST curve type for ".concat(String.valueOf(String.valueOf(zzmmVarZze))));
                }
                curve = zzqx.zzc.getCurve();
            }
            zzqx.zzf(zzade.zzf(curve, zzadd.UNCOMPRESSED, zzadzVar.zzc()), curve);
        }
        zzmn zzmnVarZzf2 = zzmpVar.zzf();
        if (zzmnVarZzf2 == zzmnVar) {
            zzadzVarZzb = zzsm.zza;
        } else {
            if (num == null) {
                throw new IllegalStateException("idRequirement must be non-null for HpkeParameters.Variant ".concat(String.valueOf(String.valueOf(zzmnVarZzf2))));
            }
            if (zzmnVarZzf2 == zzmn.zzb) {
                zzadzVarZzb = zzsm.zza(num.intValue());
            } else {
                if (zzmnVarZzf2 != zzmn.zza) {
                    throw new IllegalStateException("Unknown HpkeParameters.Variant: ".concat(String.valueOf(String.valueOf(zzmnVarZzf2))));
                }
                zzadzVarZzb = zzsm.zzb(num.intValue());
            }
        }
        return new zzmy(zzmpVar, zzadzVar, zzadzVarZzb, num);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoc, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    @Nullable
    public final Integer zzb() {
        return this.zzd;
    }

    public final zzmp zzc() {
        return this.zza;
    }

    public final zzadz zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoc
    public final zzadz zzf() {
        return this.zzc;
    }
}
