package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzig {
    public static final /* synthetic */ int zza = 0;
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzid
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            zzic zzicVar = (zzic) zzbgVar;
            int i = zzig.zza;
            return zzjg.zze() ? zzkh.zzc(zzicVar) : zzady.zzc(zzicVar);
        }
    }, zzic.class, zzax.class);
    private static final zzbh zzc;
    private static final zzsb zzd;
    private static final zzrc zze;

    static {
        int i = zzacm.zza;
        zzc = zzrn.zzg("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zzax.class, 3, zzaot.zzG(zzacm.class));
        zzd = new zzsb() { // from class: com.google.android.gms.internal.firebase-auth-api.zzie
        };
        zze = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzif
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) {
                int i2 = zzig.zza;
                return zzic.zzd(((zzii) zzcaVar).zzb(), zzaeb.zzc(32), num);
            }
        };
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
        }
        zzkm.zze(zzsl.zze());
        zzsh.zza().zzc(zzb);
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        map.put("XCHACHA20_POLY1305", zzii.zzd(zzih.zza));
        map.put("XCHACHA20_POLY1305_RAW", zzii.zzd(zzih.zzc));
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzsa.zzb().zzc(zze, zzii.class);
        zzsc.zza().zzb(zzd, zzii.class);
        zzrd.zzc().zzd(zzc, true);
    }
}
