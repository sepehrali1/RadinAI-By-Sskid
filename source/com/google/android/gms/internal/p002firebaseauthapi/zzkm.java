package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzkm {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzki
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zzkm.zzb((zzii) zzcaVar);
        }
    }, zzii.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzkj
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzkm.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzkk
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzkm.zza((zzic) zzbgVar, zzcnVar);
        }
    }, zzic.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzkl
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzkm.zzc(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");

    public static zzcf zza(zzic zzicVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        zzack zzackVarZzb = zzacm.zzb();
        byte[] bArrZzd = zzicVar.zzf().zzd(zzcnVar);
        zzackVarZzb.zza(zzanp.zzl(bArrZzd, 0, bArrZzd.length));
        return zzcf.zzc("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((zzacm) zzackVarZzb.zzh()).zzo(), zzcd.zzb, zzf(zzicVar.zze().zzb()), zzicVar.zzb());
    }

    public static zzch zzb(zzii zziiVar) throws GeneralSecurityException {
        return zzch.zzb("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zzf(zziiVar.zzb()), zzacp.zzc().zzo());
    }

    public static zzic zzc(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        if (!zzcfVar.zzf().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
        }
        try {
            zzacm zzacmVarZzd = zzacm.zzd(zzcfVar.zzd(), zzaof.zza());
            if (zzacmVarZzd.zza() == 0) {
                return zzic.zzd(zzg(zzcfVar.zzb()), zzaeb.zzb(zzacmVarZzd.zze().zzp(), zzcnVar), zzcfVar.zze());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzape unused) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
        }
    }

    public static zzii zzd(zzch zzchVar) throws GeneralSecurityException {
        if (!zzchVar.zzd().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(zzchVar.zzd())));
        }
        try {
            if (zzacp.zzd(zzchVar.zzc(), zzaof.zza()).zza() == 0) {
                return zzii.zzd(zzg(zzchVar.zza()));
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (zzape e) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e);
        }
    }

    public static void zze(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
    }

    private static zzce zzf(zzih zzihVar) throws GeneralSecurityException {
        if (zzihVar.equals(zzih.zza)) {
            return zzce.zzb;
        }
        if (zzihVar.equals(zzih.zzb)) {
            return zzce.zze;
        }
        if (zzihVar.equals(zzih.zzc)) {
            return zzce.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzihVar.toString()));
    }

    private static zzih zzg(zzce zzceVar) throws GeneralSecurityException {
        if (zzceVar == zzce.zzb) {
            return zzih.zza;
        }
        if (zzceVar == zzce.zze || zzceVar == zzce.zzc) {
            return zzih.zzb;
        }
        if (zzceVar == zzce.zzd) {
            return zzih.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(String.valueOf(zzceVar))));
    }
}
