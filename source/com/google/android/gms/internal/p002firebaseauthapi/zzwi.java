package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwi extends zzwl {
    private final zzwj zza;
    private final zzaeb zzb;

    private zzwi(zzwj zzwjVar, zzaeb zzaebVar) {
        this.zza = zzwjVar;
        this.zzb = zzaebVar;
    }

    public static zzwi zzc(zzwj zzwjVar, zzaeb zzaebVar) throws GeneralSecurityException {
        if (zzwjVar.zzb() == zzaebVar.zza()) {
            return new zzwi(zzwjVar, zzaebVar);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzwl, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    @Nullable
    public final Integer zzb() {
        return null;
    }

    public final zzaeb zzd() {
        return this.zzb;
    }
}
