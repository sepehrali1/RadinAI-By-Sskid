package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzkq implements zzks {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    zzkq(boolean z) {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzks
    public final boolean zza() {
        return this.zza.get();
    }
}
