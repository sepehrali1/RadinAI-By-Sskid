package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzail {
    public static final /* synthetic */ int zza = 0;

    private zzail() {
    }

    public static String zza(String str) throws zzagb {
        if (str.isEmpty()) {
            return null;
        }
        try {
            zzakf zzakfVar = new zzakf();
            zzakfVar.zzb(str);
            if (zzakfVar.zzd()) {
                return zzakfVar.zzc();
            }
            throw new zzagb("No error message: " + str);
        } catch (Exception e) {
            throw new zzagb("Json conversion failed! ".concat(String.valueOf(e.getMessage())), e);
        }
    }
}
