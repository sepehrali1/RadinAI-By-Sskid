package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlx {
    public static final /* synthetic */ int zza = 0;
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzlu
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzacz.zzb((zzmg) zzbgVar);
        }
    }, zzmg.class, zzbd.class);
    private static final zzte zzc = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzlv
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzada.zzb((zzmh) zzbgVar);
        }
    }, zzmh.class, zzbe.class);
    private static final zzcc zzd;
    private static final zzbh zze;
    private static final zzrc zzf;

    static {
        int i = zzzh.zza;
        zzd = zzrn.zzf("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", zzbd.class, zzaot.zzG(zzzh.class));
        int i2 = zzzk.zza;
        zze = zzrn.zzg("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", zzbe.class, 5, zzaot.zzG(zzzk.class));
        zzf = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzlw
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) {
                return zzok.zza((zzmf) zzcaVar, num);
            }
        };
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Registering ECIES Hybrid Encryption is not supported in FIPS mode");
        }
        int i = zzoz.zza;
        zzoz.zzg(zzsl.zze());
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        int i2 = zzmf.zza;
        zzlz zzlzVar = new zzlz(null);
        zzma zzmaVar = zzma.zza;
        zzlzVar.zza(zzmaVar);
        zzmb zzmbVar = zzmb.zzc;
        zzlzVar.zzc(zzmbVar);
        zzmc zzmcVar = zzmc.zzb;
        zzlzVar.zzd(zzmcVar);
        zzmd zzmdVar = zzmd.zza;
        zzlzVar.zzf(zzmdVar);
        zzfr zzfrVarZzc = zzfu.zzc();
        zzfrVarZzc.zza(12);
        zzfrVarZzc.zzb(16);
        zzfrVarZzc.zzc(16);
        zzfs zzfsVar = zzfs.zzc;
        zzfrVarZzc.zzd(zzfsVar);
        zzlzVar.zzb(zzfrVarZzc.zze());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM", zzlzVar.zzg());
        zzlz zzlzVar2 = new zzlz(null);
        zzlzVar2.zza(zzmaVar);
        zzlzVar2.zzc(zzmbVar);
        zzlzVar2.zzd(zzmcVar);
        zzmd zzmdVar2 = zzmd.zzc;
        zzlzVar2.zzf(zzmdVar2);
        zzfr zzfrVarZzc2 = zzfu.zzc();
        zzfrVarZzc2.zza(12);
        zzfrVarZzc2.zzb(16);
        zzfrVarZzc2.zzc(16);
        zzfrVarZzc2.zzd(zzfsVar);
        zzlzVar2.zzb(zzfrVarZzc2.zze());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_RAW", zzlzVar2.zzg());
        zzlz zzlzVar3 = new zzlz(null);
        zzlzVar3.zza(zzmaVar);
        zzlzVar3.zzc(zzmbVar);
        zzmc zzmcVar2 = zzmc.zza;
        zzlzVar3.zzd(zzmcVar2);
        zzlzVar3.zzf(zzmdVar);
        zzfr zzfrVarZzc3 = zzfu.zzc();
        zzfrVarZzc3.zza(12);
        zzfrVarZzc3.zzb(16);
        zzfrVarZzc3.zzc(16);
        zzfrVarZzc3.zzd(zzfsVar);
        zzlzVar3.zzb(zzfrVarZzc3.zze());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM", zzlzVar3.zzg());
        zzlz zzlzVar4 = new zzlz(null);
        zzlzVar4.zza(zzmaVar);
        zzlzVar4.zzc(zzmbVar);
        zzlzVar4.zzd(zzmcVar2);
        zzlzVar4.zzf(zzmdVar2);
        zzfr zzfrVarZzc4 = zzfu.zzc();
        zzfrVarZzc4.zza(12);
        zzfrVarZzc4.zzb(16);
        zzfrVarZzc4.zzc(16);
        zzfrVarZzc4.zzd(zzfsVar);
        zzlzVar4.zzb(zzfrVarZzc4.zze());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM_RAW", zzlzVar4.zzg());
        zzlz zzlzVar5 = new zzlz(null);
        zzlzVar5.zza(zzmaVar);
        zzlzVar5.zzc(zzmbVar);
        zzlzVar5.zzd(zzmcVar2);
        zzlzVar5.zzf(zzmdVar2);
        zzfr zzfrVarZzc5 = zzfu.zzc();
        zzfrVarZzc5.zza(12);
        zzfrVarZzc5.zzb(16);
        zzfrVarZzc5.zzc(16);
        zzfrVarZzc5.zzd(zzfsVar);
        zzlzVar5.zzb(zzfrVarZzc5.zze());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_COMPRESSED_WITHOUT_PREFIX", zzlzVar5.zzg());
        zzlz zzlzVar6 = new zzlz(null);
        zzlzVar6.zza(zzmaVar);
        zzlzVar6.zzc(zzmbVar);
        zzlzVar6.zzd(zzmcVar);
        zzlzVar6.zzf(zzmdVar);
        zzev zzevVarZzf = zzez.zzf();
        zzevVarZzf.zza(16);
        zzevVarZzf.zzc(32);
        zzevVarZzf.zze(16);
        zzevVarZzf.zzd(16);
        zzew zzewVar = zzew.zzc;
        zzevVarZzf.zzb(zzewVar);
        zzex zzexVar = zzex.zzc;
        zzevVarZzf.zzf(zzexVar);
        zzlzVar6.zzb(zzevVarZzf.zzg());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", zzlzVar6.zzg());
        zzlz zzlzVar7 = new zzlz(null);
        zzlzVar7.zza(zzmaVar);
        zzlzVar7.zzc(zzmbVar);
        zzlzVar7.zzd(zzmcVar);
        zzlzVar7.zzf(zzmdVar2);
        zzev zzevVarZzf2 = zzez.zzf();
        zzevVarZzf2.zza(16);
        zzevVarZzf2.zzc(32);
        zzevVarZzf2.zze(16);
        zzevVarZzf2.zzd(16);
        zzevVarZzf2.zzb(zzewVar);
        zzevVarZzf2.zzf(zzexVar);
        zzlzVar7.zzb(zzevVarZzf2.zzg());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", zzlzVar7.zzg());
        zzlz zzlzVar8 = new zzlz(null);
        zzlzVar8.zza(zzmaVar);
        zzlzVar8.zzc(zzmbVar);
        zzlzVar8.zzd(zzmcVar2);
        zzlzVar8.zzf(zzmdVar);
        zzev zzevVarZzf3 = zzez.zzf();
        zzevVarZzf3.zza(16);
        zzevVarZzf3.zzc(32);
        zzevVarZzf3.zze(16);
        zzevVarZzf3.zzd(16);
        zzevVarZzf3.zzb(zzewVar);
        zzevVarZzf3.zzf(zzexVar);
        zzlzVar8.zzb(zzevVarZzf3.zzg());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", zzlzVar8.zzg());
        zzlz zzlzVar9 = new zzlz(null);
        zzlzVar9.zza(zzmaVar);
        zzlzVar9.zzc(zzmbVar);
        zzlzVar9.zzd(zzmcVar2);
        zzlzVar9.zzf(zzmdVar2);
        zzev zzevVarZzf4 = zzez.zzf();
        zzevVarZzf4.zza(16);
        zzevVarZzf4.zzc(32);
        zzevVarZzf4.zze(16);
        zzevVarZzf4.zzd(16);
        zzevVarZzf4.zzb(zzewVar);
        zzevVarZzf4.zzf(zzexVar);
        zzlzVar9.zzb(zzevVarZzf4.zzg());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", zzlzVar9.zzg());
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzsh.zza().zzc(zzb);
        zzsh.zza().zzc(zzc);
        zzsa.zzb().zzc(zzf, zzmf.class);
        zzrd.zzc().zzd(zzd, true);
        zzrd.zzc().zzd(zze, false);
    }
}
