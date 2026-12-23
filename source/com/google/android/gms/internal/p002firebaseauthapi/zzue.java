package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzue extends RuntimeException {
    public zzue(Throwable th) {
        super(th);
    }

    public static Object zza(zzud zzudVar) {
        try {
            return zzudVar.zza();
        } catch (Exception e) {
            throw new zzue(e);
        }
    }
}
