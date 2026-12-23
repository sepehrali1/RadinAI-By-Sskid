package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzch {
    private final zzanp zza;
    private final String zzb;
    private final zzce zzc;

    private zzch(zzanp zzanpVar, String str, zzce zzceVar) {
        this.zza = zzanpVar;
        this.zzb = str;
        this.zzc = zzceVar;
    }

    public static zzch zzb(String str, zzce zzceVar, zzanp zzanpVar) throws GeneralSecurityException {
        Charset charset = zzuf.zza;
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new GeneralSecurityException("Not a printable ASCII character: " + cCharAt);
            }
            bArr[i] = (byte) cCharAt;
        }
        zzadz.zzb(bArr);
        return new zzch(zzanpVar, str, zzceVar);
    }

    public final zzce zza() {
        return this.zzc;
    }

    public final zzanp zzc() {
        return this.zza;
    }

    public final String zzd() {
        return this.zzb;
    }
}
