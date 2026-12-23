package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzez extends zzel {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final zzex zze;
    private final zzew zzf;

    /* synthetic */ zzez(int i, int i2, int i3, int i4, zzex zzexVar, zzew zzewVar, zzey zzeyVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = zzexVar;
        this.zzf = zzewVar;
    }

    public static zzev zzf() {
        return new zzev(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzez)) {
            return false;
        }
        zzez zzezVar = (zzez) obj;
        return zzezVar.zza == this.zza && zzezVar.zzb == this.zzb && zzezVar.zzc == this.zzc && zzezVar.zzd == this.zzd && zzezVar.zze == this.zze && zzezVar.zzf == this.zzf;
    }

    public final int hashCode() {
        return Objects.hash(zzez.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), this.zze, this.zzf);
    }

    public final String toString() {
        zzew zzewVar = this.zzf;
        return "AesCtrHmacAead Parameters (variant: " + String.valueOf(this.zze) + ", hashType: " + String.valueOf(zzewVar) + ", " + this.zzc + "-byte IV, and " + this.zzd + "-byte tags, and " + this.zza + "-byte AES key, and " + this.zzb + "-byte HMAC key)";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zze != zzex.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final int zzd() {
        return this.zzc;
    }

    public final int zze() {
        return this.zzd;
    }

    public final zzew zzg() {
        return this.zzf;
    }

    public final zzex zzh() {
        return this.zze;
    }
}
