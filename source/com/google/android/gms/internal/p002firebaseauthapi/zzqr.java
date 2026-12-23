package com.google.android.gms.internal.p002firebaseauthapi;

import android.security.keystore.KeyGenParameterSpec;
import com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.KeyGenerator;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqr implements zzbw {
    private static final Object zza = new Object();

    static boolean zzc(String str) throws GeneralSecurityException {
        synchronized (zza) {
            String strZza = zzadw.zza(AndroidKeystoreKmsClient.PREFIX, str);
            if (zzqp.zzb(strZza)) {
                return false;
            }
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(strZza, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build();
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(keyGenParameterSpecBuild);
            keyGenerator.generateKey();
            return true;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbw
    public final zzax zza(String str) throws GeneralSecurityException {
        zzqq zzqqVar;
        try {
            synchronized (zza) {
                zzqqVar = new zzqq(zzadw.zza(AndroidKeystoreKmsClient.PREFIX, str));
                byte[] bArrZzb = zzty.zzb(10);
                byte[] bArr = new byte[0];
                if (!Arrays.equals(bArrZzb, zzqqVar.zza(zzqqVar.zzb(bArrZzb, bArr), bArr))) {
                    throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
                }
            }
            return zzqqVar;
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbw
    public final boolean zzb(String str) {
        return str.toLowerCase(Locale.US).startsWith(AndroidKeystoreKmsClient.PREFIX);
    }
}
