package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmx {
    private static final zzsu zza = zzsu.zzb(new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzmr
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
        public final zzch zza(zzca zzcaVar) {
            return zzqk.zzc((zzmp) zzcaVar);
        }
    }, zzmp.class);
    private static final zzsq zzb = zzsq.zzb(new zzso() { // from class: com.google.android.gms.internal.firebase-auth-api.zzms
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzso
        public final zzca zza(zzch zzchVar) {
            return zzqk.zzd(zzchVar);
        }
    }, "type.googleapis.com/google.crypto.tink.HpkePrivateKey");
    private static final zzrl zzc = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzmt
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzqk.zzb((zzmy) zzbgVar, zzcnVar);
        }
    }, zzmy.class);
    private static final zzrh zzd = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzmu
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzqk.zzf(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.HpkePublicKey");
    private static final zzrl zze = zzrl.zzb(new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzmv
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
        public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
            return zzqk.zza((zzmq) zzbgVar, zzcnVar);
        }
    }, zzmq.class);
    private static final zzrh zzf = zzrh.zzb(new zzrf() { // from class: com.google.android.gms.internal.firebase-auth-api.zzmw
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrf
        public final zzbg zza(zzcf zzcfVar, zzcn zzcnVar) {
            return zzqk.zze(zzcfVar, zzcnVar);
        }
    }, "type.googleapis.com/google.crypto.tink.HpkePrivateKey");

    public static void zza(zzsl zzslVar) throws GeneralSecurityException {
        zzslVar.zzi(zza);
        zzslVar.zzh(zzb);
        zzslVar.zzg(zzc);
        zzslVar.zzf(zzd);
        zzslVar.zzg(zze);
        zzslVar.zzf(zzf);
    }
}
