package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgb {
    public static final /* synthetic */ int zza = 0;
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfy
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzkp.zzc((zzfx) zzbgVar);
        }
    }, zzfx.class, zzax.class);
    private static final zzrc zzc = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfz
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
        public final zzbg zza(zzca zzcaVar, Integer num) {
            zzgf zzgfVar = (zzgf) zzcaVar;
            int i = zzgb.zza;
            zzfv zzfvVar = new zzfv(null);
            zzfvVar.zzc(zzgfVar);
            zzfvVar.zza(num);
            zzfvVar.zzb(zzaeb.zzc(zzgfVar.zzb()));
            return zzfvVar.zzd();
        }
    };
    private static final zzsb zzd = new zzsb() { // from class: com.google.android.gms.internal.firebase-auth-api.zzga
    };
    private static final zzbh zze;

    static {
        int i = zzyf.zza;
        zze = zzrn.zzg("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zzax.class, 3, zzaot.zzG(zzyf.class));
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        zzjf.zze(zzsl.zze());
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        zzgc zzgcVar = new zzgc(null);
        zzgcVar.zza(16);
        zzgd zzgdVar = zzgd.zza;
        zzgcVar.zzb(zzgdVar);
        map.put("AES128_GCM_SIV", zzgcVar.zzc());
        zzgc zzgcVar2 = new zzgc(null);
        zzgcVar2.zza(16);
        zzgd zzgdVar2 = zzgd.zzc;
        zzgcVar2.zzb(zzgdVar2);
        map.put("AES128_GCM_SIV_RAW", zzgcVar2.zzc());
        zzgc zzgcVar3 = new zzgc(null);
        zzgcVar3.zza(32);
        zzgcVar3.zzb(zzgdVar);
        map.put("AES256_GCM_SIV", zzgcVar3.zzc());
        zzgc zzgcVar4 = new zzgc(null);
        zzgcVar4.zza(32);
        zzgcVar4.zzb(zzgdVar2);
        map.put("AES256_GCM_SIV_RAW", zzgcVar4.zzc());
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzsc.zza().zzb(zzd, zzgf.class);
        zzsa.zzb().zzc(zzc, zzgf.class);
        zzsh.zza().zzc(zzb);
        zzrd.zzc().zzd(zze, true);
    }
}
