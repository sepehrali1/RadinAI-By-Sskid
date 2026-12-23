package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaiv implements zzaja {
    final /* synthetic */ PhoneAuthCredential zza;

    zzaiv(zzaiz zzaizVar, PhoneAuthCredential phoneAuthCredential) {
        this.zza = phoneAuthCredential;
        Objects.requireNonNull(zzaizVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaja
    public final void zza(PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Object... objArr) {
        onVerificationStateChangedCallbacks.onVerificationCompleted(this.zza);
    }
}
