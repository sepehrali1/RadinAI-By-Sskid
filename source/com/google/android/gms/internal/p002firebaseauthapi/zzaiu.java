package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.PhoneAuthProvider;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaiu implements zzaja {
    final /* synthetic */ String zza;

    zzaiu(zzaiz zzaizVar, String str) {
        this.zza = str;
        Objects.requireNonNull(zzaizVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaja
    public final void zza(PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Object... objArr) {
        onVerificationStateChangedCallbacks.onCodeSent(this.zza, PhoneAuthProvider.ForceResendingToken.zza());
    }
}
