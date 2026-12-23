package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzj {
    protected zzj() {
    }

    public static zzj zzc(char c) {
        return new zzg(c);
    }

    public abstract boolean zza(char c);

    public int zzb(CharSequence charSequence, int i) {
        int length = charSequence.length();
        zzp.zzb(i, length, "index");
        while (i < length) {
            if (zza(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
