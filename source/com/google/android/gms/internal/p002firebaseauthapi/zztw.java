package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zztw {
    public static zzadz zza(zzce zzceVar, @Nullable Integer num) throws GeneralSecurityException {
        if (zzceVar == zzce.zzd) {
            if (num == null) {
                return zzsm.zza;
            }
            throw new GeneralSecurityException("RAW output prefix type cannot have an id requirement");
        }
        if (num == null) {
            throw new GeneralSecurityException("idRequirement must be non-null for " + String.valueOf(zzceVar) + " type");
        }
        if (zzceVar == zzce.zzb) {
            return zzsm.zzb(num.intValue());
        }
        if (zzceVar == zzce.zzc || zzceVar == zzce.zze) {
            return zzsm.zza(num.intValue());
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }

    public static zzcd zzb(int i) throws GeneralSecurityException {
        int i2 = i - 2;
        if (i2 == 0) {
            return zzcd.zza;
        }
        if (i2 == 1) {
            return zzcd.zzb;
        }
        if (i2 == 2) {
            return zzcd.zzc;
        }
        if (i2 == 3) {
            return zzcd.zzd;
        }
        if (i2 == 4) {
            return zzcd.zze;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(Integer.toString(i2)));
    }

    public static zzce zzc(int i) throws GeneralSecurityException {
        int i2 = i - 2;
        if (i2 == 0) {
            return zzce.zza;
        }
        if (i2 == 1) {
            return zzce.zzb;
        }
        if (i2 == 2) {
            return zzce.zzc;
        }
        if (i2 == 3) {
            return zzce.zzd;
        }
        if (i2 == 4) {
            return zzce.zze;
        }
        if (i2 == 5) {
            return zzce.zzf;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(Integer.toString(i2)));
    }

    public static int zzd(zzcd zzcdVar) throws GeneralSecurityException {
        if (zzcdVar.equals(zzcd.zza)) {
            return 2;
        }
        if (zzcdVar.equals(zzcd.zzb)) {
            return 3;
        }
        if (zzcdVar.equals(zzcd.zzc)) {
            return 4;
        }
        if (zzcdVar.equals(zzcd.zzd)) {
            return 5;
        }
        if (zzcdVar.equals(zzcd.zze)) {
            return 6;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(zzcdVar.toString()));
    }

    public static int zze(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar.equals(zzce.zza)) {
            return 2;
        }
        if (zzceVar.equals(zzce.zzb)) {
            return 3;
        }
        if (zzceVar.equals(zzce.zzc)) {
            return 4;
        }
        if (zzceVar.equals(zzce.zzd)) {
            return 5;
        }
        if (zzceVar.equals(zzce.zze)) {
            return 6;
        }
        if (zzceVar.equals(zzce.zzf)) {
            return 7;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }
}
