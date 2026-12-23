package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzadp implements zzwk {
    final zzwk zza;
    final zzwk zzb;

    /* synthetic */ zzadp(zzwk zzwkVar, zzwk zzwkVar2, zzadq zzadqVar) {
        this.zza = zzwkVar;
        this.zzb = zzwkVar2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzwk
    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        return bArr.length <= 64 ? this.zza.zza(bArr, i) : this.zzb.zza(bArr, i);
    }
}
