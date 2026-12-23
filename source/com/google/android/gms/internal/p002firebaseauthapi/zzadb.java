package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import java.util.Collections;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzadb {
    private final ECPrivateKey zza;

    public zzadb(ECPrivateKey eCPrivateKey) {
        this.zza = eCPrivateKey;
    }

    public final byte[] zza(byte[] bArr, String str, byte[] bArr2, byte[] bArr3, int i, zzadd zzaddVar) throws GeneralSecurityException {
        ECPrivateKey eCPrivateKey = this.zza;
        byte[] bArrZzb = zzacx.zzb(bArr, zzade.zzg(eCPrivateKey, zzade.zzd(eCPrivateKey.getParams(), zzaddVar, bArr)));
        Mac mac = (Mac) zzadg.zzb.zzb(str, Collections.emptyList());
        if (i > mac.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        if (bArr2.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr2, str));
        }
        byte[] bArr4 = new byte[i];
        mac.init(new SecretKeySpec(mac.doFinal(bArrZzb), str));
        byte[] bArrDoFinal = new byte[0];
        int i2 = 1;
        int i3 = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update((byte[]) null);
            mac.update((byte) i2);
            bArrDoFinal = mac.doFinal();
            int length = bArrDoFinal.length;
            int i4 = i3 + length;
            if (i4 >= i) {
                System.arraycopy(bArrDoFinal, 0, bArr4, i3, i - i3);
                return bArr4;
            }
            System.arraycopy(bArrDoFinal, 0, bArr4, i3, length);
            i2++;
            i3 = i4;
        }
    }
}
