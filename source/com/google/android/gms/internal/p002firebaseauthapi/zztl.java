package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zztl implements zzbb {
    private final Map zza;
    private final Map zzb;
    private final zztm zzc;

    zztl(Map map, Map map2, Map map3, zztm zztmVar) {
        Collections.unmodifiableMap(new HashMap(map));
        this.zza = Collections.unmodifiableMap(new HashMap(map2));
        this.zzb = Collections.unmodifiableMap(new HashMap(map3));
        this.zzc = zztmVar;
    }

    public static /* synthetic */ Object zzc(zztl zztlVar, zztt zzttVar, zzbq zzbqVar) throws GeneralSecurityException {
        Class cls = zzttVar.zza;
        zzbg zzbgVarZzd = zzbqVar.zzd();
        zzte zzteVar = (zzte) zztlVar.zza.get(new zztr(zzbgVarZzd.getClass(), cls, null));
        if (zzteVar != null) {
            return zzteVar.zza(zzbgVarZzd);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor registered for key class " + zzbgVarZzd.getClass().getName() + " and primitive " + cls.getName());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbb
    public final Object zza(zzbt zzbtVar, Class cls) throws GeneralSecurityException {
        zztt zzttVar = (zztt) this.zzb.get(cls);
        if (zzttVar != null) {
            return zzttVar.zzb.zza(zzbtVar, new zztk(this, zzttVar));
        }
        throw new GeneralSecurityException("No wrapper registered for primitive class: ".concat(String.valueOf(cls.getName())));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbb
    @Nullable
    public final Object zzb(Class cls) {
        if (cls.equals(zzcg.class)) {
            return cls.cast(this.zzc);
        }
        return null;
    }
}
