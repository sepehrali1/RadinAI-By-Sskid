package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgo {
    public static final /* synthetic */ int zza = 0;
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgm
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            zzgt zzgtVar = (zzgt) zzbgVar;
            int i = zzgo.zza;
            return zzjv.zzd(zzbx.zza(zzgtVar.zze().zzd()).zza(zzgtVar.zze().zzd()), zzgtVar.zzc());
        }
    }, zzgt.class, zzax.class);
    private static final zzbh zzc;
    private static final zzrc zzd;

    static {
        int i = zzabn.zza;
        zzc = zzrn.zzg("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzax.class, 6, zzaot.zzG(zzabn.class));
        zzd = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgn
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) {
                int i2 = zzgo.zza;
                return zzgt.zzd((zzgv) zzcaVar, num);
            }
        };
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
        }
        zzha.zze(zzsl.zze());
        zzsh.zza().zzc(zzb);
        zzsa.zzb().zzc(zzd, zzgv.class);
        zzrd.zzc().zzd(zzc, true);
    }
}
