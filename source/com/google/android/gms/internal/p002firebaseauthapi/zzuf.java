package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzuf {
    public static final Charset zza = Charset.forName("UTF-8");

    public static boolean zza(zzbt zzbtVar) {
        for (int i = 0; i < zzbtVar.zza(); i++) {
            zzbq zzbqVarZzc = ((zzbs) zzbtVar).zzc(i);
            if (zzbqVarZzc.zzi() && zzbqVarZzc.zze().equals(zzbi.zza)) {
                return true;
            }
        }
        return false;
    }

    public static boolean zzb(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr2[i] != bArr[i]) {
                return false;
            }
        }
        return true;
    }
}
