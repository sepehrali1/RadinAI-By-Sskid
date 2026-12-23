package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhl {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzhh
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            zzhg zzhgVar = (zzhg) zzcaVar;
            return zzch.zzb("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zzhl.zzf(zzhgVar.zzc()), zzhl.zzh(zzhgVar).zzo());
        }
    }, zzhg.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzhi
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzhl.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzhj
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzhl.zza((zzhb) zzbgVar, zzcnVar);
        }
    }, zzhb.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzhk
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzhl.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");

    public static /* synthetic */ zzcf zza(zzhb zzhbVar, zzcn zzcnVar) {
        zzabr zzabrVarZzb = zzabt.zzb();
        zzabrVarZzb.zza(zzh(zzhbVar.zze()));
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((zzabt) zzabrVarZzb.zzh()).zzo(), zzcd.zze, zzf(zzhbVar.zze().zzc()), zzhbVar.zzb());
    }

    public static /* synthetic */ zzhb zzc(zzcf zzcfVar, zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
        }
        try {
            zzabt zzabtVarZzd = zzabt.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzabtVarZzd.zza() != 0) {
                throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got " + String.valueOf(zzabtVarZzd));
            }
            zzabw zzabwVarZze = zzabtVarZzd.zze();
            zzce zzceVarZzb = zzcfVar.zzb();
            zzce zzceVar = zzce.zzb;
            if (zzceVarZzb != zzceVar && zzceVarZzb != (zzceVar = zzce.zzd)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVarZzb))));
            }
            return zzhb.zzd(zzg(zzabwVarZze, zzceVar), zzcfVar.zze());
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e);
        }
    }

    public static /* synthetic */ zzhg zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            return zzg(zzabw.zze(zzchVar.zzc(), zzaof.zza()), zzchVar.zza());
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
    }

    private static zzce zzf(zzhe zzheVar) throws GeneralSecurityException {
        if (zzhe.zza.equals(zzheVar)) {
            return zzce.zzb;
        }
        if (zzhe.zzb.equals(zzheVar)) {
            return zzce.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(String.valueOf(zzheVar))));
    }

    private static zzhg zzg(zzabw zzabwVar, zzce zzceVar) throws GeneralSecurityException {
        zzhd zzhdVar;
        zzhe zzheVar;
        zzaav zzaavVarZza = zzaax.zza();
        zzaavVarZza.zza(zzabwVar.zza().zzg());
        zzaavVarZza.zzb(zzabwVar.zza().zzf());
        zzaavVarZza.zzc(5);
        zzca zzcaVarZza = zzco.zza(((zzaax) zzaavVarZza.zzh()).zzq(), zzcm.zza());
        if (zzcaVarZza instanceof zzfu) {
            zzhdVar = zzhd.zza;
        } else if (zzcaVarZza instanceof zzgl) {
            zzhdVar = zzhd.zzc;
        } else if (zzcaVarZza instanceof zzii) {
            zzhdVar = zzhd.zzb;
        } else if (zzcaVarZza instanceof zzez) {
            zzhdVar = zzhd.zzd;
        } else if (zzcaVarZza instanceof zzfj) {
            zzhdVar = zzhd.zze;
        } else {
            if (!(zzcaVarZza instanceof zzgf)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(zzcaVarZza.toString()));
            }
            zzhdVar = zzhd.zzf;
        }
        zzhc zzhcVar = new zzhc(null);
        if (zzceVar.equals(zzce.zzb)) {
            zzheVar = zzhe.zza;
        } else {
            if (!zzceVar.equals(zzce.zzd)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
            }
            zzheVar = zzhe.zzb;
        }
        zzhcVar.zzd(zzheVar);
        zzhcVar.zzc(zzabwVar.zzf());
        zzhcVar.zza((zzel) zzcaVarZza);
        zzhcVar.zzb(zzhdVar);
        return zzhcVar.zze();
    }

    private static zzabw zzh(zzhg zzhgVar) throws GeneralSecurityException {
        try {
            zzaax zzaaxVarZze = zzaax.zze(zzco.zzb(zzhgVar.zzb(), zzcm.zza()), zzaof.zza());
            zzabu zzabuVarZzb = zzabw.zzb();
            zzabuVarZzb.zzb(zzhgVar.zzd());
            zzabuVarZzb.zza(zzaaxVarZze);
            return (zzabw) zzabuVarZzb.zzh();
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }
}
