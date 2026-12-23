package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzva {
    public static final /* synthetic */ int zza = 0;
    private static final zzte zzb = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzuw
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return new zzwb((zzuv) zzbgVar);
        }
    }, zzuv.class, zzur.class);
    private static final zzte zzc = zzte.zzb(new zztc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzux
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zztc
        public final Object zza(zzbg zzbgVar) {
            return zzadu.zzc((zzuv) zzbgVar);
        }
    }, zzuv.class, zzbz.class);
    private static final zzbh zzd;
    private static final zzsb zze;
    private static final zzrc zzf;
    private static final int zzg;

    static {
        int i = zzzv.zza;
        zzd = zzrn.zzg("type.googleapis.com/google.crypto.tink.HmacKey", zzbz.class, 3, zzaot.zzG(zzzv.class));
        zze = new zzsb() { // from class: com.google.android.gms.internal.firebase-auth-api.zzuy
        };
        zzf = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzuz
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
            public final zzbg zza(zzca zzcaVar, Integer num) {
                zzvf zzvfVar = (zzvf) zzcaVar;
                int i2 = zzva.zza;
                zzut zzutVar = new zzut(null);
                zzutVar.zzc(zzvfVar);
                zzutVar.zzb(zzaeb.zzc(zzvfVar.zzc()));
                zzutVar.zza(num);
                return zzutVar.zzd();
            }
        };
        zzg = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i = zzg;
        if (!zzkt.zza(i)) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        int i2 = zzwg.zza;
        zzwg.zze(zzsl.zze());
        zzsh.zza().zzc(zzb);
        zzsh.zza().zzc(zzc);
        zzsg zzsgVarZza = zzsg.zza();
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", zzvs.zza);
        zzvb zzvbVar = new zzvb(null);
        zzvbVar.zzb(32);
        zzvbVar.zzc(16);
        zzvd zzvdVar = zzvd.zzd;
        zzvbVar.zzd(zzvdVar);
        zzvc zzvcVar = zzvc.zzc;
        zzvbVar.zza(zzvcVar);
        map.put("HMAC_SHA256_128BITTAG_RAW", zzvbVar.zze());
        zzvb zzvbVar2 = new zzvb(null);
        zzvbVar2.zzb(32);
        zzvbVar2.zzc(32);
        zzvd zzvdVar2 = zzvd.zza;
        zzvbVar2.zzd(zzvdVar2);
        zzvbVar2.zza(zzvcVar);
        map.put("HMAC_SHA256_256BITTAG", zzvbVar2.zze());
        zzvb zzvbVar3 = new zzvb(null);
        zzvbVar3.zzb(32);
        zzvbVar3.zzc(32);
        zzvbVar3.zzd(zzvdVar);
        zzvbVar3.zza(zzvcVar);
        map.put("HMAC_SHA256_256BITTAG_RAW", zzvbVar3.zze());
        zzvb zzvbVar4 = new zzvb(null);
        zzvbVar4.zzb(64);
        zzvbVar4.zzc(16);
        zzvbVar4.zzd(zzvdVar2);
        zzvc zzvcVar2 = zzvc.zze;
        zzvbVar4.zza(zzvcVar2);
        map.put("HMAC_SHA512_128BITTAG", zzvbVar4.zze());
        zzvb zzvbVar5 = new zzvb(null);
        zzvbVar5.zzb(64);
        zzvbVar5.zzc(16);
        zzvbVar5.zzd(zzvdVar);
        zzvbVar5.zza(zzvcVar2);
        map.put("HMAC_SHA512_128BITTAG_RAW", zzvbVar5.zze());
        zzvb zzvbVar6 = new zzvb(null);
        zzvbVar6.zzb(64);
        zzvbVar6.zzc(32);
        zzvbVar6.zzd(zzvdVar2);
        zzvbVar6.zza(zzvcVar2);
        map.put("HMAC_SHA512_256BITTAG", zzvbVar6.zze());
        zzvb zzvbVar7 = new zzvb(null);
        zzvbVar7.zzb(64);
        zzvbVar7.zzc(32);
        zzvbVar7.zzd(zzvdVar);
        zzvbVar7.zza(zzvcVar2);
        map.put("HMAC_SHA512_256BITTAG_RAW", zzvbVar7.zze());
        map.put("HMAC_SHA512_512BITTAG", zzvs.zzb);
        zzvb zzvbVar8 = new zzvb(null);
        zzvbVar8.zzb(64);
        zzvbVar8.zzc(64);
        zzvbVar8.zzd(zzvdVar);
        zzvbVar8.zza(zzvcVar2);
        map.put("HMAC_SHA512_512BITTAG_RAW", zzvbVar8.zze());
        zzsgVarZza.zzc(Collections.unmodifiableMap(map));
        zzsa.zzb().zzc(zzf, zzvf.class);
        zzsc.zza().zzb(zze, zzvf.class);
        zzrd.zzc().zzf(zzd, i, true);
    }
}
