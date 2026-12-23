package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzin {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzij
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zzin.zzb((zzez) zzcaVar);
        }
    }, zzez.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzik
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzin.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzil
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzin.zza((zzeq) zzbgVar, zzcnVar);
        }
    }, zzeq.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzim
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzin.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");

    public static zzcf zza(zzeq zzeqVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzwz zzwzVarZzb = zzxb.zzb();
        zzxf zzxfVarZzb = zzxh.zzb();
        zzxl zzxlVarZzb = zzxn.zzb();
        zzxlVarZzb.zza(zzeqVar.zze().zzd());
        zzxfVarZzb.zzb((zzxn) zzxlVarZzb.zzh());
        byte[] bArrZzd = zzeqVar.zzf().zzd(zzcnVar);
        zzxfVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        zzwzVarZzb.zza((zzxh) zzxfVarZzb.zzh());
        zzzt zzztVarZzb = zzzv.zzb();
        zzztVarZzb.zzb(zzi(zzeqVar.zze()));
        byte[] bArrZzd2 = zzeqVar.zzg().zzd(zzcnVar);
        zzztVarZzb.zza(zzanp.zzl(bArrZzd2, 0, bArrZzd2.length));
        zzwzVarZzb.zzb((zzzv) zzztVarZzb.zzh());
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((zzxb) zzwzVarZzb.zzh()).zzo(), zzcd.zzb, zzf(zzeqVar.zze().zzh()), zzeqVar.zzb());
    }

    public static zzch zzb(zzez zzezVar) throws GeneralSecurityException {
        zzce zzceVarZzf = zzf(zzezVar.zzh());
        zzxc zzxcVarZza = zzxe.zza();
        zzxi zzxiVarZzb = zzxk.zzb();
        zzxl zzxlVarZzb = zzxn.zzb();
        zzxlVarZzb.zza(zzezVar.zzd());
        zzxiVarZzb.zzb((zzxn) zzxlVarZzb.zzh());
        zzxiVarZzb.zza(zzezVar.zzb());
        zzxcVarZza.zza((zzxk) zzxiVarZzb.zzh());
        zzzw zzzwVarZzc = zzzy.zzc();
        zzzwVarZzc.zzb(zzi(zzezVar));
        zzzwVarZzc.zza(zzezVar.zzc());
        zzxcVarZza.zzb((zzzy) zzzwVarZzc.zzh());
        return zzch.zzb("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", zzceVarZzf, ((zzxe) zzxcVarZza.zzh()).zzo());
    }

    public static zzeq zzc(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
        }
        try {
            zzxb zzxbVarZzd = zzxb.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzxbVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (zzxbVarZzd.zze().zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (zzxbVarZzd.zzf().zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            zzev zzevVarZzf = zzez.zzf();
            zzevVarZzf.zza(zzxbVarZzd.zze().zzf().zzd());
            zzevVarZzf.zzc(zzxbVarZzd.zzf().zzg().zzd());
            zzevVarZzf.zzd(zzxbVarZzd.zze().zze().zza());
            zzevVarZzf.zze(zzxbVarZzd.zzf().zzf().zza());
            zzevVarZzf.zzb(zzg(zzxbVarZzd.zzf().zzf().zzb()));
            zzevVarZzf.zzf(zzh(zzcfVar.zzb()));
            zzez zzezVarZzg = zzevVarZzf.zzg();
            zzeo zzeoVarZzd = zzeq.zzd();
            zzeoVarZzd.zzd(zzezVarZzg);
            zzeoVarZzd.zza(zzaeb.zzb(zzxbVarZzd.zze().zzf().zzp(), zzcnVar));
            zzeoVarZzd.zzb(zzaeb.zzb(zzxbVarZzd.zzf().zzg().zzp(), zzcnVar));
            zzeoVarZzd.zzc(zzcfVar.zze());
            return zzeoVarZzd.zze();
        } catch (zzape unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
        }
    }

    public static zzez zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            zzxe zzxeVarZzc = zzxe.zzc(zzchVar.zzc(), zzaof.zza());
            if (zzxeVarZzc.zze().zzb() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzev zzevVarZzf = zzez.zzf();
            zzevVarZzf.zza(zzxeVarZzc.zzd().zza());
            zzevVarZzf.zzc(zzxeVarZzc.zze().zza());
            zzevVarZzf.zzd(zzxeVarZzc.zzd().zze().zza());
            zzevVarZzf.zze(zzxeVarZzc.zze().zzg().zza());
            zzevVarZzf.zzb(zzg(zzxeVarZzc.zze().zzg().zzb()));
            zzevVarZzf.zzf(zzh(zzchVar.zza()));
            return zzevVarZzf.zzg();
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
    }

    private static zzce zzf(zzex zzexVar) throws GeneralSecurityException {
        if (zzexVar.equals(zzex.zza)) {
            return zzce.zzb;
        }
        if (zzexVar.equals(zzex.zzb)) {
            return zzce.zze;
        }
        if (zzexVar.equals(zzex.zzc)) {
            return zzce.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(String.valueOf(zzexVar))));
    }

    private static zzew zzg(zzzs zzzsVar) throws GeneralSecurityException {
        int iOrdinal = zzzsVar.ordinal();
        if (iOrdinal == 1) {
            return zzew.zza;
        }
        if (iOrdinal == 2) {
            return zzew.zzd;
        }
        if (iOrdinal == 3) {
            return zzew.zzc;
        }
        if (iOrdinal == 4) {
            return zzew.zze;
        }
        if (iOrdinal == 5) {
            return zzew.zzb;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + zzzsVar.zza());
    }

    private static zzex zzh(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzb) {
            return zzex.zza;
        }
        if (zzceVar == zzce.zze || zzceVar == zzce.zzc) {
            return zzex.zzb;
        }
        if (zzceVar == zzce.zzd) {
            return zzex.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }

    private static zzaab zzi(zzez zzezVar) throws GeneralSecurityException {
        zzzs zzzsVar;
        zzzz zzzzVarZzc = zzaab.zzc();
        zzzzVarZzc.zzb(zzezVar.zze());
        zzew zzewVarZzg = zzezVar.zzg();
        if (zzewVarZzg.equals(zzew.zza)) {
            zzzsVar = zzzs.SHA1;
        } else if (zzewVarZzg.equals(zzew.zzb)) {
            zzzsVar = zzzs.SHA224;
        } else if (zzewVarZzg.equals(zzew.zzc)) {
            zzzsVar = zzzs.SHA256;
        } else if (zzewVarZzg.equals(zzew.zzd)) {
            zzzsVar = zzzs.SHA384;
        } else {
            if (!zzewVarZzg.equals(zzew.zze)) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(String.valueOf(zzewVarZzg))));
            }
            zzzsVar = zzzs.SHA512;
        }
        zzzzVarZzc.zza(zzzsVar);
        return (zzaab) zzzzVarZzc.zzh();
    }
}
