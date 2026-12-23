package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgj {
    public static final /* synthetic */ int zza = 0;
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgh
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            zzgg zzggVar = (zzgg) zzbgVar;
            int i = zzgj.zza;
            return zzjg.zze() ? zzjg.zzc(zzggVar) : zzacy.zzc(zzggVar);
        }
    }, zzgg.class, zzax.class);
    private static final zzrc zzc = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgi
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
        public final zzbg zza(zzca zzcaVar, Integer num) {
            int i = zzgj.zza;
            return zzgg.zzd(((zzgl) zzcaVar).zzb(), zzaeb.zzc(32), num);
        }
    };
    private static final zzbh zzd;

    static {
        int i = zzyr.zza;
        zzd = zzrn.zzg("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", zzax.class, 3, zzaot.zzG(zzyr.class));
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        zzjl.zze(zzsl.zze());
        zzsh.zza().zzc(zzb);
        zzsa.zzb().zzc(zzc, zzgl.class);
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        map.put("CHACHA20_POLY1305", zzgl.zzc(zzgk.zza));
        map.put("CHACHA20_POLY1305_RAW", zzgl.zzc(zzgk.zzc));
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzrd.zzc().zzd(zzd, true);
    }
}
