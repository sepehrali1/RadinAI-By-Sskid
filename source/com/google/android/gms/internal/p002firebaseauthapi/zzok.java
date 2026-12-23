package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzok {
    public static zzmg zza(zzmf zzmfVar, @Nullable Integer num) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpec;
        zzma zzmaVarZzd = zzmfVar.zzd();
        if (zzmaVarZzd == zzma.zza) {
            eCParameterSpec = zzqx.zza;
        } else if (zzmaVarZzd == zzma.zzb) {
            eCParameterSpec = zzqx.zzb;
        } else {
            if (zzmaVarZzd != zzma.zzc) {
                throw new GeneralSecurityException("Unsupported curve type: ".concat(String.valueOf(String.valueOf(zzmaVarZzd))));
            }
            eCParameterSpec = zzqx.zzc;
        }
        KeyPair keyPairZzb = zzade.zzb(eCParameterSpec);
        return zzmg.zzf(zzmh.zze(zzmfVar, ((ECPublicKey) keyPairZzb.getPublic()).getW(), num), zzaea.zza(((ECPrivateKey) keyPairZzb.getPrivate()).getS(), zzbf.zza()));
    }
}
