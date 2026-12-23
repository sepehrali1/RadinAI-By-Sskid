package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzoz {
    public static final /* synthetic */ int zza = 0;
    private static final zzbb zzb;
    private static final zzsu zzc;
    private static final zzsq zzd;
    private static final zzrl zze;
    private static final zzrh zzf;
    private static final zzrl zzg;
    private static final zzrh zzh;
    private static final zzra zzi;
    private static final zzra zzj;
    private static final zzra zzk;

    static {
        zztv zztvVar = new zztv();
        zztvVar.zzf(zzfu.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzov
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zziz.zzb((zzfu) zzcaVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.AesGcmKey", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzow
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zziz.zzd(zzchVar);
            }
        });
        zztvVar.zzf(zzez.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzox
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzin.zzb((zzez) zzcaVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzoy
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzin.zzd(zzchVar);
            }
        });
        zztvVar.zzf(zzii.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzom
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzkm.zzb((zzii) zzcaVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzon
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzkm.zzd(zzchVar);
            }
        });
        zztvVar.zzf(zzlf.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzoo
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzlr.zzb((zzlf) zzcaVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.AesSivKey", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzop
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzlr.zzd(zzchVar);
            }
        });
        zzb = zztvVar.zza();
        zzc = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzol
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
            public final zzch zza(zzca zzcaVar) {
                return zzoz.zzc((zzmf) zzcaVar);
            }
        }, zzmf.class);
        zzd = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzoq
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
            public final zzca zza(zzch zzchVar) {
                return zzoz.zzd(zzchVar);
            }
        }, "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        zze = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzor
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzoz.zzb((zzmh) zzbgVar, zzcnVar);
            }
        }, zzmh.class);
        zzf = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzos
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzoz.zzf(zzcfVar, zzcnVar);
            }
        }, "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
        zzg = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzot
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzoz.zza((zzmg) zzbgVar, zzcnVar);
            }
        }, zzmg.class);
        zzh = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzou
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzoz.zze(zzcfVar, zzcnVar);
            }
        }, "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        zzqy zzqyVarZza = zzra.zza();
        zzqyVarZza.zza(zzzs.SHA1, zzmb.zza);
        zzqyVarZza.zza(zzzs.SHA224, zzmb.zzb);
        zzqyVarZza.zza(zzzs.SHA256, zzmb.zzc);
        zzqyVarZza.zza(zzzs.SHA384, zzmb.zzd);
        zzqyVarZza.zza(zzzs.SHA512, zzmb.zze);
        zzi = zzqyVarZza.zzb();
        zzqy zzqyVarZza2 = zzra.zza();
        zzqyVarZza2.zza(zzzo.NIST_P256, zzma.zza);
        zzqyVarZza2.zza(zzzo.NIST_P384, zzma.zzb);
        zzqyVarZza2.zza(zzzo.NIST_P521, zzma.zzc);
        zzqyVarZza2.zza(zzzo.CURVE25519, zzma.zzd);
        zzj = zzqyVarZza2.zzb();
        zzqy zzqyVarZza3 = zzra.zza();
        zzqyVarZza3.zza(zzyv.UNCOMPRESSED, zzmc.zzb);
        zzqyVarZza3.zza(zzyv.COMPRESSED, zzmc.zza);
        zzqyVarZza3.zza(zzyv.DO_NOT_USE_CRUNCHY_UNCOMPRESSED, zzmc.zzc);
        zzk = zzqyVarZza3.zzb();
    }

    public static zzcf zza(zzmg zzmgVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzzf zzzfVarZzb = zzzh.zzb();
        zzzfVarZzb.zzc(0);
        zzzfVarZzb.zzb(zzl(zzmgVar.zzg()));
        if (zzmgVar.zzd().zzd().equals(zzma.zzd)) {
            byte[] bArrZzd = zzmgVar.zzj().zzd(zzcnVar);
            zzzfVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        } else {
            byte[] bArrZzb = zzqt.zzb(zzmgVar.zzi().zzb(zzcnVar), zzh(zzmgVar.zzd().zzd()));
            zzanp zzanpVar = zzanp.zza;
            zzzfVarZzb.zza(zzanp.zzl(bArrZzb, 0, bArrZzb.length));
        }
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", ((zzzh) zzzfVarZzb.zzh()).zzo(), zzcd.zzc, zzi(zzmgVar.zzd().zzg()), zzmgVar.zzg().zzb());
    }

    public static zzcf zzb(zzmh zzmhVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", zzl(zzmhVar).zzo(), zzcd.zzd, zzi(zzmhVar.zzc().zzg()), zzmhVar.zzb());
    }

    public static zzch zzc(zzmf zzmfVar) throws GeneralSecurityException {
        zzce zzceVarZzi = zzi(zzmfVar.zzg());
        zzyz zzyzVarZza = zzzb.zza();
        zzyzVarZza.zza(zzk(zzmfVar));
        return zzch.zzb("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", zzceVarZzi, ((zzzb) zzyzVarZza.zzh()).zzo());
    }

    public static zzmf zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EciesProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            return zzj(zzchVar.zza(), zzzb.zzc(zzchVar.zzc(), zzaof.zza()).zzd());
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing EciesParameters failed: ", e);
        }
    }

    public static zzmg zze(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EciesProtoSerialization.parsePrivateKey: ".concat(String.valueOf(zzcfVar.zzf())));
        }
        try {
            zzzh zzzhVarZzd = zzzh.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzzhVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzzk zzzkVarZze = zzzhVarZzd.zze();
            if (zzzkVarZze.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzmf zzmfVarZzj = zzj(zzcfVar.zzb(), zzzkVarZze.zzb());
            return zzmfVarZzj.zzd().equals(zzma.zzd) ? zzmg.zze(zzmh.zzd(zzmfVarZzj, zzadz.zzb(zzzkVarZze.zzg().zzp()), zzcfVar.zze()), zzaeb.zzb(zzzhVarZzd.zzf().zzp(), zzcnVar)) : zzmg.zzf(zzmh.zze(zzmfVarZzj, new ECPoint(new BigInteger(1, zzzkVarZze.zzg().zzp()), new BigInteger(1, zzzkVarZze.zzh().zzp())), zzcfVar.zze()), zzaea.zza(new BigInteger(1, zzzhVarZzd.zzf().zzp()), zzcnVar));
        } catch (zzape | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPrivateKey failed");
        }
    }

    public static zzmh zzf(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EciesProtoSerialization.parsePublicKey: ".concat(String.valueOf(zzcfVar.zzf())));
        }
        try {
            zzzk zzzkVarZzf = zzzk.zzf(zzcfVar.zzd(), zzaof.zza());
            if (zzzkVarZzf.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzmf zzmfVarZzj = zzj(zzcfVar.zzb(), zzzkVarZzf.zzb());
            if (!zzmfVarZzj.zzd().equals(zzma.zzd)) {
                return zzmh.zze(zzmfVarZzj, new ECPoint(new BigInteger(1, zzzkVarZzf.zzg().zzp()), new BigInteger(1, zzzkVarZzf.zzh().zzp())), zzcfVar.zze());
            }
            if (zzzkVarZzf.zzh().zzd() == 0) {
                return zzmh.zzd(zzmfVarZzj, zzadz.zzb(zzzkVarZzf.zzg().zzp()), zzcfVar.zze());
            }
            throw new GeneralSecurityException("Y must be empty for X25519 points");
        } catch (zzape | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPublicKey failed");
        }
    }

    public static void zzg(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zzc);
        zzslVar.zzh(zzd);
        zzslVar.zzg(zze);
        zzslVar.zzf(zzf);
        zzslVar.zzg(zzg);
        zzslVar.zzf(zzh);
    }

    private static int zzh(zzma zzmaVar) throws GeneralSecurityException {
        if (zzma.zza.equals(zzmaVar)) {
            return 33;
        }
        if (zzma.zzb.equals(zzmaVar)) {
            return 49;
        }
        if (zzma.zzc.equals(zzmaVar)) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(String.valueOf(String.valueOf(zzmaVar))));
    }

    private static zzce zzi(zzmd zzmdVar) throws GeneralSecurityException {
        if (zzmdVar.equals(zzmd.zzc)) {
            return zzce.zzd;
        }
        if (zzmdVar.equals(zzmd.zza)) {
            return zzce.zzb;
        }
        if (zzmdVar.equals(zzmd.zzb)) {
            return zzce.zze;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(String.valueOf(zzmdVar))));
    }

    private static zzmf zzj(zzce zzceVar, zzze zzzeVar) throws GeneralSecurityException {
        zzmd zzmdVar;
        zzaav zzaavVarZza = zzaax.zza();
        zzaavVarZza.zza(zzzeVar.zzb().zzd().zzg());
        zzaavVarZza.zzc(5);
        zzaavVarZza.zzb(zzzeVar.zzb().zzd().zzf());
        zzaax zzaaxVar = (zzaax) zzaavVarZza.zzh();
        zzlz zzlzVarZzc = zzmf.zzc();
        if (zzceVar.equals(zzce.zzd)) {
            zzmdVar = zzmd.zzc;
        } else if (zzceVar.equals(zzce.zzb)) {
            zzmdVar = zzmd.zza;
        } else {
            if (!zzceVar.equals(zzce.zze) && !zzceVar.equals(zzce.zzc)) {
                throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(String.valueOf(zzceVar))));
            }
            zzmdVar = zzmd.zzb;
        }
        zzlzVarZzc.zzf(zzmdVar);
        zzlzVarZzc.zza((zzma) zzj.zzc(zzzeVar.zzf().zzd()));
        zzlzVarZzc.zzc((zzmb) zzi.zzc(zzzeVar.zzf().zze()));
        zzlzVarZzc.zzb(zzco.zza(zzaaxVar.zzq(), zzb));
        zzlzVarZzc.zze(zzadz.zzb(zzzeVar.zzf().zzf().zzp()));
        if (!zzzeVar.zzf().zzd().equals(zzzo.CURVE25519)) {
            zzlzVarZzc.zzd((zzmc) zzk.zzc(zzzeVar.zza()));
        } else if (!zzzeVar.zza().equals(zzyv.COMPRESSED)) {
            throw new GeneralSecurityException("For CURVE25519 EcPointFormat must be compressed");
        }
        return zzlzVarZzc.zzg();
    }

    private static zzze zzk(zzmf zzmfVar) throws GeneralSecurityException {
        zzzl zzzlVarZza = zzzn.zza();
        zzzlVarZza.zza((zzzo) zzj.zzb(zzmfVar.zzd()));
        zzzlVarZza.zzb((zzzs) zzi.zzb(zzmfVar.zze()));
        if (zzmfVar.zzh() != null && zzmfVar.zzh().zza() > 0) {
            byte[] bArrZzc = zzmfVar.zzh().zzc();
            zzzlVarZza.zzc(zzanp.zzl(bArrZzc, 0, bArrZzc.length));
        }
        zzzn zzznVar = (zzzn) zzzlVarZza.zzh();
        try {
            zzaax zzaaxVarZze = zzaax.zze(zzco.zzb(zzmfVar.zzb(), zzb), zzaof.zza());
            zzyw zzywVarZza = zzyy.zza();
            zzaav zzaavVarZza = zzaax.zza();
            zzaavVarZza.zza(zzaaxVarZze.zzg());
            zzaavVarZza.zzc(3);
            zzaavVarZza.zzb(zzaaxVarZze.zzf());
            zzywVarZza.zza((zzaax) zzaavVarZza.zzh());
            zzyy zzyyVar = (zzyy) zzywVarZza.zzh();
            zzmc zzmcVarZzf = zzmfVar.zzf();
            if (zzmcVarZzf == null) {
                zzmcVarZzf = zzmc.zza;
            }
            zzzc zzzcVarZzc = zzze.zzc();
            zzzcVarZzc.zzc(zzznVar);
            zzzcVarZzc.zza(zzyyVar);
            zzzcVarZzc.zzb((zzyv) zzk.zzb(zzmcVarZzf));
            return (zzze) zzzcVarZzc.zzh();
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing EciesParameters failed: ", e);
        }
    }

    private static zzzk zzl(zzmh zzmhVar) throws GeneralSecurityException {
        if (zzmhVar.zzc().zzd().equals(zzma.zzd)) {
            zzzi zzziVarZzc = zzzk.zzc();
            zzziVarZzc.zzb(0);
            zzziVarZzc.zza(zzk(zzmhVar.zzc()));
            byte[] bArrZzc = zzmhVar.zzg().zzc();
            zzziVarZzc.zzc(zzanp.zzl(bArrZzc, 0, bArrZzc.length));
            zzziVarZzc.zzd(zzanp.zza);
            return (zzzk) zzziVarZzc.zzh();
        }
        int iZzh = zzh(zzmhVar.zzc().zzd());
        ECPoint eCPointZzh = zzmhVar.zzh();
        if (eCPointZzh == null) {
            throw new GeneralSecurityException("NistCurvePoint was null for NIST curve");
        }
        zzzi zzziVarZzc2 = zzzk.zzc();
        zzziVarZzc2.zzb(0);
        zzziVarZzc2.zza(zzk(zzmhVar.zzc()));
        byte[] bArrZzb = zzqt.zzb(eCPointZzh.getAffineX(), iZzh);
        zzanp zzanpVar = zzanp.zza;
        zzziVarZzc2.zzc(zzanp.zzl(bArrZzb, 0, bArrZzb.length));
        byte[] bArrZzb2 = zzqt.zzb(eCPointZzh.getAffineY(), iZzh);
        zzziVarZzc2.zzd(zzanp.zzl(bArrZzb2, 0, bArrZzb2.length));
        return (zzzk) zzziVarZzc2.zzh();
    }
}
