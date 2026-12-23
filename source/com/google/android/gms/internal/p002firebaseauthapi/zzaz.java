package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaz {
    private final InputStream zza;

    private zzaz(InputStream inputStream) {
        this.zza = inputStream;
    }

    public static zzaz zzc(byte[] bArr) {
        return new zzaz(new ByteArrayInputStream(bArr));
    }

    public final zzzr zza() throws IOException {
        try {
            return zzzr.zzc(this.zza, zzaof.zza());
        } finally {
            this.zza.close();
        }
    }

    public final zzabf zzb() throws IOException {
        try {
            return zzabf.zze(this.zza, zzaof.zza());
        } finally {
            this.zza.close();
        }
    }
}
