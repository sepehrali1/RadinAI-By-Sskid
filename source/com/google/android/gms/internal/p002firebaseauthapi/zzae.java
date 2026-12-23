package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzae extends zzab {
    public zzae() {
        super(4);
    }

    public final zzae zzb(Object obj) {
        int length = this.zza.length;
        int iZza = zzab.zza(length, this.zzb + 1);
        if (iZza > length || this.zzc) {
            this.zza = Arrays.copyOf(this.zza, iZza);
            this.zzc = false;
        }
        Object[] objArr = this.zza;
        int i = this.zzb;
        this.zzb = i + 1;
        objArr[i] = obj;
        return this;
    }

    public final zzah zzc() {
        this.zzc = true;
        return zzah.zzg(this.zza, this.zzb);
    }
}
