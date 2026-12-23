package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfq {
    public static final /* synthetic */ int zza = 0;
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfn
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzacu.zzc((zzfm) zzbgVar);
        }
    }, zzfm.class, zzax.class);
    private static final zzbh zzc;
    private static final zzsb zzd;
    private static final zzrc zze;
    private static final int zzf;

    static {
        int i = zzxz.zza;
        zzc = zzrn.zzg("type.googleapis.com/google.crypto.tink.AesGcmKey", zzax.class, 3, zzaot.zzG(zzxz.class));
        zzd = new zzsb() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfo
        };
        zze = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfp
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
                zzfu zzfuVar = (zzfu) zzcaVar;
                int i2 = zzfq.zza;
                if (zzfuVar.zzb() == 24) {
                    throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
                }
                zzfk zzfkVar = new zzfk(null);
                zzfkVar.zzc(zzfuVar);
                zzfkVar.zza(num);
                zzfkVar.zzb(zzaeb.zzc(zzfuVar.zzb()));
                return zzfkVar.zzd();
            }
        };
        zzf = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i = zzf;
        if (!zzkt.zza(i)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        zziz.zze(zzsl.zze());
        zzsh.zza().zzc(zzb);
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        map.put("AES128_GCM", zzhv.zza);
        zzfr zzfrVar = new zzfr(null);
        zzfrVar.zza(12);
        zzfrVar.zzb(16);
        zzfrVar.zzc(16);
        zzfs zzfsVar = zzfs.zzc;
        zzfrVar.zzd(zzfsVar);
        map.put("AES128_GCM_RAW", zzfrVar.zze());
        map.put("AES256_GCM", zzhv.zzb);
        zzfr zzfrVar2 = new zzfr(null);
        zzfrVar2.zza(12);
        zzfrVar2.zzb(32);
        zzfrVar2.zzc(16);
        zzfrVar2.zzd(zzfsVar);
        map.put("AES256_GCM_RAW", zzfrVar2.zze());
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzsc.zza().zzb(zzd, zzfu.class);
        zzsa.zzb().zzc(zze, zzfu.class);
        zzrd.zzc().zzf(zzc, i, true);
    }
}
