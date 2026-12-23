package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgs {
    public static final /* synthetic */ int zza = 0;
    private static final zzbh zzb;
    private static final zzrc zzc;
    private static final zzte zzd;

    static {
        int i = zzabt.zza;
        zzb = zzrn.zzg("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zzax.class, 3, zzaot.zzG(zzabt.class));
        zzc = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgq
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) {
                int i2 = zzgs.zza;
                return zzhb.zzd((zzhg) zzcaVar, num);
            }
        };
        zzd = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgr
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) throws GeneralSecurityException {
                zzhb zzhbVar = (zzhb) zzbgVar;
                int i2 = zzgs.zza;
                String strZzd = zzhbVar.zze().zzd();
                zzel zzelVarZzb = zzhbVar.zze().zzb();
                zzax zzaxVarZza = zzbx.zza(strZzd).zza(strZzd);
                int i3 = zzgp.zza;
                try {
                    return zzjv.zzd(new zzgp(zzaax.zze(zzco.zzb(zzelVarZzb, zzcm.zza()), zzaof.zza()), zzaxVarZza), zzhbVar.zzc());
                } catch (zzape e) {
                    throw new GeneralSecurityException(e);
                }
            }
        }, zzhb.class, zzax.class);
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        zzhl.zze(zzsl.zze());
        zzsa.zzb().zzc(zzc, zzhg.class);
        zzsh.zza().zzc(zzd);
        zzrd.zzc().zzd(zzb, true);
    }
}
