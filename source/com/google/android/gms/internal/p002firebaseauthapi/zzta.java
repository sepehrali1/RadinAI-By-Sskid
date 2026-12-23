package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzta {
    private static final zzadz zza = zzadz.zzb(new byte[0]);
    private final long[] zzb;
    private final List[] zzc;
    private final List zzd;

    /* synthetic */ zzta(long[] jArr, List[] listArr, List list, zzsz zzszVar) {
        this.zzb = jArr;
        this.zzc = listArr;
        this.zzd = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long zzd(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 32) | ((((long) bArr[1]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[3]) & 255) << 8) | (((long) bArr[4]) & 255);
    }

    public final List zzc(byte[] bArr) {
        Objects.requireNonNull(bArr, "text must be non-null");
        long[] jArr = this.zzb;
        if (jArr.length == 0 || bArr.length < 5) {
            return this.zzd;
        }
        int iBinarySearch = Arrays.binarySearch(jArr, zzd(bArr));
        return iBinarySearch >= 0 ? this.zzc[iBinarySearch] : this.zzd;
    }
}
