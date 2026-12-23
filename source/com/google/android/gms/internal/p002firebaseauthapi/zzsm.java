package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsm {
    public static final zzadz zza = zzadz.zzb(new byte[0]);

    public static final zzadz zza(int i) {
        return zzadz.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(i).array());
    }

    public static final zzadz zzb(int i) {
        return zzadz.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(i).array());
    }
}
