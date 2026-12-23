package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlb {
    private static final zzte zza = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzky
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzlb.zza((zzkx) zzbgVar);
        }
    }, zzkx.class, zzbc.class);
    private static final zzbh zzb;
    private static final zzsb zzc;
    private static final zzrc zzd;

    static {
        int i = zzyl.zza;
        zzb = zzrn.zzg("type.googleapis.com/google.crypto.tink.AesSivKey", zzbc.class, 3, zzaot.zzG(zzyl.class));
        zzc = new zzsb() { // from class: com.google.android.gms.internal.firebase-auth-api.zzkz
        };
        zzd = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzla
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) {
                return zzlb.zzb((zzlf) zzcaVar, num);
            }
        };
    }

    public static /* synthetic */ zzbc zza(zzkx zzkxVar) throws GeneralSecurityException {
        zzd(zzkxVar.zzd());
        return zzacw.zzb(zzkxVar);
    }

    static zzkx zzb(zzlf zzlfVar, @Nullable Integer num) throws GeneralSecurityException {
        zzd(zzlfVar);
        zzkv zzkvVar = new zzkv(null);
        zzkvVar.zzc(zzlfVar);
        zzkvVar.zza(num);
        zzkvVar.zzb(zzaeb.zzc(zzlfVar.zzb()));
        return zzkvVar.zzd();
    }

    public static void zzc(boolean z) throws GeneralSecurityException {
        if (!zzkt.zza(1)) {
            throw new GeneralSecurityException("Registering AES SIV is not supported in FIPS mode");
        }
        int i = zzlr.zza;
        zzlr.zze(zzsl.zze());
        zzsh.zza().zzc(zza);
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        map.put("AES256_SIV", zzlm.zza);
        zzlc zzlcVar = new zzlc(null);
        zzlcVar.zza(64);
        zzlcVar.zzb(zzld.zzc);
        map.put("AES256_SIV_RAW", zzlcVar.zzc());
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzsc.zza().zzb(zzc, zzlf.class);
        zzsa.zzb().zzc(zzd, zzlf.class);
        zzrd.zzc().zzd(zzb, true);
    }

    private static void zzd(zzlf zzlfVar) throws GeneralSecurityException {
        if (zzlfVar.zzb() == 64) {
            return;
        }
        throw new InvalidAlgorithmParameterException("invalid key size: " + zzlfVar.zzb() + ". Valid keys must have 64 bytes.");
    }
}
