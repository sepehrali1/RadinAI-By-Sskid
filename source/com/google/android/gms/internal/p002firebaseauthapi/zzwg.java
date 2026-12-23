package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwg {
    public static final /* synthetic */ int zza = 0;
    private static final zzra zzb;
    private static final zzsu zzc;
    private static final zzsq zzd;
    private static final zzrl zze;
    private static final zzrh zzf;

    static {
        zzqy zzqyVarZza = zzra.zza();
        zzqyVarZza.zza(zzzs.SHA1, zzvc.zza);
        zzqyVarZza.zza(zzzs.SHA224, zzvc.zzb);
        zzqyVarZza.zza(zzzs.SHA256, zzvc.zzc);
        zzqyVarZza.zza(zzzs.SHA384, zzvc.zzd);
        zzqyVarZza.zza(zzzs.SHA512, zzvc.zze);
        zzb = zzqyVarZza.zzb();
        zzc = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzwc
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
            public final zzch zza(zzca zzcaVar) {
                return zzwg.zzb((zzvf) zzcaVar);
            }
        }, zzvf.class);
        zzd = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzwd
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
            public final zzca zza(zzch zzchVar) {
                return zzwg.zzd(zzchVar);
            }
        }, "type.googleapis.com/google.crypto.tink.HmacKey");
        zze = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzwe
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzwg.zza((zzuv) zzbgVar, zzcnVar);
            }
        }, zzuv.class);
        zzf = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzwf
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzwg.zzc(zzcfVar, zzcnVar);
            }
        }, "type.googleapis.com/google.crypto.tink.HmacKey");
    }

    public static zzcf zza(zzuv zzuvVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzzt zzztVarZzb = zzzv.zzb();
        zzztVarZzb.zzb(zzh(zzuvVar.zzd()));
        byte[] bArrZzd = zzuvVar.zzf().zzd(zzcnVar);
        zzztVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.HmacKey", ((zzzv) zzztVarZzb.zzh()).zzo(), zzcd.zzb, zzf(zzuvVar.zzd().zzg()), zzuvVar.zzb());
    }

    public static zzch zzb(zzvf zzvfVar) throws GeneralSecurityException {
        zzce zzceVarZzf = zzf(zzvfVar.zzg());
        zzzw zzzwVarZzc = zzzy.zzc();
        zzzwVarZzc.zzb(zzh(zzvfVar));
        zzzwVarZzc.zza(zzvfVar.zzc());
        return zzch.zzb("type.googleapis.com/google.crypto.tink.HmacKey", zzceVarZzf, ((zzzy) zzzwVarZzc.zzh()).zzo());
    }

    public static zzuv zzc(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            zzzv zzzvVarZze = zzzv.zze(zzcfVar.zzd(), zzaof.zza());
            if (zzzvVarZze.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzvb zzvbVarZze = zzvf.zze();
            zzvbVarZze.zzb(zzzvVarZze.zzg().zzd());
            zzvbVarZze.zzc(zzzvVarZze.zzf().zza());
            zzvbVarZze.zza((zzvc) zzb.zzc(zzzvVarZze.zzf().zzb()));
            zzvbVarZze.zzd(zzg(zzcfVar.zzb()));
            zzvf zzvfVarZze = zzvbVarZze.zze();
            zzut zzutVarZzc = zzuv.zzc();
            zzutVarZzc.zzc(zzvfVarZze);
            zzutVarZzc.zzb(zzaeb.zzb(zzzvVarZze.zzg().zzp(), zzcnVar));
            zzutVarZzc.zza(zzcfVar.zze());
            return zzutVarZzc.zzd();
        } catch (zzape | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    public static zzvf zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            zzzy zzzyVarZzf = zzzy.zzf(zzchVar.zzc(), zzaof.zza());
            if (zzzyVarZzf.zzb() != 0) {
                throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + zzzyVarZzf.zzb());
            }
            zzvb zzvbVarZze = zzvf.zze();
            zzvbVarZze.zzb(zzzyVarZzf.zza());
            zzvbVarZze.zzc(zzzyVarZzf.zzg().zza());
            zzvbVarZze.zza((zzvc) zzb.zzc(zzzyVarZzf.zzg().zzb()));
            zzvbVarZze.zzd(zzg(zzchVar.zza()));
            return zzvbVarZze.zze();
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing HmacParameters failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zzc);
        zzslVar.zzh(zzd);
        zzslVar.zzg(zze);
        zzslVar.zzf(zzf);
    }

    private static zzce zzf(zzvd zzvdVar) throws GeneralSecurityException {
        if (zzvdVar == zzvd.zzd) {
            return zzce.zzd;
        }
        if (zzvdVar == zzvd.zza) {
            return zzce.zzb;
        }
        if (zzvdVar == zzvd.zzc) {
            return zzce.zzc;
        }
        if (zzvdVar == zzvd.zzb) {
            return zzce.zze;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(String.valueOf(zzvdVar))));
    }

    private static zzvd zzg(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzd) {
            return zzvd.zzd;
        }
        if (zzceVar == zzce.zzb) {
            return zzvd.zza;
        }
        if (zzceVar == zzce.zzc) {
            return zzvd.zzc;
        }
        if (zzceVar == zzce.zze) {
            return zzvd.zzb;
        }
        throw new GeneralSecurityException("unknown OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }

    private static zzaab zzh(zzvf zzvfVar) throws GeneralSecurityException {
        zzzz zzzzVarZzc = zzaab.zzc();
        zzzzVarZzc.zzb(zzvfVar.zzb());
        zzzzVarZzc.zza((zzzs) zzb.zzb(zzvfVar.zzf()));
        return (zzaab) zzzzVarZzc.zzh();
    }
}
