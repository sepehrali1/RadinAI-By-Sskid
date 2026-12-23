package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzjl {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzjh
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zzjl.zzb((zzgl) zzcaVar);
        }
    }, zzgl.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzji
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzjl.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzjj
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzjl.zza((zzgg) zzbgVar, zzcnVar);
        }
    }, zzgg.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzjk
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzjl.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");

    public static zzcf zza(zzgg zzggVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzyp zzypVarZzb = zzyr.zzb();
        byte[] bArrZzd = zzggVar.zzf().zzd(zzcnVar);
        zzypVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((zzyr) zzypVarZzb.zzh()).zzo(), zzcd.zzb, zzf(zzggVar.zze().zzb()), zzggVar.zzb());
    }

    public static zzch zzb(zzgl zzglVar) throws GeneralSecurityException {
        return zzch.zzb("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", zzf(zzglVar.zzb()), zzyu.zzb().zzo());
    }

    public static zzgg zzc(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
        }
        try {
            zzyr zzyrVarZzd = zzyr.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzyrVarZzd.zza() == 0) {
                return zzgg.zzd(zzg(zzcfVar.zzb()), zzaeb.zzb(zzyrVarZzd.zze().zzp(), zzcnVar), zzcfVar.zze());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzape unused) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
        }
    }

    public static zzgl zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            zzyu.zzc(zzchVar.zzc(), zzaof.zza());
            return zzgl.zzc(zzg(zzchVar.zza()));
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
    }

    private static zzce zzf(zzgk zzgkVar) throws GeneralSecurityException {
        if (zzgkVar.equals(zzgk.zza)) {
            return zzce.zzb;
        }
        if (zzgkVar.equals(zzgk.zzb)) {
            return zzce.zze;
        }
        if (zzgkVar.equals(zzgk.zzc)) {
            return zzce.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzgkVar.toString()));
    }

    private static zzgk zzg(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzb) {
            return zzgk.zza;
        }
        if (zzceVar == zzce.zze || zzceVar == zzce.zzc) {
            return zzgk.zzb;
        }
        if (zzceVar == zzce.zzd) {
            return zzgk.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }
}
