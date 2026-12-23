package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzapm {
    zzapm() {
    }

    public static final boolean zza(Object obj) {
        return !((zzapl) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzapl zzaplVarZzb = (zzapl) obj;
        zzapl zzaplVar = (zzapl) obj2;
        if (!zzaplVar.isEmpty()) {
            if (!zzaplVarZzb.zze()) {
                zzaplVarZzb = zzaplVarZzb.zzb();
            }
            zzaplVarZzb.zzd(zzaplVar);
        }
        return zzaplVarZzb;
    }
}
