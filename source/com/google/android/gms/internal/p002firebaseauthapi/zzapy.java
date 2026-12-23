package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzapy {
    private static final zzapy zza = new zzapy();
    private final ConcurrentMap zzb = new ConcurrentHashMap();

    private zzapy() {
        zzaon.zza();
    }

    static zzapy zza() {
        return zza;
    }

    private <T extends zzaot> zzaqb<T> zzc(Class<T> cls) {
        Class<T> cls2;
        zzaqb<T> zzaqbVarZzm;
        int i = zzand.zza;
        if (!zzaot.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(String.valueOf(cls.getName())));
        }
        try {
            zzapo zzapoVar = (zzapo) zzaot.zzw(cls.asSubclass(zzaot.class)).zzi(3, null, null);
            if (zzapoVar.zzb()) {
                zzaqbVarZzm = zzapu.zzc(zzaqc.zzk(), zzaoi.zza(), zzapoVar.zza());
                cls2 = cls;
            } else {
                cls2 = cls;
                zzaqbVarZzm = zzapt.zzm(cls2, zzapoVar, zzapw.zza(), zzapi.zza(), zzaqc.zzk(), zzapoVar.zzc() + (-1) != 1 ? zzaoi.zza() : null, zzapn.zza());
            }
            zzaqb<T> zzaqbVar = (zzaqb) this.zzb.putIfAbsent(cls2, zzaqbVarZzm);
            return zzaqbVar != null ? zzaqbVar : zzaqbVarZzm;
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(String.valueOf(cls.getName())), e);
        }
    }

    final zzaqb zzb(Class cls) {
        Object obj = this.zzb.get(cls);
        return obj == null ? zzc(cls) : (zzaqb) obj;
    }
}
