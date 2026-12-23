package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlr {
    public static final /* synthetic */ int zza = 0;
    private static final zzsu zzb = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzln
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zzlr.zzb((zzlf) zzcaVar);
        }
    }, zzlf.class);
    private static final zzsq zzc = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzlo
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzlr.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesSivKey");
    private static final zzrl zzd = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzlp
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzlr.zza((zzkx) zzbgVar, zzcnVar);
        }
    }, zzkx.class);
    private static final zzrh zze = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzlq
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzlr.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesSivKey");
    private static final Map zzf;

    static {
        HashMap map = new HashMap();
        map.put(zzld.zzc, zzce.zzd);
        map.put(zzld.zza, zzce.zzb);
        map.put(zzld.zzb, zzce.zze);
        zzf = Collections.unmodifiableMap(map);
    }

    public static zzcf zza(zzkx zzkxVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzyj zzyjVarZzb = zzyl.zzb();
        byte[] bArrZzd = zzkxVar.zzf().zzd(zzcnVar);
        zzyjVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.AesSivKey", ((zzyl) zzyjVarZzb.zzh()).zzo(), zzcd.zzb, zzf(zzkxVar.zzd().zzd()), zzkxVar.zzb());
    }

    public static zzch zzb(zzlf zzlfVar) throws GeneralSecurityException {
        zzce zzceVarZzf = zzf(zzlfVar.zzd());
        zzym zzymVarZzc = zzyo.zzc();
        zzymVarZzc.zza(zzlfVar.zzb());
        return zzch.zzb("type.googleapis.com/google.crypto.tink.AesSivKey", zzceVarZzf, ((zzyo) zzymVarZzc.zzh()).zzo());
    }

    public static zzkx zzc(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
        }
        try {
            zzyl zzylVarZzd = zzyl.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzylVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzlc zzlcVarZzc = zzlf.zzc();
            zzlcVarZzc.zza(zzylVarZzd.zze().zzd());
            zzlcVarZzc.zzb(zzg(zzcfVar.zzb()));
            zzlf zzlfVarZzc = zzlcVarZzc.zzc();
            zzkv zzkvVarZzc = zzkx.zzc();
            zzkvVarZzc.zzc(zzlfVarZzc);
            zzkvVarZzc.zzb(zzaeb.zzb(zzylVarZzd.zze().zzp(), zzcnVar));
            zzkvVarZzc.zza(zzcfVar.zze());
            return zzkvVarZzc.zzd();
        } catch (zzape unused) {
            throw new GeneralSecurityException("Parsing AesSivKey failed");
        }
    }

    public static zzlf zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            zzyo zzyoVarZze = zzyo.zze(zzchVar.zzc(), zzaof.zza());
            if (zzyoVarZze.zzb() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzlc zzlcVarZzc = zzlf.zzc();
            zzlcVarZzc.zza(zzyoVarZze.zza());
            zzlcVarZzc.zzb(zzg(zzchVar.zza()));
            return zzlcVarZzc.zzc();
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing AesSivParameters failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zzb);
        zzslVar.zzh(zzc);
        zzslVar.zzg(zzd);
        zzslVar.zzf(zze);
    }

    private static zzce zzf(zzld zzldVar) throws GeneralSecurityException {
        Map map = zzf;
        if (map.containsKey(zzldVar)) {
            return (zzce) map.get(zzldVar);
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(String.valueOf(zzldVar))));
    }

    private static zzld zzg(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzd) {
            return zzld.zzc;
        }
        if (zzceVar == zzce.zzb) {
            return zzld.zza;
        }
        if (zzceVar == zzce.zze || zzceVar == zzce.zzc) {
            return zzld.zzb;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }
}
