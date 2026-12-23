package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzjf {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzjb
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zzjf.zzb((zzgf) zzcaVar);
        }
    }, zzgf.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzjc
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzjf.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesGcmSivKey");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzjd
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzjf.zza((zzfx) zzbgVar, zzcnVar);
        }
    }, zzfx.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzje
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzjf.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesGcmSivKey");

    public static zzcf zza(zzfx zzfxVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzyd zzydVarZzb = zzyf.zzb();
        byte[] bArrZzd = zzfxVar.zzf().zzd(zzcnVar);
        zzydVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((zzyf) zzydVarZzb.zzh()).zzo(), zzcd.zzb, zzf(zzfxVar.zze().zzd()), zzfxVar.zzb());
    }

    public static zzch zzb(zzgf zzgfVar) throws GeneralSecurityException {
        zzce zzceVarZzf = zzf(zzgfVar.zzd());
        zzyg zzygVarZzc = zzyi.zzc();
        zzygVarZzc.zza(zzgfVar.zzb());
        return zzch.zzb("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zzceVarZzf, ((zzyi) zzygVarZzc.zzh()).zzo());
    }

    public static zzfx zzc(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
        }
        try {
            zzyf zzyfVarZzd = zzyf.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzyfVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzgc zzgcVarZzc = zzgf.zzc();
            zzgcVarZzc.zza(zzyfVarZzd.zze().zzd());
            zzgcVarZzc.zzb(zzg(zzcfVar.zzb()));
            zzgf zzgfVarZzc = zzgcVarZzc.zzc();
            zzfv zzfvVarZzd = zzfx.zzd();
            zzfvVarZzd.zzc(zzgfVarZzc);
            zzfvVarZzd.zzb(zzaeb.zzb(zzyfVarZzd.zze().zzp(), zzcnVar));
            zzfvVarZzd.zza(zzcfVar.zze());
            return zzfvVarZzd.zzd();
        } catch (zzape unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    public static zzgf zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            zzyi zzyiVarZze = zzyi.zze(zzchVar.zzc(), zzaof.zza());
            if (zzyiVarZze.zzb() != 0) {
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            }
            zzgc zzgcVarZzc = zzgf.zzc();
            zzgcVarZzc.zza(zzyiVarZze.zza());
            zzgcVarZzc.zzb(zzg(zzchVar.zza()));
            return zzgcVarZzc.zzc();
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
    }

    private static zzce zzf(zzgd zzgdVar) throws GeneralSecurityException {
        if (zzgdVar.equals(zzgd.zza)) {
            return zzce.zzb;
        }
        if (zzgdVar.equals(zzgd.zzb)) {
            return zzce.zze;
        }
        if (zzgdVar.equals(zzgd.zzc)) {
            return zzce.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(String.valueOf(zzgdVar))));
    }

    private static zzgd zzg(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzb) {
            return zzgd.zza;
        }
        if (zzceVar == zzce.zze || zzceVar == zzce.zzc) {
            return zzgd.zzb;
        }
        if (zzceVar == zzce.zzd) {
            return zzgd.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }
}
