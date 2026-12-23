package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpk {
    public static zzpb zza(zzmi zzmiVar) throws GeneralSecurityException {
        if (zzmiVar == zzmi.zza) {
            return new zzod(16);
        }
        if (zzmiVar == zzmi.zzb) {
            return new zzod(32);
        }
        if (zzmiVar == zzmi.zzc) {
            return new zzoe();
        }
        throw new IllegalArgumentException("Unrecognized HPKE AEAD identifier");
    }

    public static zzpf zzb(zzml zzmlVar) {
        if (zzmlVar == zzml.zza) {
            return new zzpa("HmacSha256");
        }
        if (zzmlVar == zzml.zzb) {
            return new zzpa("HmacSha384");
        }
        if (zzmlVar == zzml.zzc) {
            return new zzpa("HmacSha512");
        }
        throw new IllegalArgumentException("Unrecognized HPKE KDF identifier");
    }

    public static zzpg zzc(zzmm zzmmVar) throws GeneralSecurityException {
        if (zzmmVar == zzmm.zzf) {
            return new zzqd(new zzpa("HmacSha256"));
        }
        if (zzmmVar == zzmm.zza) {
            return zzps.zzc(zzadc.NIST_P256);
        }
        if (zzmmVar == zzmm.zzb) {
            return zzps.zzc(zzadc.NIST_P384);
        }
        if (zzmmVar == zzmm.zzc) {
            return zzps.zzc(zzadc.NIST_P521);
        }
        throw new IllegalArgumentException("Unrecognized HPKE KEM identifier");
    }
}
