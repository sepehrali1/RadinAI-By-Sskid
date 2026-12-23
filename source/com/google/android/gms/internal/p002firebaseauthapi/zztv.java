package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zztv {
    private final Map zza = new HashMap();
    private final Map zzb = new HashMap();
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private final Map zze = new HashMap();
    private final Map zzf = new HashMap();
    private final Map zzg = new HashMap();

    public final zzbb zza() {
        return new zztl(this.zza, this.zzb, this.zzc, new zztm(this.zzd, this.zze, this.zzf, this.zzg));
    }

    public final zztv zzb(Class cls, zzrc zzrcVar) {
        Map map = this.zza;
        if (!map.containsKey(cls)) {
            map.put(cls, zzrcVar);
            return this;
        }
        throw new IllegalArgumentException("KeyCreator for " + cls.toString() + " already added.");
    }

    public final zztv zzc(String str, zztn zztnVar) {
        Map map = this.zzf;
        if (!map.containsKey(str)) {
            map.put(str, zztnVar);
            return this;
        }
        throw new IllegalArgumentException("KeyParser for " + str + " already added.");
    }

    public final zztv zzd(Class cls, zzto zztoVar) {
        Map map = this.zzd;
        if (!map.containsKey(cls)) {
            map.put(cls, zztoVar);
            return this;
        }
        throw new IllegalArgumentException("KeySerializer for " + cls.toString() + " already added.");
    }

    public final zztv zze(String str, zztp zztpVar) {
        Map map = this.zzg;
        if (!map.containsKey(str)) {
            map.put(str, zztpVar);
            return this;
        }
        throw new IllegalArgumentException("ParametersParser for " + str + " already added.");
    }

    public final zztv zzf(Class cls, zztq zztqVar) {
        Map map = this.zze;
        if (!map.containsKey(cls)) {
            map.put(cls, zztqVar);
            return this;
        }
        throw new IllegalArgumentException("ParametersSerializer for " + cls.toString() + " already added.");
    }

    public final zztv zzg(zztc zztcVar, Class cls, Class cls2) {
        zztr zztrVar = new zztr(cls, cls2, null);
        Map map = this.zzb;
        if (!map.containsKey(zztrVar)) {
            map.put(zztrVar, new zztb(cls, cls2, zztcVar));
            return this;
        }
        throw new IllegalArgumentException("PrimitiveConstructor for " + cls.toString() + " and primitive " + cls2.toString() + " already added.");
    }

    public final zztv zzh(Class cls, Class cls2, zzts zztsVar) {
        Map map = this.zzc;
        if (!map.containsKey(cls)) {
            map.put(cls, new zztt(cls2, zztsVar, null));
            return this;
        }
        throw new IllegalArgumentException("PrimitiveWrapper for " + cls.toString() + " already added.");
    }
}
