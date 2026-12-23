package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaof {
    static final zzaof zza = new zzaof(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile int zze = 1;
    private final Map zzd;

    zzaof() {
        this.zzd = new HashMap();
    }

    public static zzaof zza() {
        int i = zzand.zza;
        return zza;
    }

    public final zzaos zzb(zzapq zzapqVar, int i) {
        return (zzaos) this.zzd.get(new zzaoe(zzapqVar, i));
    }

    final boolean zzc() {
        return false;
    }

    zzaof(boolean z) {
        this.zzd = Collections.emptyMap();
    }
}
