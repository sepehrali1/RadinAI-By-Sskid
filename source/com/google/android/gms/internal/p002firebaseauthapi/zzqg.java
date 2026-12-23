package com.google.android.gms.internal.p002firebaseauthapi;

import android.crypto.hpke.Hpke;
import android.crypto.hpke.Message;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Provider;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqg implements zzbd {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = "Workload".getBytes(StandardCharsets.UTF_8);
    private static final byte[] zzc = "ContextInfo".getBytes(StandardCharsets.UTF_8);
    private final PrivateKey zzd;
    private final String zze;
    private final int zzf;
    private final byte[] zzg;

    /* synthetic */ zzqg(PrivateKey privateKey, String str, int i, byte[] bArr, zzqf zzqfVar) {
        this.zzd = privateKey;
        this.zze = str;
        this.zzf = i;
        this.zzg = bArr;
    }

    public static zzbd zzb(zzmq zzmqVar) throws GeneralSecurityException {
        String str;
        if (!zzqj.zzc()) {
            throw new GeneralSecurityException("Can't use X-Wing, as we might be in FIPS mode, Conscrypt is not available, or platform does not support X-Wing.");
        }
        Provider providerZza = zzqu.zza();
        if (providerZza == null) {
            throw new GeneralSecurityException("Can't use X-Wing as Conscrypt is not available");
        }
        zzmp zzmpVarZzd = zzmqVar.zzd();
        if (zzmpVarZzd.zze() != zzmm.zzg) {
            throw new GeneralSecurityException("Currently unsupported KEM: ".concat(String.valueOf(String.valueOf(zzmpVarZzd.zze()))));
        }
        if (zzmpVarZzd.zzd() != zzml.zza) {
            throw new GeneralSecurityException("Currently unsupported KDF: ".concat(String.valueOf(String.valueOf(zzmpVarZzd.zzd()))));
        }
        if (zzmpVarZzd.zzb() == zzmi.zza) {
            str = "XWING/HKDF_SHA256/AES_128_GCM";
        } else if (zzmpVarZzd.zzb() == zzmi.zzb) {
            str = "XWING/HKDF_SHA256/AES_256_GCM";
        } else {
            if (zzmpVarZzd.zzb() != zzmi.zzc) {
                throw new GeneralSecurityException("Unknown AEAD ID: ".concat(String.valueOf(String.valueOf(zzmpVarZzd.zzb()))));
            }
            str = "XWING/HKDF_SHA256/CHACHA20POLY1305";
        }
        zzqg zzqgVar = new zzqg(KeyFactory.getInstance("XWING", providerZza).generatePrivate(new zzqe(zzmqVar.zzg().zzd(zzbf.zza()))), str, zzpp.zza(zzmpVarZzd.zze()), zzmqVar.zzf().zzf().zzc(), null);
        zzbe zzbeVarZzb = zzqj.zzb(zzmqVar.zzf());
        byte[] bArr = zzb;
        byte[] bArr2 = zzc;
        if (Arrays.equals(zzqgVar.zza(zzbeVarZzb.zza(bArr, bArr2), bArr2), bArr)) {
            return zzqgVar;
        }
        throw new GeneralSecurityException("Public key and private key do not match, cannot create HybridDecrypt instance");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbd
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzg;
        int length = bArr3.length;
        int i = this.zzf;
        int length2 = bArr.length;
        int i2 = i + length;
        if (length2 < i2) {
            throw new GeneralSecurityException("Ciphertext is too short");
        }
        if (!zzuf.zzb(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length, i2);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i2, length2);
        return Hpke.getInstance(this.zze).open(this.zzd, bArr2, new Message(bArrCopyOfRange, bArrCopyOfRange2), zza);
    }
}
