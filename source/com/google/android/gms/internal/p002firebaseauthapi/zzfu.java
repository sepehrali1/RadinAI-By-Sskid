package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfu extends zzel {
    private final int zza;
    private final int zzb = 12;
    private final int zzc = 16;
    private final zzfs zzd;

    /* synthetic */ zzfu(int i, int i2, int i3, zzfs zzfsVar, zzft zzftVar) {
        this.zza = i;
        this.zzd = zzfsVar;
    }

    public static zzfr zzc() {
        return new zzfr(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzfu)) {
            return false;
        }
        zzfu zzfuVar = (zzfu) obj;
        if (zzfuVar.zza == this.zza) {
            int i = zzfuVar.zzb;
            int i2 = zzfuVar.zzc;
            if (zzfuVar.zzd == this.zzd) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(zzfu.class, Integer.valueOf(this.zza), 12, 16, this.zzd);
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + String.valueOf(this.zzd) + ", 12-byte IV, 16-byte tag, and " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zzd != zzfs.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzfs zzd() {
        return this.zzd;
    }
}
