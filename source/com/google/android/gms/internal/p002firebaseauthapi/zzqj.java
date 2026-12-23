package com.google.android.gms.internal.p002firebaseauthapi;

import android.crypto.hpke.Hpke;
import android.crypto.hpke.Message;
import android.os.Build;
import android.os.ext.SdkExtensions;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.PublicKey;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqj implements zzbe {
    private static final byte[] zza = new byte[0];
    private final PublicKey zzb;
    private final String zzc;
    private final int zzd;
    private final byte[] zze;

    /* synthetic */ zzqj(PublicKey publicKey, String str, int i, byte[] bArr, zzqi zzqiVar) {
        this.zzb = publicKey;
        this.zzc = str;
        this.zzd = i;
        this.zze = bArr;
    }

    public static zzbe zzb(zzmy zzmyVar) throws GeneralSecurityException {
        String str;
        if (!zzc()) {
            throw new GeneralSecurityException("Can't use X-Wing, as we might be in FIPS mode, Conscrypt is not available, or platform does not support X-Wing.");
        }
        Provider providerZza = zzqu.zza();
        if (providerZza == null) {
            throw new GeneralSecurityException("Can't use X-Wing as Conscrypt is not available");
        }
        zzmp zzmpVarZzc = zzmyVar.zzc();
        if (zzmpVarZzc.zze() != zzmm.zzg) {
            throw new GeneralSecurityException("Currently unsupported KEM: ".concat(String.valueOf(String.valueOf(zzmpVarZzc.zze()))));
        }
        if (zzmpVarZzc.zzd() != zzml.zza) {
            throw new GeneralSecurityException("Currently unsupported KDF: ".concat(String.valueOf(String.valueOf(zzmpVarZzc.zzd()))));
        }
        if (zzmpVarZzc.zzb() == zzmi.zza) {
            str = "XWING/HKDF_SHA256/AES_128_GCM";
        } else if (zzmpVarZzc.zzb() == zzmi.zzb) {
            str = "XWING/HKDF_SHA256/AES_256_GCM";
        } else {
            if (zzmpVarZzc.zzb() != zzmi.zzc) {
                throw new GeneralSecurityException("Unknown AEAD ID: ".concat(String.valueOf(String.valueOf(zzmpVarZzc.zzb()))));
            }
            str = "XWING/HKDF_SHA256/CHACHA20POLY1305";
        }
        return new zzqj(KeyFactory.getInstance("XWING", providerZza).generatePublic(new zzqh(zzmyVar.zze().zzc())), str, zzpp.zza(zzmpVarZzc.zze()), zzmyVar.zzf().zzc(), null);
    }

    public static boolean zzc() {
        Provider providerZza;
        if (!zzkt.zza(1)) {
            return false;
        }
        if ((Build.VERSION.SDK_INT < 37 && (Build.VERSION.SDK_INT < 31 || SdkExtensions.getExtensionVersion(31) < 22)) || (providerZza = zzqu.zza()) == null) {
            return false;
        }
        try {
            KeyFactory.getInstance("XWING", providerZza);
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbe
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Message messageSeal = Hpke.getInstance(this.zzc).seal(this.zzb, bArr2, bArr, zza);
        byte[] encapsulated = messageSeal.getEncapsulated();
        if (encapsulated.length == this.zzd) {
            return zzacx.zzb(this.zze, encapsulated, messageSeal.getCiphertext());
        }
        throw new IllegalStateException("Encapsulated key has wrong length");
    }
}
