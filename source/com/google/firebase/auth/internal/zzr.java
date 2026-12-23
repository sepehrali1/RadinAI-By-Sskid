package com.google.firebase.auth.internal;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzcm;
import com.google.android.gms.internal.p002firebaseauthapi.zznt;
import com.google.android.gms.internal.p002firebaseauthapi.zznu;
import com.google.android.gms.internal.p002firebaseauthapi.zznz;
import com.google.android.gms.internal.p002firebaseauthapi.zzql;
import com.google.android.gms.internal.p002firebaseauthapi.zzqn;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzr {
    private static zzr zza;
    private final String zzb;
    private final zzqn zzc;

    private zzr(Context context, String str, boolean z) {
        zzqn zzqnVarZzf;
        this.zzb = str;
        try {
            zznu.zza();
            zzql zzqlVar = new zzql();
            zzqlVar.zze(context, "GenericIdpKeyset", String.format("com.google.firebase.auth.api.crypto.%s", str));
            zzqlVar.zzc(zznz.zza);
            zzqlVar.zzd(String.format("android-keystore://firebear_master_key_id.%s", str));
            zzqnVarZzf = zzqlVar.zzf();
        } catch (IOException | GeneralSecurityException e) {
            Log.e("FirebearCryptoHelper", "Exception encountered during crypto setup:\n".concat(String.valueOf(e.getMessage())));
            zzqnVarZzf = null;
        }
        this.zzc = zzqnVarZzf;
    }

    public static zzr zza(Context context, String str) {
        zzr zzrVar = zza;
        if (zzrVar == null || !Objects.equals(zzrVar.zzb, str)) {
            zza = new zzr(context, str, true);
        }
        return zza;
    }

    public final String zzb(String str) {
        String str2;
        zzqn zzqnVar = this.zzc;
        if (zzqnVar == null) {
            Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to decrypt payload");
            return null;
        }
        try {
            synchronized (zzqnVar) {
                str2 = new String(((com.google.android.gms.internal.p002firebaseauthapi.zzbd) zzqnVar.zza().zzk(zznt.zza(), com.google.android.gms.internal.p002firebaseauthapi.zzbd.class)).zza(Base64.decode(str, 8), null), StandardCharsets.UTF_8);
            }
            return str2;
        } catch (GeneralSecurityException e) {
            Log.e("FirebearCryptoHelper", "Exception encountered while decrypting bytes:\n".concat(String.valueOf(e.getMessage())));
            return null;
        }
    }

    public final String zzc() {
        zzqn zzqnVar = this.zzc;
        if (zzqnVar == null) {
            Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to get Public key");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        com.google.android.gms.internal.p002firebaseauthapi.zzbv zzbvVarZza = com.google.android.gms.internal.p002firebaseauthapi.zzba.zza(byteArrayOutputStream);
        try {
            synchronized (zzqnVar) {
                com.google.android.gms.internal.p002firebaseauthapi.zzby.zzc(zzqnVar.zza().zzh(), zzbvVarZza, zzcm.zza());
            }
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 8);
        } catch (IOException | GeneralSecurityException e) {
            Log.e("FirebearCryptoHelper", "Exception encountered when attempting to get Public Key:\n".concat(String.valueOf(e.getMessage())));
            return null;
        }
    }
}
