package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzum {
    private static final zzrc zza = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzuj
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
        public final zzbg zza(zzca zzcaVar, Integer num) {
            return zzum.zzb((zzuq) zzcaVar, num);
        }
    };
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzuk
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzum.zzc((zzui) zzbgVar);
        }
    }, zzui.class, zzur.class);
    private static final zzte zzc = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzul
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzum.zza((zzui) zzbgVar);
        }
    }, zzui.class, zzbz.class);
    private static final zzbh zzd;

    static {
        int i = zzws.zza;
        zzd = zzrn.zzg("type.googleapis.com/google.crypto.tink.AesCmacKey", zzbz.class, 3, zzaot.zzG(zzws.class));
    }

    public static /* synthetic */ zzbz zza(zzui zzuiVar) throws GeneralSecurityException {
        zze(zzuiVar.zzd());
        return zzadu.zzb(zzuiVar);
    }

    public static /* synthetic */ zzui zzb(zzuq zzuqVar, Integer num) throws GeneralSecurityException {
        zze(zzuqVar);
        zzug zzugVar = new zzug(null);
        zzugVar.zzc(zzuqVar);
        zzugVar.zza(zzaeb.zzc(zzuqVar.zzc()));
        zzugVar.zzb(num);
        return zzugVar.zzd();
    }

    public static /* synthetic */ zzur zzc(zzui zzuiVar) throws GeneralSecurityException {
        zze(zzuiVar.zzd());
        return zzwa.zza(zzuiVar);
    }

    public static void zzd(boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
        }
        zzvx.zze(zzsl.zze());
        zzsa.zzb().zzc(zza, zzuq.class);
        zzsh.zza().zzc(zzb);
        zzsh.zza().zzc(zzc);
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        zzuq zzuqVar = zzvs.zzc;
        map.put("AES_CMAC", zzuqVar);
        map.put("AES256_CMAC", zzuqVar);
        zzun zzunVar = new zzun(null);
        zzunVar.zza(32);
        zzunVar.zzb(16);
        zzunVar.zzc(zzuo.zzd);
        map.put("AES256_CMAC_RAW", zzunVar.zzd());
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzrd.zzc().zzd(zzd, true);
    }

    private static void zze(zzuq zzuqVar) throws GeneralSecurityException {
        if (zzuqVar.zzc() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }
}
