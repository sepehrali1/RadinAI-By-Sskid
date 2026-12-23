package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeh {
    public static final /* synthetic */ int zza = 0;
    private static final zzbb zzb;

    static {
        zztv zztvVar = new zztv();
        zztvVar.zzh(zzax.class, zzax.class, new zzts() { // from class: com.google.android.gms.internal.firebase-auth-api.zzcq
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzts
            public final Object zza(zzbt zzbtVar, zztk zztkVar) {
                return zzka.zza(zzbtVar, zztkVar);
            }
        });
        zztvVar.zzb(zzez.class, new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzcs
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
                zzez zzezVar = (zzez) zzcaVar;
                int i = zzeh.zza;
                if (!zzkt.zza(2)) {
                    throw new GeneralSecurityException("Cannot use AES-CTR-HMAC in FIPS-mode");
                }
                zzeo zzeoVar = new zzeo(null);
                zzeoVar.zzd(zzezVar);
                zzeoVar.zza(zzaeb.zzc(zzezVar.zzb()));
                zzeoVar.zzb(zzaeb.zzc(zzezVar.zzc()));
                zzeoVar.zzc(num);
                return zzeoVar.zze();
            }
        });
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzde
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) {
                return zzadf.zzc((zzeq) zzbgVar);
            }
        }, zzeq.class, zzax.class);
        zztvVar.zzd(zzeq.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdq
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzin.zza((zzeq) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzf(zzez.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdu
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzin.zzb((zzez) zzcaVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdv
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzin.zzc(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdw
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzin.zzd(zzchVar);
            }
        });
        zztvVar.zzb(zzfu.class, new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdy
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
                zzfu zzfuVar = (zzfu) zzcaVar;
                int i = zzeh.zza;
                if (!zzkt.zza(2)) {
                    throw new GeneralSecurityException("Cannot use AES-GCM in FIPS-mode");
                }
                zzfk zzfkVar = new zzfk(null);
                zzfkVar.zzc(zzfuVar);
                zzfkVar.zzb(zzaeb.zzc(zzfuVar.zzb()));
                zzfkVar.zza(num);
                return zzfkVar.zzd();
            }
        });
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdz
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) {
                return zzacu.zzc((zzfm) zzbgVar);
            }
        }, zzfm.class, zzax.class);
        zztvVar.zzd(zzfm.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zzea
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zziz.zza((zzfm) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzf(zzfu.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdb
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zziz.zzb((zzfu) zzcaVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.AesGcmKey", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdm
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zziz.zzc(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.AesGcmKey", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdx
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zziz.zzd(zzchVar);
            }
        });
        zztvVar.zzb(zzgf.class, new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzeb
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
                zzgf zzgfVar = (zzgf) zzcaVar;
                int i = zzeh.zza;
                if (!zzkt.zza(1)) {
                    throw new GeneralSecurityException("Cannot use AES-GCM-SIV in FIPS-mode");
                }
                zzfv zzfvVar = new zzfv(null);
                zzfvVar.zzc(zzgfVar);
                zzfvVar.zzb(zzaeb.zzc(zzgfVar.zzb()));
                zzfvVar.zza(num);
                return zzfvVar.zzd();
            }
        });
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzec
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) throws GeneralSecurityException {
                zzfx zzfxVar = (zzfx) zzbgVar;
                if (zzkt.zza(1)) {
                    return zzkp.zzc(zzfxVar);
                }
                throw new GeneralSecurityException("Cannot use AesGcmSiv in FIPS mode");
            }
        }, zzfx.class, zzax.class);
        zztvVar.zzd(zzfx.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zzed
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzjf.zza((zzfx) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzf(zzgf.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzee
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzjf.zzb((zzgf) zzcaVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.AesGcmSivKey", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zzef
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzjf.zzc(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.AesGcmSivKey", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzeg
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzjf.zzd(zzchVar);
            }
        });
        zztvVar.zzb(zzfj.class, new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzcr
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
                zzfj zzfjVar = (zzfj) zzcaVar;
                int i = zzeh.zza;
                if (!zzkt.zza(1)) {
                    throw new GeneralSecurityException("Cannot use AES-EAX in FIPS-mode");
                }
                zzfa zzfaVar = new zzfa(null);
                zzfaVar.zzc(zzfjVar);
                zzfaVar.zzb(zzaeb.zzc(zzfjVar.zzc()));
                zzfaVar.zza(num);
                return zzfaVar.zzd();
            }
        });
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzct
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) {
                return zzact.zzc((zzfc) zzbgVar);
            }
        }, zzfc.class, zzax.class);
        zztvVar.zzd(zzfc.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zzcu
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzis.zza((zzfc) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzf(zzfj.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzcv
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzis.zzb((zzfj) zzcaVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.AesEaxKey", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zzcw
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzis.zzc(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.AesEaxKey", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzcx
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzis.zzd(zzchVar);
            }
        });
        zztvVar.zzb(zzgl.class, new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzcy
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
                zzgl zzglVar = (zzgl) zzcaVar;
                int i = zzeh.zza;
                if (zzkt.zza(1)) {
                    return zzgg.zzd(zzglVar.zzb(), zzaeb.zzc(32), num);
                }
                throw new GeneralSecurityException("Cannot use ChaCha20Poly1305 in FIPS-mode");
            }
        });
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzcz
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) {
                zzgg zzggVar = (zzgg) zzbgVar;
                return zzjg.zze() ? zzjg.zzc(zzggVar) : zzacy.zzc(zzggVar);
            }
        }, zzgg.class, zzax.class);
        zztvVar.zzd(zzgg.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zzda
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzjl.zza((zzgg) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzf(zzgl.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdc
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzjl.zzb((zzgl) zzcaVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdd
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzjl.zzc(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdf
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzjl.zzd(zzchVar);
            }
        });
        zztvVar.zzb(zzii.class, new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdg
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
                zzii zziiVar = (zzii) zzcaVar;
                int i = zzeh.zza;
                if (zzkt.zza(1)) {
                    return zzic.zzd(zziiVar.zzb(), zzaeb.zzc(32), num);
                }
                throw new GeneralSecurityException("Cannot use XChaCha20Poly1305 in FIPS-mode");
            }
        });
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdh
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) {
                zzic zzicVar = (zzic) zzbgVar;
                return zzjg.zze() ? zzkh.zzc(zzicVar) : zzady.zzc(zzicVar);
            }
        }, zzic.class, zzax.class);
        zztvVar.zzd(zzic.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdi
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzkm.zza((zzic) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzf(zzii.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdj
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzkm.zzb((zzii) zzcaVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdk
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzkm.zzc(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdl
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzkm.zzd(zzchVar);
            }
        });
        zztvVar.zzb(zzib.class, new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdn
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
                zzib zzibVar = (zzib) zzcaVar;
                int i = zzeh.zza;
                if (zzkt.zza(1)) {
                    return zzhw.zzd(zzibVar, zzaeb.zzc(32), num);
                }
                throw new GeneralSecurityException("Cannot use XAesGcm in FIPS-mode");
            }
        });
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdo
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) {
                return zzkb.zzc((zzhw) zzbgVar);
            }
        }, zzhw.class, zzax.class);
        zztvVar.zzd(zzhw.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdp
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzkg.zza((zzhw) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzf(zzib.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdr
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzkg.zzb((zzib) zzcaVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.XAesGcmKey", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zzds
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzkg.zzc(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.XAesGcmKey", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdt
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzkg.zzd(zzchVar);
            }
        });
        zzb = zztvVar.zza();
    }

    public static zzbb zza() {
        return zzb;
    }
}
