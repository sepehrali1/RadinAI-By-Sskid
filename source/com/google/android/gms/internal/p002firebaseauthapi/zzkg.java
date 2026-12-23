package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzkg {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzkc
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zzkg.zzb((zzib) zzcaVar);
        }
    }, zzib.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzkd
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzkg.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.XAesGcmKey");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzke
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzkg.zza((zzhw) zzbgVar, zzcnVar);
        }
    }, zzhw.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzkf
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzkg.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.XAesGcmKey");

    public static zzcf zza(zzhw zzhwVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzacb zzacbVarZzb = zzacd.zzb();
        byte[] bArrZzd = zzhwVar.zzf().zzd(zzcnVar);
        zzacbVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        zzach zzachVarZzb = zzacj.zzb();
        zzachVarZzb.zza(zzhwVar.zze().zzb());
        zzacbVarZzb.zzb((zzacj) zzachVarZzb.zzh());
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((zzacd) zzacbVarZzb.zzh()).zzo(), zzcd.zzb, zzf(zzhwVar.zze().zzc()), zzhwVar.zzb());
    }

    public static zzch zzb(zzib zzibVar) throws GeneralSecurityException {
        zzce zzceVarZzf = zzf(zzibVar.zzc());
        zzace zzaceVarZzb = zzacg.zzb();
        zzach zzachVarZzb = zzacj.zzb();
        zzachVarZzb.zza(zzibVar.zzb());
        zzaceVarZzb.zza((zzacj) zzachVarZzb.zzh());
        return zzch.zzb("type.googleapis.com/google.crypto.tink.XAesGcmKey", zzceVarZzf, ((zzacg) zzaceVarZzb.zzh()).zzo());
    }

    public static zzhw zzc(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
        }
        try {
            zzacd zzacdVarZzd = zzacd.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzacdVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (zzacdVarZzd.zzf().zzd() == 32) {
                return zzhw.zzd(zzib.zzd(zzg(zzcfVar.zzb()), zzacdVarZzd.zze().zza()), zzaeb.zzb(zzacdVarZzd.zzf().zzp(), zzcnVar), zzcfVar.zze());
            }
            throw new GeneralSecurityException("Only 32 byte key size is accepted");
        } catch (zzape unused) {
            throw new GeneralSecurityException("Parsing XAesGcmKey failed");
        }
    }

    public static zzib zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            zzacg zzacgVarZzd = zzacg.zzd(zzchVar.zzc(), zzaof.zza());
            if (zzacgVarZzd.zza() == 0) {
                return zzib.zzd(zzg(zzchVar.zza()), zzacgVarZzd.zze().zza());
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
    }

    private static zzce zzf(zzia zziaVar) throws GeneralSecurityException {
        if (Objects.equals(zziaVar, zzia.zza)) {
            return zzce.zzb;
        }
        if (Objects.equals(zziaVar, zzia.zzb)) {
            return zzce.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zziaVar.toString()));
    }

    private static zzia zzg(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzb) {
            return zzia.zza;
        }
        if (zzceVar == zzce.zzd) {
            return zzia.zzb;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }
}
