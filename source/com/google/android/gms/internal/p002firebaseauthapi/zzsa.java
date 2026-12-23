package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsa {
    public static final /* synthetic */ int zza = 0;
    private static final zzrc zzb = new zzrc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzrz
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrc
        public final zzbg zza(zzca zzcaVar, Integer num) throws GeneralSecurityException {
            int i = zzsa.zza;
            zzch zzchVarZzb = ((zzrr) zzcaVar).zzb();
            zzbh zzbhVarZzb = zzrd.zzc().zzb(zzchVarZzb.zzd());
            if (!zzrd.zzc().zze(zzchVarZzb.zzd())) {
                throw new GeneralSecurityException("Creating new keys is not allowed.");
            }
            zzaat zzaatVarZza = zzbhVarZzb.zza(zzchVarZzb.zzc());
            return new zzrq(zzcf.zzc(zzaatVarZza.zze(), zzaatVarZza.zzd(), zztw.zzb(zzaatVarZza.zzh()), zzchVarZzb.zza(), num), zzbf.zza());
        }
    };
    private static final zzsa zzc = zze();
    private final Map zzd = new HashMap();

    public static zzsa zzb() {
        return zzc;
    }

    private final synchronized zzbg zzd(zzca zzcaVar, @Nullable Integer num) throws GeneralSecurityException {
        zzrc zzrcVar;
        zzrcVar = (zzrc) this.zzd.get(zzcaVar.getClass());
        if (zzrcVar == null) {
            throw new GeneralSecurityException("Cannot create a new key for parameters " + zzcaVar.toString() + ": no key creator for this class was registered.");
        }
        return zzrcVar.zza(zzcaVar, num);
    }

    private static zzsa zze() {
        zzsa zzsaVar = new zzsa();
        try {
            zzsaVar.zzc(zzb, zzrr.class);
            return zzsaVar;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("unexpected error.", e);
        }
    }

    public final zzbg zza(zzca zzcaVar, @Nullable Integer num) throws GeneralSecurityException {
        return zzd(zzcaVar, num);
    }

    public final synchronized void zzc(zzrc zzrcVar, Class cls) throws GeneralSecurityException {
        Map map = this.zzd;
        zzrc zzrcVar2 = (zzrc) map.get(cls);
        if (zzrcVar2 != null && !zzrcVar2.equals(zzrcVar)) {
            throw new GeneralSecurityException("Different key creator for parameters class " + cls.toString() + " already inserted");
        }
        map.put(cls, zzrcVar);
    }
}
