package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zztz {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    public zztz() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new HashMap();
        this.zzd = new HashMap();
    }

    public final zztz zza(zzrh zzrhVar) throws GeneralSecurityException {
        Map map = this.zzb;
        String strZzc = zzrhVar.zzc();
        if (!map.containsKey(strZzc)) {
            map.put(strZzc, zzrhVar);
            return this;
        }
        zzrh zzrhVar2 = (zzrh) map.get(strZzc);
        if (zzrhVar2.equals(zzrhVar) && zzrhVar.equals(zzrhVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(strZzc));
    }

    public final zztz zzb(zzrl zzrlVar) throws GeneralSecurityException {
        Map map = this.zza;
        if (!map.containsKey(zzrlVar.zzc())) {
            map.put(zzrlVar.zzc(), zzrlVar);
            return this;
        }
        zzrl zzrlVar2 = (zzrl) map.get(zzrlVar.zzc());
        if (zzrlVar2.equals(zzrlVar) && zzrlVar.equals(zzrlVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(zzrlVar.zzc().toString()));
    }

    public final zztz zzc(zzsq zzsqVar) throws GeneralSecurityException {
        Map map = this.zzd;
        String strZzc = zzsqVar.zzc();
        if (!map.containsKey(strZzc)) {
            map.put(strZzc, zzsqVar);
            return this;
        }
        zzsq zzsqVar2 = (zzsq) map.get(strZzc);
        if (zzsqVar2.equals(zzsqVar) && zzsqVar.equals(zzsqVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(strZzc));
    }

    public final zztz zzd(zzsu zzsuVar) throws GeneralSecurityException {
        Map map = this.zzc;
        if (!map.containsKey(zzsuVar.zzc())) {
            map.put(zzsuVar.zzc(), zzsuVar);
            return this;
        }
        zzsu zzsuVar2 = (zzsu) map.get(zzsuVar.zzc());
        if (zzsuVar2.equals(zzsuVar) && zzsuVar.equals(zzsuVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(zzsuVar.zzc().toString()));
    }

    public zztz(zzub zzubVar) {
        this.zza = new HashMap(zzubVar.zza);
        this.zzb = new HashMap(zzubVar.zzb);
        this.zzc = new HashMap(zzubVar.zzc);
        this.zzd = new HashMap(zzubVar.zzd);
    }
}
