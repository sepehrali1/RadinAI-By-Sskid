package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzub implements zzcg {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    /* synthetic */ zzub(zztz zztzVar, zzua zzuaVar) {
        this.zza = new HashMap(zztzVar.zza);
        this.zzb = new HashMap(zztzVar.zzb);
        this.zzc = new HashMap(zztzVar.zzc);
        this.zzd = new HashMap(zztzVar.zzd);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzbg zza(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        Map map = this.zzb;
        String strZzf = zzcfVar.zzf();
        if (map.containsKey(strZzf)) {
            return ((zzrh) map.get(strZzf)).zza(zzcfVar, zzcnVar);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + strZzf + " available");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzca zzb(zzch zzchVar) throws GeneralSecurityException {
        Map map = this.zzd;
        String strZzd = zzchVar.zzd();
        if (map.containsKey(strZzd)) {
            return ((zzsq) map.get(strZzd)).zza(zzchVar);
        }
        throw new GeneralSecurityException("No Parameters Parser for requested key type " + strZzd + " available");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzcf zzc(zzbg zzbgVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        Map map = this.zza;
        if (map.containsKey(zzbgVar.getClass())) {
            return ((zzrl) map.get(zzbgVar.getClass())).zza(zzbgVar, zzcnVar);
        }
        throw new GeneralSecurityException("No Key serializer for " + String.valueOf(zzbgVar.getClass()) + " available");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzch zzd(zzca zzcaVar) throws GeneralSecurityException {
        Map map = this.zzc;
        if (map.containsKey(zzcaVar.getClass())) {
            return ((zzsu) map.get(zzcaVar.getClass())).zza(zzcaVar);
        }
        throw new GeneralSecurityException("No Key Format serializer for " + String.valueOf(zzcaVar.getClass()) + " available");
    }

    public final boolean zzi(zzcf zzcfVar) {
        return this.zzb.containsKey(zzcfVar.zzf());
    }

    public final boolean zzj(zzch zzchVar) {
        return this.zzd.containsKey(zzchVar.zzd());
    }
}
