package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpo {
    private static final zzte zza = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzpl
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzpd.zzb((zzmq) zzbgVar);
        }
    }, zzmq.class, zzbd.class);
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzpm
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzpe.zzb((zzmy) zzbgVar);
        }
    }, zzmy.class, zzbe.class);
    private static final zzcc zzc;
    private static final zzbh zzd;
    private static final zzrc zze;

    static {
        int i = zzaan.zza;
        zzc = zzrn.zzf("type.googleapis.com/google.crypto.tink.HpkePrivateKey", zzbd.class, zzaot.zzG(zzaan.class));
        int i2 = zzaaq.zza;
        zzd = zzrn.zzg("type.googleapis.com/google.crypto.tink.HpkePublicKey", zzbe.class, 5, zzaot.zzG(zzaaq.class));
        zze = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzpn
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) {
                return zzpj.zza((zzmp) zzcaVar, num);
            }
        };
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Registering HPKE Hybrid Encryption is not supported in FIPS mode");
        }
        zzmx.zza(zzsl.zze());
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        zzmk zzmkVarZzc = zzmp.zzc();
        zzmn zzmnVar = zzmn.zza;
        zzmkVarZzc.zzd(zzmnVar);
        zzmm zzmmVar = zzmm.zzf;
        zzmkVarZzc.zzc(zzmmVar);
        zzml zzmlVar = zzml.zza;
        zzmkVarZzc.zzb(zzmlVar);
        zzmi zzmiVar = zzmi.zza;
        zzmkVarZzc.zza(zzmiVar);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", zzmkVarZzc.zze());
        zzmk zzmkVarZzc2 = zzmp.zzc();
        zzmn zzmnVar2 = zzmn.zzc;
        zzmkVarZzc2.zzd(zzmnVar2);
        zzmkVarZzc2.zzc(zzmmVar);
        zzmkVarZzc2.zzb(zzmlVar);
        zzmkVarZzc2.zza(zzmiVar);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", zzmkVarZzc2.zze());
        zzmk zzmkVarZzc3 = zzmp.zzc();
        zzmkVarZzc3.zzd(zzmnVar);
        zzmkVarZzc3.zzc(zzmmVar);
        zzmkVarZzc3.zzb(zzmlVar);
        zzmi zzmiVar2 = zzmi.zzb;
        zzmkVarZzc3.zza(zzmiVar2);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", zzmkVarZzc3.zze());
        zzmk zzmkVarZzc4 = zzmp.zzc();
        zzmkVarZzc4.zzd(zzmnVar2);
        zzmkVarZzc4.zzc(zzmmVar);
        zzmkVarZzc4.zzb(zzmlVar);
        zzmkVarZzc4.zza(zzmiVar2);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", zzmkVarZzc4.zze());
        zzmk zzmkVarZzc5 = zzmp.zzc();
        zzmkVarZzc5.zzd(zzmnVar);
        zzmkVarZzc5.zzc(zzmmVar);
        zzmkVarZzc5.zzb(zzmlVar);
        zzmi zzmiVar3 = zzmi.zzc;
        zzmkVarZzc5.zza(zzmiVar3);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305", zzmkVarZzc5.zze());
        zzmk zzmkVarZzc6 = zzmp.zzc();
        zzmkVarZzc6.zzd(zzmnVar2);
        zzmkVarZzc6.zzc(zzmmVar);
        zzmkVarZzc6.zzb(zzmlVar);
        zzmkVarZzc6.zza(zzmiVar3);
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305_RAW", zzmkVarZzc6.zze());
        zzmk zzmkVarZzc7 = zzmp.zzc();
        zzmkVarZzc7.zzd(zzmnVar);
        zzmm zzmmVar2 = zzmm.zza;
        zzmkVarZzc7.zzc(zzmmVar2);
        zzmkVarZzc7.zzb(zzmlVar);
        zzmkVarZzc7.zza(zzmiVar);
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", zzmkVarZzc7.zze());
        zzmk zzmkVarZzc8 = zzmp.zzc();
        zzmkVarZzc8.zzd(zzmnVar2);
        zzmkVarZzc8.zzc(zzmmVar2);
        zzmkVarZzc8.zzb(zzmlVar);
        zzmkVarZzc8.zza(zzmiVar);
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", zzmkVarZzc8.zze());
        zzmk zzmkVarZzc9 = zzmp.zzc();
        zzmkVarZzc9.zzd(zzmnVar);
        zzmkVarZzc9.zzc(zzmmVar2);
        zzmkVarZzc9.zzb(zzmlVar);
        zzmkVarZzc9.zza(zzmiVar2);
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", zzmkVarZzc9.zze());
        zzmk zzmkVarZzc10 = zzmp.zzc();
        zzmkVarZzc10.zzd(zzmnVar2);
        zzmkVarZzc10.zzc(zzmmVar2);
        zzmkVarZzc10.zzb(zzmlVar);
        zzmkVarZzc10.zza(zzmiVar2);
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", zzmkVarZzc10.zze());
        zzmk zzmkVarZzc11 = zzmp.zzc();
        zzmkVarZzc11.zzd(zzmnVar);
        zzmm zzmmVar3 = zzmm.zzb;
        zzmkVarZzc11.zzc(zzmmVar3);
        zzml zzmlVar2 = zzml.zzb;
        zzmkVarZzc11.zzb(zzmlVar2);
        zzmkVarZzc11.zza(zzmiVar);
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM", zzmkVarZzc11.zze());
        zzmk zzmkVarZzc12 = zzmp.zzc();
        zzmkVarZzc12.zzd(zzmnVar2);
        zzmkVarZzc12.zzc(zzmmVar3);
        zzmkVarZzc12.zzb(zzmlVar2);
        zzmkVarZzc12.zza(zzmiVar);
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM_RAW", zzmkVarZzc12.zze());
        zzmk zzmkVarZzc13 = zzmp.zzc();
        zzmkVarZzc13.zzd(zzmnVar);
        zzmkVarZzc13.zzc(zzmmVar3);
        zzmkVarZzc13.zzb(zzmlVar2);
        zzmkVarZzc13.zza(zzmiVar2);
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM", zzmkVarZzc13.zze());
        zzmk zzmkVarZzc14 = zzmp.zzc();
        zzmkVarZzc14.zzd(zzmnVar2);
        zzmkVarZzc14.zzc(zzmmVar3);
        zzmkVarZzc14.zzb(zzmlVar2);
        zzmkVarZzc14.zza(zzmiVar2);
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM_RAW", zzmkVarZzc14.zze());
        zzmk zzmkVarZzc15 = zzmp.zzc();
        zzmkVarZzc15.zzd(zzmnVar);
        zzmm zzmmVar4 = zzmm.zzc;
        zzmkVarZzc15.zzc(zzmmVar4);
        zzml zzmlVar3 = zzml.zzc;
        zzmkVarZzc15.zzb(zzmlVar3);
        zzmkVarZzc15.zza(zzmiVar);
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM", zzmkVarZzc15.zze());
        zzmk zzmkVarZzc16 = zzmp.zzc();
        zzmkVarZzc16.zzd(zzmnVar2);
        zzmkVarZzc16.zzc(zzmmVar4);
        zzmkVarZzc16.zzb(zzmlVar3);
        zzmkVarZzc16.zza(zzmiVar);
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM_RAW", zzmkVarZzc16.zze());
        zzmk zzmkVarZzc17 = zzmp.zzc();
        zzmkVarZzc17.zzd(zzmnVar);
        zzmkVarZzc17.zzc(zzmmVar4);
        zzmkVarZzc17.zzb(zzmlVar3);
        zzmkVarZzc17.zza(zzmiVar2);
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM", zzmkVarZzc17.zze());
        zzmk zzmkVarZzc18 = zzmp.zzc();
        zzmkVarZzc18.zzd(zzmnVar2);
        zzmkVarZzc18.zzc(zzmmVar4);
        zzmkVarZzc18.zzb(zzmlVar3);
        zzmkVarZzc18.zza(zzmiVar2);
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM_RAW", zzmkVarZzc18.zze());
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzsh.zza().zzc(zza);
        zzsh.zza().zzc(zzb);
        zzsa.zzb().zzc(zze, zzmp.class);
        zzrd.zzc().zzd(zzc, true);
        zzrd.zzc().zzd(zzd, false);
    }
}
