package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqk {
    private static final zzra zza;
    private static final zzra zzb;
    private static final zzra zzc;

    static {
        zzqy zzqyVarZza = zzra.zza();
        zzqyVarZza.zza(zzaae.DHKEM_P256_HKDF_SHA256, zzmm.zza);
        zzqyVarZza.zza(zzaae.DHKEM_P384_HKDF_SHA384, zzmm.zzb);
        zzqyVarZza.zza(zzaae.DHKEM_P521_HKDF_SHA512, zzmm.zzc);
        zzqyVarZza.zza(zzaae.DHKEM_X25519_HKDF_SHA256, zzmm.zzf);
        zzqyVarZza.zza(zzaae.X_WING, zzmm.zzg);
        zza = zzqyVarZza.zzb();
        zzqy zzqyVarZza2 = zzra.zza();
        zzqyVarZza2.zza(zzaad.HKDF_SHA256, zzml.zza);
        zzqyVarZza2.zza(zzaad.HKDF_SHA384, zzml.zzb);
        zzqyVarZza2.zza(zzaad.HKDF_SHA512, zzml.zzc);
        zzb = zzqyVarZza2.zzb();
        zzqy zzqyVarZza3 = zzra.zza();
        zzqyVarZza3.zza(zzaac.AES_128_GCM, zzmi.zza);
        zzqyVarZza3.zza(zzaac.AES_256_GCM, zzmi.zzb);
        zzqyVarZza3.zza(zzaac.CHACHA20_POLY1305, zzmi.zzc);
        zzc = zzqyVarZza3.zzb();
    }

    public static zzcf zza(zzmq zzmqVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzaal zzaalVarZzb = zzaan.zzb();
        zzaalVarZzb.zzc(0);
        zzaalVarZzb.zzb(zzj(zzmqVar.zzf()));
        byte[] bArrZzd = zzmqVar.zzg().zzd(zzcnVar);
        zzaalVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.HpkePrivateKey", ((zzaan) zzaalVarZzb.zzh()).zzo(), zzcd.zzc, zzg(zzmqVar.zzd().zzf()), zzmqVar.zzf().zzb());
    }

    public static zzcf zzb(zzmy zzmyVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.HpkePublicKey", zzj(zzmyVar).zzo(), zzcd.zzd, zzg(zzmyVar.zzc().zzf()), zzmyVar.zzb());
    }

    public static zzch zzc(zzmp zzmpVar) throws GeneralSecurityException {
        zzce zzceVarZzg = zzg(zzmpVar.zzf());
        zzaaf zzaafVarZza = zzaah.zza();
        zzaafVarZza.zza(zzi(zzmpVar));
        return zzch.zzb("type.googleapis.com/google.crypto.tink.HpkePrivateKey", zzceVarZzg, ((zzaah) zzaafVarZza.zzh()).zzo());
    }

    public static zzmp zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HpkeProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            return zzh(zzchVar.zza(), zzaah.zzc(zzchVar.zzc(), zzaof.zza()).zzd());
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing HpkeParameters failed: ", e);
        }
    }

    public static zzmq zze(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HpkeProtoSerialization.parsePrivateKey: ".concat(String.valueOf(zzcfVar.zzf())));
        }
        try {
            zzaan zzaanVarZzd = zzaan.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzaanVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzaaq zzaaqVarZze = zzaanVarZzd.zze();
            if (zzaaqVarZze.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzmp zzmpVarZzh = zzh(zzcfVar.zzb(), zzaaqVarZze.zzb());
            return zzmq.zze(zzmy.zzd(zzmpVarZzh, zzk(zzmpVarZzh.zze(), zzaaqVarZze.zzg().zzp()), zzcfVar.zze()), zzaeb.zzb(zzqt.zzb(new BigInteger(1, zzaanVarZzd.zzf().zzp()), zzpp.zzb(zzmpVarZzh.zze())), zzcnVar));
        } catch (zzape unused) {
            throw new GeneralSecurityException("Parsing HpkePrivateKey failed");
        }
    }

    public static zzmy zzf(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.HpkePublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HpkeProtoSerialization.parsePublicKey: ".concat(String.valueOf(zzcfVar.zzf())));
        }
        try {
            zzaaq zzaaqVarZzf = zzaaq.zzf(zzcfVar.zzd(), zzaof.zza());
            if (zzaaqVarZzf.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzmp zzmpVarZzh = zzh(zzcfVar.zzb(), zzaaqVarZzf.zzb());
            return zzmy.zzd(zzmpVarZzh, zzk(zzmpVarZzh.zze(), zzaaqVarZzf.zzg().zzp()), zzcfVar.zze());
        } catch (zzape unused) {
            throw new GeneralSecurityException("Parsing HpkePublicKey failed");
        }
    }

    private static zzce zzg(zzmn zzmnVar) throws GeneralSecurityException {
        if (zzmnVar.equals(zzmn.zzc)) {
            return zzce.zzd;
        }
        if (zzmnVar.equals(zzmn.zza)) {
            return zzce.zzb;
        }
        if (zzmnVar.equals(zzmn.zzb)) {
            return zzce.zze;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(String.valueOf(zzmnVar))));
    }

    private static zzmp zzh(zzce zzceVar, zzaak zzaakVar) throws GeneralSecurityException {
        zzmn zzmnVar;
        zzmk zzmkVarZzc = zzmp.zzc();
        if (zzceVar.equals(zzce.zzd)) {
            zzmnVar = zzmn.zzc;
        } else if (zzceVar.equals(zzce.zzb)) {
            zzmnVar = zzmn.zza;
        } else {
            if (!zzceVar.equals(zzce.zze) && !zzceVar.equals(zzce.zzc)) {
                throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(String.valueOf(zzceVar))));
            }
            zzmnVar = zzmn.zzb;
        }
        zzmkVarZzc.zzd(zzmnVar);
        zzmkVarZzc.zzc((zzmm) zza.zzc(zzaakVar.zzc()));
        zzmkVarZzc.zzb((zzml) zzb.zzc(zzaakVar.zzb()));
        zzmkVarZzc.zza((zzmi) zzc.zzc(zzaakVar.zza()));
        return zzmkVarZzc.zze();
    }

    private static zzaak zzi(zzmp zzmpVar) throws GeneralSecurityException {
        zzaai zzaaiVarZzd = zzaak.zzd();
        zzaaiVarZzd.zzc((zzaae) zza.zzb(zzmpVar.zze()));
        zzaaiVarZzd.zzb((zzaad) zzb.zzb(zzmpVar.zzd()));
        zzaaiVarZzd.zza((zzaac) zzc.zzb(zzmpVar.zzb()));
        return (zzaak) zzaaiVarZzd.zzh();
    }

    private static zzaaq zzj(zzmy zzmyVar) throws GeneralSecurityException {
        zzaao zzaaoVarZzc = zzaaq.zzc();
        zzaaoVarZzc.zzc(0);
        zzaaoVarZzc.zza(zzi(zzmyVar.zzc()));
        byte[] bArrZzc = zzmyVar.zze().zzc();
        zzaaoVarZzc.zzb(zzanp.zzl(bArrZzc, 0, bArrZzc.length));
        return (zzaaq) zzaaoVarZzc.zzh();
    }

    private static zzadz zzk(zzmm zzmmVar, byte[] bArr) throws GeneralSecurityException {
        int i;
        BigInteger bigInteger = new BigInteger(1, bArr);
        byte[] bArr2 = zzpp.zza;
        if (zzmmVar == zzmm.zzf) {
            i = 32;
        } else if (zzmmVar == zzmm.zza) {
            i = 65;
        } else if (zzmmVar == zzmm.zzb) {
            i = 97;
        } else if (zzmmVar == zzmm.zzc) {
            i = 133;
        } else {
            if (zzmmVar != zzmm.zzg) {
                throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
            }
            i = 1216;
        }
        return zzadz.zzb(zzqt.zzb(bigInteger, i));
    }
}
