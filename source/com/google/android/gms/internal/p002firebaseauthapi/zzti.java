package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzti {
    private final Map zza;
    private final Map zzb;

    /* synthetic */ zzti(zztf zztfVar, zzth zzthVar) {
        this.zza = new HashMap(zztfVar.zza);
        this.zzb = new HashMap(zztfVar.zzb);
    }

    public final Object zza(zzbg zzbgVar, Class cls) throws GeneralSecurityException {
        zztg zztgVar = new zztg(zzbgVar.getClass(), cls, null);
        Map map = this.zza;
        if (map.containsKey(zztgVar)) {
            return ((zzte) map.get(zztgVar)).zza(zzbgVar);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + zztgVar.toString() + " available, see https://developers.google.com/tink/faq/registration_errors");
    }
}
