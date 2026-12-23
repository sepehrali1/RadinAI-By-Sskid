package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhz {
    private static final zzrc zza = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzhx
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
        public final zzbg zza(zzca zzcaVar, Integer num) {
            return zzhw.zzd((zzib) zzcaVar, zzaeb.zzc(32), num);
        }
    };
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzhy
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzkb.zzc((zzhw) zzbgVar);
        }
    }, zzhw.class, zzax.class);

    public static void zza(boolean z) throws GeneralSecurityException {
        zzkg.zze(zzsl.zze());
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        map.put("XAES_256_GCM_192_BIT_NONCE", zzhv.zzg);
        map.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", zzhv.zzh);
        map.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", zzhv.zzi);
        map.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", zzhv.zzj);
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzsh.zza().zzc(zzb);
        zzsa.zzb().zzc(zza, zzib.class);
    }
}
