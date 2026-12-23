package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.annotation.Nullable;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzkp implements zzax {

    @Nullable
    private static final Provider zza = zzqu.zzb();
    private static final ThreadLocal zzb = new zzko();

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.firebase-auth-api.zzkn] */
    public static zzax zzc(zzfx zzfxVar) throws GeneralSecurityException {
        return zzja.zzd(zzfxVar, new Object() { // from class: com.google.android.gms.internal.firebase-auth-api.zzkn
        });
    }

    public static /* synthetic */ Cipher zzd() throws GeneralSecurityException {
        Cipher cipher = (Cipher) zzb.get();
        if (cipher != null) {
            return cipher;
        }
        throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static Cipher zzf() {
        try {
            Cipher cipher = (Cipher) zzadg.zza.zza("AES/GCM-SIV/NoPadding");
            if (zzja.zzc(cipher)) {
                return cipher;
            }
        } catch (GeneralSecurityException unused) {
        }
        Provider provider = zza;
        if (provider == null) {
            return null;
        }
        try {
            Cipher cipher2 = Cipher.getInstance("AES/GCM-SIV/NoPadding", provider);
            if (zzja.zzc(cipher2)) {
                return cipher2;
            }
            return null;
        } catch (GeneralSecurityException unused2) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }
}
