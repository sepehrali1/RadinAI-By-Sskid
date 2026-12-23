package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzall {
    private final String zza;
    private final zzamu zzb;

    public zzall(String str, zzamu zzamuVar) {
        this.zza = Preconditions.checkNotEmpty(str);
        this.zzb = (zzamu) Preconditions.checkNotNull(zzamuVar);
    }

    public final zzamu zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zza;
    }
}
