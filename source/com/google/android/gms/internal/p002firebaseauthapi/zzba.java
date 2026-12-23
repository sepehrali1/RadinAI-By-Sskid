package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzba implements zzbv {
    private final OutputStream zza;

    private zzba(OutputStream outputStream) {
        this.zza = outputStream;
    }

    public static zzbv zza(OutputStream outputStream) {
        return new zzba(outputStream);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbv
    public final void zzb(zzzr zzzrVar) throws IOException {
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbv
    public final void zzc(zzabf zzabfVar) throws IOException {
        try {
            zzabfVar.zzp(this.zza);
        } finally {
            this.zza.close();
        }
    }
}
