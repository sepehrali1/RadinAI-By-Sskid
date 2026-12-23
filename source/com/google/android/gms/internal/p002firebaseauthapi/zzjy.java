package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzjy implements zzax {
    private final zzjx zza;
    private final zzta zzb;

    /* synthetic */ zzjy(zzjx zzjxVar, zzta zztaVar, zzrv zzrvVar, zzrv zzrvVar2, zzjz zzjzVar) {
        this.zza = zzjxVar;
        this.zzb = zztaVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        List listZzc = this.zzb.zzc(bArr);
        for (int i = 0; i < listZzc.size(); i++) {
            zzjx zzjxVar = (zzjx) listZzc.get(i);
            try {
                byte[] bArrZza = zzjxVar.zza.zza(bArr, null);
                int i2 = zzjxVar.zzb;
                int length = bArr.length;
                return bArrZza;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrZzb = this.zza.zza.zzb(bArr, null);
        int length = bArr.length;
        return bArrZzb;
    }
}
