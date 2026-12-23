package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeu {
    public static final /* synthetic */ int zza = 0;
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzer
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzadf.zzc((zzeq) zzbgVar);
        }
    }, zzeq.class, zzax.class);
    private static final zzbh zzc;
    private static final zzsb zzd;
    private static final zzrc zze;
    private static final int zzf;

    static {
        int i = zzxb.zza;
        zzc = zzrn.zzg("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", zzax.class, 3, zzaot.zzG(zzxb.class));
        zzd = new zzsb() { // from class: com.google.android.gms.internal.firebase-auth-api.zzes
        };
        zze = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzet
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
                zzez zzezVar = (zzez) zzcaVar;
                int i2 = zzeu.zza;
                if (zzezVar.zzb() != 16 && zzezVar.zzb() != 32) {
                    throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
                }
                zzeo zzeoVar = new zzeo(null);
                zzeoVar.zzd(zzezVar);
                zzeoVar.zzc(num);
                zzeoVar.zza(zzaeb.zzc(zzezVar.zzb()));
                zzeoVar.zzb(zzaeb.zzc(zzezVar.zzc()));
                return zzeoVar.zze();
            }
        };
        zzf = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i = zzf;
        if (!zzkt.zza(i)) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        zzin.zze(zzsl.zze());
        zzsh.zza().zzc(zzb);
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", zzhv.zze);
        zzev zzevVar = new zzev(null);
        zzevVar.zza(16);
        zzevVar.zzc(32);
        zzevVar.zze(16);
        zzevVar.zzd(16);
        zzew zzewVar = zzew.zzc;
        zzevVar.zzb(zzewVar);
        zzex zzexVar = zzex.zzc;
        zzevVar.zzf(zzexVar);
        map.put("AES128_CTR_HMAC_SHA256_RAW", zzevVar.zzg());
        map.put("AES256_CTR_HMAC_SHA256", zzhv.zzf);
        zzev zzevVar2 = new zzev(null);
        zzevVar2.zza(32);
        zzevVar2.zzc(32);
        zzevVar2.zze(32);
        zzevVar2.zzd(16);
        zzevVar2.zzb(zzewVar);
        zzevVar2.zzf(zzexVar);
        map.put("AES256_CTR_HMAC_SHA256_RAW", zzevVar2.zzg());
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzsc.zza().zzb(zzd, zzez.class);
        zzsa.zzb().zzc(zze, zzez.class);
        zzrd.zzc().zzf(zzc, i, true);
    }
}
