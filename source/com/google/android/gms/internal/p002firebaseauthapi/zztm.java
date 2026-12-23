package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zztm implements zzcg {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    zztm(Map map, Map map2, Map map3, Map map4) {
        this.zza = Collections.unmodifiableMap(new HashMap(map));
        this.zzb = Collections.unmodifiableMap(new HashMap(map2));
        this.zzc = Collections.unmodifiableMap(new HashMap(map3));
        this.zzd = Collections.unmodifiableMap(new HashMap(map4));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzbg zza(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        Map map = this.zzc;
        String strZzf = zzcfVar.zzf();
        zztn zztnVar = (zztn) map.get(strZzf);
        if (zztnVar != null) {
            return zztnVar.zza(zzcfVar, zzcnVar);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + strZzf + " available");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzca zzb(zzch zzchVar) throws GeneralSecurityException {
        Map map = this.zzd;
        String strZzd = zzchVar.zzd();
        zztp zztpVar = (zztp) map.get(strZzd);
        if (zztpVar != null) {
            return zztpVar.zza(zzchVar);
        }
        throw new GeneralSecurityException("No Parameters Parser for requested key type " + strZzd + " available");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzcf zzc(zzbg zzbgVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        Map map = this.zza;
        Class<?> cls = zzbgVar.getClass();
        zzto zztoVar = (zzto) map.get(cls);
        if (zztoVar != null) {
            return zztoVar.zza(zzbgVar, zzcnVar);
        }
        throw new GeneralSecurityException("No Key serializer for " + String.valueOf(cls) + " available");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcg
    public final zzch zzd(zzca zzcaVar) throws GeneralSecurityException {
        Map map = this.zzb;
        Class<?> cls = zzcaVar.getClass();
        zztq zztqVar = (zztq) map.get(cls);
        if (zztqVar != null) {
            return zztqVar.zza(zzcaVar);
        }
        throw new GeneralSecurityException("No Key Format serializer for " + String.valueOf(cls) + " available");
    }
}
