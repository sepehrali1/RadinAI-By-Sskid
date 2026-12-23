package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaph {
    zzaph() {
    }

    public static final List zza(Object obj, long j) {
        zzaox zzaoxVar = (zzaox) zzaqv.zzf(obj, j);
        if (zzaoxVar.zzc()) {
            return zzaoxVar;
        }
        int size = zzaoxVar.size();
        zzaox zzaoxVarZzd = zzaoxVar.zzd(size == 0 ? 10 : size + size);
        zzaqv.zzp(obj, j, zzaoxVarZzd);
        return zzaoxVarZzd;
    }
}
