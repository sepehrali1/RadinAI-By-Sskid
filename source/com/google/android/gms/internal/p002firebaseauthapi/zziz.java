package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zziz {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zziv
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zziz.zzb((zzfu) zzcaVar);
        }
    }, zzfu.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zziw
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zziz.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesGcmKey");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzix
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zziz.zza((zzfm) zzbgVar, zzcnVar);
        }
    }, zzfm.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zziy
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zziz.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesGcmKey");

    public static zzcf zza(zzfm zzfmVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzxx zzxxVarZzb = zzxz.zzb();
        byte[] bArrZzd = zzfmVar.zzf().zzd(zzcnVar);
        zzxxVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.AesGcmKey", ((zzxz) zzxxVarZzb.zzh()).zzo(), zzcd.zzb, zzf(zzfmVar.zze().zzd()), zzfmVar.zzb());
    }

    public static zzch zzb(zzfu zzfuVar) throws GeneralSecurityException {
        zzce zzceVarZzf = zzf(zzfuVar.zzd());
        zzya zzyaVarZzc = zzyc.zzc();
        zzyaVarZzc.zza(zzfuVar.zzb());
        return zzch.zzb("type.googleapis.com/google.crypto.tink.AesGcmKey", zzceVarZzf, ((zzyc) zzyaVarZzc.zzh()).zzo());
    }

    public static zzfm zzc(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
        }
        try {
            zzxz zzxzVarZzd = zzxz.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzxzVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzfr zzfrVarZzc = zzfu.zzc();
            zzfrVarZzc.zzb(zzxzVarZzd.zze().zzd());
            zzfrVarZzc.zza(12);
            zzfrVarZzc.zzc(16);
            zzfrVarZzc.zzd(zzg(zzcfVar.zzb()));
            zzfu zzfuVarZze = zzfrVarZzc.zze();
            zzfk zzfkVarZzd = zzfm.zzd();
            zzfkVarZzd.zzc(zzfuVarZze);
            zzfkVarZzd.zzb(zzaeb.zzb(zzxzVarZzd.zze().zzp(), zzcnVar));
            zzfkVarZzd.zza(zzcfVar.zze());
            return zzfkVarZzd.zzd();
        } catch (zzape unused) {
            throw new GeneralSecurityException("Parsing AesGcmKey failed");
        }
    }

    public static zzfu zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            zzyc zzycVarZze = zzyc.zze(zzchVar.zzc(), zzaof.zza());
            if (zzycVarZze.zzb() != 0) {
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            }
            zzfr zzfrVarZzc = zzfu.zzc();
            zzfrVarZzc.zzb(zzycVarZze.zza());
            zzfrVarZzc.zza(12);
            zzfrVarZzc.zzc(16);
            zzfrVarZzc.zzd(zzg(zzchVar.zza()));
            return zzfrVarZzc.zze();
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
    }

    private static zzce zzf(zzfs zzfsVar) throws GeneralSecurityException {
        if (zzfsVar.equals(zzfs.zza)) {
            return zzce.zzb;
        }
        if (zzfsVar.equals(zzfs.zzb)) {
            return zzce.zze;
        }
        if (zzfsVar.equals(zzfs.zzc)) {
            return zzce.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(String.valueOf(zzfsVar))));
    }

    private static zzfs zzg(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzb) {
            return zzfs.zza;
        }
        if (zzceVar == zzce.zze || zzceVar == zzce.zzc) {
            return zzfs.zzb;
        }
        if (zzceVar == zzce.zzd) {
            return zzfs.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }
}
