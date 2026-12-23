package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhc {

    @Nullable
    private zzhe zza;

    @Nullable
    private String zzb;

    @Nullable
    private zzhd zzc;

    @Nullable
    private zzel zzd;

    private zzhc() {
        throw null;
    }

    /* synthetic */ zzhc(zzhf zzhfVar) {
    }

    public final zzhc zza(zzel zzelVar) {
        this.zzd = zzelVar;
        return this;
    }

    public final zzhc zzb(zzhd zzhdVar) {
        this.zzc = zzhdVar;
        return this;
    }

    public final zzhc zzc(String str) {
        this.zzb = str;
        return this;
    }

    public final zzhc zzd(zzhe zzheVar) {
        this.zza = zzheVar;
        return this;
    }

    public final zzhg zze() throws GeneralSecurityException {
        if (this.zza == null) {
            this.zza = zzhe.zzb;
        }
        if (this.zzb == null) {
            throw new GeneralSecurityException("kekUri must be set");
        }
        zzhd zzhdVar = this.zzc;
        if (zzhdVar == null) {
            throw new GeneralSecurityException("dekParsingStrategy must be set");
        }
        zzel zzelVar = this.zzd;
        if (zzelVar == null) {
            throw new GeneralSecurityException("dekParametersForNewKeys must be set");
        }
        if (zzelVar.zza()) {
            throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
        }
        if ((zzhdVar.equals(zzhd.zza) && (zzelVar instanceof zzfu)) || ((zzhdVar.equals(zzhd.zzc) && (zzelVar instanceof zzgl)) || ((zzhdVar.equals(zzhd.zzb) && (zzelVar instanceof zzii)) || ((zzhdVar.equals(zzhd.zzd) && (zzelVar instanceof zzez)) || ((zzhdVar.equals(zzhd.zze) && (zzelVar instanceof zzfj)) || (zzhdVar.equals(zzhd.zzf) && (zzelVar instanceof zzgf))))))) {
            return new zzhg(this.zza, this.zzb, this.zzc, this.zzd, null);
        }
        throw new GeneralSecurityException("Cannot use parsing strategy " + this.zzc.toString() + " when new keys are picked according to " + String.valueOf(this.zzd) + '.');
    }
}
