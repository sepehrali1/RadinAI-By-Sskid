package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzib extends zzel {
    private final zzia zza;
    private final int zzb;

    private zzib(zzia zziaVar, int i) {
        this.zza = zziaVar;
        this.zzb = i;
    }

    public static zzib zzd(zzia zziaVar, int i) throws GeneralSecurityException {
        if (i < 8 || i > 12) {
            throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
        }
        return new zzib(zziaVar, i);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzib)) {
            return false;
        }
        zzib zzibVar = (zzib) obj;
        return zzibVar.zza == this.zza && zzibVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzib.class, this.zza, Integer.valueOf(this.zzb));
    }

    public final String toString() {
        return "X-AES-GCM Parameters (variant: " + this.zza.toString() + "salt_size_bytes: " + this.zzb + ')';
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zza != zzia.zzb;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final zzia zzc() {
        return this.zza;
    }
}
