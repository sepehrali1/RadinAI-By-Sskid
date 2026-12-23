package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhg extends zzel {
    private final zzhe zza;
    private final String zzb;
    private final zzhd zzc;
    private final zzel zzd;

    /* synthetic */ zzhg(zzhe zzheVar, String str, zzhd zzhdVar, zzel zzelVar, zzhf zzhfVar) {
        this.zza = zzheVar;
        this.zzb = str;
        this.zzc = zzhdVar;
        this.zzd = zzelVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhg)) {
            return false;
        }
        zzhg zzhgVar = (zzhg) obj;
        return zzhgVar.zzc.equals(this.zzc) && zzhgVar.zzd.equals(this.zzd) && zzhgVar.zzb.equals(this.zzb) && zzhgVar.zza.equals(this.zza);
    }

    public final int hashCode() {
        return Objects.hash(zzhg.class, this.zzb, this.zzc, this.zzd, this.zza);
    }

    public final String toString() {
        zzhe zzheVar = this.zza;
        zzel zzelVar = this.zzd;
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.zzb + ", dekParsingStrategy: " + String.valueOf(this.zzc) + ", dekParametersForNewKeys: " + String.valueOf(zzelVar) + ", variant: " + String.valueOf(zzheVar) + ')';
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zza != zzhe.zzb;
    }

    public final zzel zzb() {
        return this.zzd;
    }

    public final zzhe zzc() {
        return this.zza;
    }

    public final String zzd() {
        return this.zzb;
    }
}
