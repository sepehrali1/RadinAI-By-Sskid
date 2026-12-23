package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmq extends zzob {
    private final zzmy zza;
    private final zzaeb zzb;

    private zzmq(zzmy zzmyVar, zzaeb zzaebVar) {
        this.zza = zzmyVar;
        this.zzb = zzaebVar;
    }

    public static zzmq zze(zzmy zzmyVar, zzaeb zzaebVar) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpec;
        zzmm zzmmVarZze = zzmyVar.zzc().zze();
        int iZza = zzaebVar.zza();
        String str = "Encoded private key byte length for " + String.valueOf(zzmmVarZze) + " must be %d, not " + iZza;
        zzmm zzmmVar = zzmm.zza;
        if (zzmmVarZze == zzmmVar) {
            if (iZza != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else if (zzmmVarZze == zzmm.zzb) {
            if (iZza != 48) {
                throw new GeneralSecurityException(String.format(str, 48));
            }
        } else if (zzmmVarZze == zzmm.zzc) {
            if (iZza != 66) {
                throw new GeneralSecurityException(String.format(str, 66));
            }
        } else if (zzmmVarZze == zzmm.zzf) {
            if (iZza != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        } else {
            if (zzmmVarZze != zzmm.zzg) {
                throw new GeneralSecurityException("Unable to validate private key length for ".concat(String.valueOf(String.valueOf(zzmmVarZze))));
            }
            if (iZza != 32) {
                throw new GeneralSecurityException(String.format(str, 32));
            }
        }
        zzmm zzmmVarZze2 = zzmyVar.zzc().zze();
        byte[] bArrZzc = zzmyVar.zze().zzc();
        byte[] bArrZzd = zzaebVar.zzd(zzbf.zza());
        if (zzmmVarZze2 == zzmmVar || zzmmVarZze2 == zzmm.zzb || zzmmVarZze2 == zzmm.zzc) {
            if (zzmmVarZze2 == zzmmVar) {
                eCParameterSpec = zzqx.zza;
            } else if (zzmmVarZze2 == zzmm.zzb) {
                eCParameterSpec = zzqx.zzb;
            } else {
                if (zzmmVarZze2 != zzmm.zzc) {
                    throw new IllegalArgumentException("Unable to determine NIST curve params for ".concat(String.valueOf(String.valueOf(zzmmVarZze2))));
                }
                eCParameterSpec = zzqx.zzc;
            }
            BigInteger order = eCParameterSpec.getOrder();
            BigInteger bigInteger = new BigInteger(1, bArrZzd);
            if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
                throw new GeneralSecurityException("Invalid private key.");
            }
            if (!zzqx.zze(bigInteger, eCParameterSpec).equals(zzade.zzf(eCParameterSpec.getCurve(), zzadd.UNCOMPRESSED, bArrZzc))) {
                throw new GeneralSecurityException("Invalid private key for public key.");
            }
        } else if (zzmmVarZze2 == zzmm.zzf) {
            if (!Arrays.equals(zzadx.zzb(bArrZzd), bArrZzc)) {
                throw new GeneralSecurityException("Invalid private key for public key.");
            }
        } else if (zzmmVarZze2 != zzmm.zzg) {
            throw new IllegalArgumentException("Unable to validate key pair for ".concat(String.valueOf(String.valueOf(zzmmVarZze2))));
        }
        return new zzmq(zzmyVar, zzaebVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzob, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzob, com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final /* synthetic */ zzbg zzc() {
        return this.zza;
    }

    public final zzmp zzd() {
        return this.zza.zzc();
    }

    public final zzmy zzf() {
        return this.zza;
    }

    public final zzaeb zzg() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzob
    public final /* synthetic */ zzoc zzh() {
        return this.zza;
    }
}
