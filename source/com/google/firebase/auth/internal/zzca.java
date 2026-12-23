package com.google.firebase.auth.internal;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzeh;
import com.google.android.gms.internal.p002firebaseauthapi.zzei;
import com.google.android.gms.internal.p002firebaseauthapi.zzek;
import com.google.android.gms.internal.p002firebaseauthapi.zzql;
import com.google.android.gms.internal.p002firebaseauthapi.zzqn;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzca {
    private static zzca zza;
    private final String zzb;
    private final zzqn zzc;

    private zzca(String str, zzqn zzqnVar) {
        this.zzb = str;
        this.zzc = zzqnVar;
    }

    public static zzca zza(Context context, String str) {
        zzca zzcaVar = zza;
        if (zzcaVar == null || !Objects.equals(zzcaVar.zzb, str)) {
            zza = new zzca(str, zze(context, str));
        }
        return zza;
    }

    private static zzqn zzd(Context context, String str) throws GeneralSecurityException, IOException {
        zzql zzqlVar = new zzql();
        zzqlVar.zze(context, "StorageCryptoKeyset", zzf(str));
        zzqlVar.zzc(zzek.zzb);
        zzqlVar.zzd(String.format("android-keystore://firebear_main_key_id_for_storage_crypto.%s", str));
        return zzqlVar.zzf();
    }

    private static zzqn zze(Context context, String str) {
        try {
            zzei.zza();
            return zzd(context, str);
        } catch (IOException | GeneralSecurityException e) {
            Log.e("FirebearStorageCryptoHelper", "Exception encountered during crypto setup:\n".concat(String.valueOf(e.getMessage())));
            if (!(e instanceof GeneralSecurityException)) {
                return null;
            }
            context.getSharedPreferences(zzf(str), 0).edit().remove("StorageCryptoKeyset").apply();
            try {
                return zzd(context, str);
            } catch (IOException | GeneralSecurityException e2) {
                Log.e("FirebearStorageCryptoHelper", "Exception encountered during second attempt to crypto setup:\n".concat(String.valueOf(e2.getMessage())));
                return null;
            }
        }
    }

    private static String zzf(String str) {
        return String.format("com.google.firebase.auth.api.crypto.%s", str);
    }

    public final String zzb(String str) {
        String str2;
        Preconditions.checkNotNull(str);
        zzqn zzqnVar = this.zzc;
        if (zzqnVar == null) {
            Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to decrypt data");
            return null;
        }
        try {
            synchronized (zzqnVar) {
                str2 = new String(((com.google.android.gms.internal.p002firebaseauthapi.zzax) zzqnVar.zza().zzk(zzeh.zza(), com.google.android.gms.internal.p002firebaseauthapi.zzax.class)).zza(Base64.decode(str, 2), null), StandardCharsets.UTF_8);
            }
            return str2;
        } catch (IllegalArgumentException | GeneralSecurityException e) {
            Log.e("FirebearStorageCryptoHelper", "Exception encountered while decrypting bytes:\n".concat(String.valueOf(e.getMessage())));
            return null;
        }
    }

    public final String zzc(String str) {
        String strEncodeToString;
        Preconditions.checkNotNull(str);
        zzqn zzqnVar = this.zzc;
        if (zzqnVar == null) {
            Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to encrypt data");
            return null;
        }
        try {
            synchronized (zzqnVar) {
                strEncodeToString = Base64.encodeToString(((com.google.android.gms.internal.p002firebaseauthapi.zzax) zzqnVar.zza().zzk(zzeh.zza(), com.google.android.gms.internal.p002firebaseauthapi.zzax.class)).zzb(str.getBytes(StandardCharsets.UTF_8), null), 2);
            }
            return strEncodeToString;
        } catch (GeneralSecurityException e) {
            Log.e("FirebearStorageCryptoHelper", "Exception encountered while encrypting bytes:\n".concat(String.valueOf(e.getMessage())));
            return null;
        }
    }
}
