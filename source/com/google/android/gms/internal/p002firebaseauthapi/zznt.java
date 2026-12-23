package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zznt {
    private static final zznw zza;
    private static final zzny zzb;
    private static final zzbb zzc;
    private static final zzbb zzd;

    static {
        final zznw zznwVar = new zznw();
        zza = zznwVar;
        final zzny zznyVar = new zzny();
        zzb = zznyVar;
        zztv zztvVar = new zztv();
        Objects.requireNonNull(zznwVar);
        zztvVar.zzh(zzbd.class, zzbd.class, new zzts(zznwVar) { // from class: com.google.android.gms.internal.firebase-auth-api.zzmz
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzts
            public final Object zza(zzbt zzbtVar, zztk zztkVar) {
                return zzpv.zza(zzbtVar, zztkVar);
            }
        });
        Objects.requireNonNull(zznyVar);
        zztvVar.zzh(zzbe.class, zzbe.class, new zzts(zznyVar) { // from class: com.google.android.gms.internal.firebase-auth-api.zznb
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzts
            public final Object zza(zzbt zzbtVar, zztk zztkVar) {
                return zzpy.zza(zzbtVar, zztkVar);
            }
        });
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zznc
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) {
                return zzacz.zzb((zzmg) zzbgVar);
            }
        }, zzmg.class, zzbd.class);
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zznd
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) {
                return zzada.zzb((zzmh) zzbgVar);
            }
        }, zzmh.class, zzbe.class);
        zztvVar.zzd(zzmg.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zzne
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzoz.zza((zzmg) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzd(zzmh.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zznf
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzoz.zzb((zzmh) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzf(zzmf.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zzng
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzoz.zzc((zzmf) zzcaVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zznh
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzoz.zze(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zzni
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzoz.zzf(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zzb(zzmf.class, new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zznj
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) {
                return zzok.zza((zzmf) zzcaVar, num);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zznk
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzoz.zzd(zzchVar);
            }
        });
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zznl
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) {
                return zzpd.zzb((zzmq) zzbgVar);
            }
        }, zzmq.class, zzbd.class);
        zztvVar.zzg(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zznm
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
            public final Object zza(zzbg zzbgVar) {
                return zzpe.zzb((zzmy) zzbgVar);
            }
        }, zzmy.class, zzbe.class);
        zztvVar.zzd(zzmq.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zznn
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzqk.zza((zzmq) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzd(zzmy.class, new zzto() { // from class: com.google.android.gms.internal.firebase-auth-api.zzno
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzto
            public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                return zzqk.zzb((zzmy) zzbgVar, zzcnVar);
            }
        });
        zztvVar.zzf(zzmp.class, new zztq() { // from class: com.google.android.gms.internal.firebase-auth-api.zznp
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztq
            public final zzch zza(zzca zzcaVar) {
                return zzqk.zzc((zzmp) zzcaVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.HpkePrivateKey", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zznq
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzqk.zze(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zzc("type.googleapis.com/google.crypto.tink.HpkePublicKey", new zztn() { // from class: com.google.android.gms.internal.firebase-auth-api.zznr
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztn
            public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
                return zzqk.zzf(zzcfVar, zzcnVar);
            }
        });
        zztvVar.zzb(zzmp.class, new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzns
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) {
                return zzpj.zza((zzmp) zzcaVar, num);
            }
        });
        zztvVar.zze("type.googleapis.com/google.crypto.tink.HpkePrivateKey", new zztp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzna
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zztp
            public final zzca zza(zzch zzchVar) {
                return zzqk.zzd(zzchVar);
            }
        });
        zzc = zztvVar.zza();
        zzd = new zztv().zza();
    }

    public static zzbb zza() {
        return zzku.zzb() ? zzd : zzc;
    }
}
