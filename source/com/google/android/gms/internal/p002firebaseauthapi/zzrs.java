package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrs {
    private HashMap zza = new HashMap();

    public final zzru zza() {
        if (this.zza == null) {
            throw new IllegalStateException("cannot call build() twice");
        }
        zzru zzruVar = new zzru(Collections.unmodifiableMap(this.zza), null);
        this.zza = null;
        return zzruVar;
    }
}
