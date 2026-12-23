package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcf {
    private final String zza;
    private final zzanp zzb;
    private final zzcd zzc;
    private final zzce zzd;

    @Nullable
    private final Integer zze;

    private zzcf(String str, zzanp zzanpVar, zzcd zzcdVar, zzce zzceVar, @Nullable Integer num) {
        this.zza = str;
        this.zzb = zzanpVar;
        this.zzc = zzcdVar;
        this.zzd = zzceVar;
        this.zze = num;
    }

    public static zzcf zzc(String str, zzanp zzanpVar, zzcd zzcdVar, zzce zzceVar, @Nullable Integer num) throws GeneralSecurityException {
        if (num != null && zzceVar.equals(zzce.zzd)) {
            throw new GeneralSecurityException("Cannot set idRequirement for OutputPrefixType RAW");
        }
        if (num == null && !zzceVar.equals(zzce.zzd)) {
            throw new GeneralSecurityException("Cannot have null idRequirement unless OutputPrefixType is RAW");
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new GeneralSecurityException("typeURL " + str + " contains non-ascii character at position " + i);
            }
        }
        return new zzcf(str, zzanpVar, zzcdVar, zzceVar, num);
    }

    public final zzcd zza() {
        return this.zzc;
    }

    public final zzce zzb() {
        return this.zzd;
    }

    public final zzanp zzd() {
        return this.zzb;
    }

    @Nullable
    public final Integer zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zza;
    }
}
