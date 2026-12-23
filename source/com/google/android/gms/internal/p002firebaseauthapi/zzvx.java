package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzvx {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzvt
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zzvx.zzb((zzuq) zzcaVar);
        }
    }, zzuq.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzvu
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzvx.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesCmacKey");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzvv
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzvx.zza((zzui) zzbgVar, zzcnVar);
        }
    }, zzui.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzvw
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzvx.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesCmacKey");

    public static zzcf zza(zzui zzuiVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzwq zzwqVarZzb = zzws.zzb();
        zzwqVarZzb.zzb(zzh(zzuiVar.zzd()));
        byte[] bArrZzd = zzuiVar.zzf().zzd(zzcnVar);
        zzwqVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.AesCmacKey", ((zzws) zzwqVarZzb.zzh()).zzo(), zzcd.zzb, zzf(zzuiVar.zzd().zzf()), zzuiVar.zzb());
    }

    public static zzch zzb(zzuq zzuqVar) throws GeneralSecurityException {
        zzce zzceVarZzf = zzf(zzuqVar.zzf());
        zzwt zzwtVarZzb = zzwv.zzb();
        zzwtVarZzb.zzb(zzh(zzuqVar));
        zzwtVarZzb.zza(zzuqVar.zzc());
        return zzch.zzb("type.googleapis.com/google.crypto.tink.AesCmacKey", zzceVarZzf, ((zzwv) zzwtVarZzb.zzh()).zzo());
    }

    public static zzui zzc(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
        }
        try {
            zzws zzwsVarZzd = zzws.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzwsVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzun zzunVarZze = zzuq.zze();
            zzunVarZze.zza(zzwsVarZzd.zzf().zzd());
            zzunVarZze.zzb(zzwsVarZzd.zze().zza());
            zzunVarZze.zzc(zzg(zzcfVar.zzb()));
            zzuq zzuqVarZzd = zzunVarZze.zzd();
            zzug zzugVarZzc = zzui.zzc();
            zzugVarZzc.zzc(zzuqVarZzd);
            zzugVarZzc.zza(zzaeb.zzb(zzwsVarZzd.zzf().zzp(), zzcnVar));
            zzugVarZzc.zzb(zzcfVar.zze());
            return zzugVarZzc.zzd();
        } catch (zzape | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    public static zzuq zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            zzwv zzwvVarZzd = zzwv.zzd(zzchVar.zzc(), zzaof.zza());
            zzun zzunVarZze = zzuq.zze();
            zzunVarZze.zza(zzwvVarZzd.zza());
            zzunVarZze.zzb(zzwvVarZzd.zze().zza());
            zzunVarZze.zzc(zzg(zzchVar.zza()));
            return zzunVarZze.zzd();
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
    }

    private static zzce zzf(zzuo zzuoVar) throws GeneralSecurityException {
        if (zzuoVar.equals(zzuo.zza)) {
            return zzce.zzb;
        }
        if (zzuoVar.equals(zzuo.zzb)) {
            return zzce.zze;
        }
        if (zzuoVar.equals(zzuo.zzd)) {
            return zzce.zzd;
        }
        if (zzuoVar.equals(zzuo.zzc)) {
            return zzce.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(String.valueOf(zzuoVar))));
    }

    private static zzuo zzg(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzb) {
            return zzuo.zza;
        }
        if (zzceVar == zzce.zze) {
            return zzuo.zzb;
        }
        if (zzceVar == zzce.zzc) {
            return zzuo.zzc;
        }
        if (zzceVar == zzce.zzd) {
            return zzuo.zzd;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }

    private static zzwy zzh(zzuq zzuqVar) {
        zzww zzwwVarZzb = zzwy.zzb();
        zzwwVarZzb.zza(zzuqVar.zzb());
        return (zzwy) zzwwVarZzb.zzh();
    }
}
