package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaea {
    private final BigInteger zza;

    private zzaea(BigInteger bigInteger) {
        this.zza = bigInteger;
    }

    public static zzaea zza(BigInteger bigInteger, zzcn zzcnVar) {
        return new zzaea(bigInteger);
    }

    public final BigInteger zzb(zzcn zzcnVar) {
        return this.zza;
    }
}
