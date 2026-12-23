package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzadr implements zzwk {
    public static zzwk zzb(zzwi zzwiVar) throws GeneralSecurityException {
        zzwk zzwkVarZzb = zzwo.zzb(zzwiVar);
        try {
            return new zzadp(zzwkVarZzb, zzwp.zzb(zzwiVar), null);
        } catch (GeneralSecurityException unused) {
            return zzwkVarZzb;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzwk
    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        throw null;
    }
}
