package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzalj {
    public static long zza(String str) {
        Preconditions.checkNotEmpty(str);
        List listZzc = zzw.zza(zzj.zzc('.')).zzc(str);
        if (listZzc.size() < 2) {
            throw new RuntimeException("Invalid idToken ".concat(String.valueOf(str)));
        }
        try {
            zzalk zzalkVarZza = zzalk.zza(new String(Base64Utils.decodeUrlSafeNoPadding((String) listZzc.get(1)), StandardCharsets.UTF_8));
            return zzalkVarZza.zzb().longValue() - zzalkVarZza.zzc().longValue();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Unable to decode token", e);
        }
    }
}
