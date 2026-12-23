package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzff {
    public static final /* synthetic */ int zza = 0;
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfd
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzact.zzc((zzfc) zzbgVar);
        }
    }, zzfc.class, zzax.class);
    private static final zzbh zzc;
    private static final zzrc zzd;

    static {
        int i = zzxq.zza;
        zzc = zzrn.zzg("type.googleapis.com/google.crypto.tink.AesEaxKey", zzax.class, 3, zzaot.zzG(zzxq.class));
        zzd = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfe
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
                zzfj zzfjVar = (zzfj) zzcaVar;
                int i2 = zzff.zza;
                if (zzfjVar.zzc() == 24) {
                    throw new GeneralSecurityException("192 bit AES EAX Parameters are not valid");
                }
                zzfa zzfaVar = new zzfa(null);
                zzfaVar.zzc(zzfjVar);
                zzfaVar.zza(num);
                zzfaVar.zzb(zzaeb.zzc(zzfjVar.zzc()));
                return zzfaVar.zzd();
            }
        };
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
        }
        zzis.zze(zzsl.zze());
        zzsh.zza().zzc(zzb);
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        map.put("AES128_EAX", zzhv.zzc);
        zzfg zzfgVar = new zzfg(null);
        zzfgVar.zza(16);
        zzfgVar.zzb(16);
        zzfgVar.zzc(16);
        zzfh zzfhVar = zzfh.zzc;
        zzfgVar.zzd(zzfhVar);
        map.put("AES128_EAX_RAW", zzfgVar.zze());
        map.put("AES256_EAX", zzhv.zzd);
        zzfg zzfgVar2 = new zzfg(null);
        zzfgVar2.zza(16);
        zzfgVar2.zzb(32);
        zzfgVar2.zzc(16);
        zzfgVar2.zzd(zzfhVar);
        map.put("AES256_EAX_RAW", zzfgVar2.zze());
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzsa.zzb().zzc(zzd, zzfj.class);
        zzrd.zzc().zzd(zzc, true);
    }
}
