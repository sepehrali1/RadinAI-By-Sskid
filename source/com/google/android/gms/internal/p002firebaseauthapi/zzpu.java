package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzpu implements zzbd {
    private final zzta zza;

    zzpu(zzta zztaVar, zzrv zzrvVar) {
        this.zza = zztaVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbd
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        List listZzc = this.zza.zzc(bArr);
        for (int i = 0; i < listZzc.size(); i++) {
            zzpt zzptVar = (zzpt) listZzc.get(i);
            try {
                byte[] bArrZza = zzptVar.zza.zza(bArr, null);
                int i2 = zzptVar.zzb;
                int length = bArr.length;
                return bArrZza;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
