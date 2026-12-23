package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzis {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzio
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zzis.zzb((zzfj) zzcaVar);
        }
    }, zzfj.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzip
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzis.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesEaxKey");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zziq
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzis.zza((zzfc) zzbgVar, zzcnVar);
        }
    }, zzfc.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzir
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzis.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesEaxKey");

    public static zzcf zza(zzfc zzfcVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzxo zzxoVarZzb = zzxq.zzb();
        zzxoVarZzb.zzb(zzh(zzfcVar.zze()));
        byte[] bArrZzd = zzfcVar.zzf().zzd(zzcnVar);
        zzxoVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.AesEaxKey", ((zzxq) zzxoVarZzb.zzh()).zzo(), zzcd.zzb, zzf(zzfcVar.zze().zze()), zzfcVar.zzb());
    }

    public static zzch zzb(zzfj zzfjVar) throws GeneralSecurityException {
        zzce zzceVarZzf = zzf(zzfjVar.zze());
        zzxr zzxrVarZzb = zzxt.zzb();
        zzxrVarZzb.zzb(zzh(zzfjVar));
        zzxrVarZzb.zza(zzfjVar.zzc());
        return zzch.zzb("type.googleapis.com/google.crypto.tink.AesEaxKey", zzceVarZzf, ((zzxt) zzxrVarZzb.zzh()).zzo());
    }

    public static zzfc zzc(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
        }
        try {
            zzxq zzxqVarZzd = zzxq.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzxqVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzfg zzfgVarZzd = zzfj.zzd();
            zzfgVarZzd.zzb(zzxqVarZzd.zzf().zzd());
            zzfgVarZzd.zza(zzxqVarZzd.zze().zza());
            zzfgVarZzd.zzc(16);
            zzfgVarZzd.zzd(zzg(zzcfVar.zzb()));
            zzfj zzfjVarZze = zzfgVarZzd.zze();
            zzfa zzfaVarZzd = zzfc.zzd();
            zzfaVarZzd.zzc(zzfjVarZze);
            zzfaVarZzd.zzb(zzaeb.zzb(zzxqVarZzd.zzf().zzp(), zzcnVar));
            zzfaVarZzd.zza(zzcfVar.zze());
            return zzfaVarZzd.zzd();
        } catch (zzape unused) {
            throw new GeneralSecurityException("Parsing AesEaxKey failed");
        }
    }

    public static zzfj zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            zzxt zzxtVarZzd = zzxt.zzd(zzchVar.zzc(), zzaof.zza());
            zzfg zzfgVarZzd = zzfj.zzd();
            zzfgVarZzd.zzb(zzxtVarZzd.zza());
            zzfgVarZzd.zza(zzxtVarZzd.zze().zza());
            zzfgVarZzd.zzc(16);
            zzfgVarZzd.zzd(zzg(zzchVar.zza()));
            return zzfgVarZzd.zze();
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
    }

    private static zzce zzf(zzfh zzfhVar) throws GeneralSecurityException {
        if (zzfhVar.equals(zzfh.zza)) {
            return zzce.zzb;
        }
        if (zzfhVar.equals(zzfh.zzb)) {
            return zzce.zze;
        }
        if (zzfhVar.equals(zzfh.zzc)) {
            return zzce.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(String.valueOf(zzfhVar))));
    }

    private static zzfh zzg(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzb) {
            return zzfh.zza;
        }
        if (zzceVar == zzce.zze || zzceVar == zzce.zzc) {
            return zzfh.zzb;
        }
        if (zzceVar == zzce.zzd) {
            return zzfh.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }

    private static zzxw zzh(zzfj zzfjVar) throws GeneralSecurityException {
        zzxu zzxuVarZzb = zzxw.zzb();
        zzxuVarZzb.zza(zzfjVar.zzb());
        return (zzxw) zzxuVarZzb.zzh();
    }
}
