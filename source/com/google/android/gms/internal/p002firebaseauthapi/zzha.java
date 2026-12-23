package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzha {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgw
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zzha.zzb((zzgv) zzcaVar);
        }
    }, zzgv.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgx
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzha.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.KmsAeadKey");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgy
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzha.zza((zzgt) zzbgVar, zzcnVar);
        }
    }, zzgt.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgz
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzha.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.KmsAeadKey");

    public static /* synthetic */ zzcf zza(zzgt zzgtVar, zzcn zzcnVar) {
        zzabl zzablVarZzb = zzabn.zzb();
        zzabo zzaboVarZza = zzabq.zza();
        zzaboVarZza.zza(zzgtVar.zze().zzd());
        zzablVarZzb.zza((zzabq) zzaboVarZza.zzh());
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((zzabn) zzablVarZzb.zzh()).zzo(), zzcd.zze, zzf(zzgtVar.zze().zzb()), zzgtVar.zzb());
    }

    public static /* synthetic */ zzch zzb(zzgv zzgvVar) throws GeneralSecurityException {
        zzce zzceVarZzf = zzf(zzgvVar.zzb());
        zzabo zzaboVarZza = zzabq.zza();
        zzaboVarZza.zza(zzgvVar.zzd());
        return zzch.zzb("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzceVarZzf, ((zzabq) zzaboVarZza.zzh()).zzo());
    }

    public static /* synthetic */ zzgt zzc(zzcf zzcfVar, zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
        }
        try {
            zzabn zzabnVarZzd = zzabn.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzabnVarZzd.zza() == 0) {
                return zzgt.zzd(zzgv.zzc(zzabnVarZzd.zze().zze(), zzg(zzcfVar.zzb())), zzcfVar.zze());
            }
            throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got " + String.valueOf(zzabnVarZzd));
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
        }
    }

    public static /* synthetic */ zzgv zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            return zzgv.zzc(zzabq.zzd(zzchVar.zzc(), zzaof.zza()).zze(), zzg(zzchVar.zza()));
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
    }

    private static zzce zzf(zzgu zzguVar) throws GeneralSecurityException {
        if (zzguVar.equals(zzgu.zza)) {
            return zzce.zzb;
        }
        if (zzguVar.equals(zzgu.zzb)) {
            return zzce.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzguVar.toString()));
    }

    private static zzgu zzg(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzb) {
            return zzgu.zza;
        }
        if (zzceVar == zzce.zzd) {
            return zzgu.zzb;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }
}
