package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.PhoneAuthProvider;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaix implements zzaja {
    final /* synthetic */ Status zza;

    zzaix(zzaiz zzaizVar, Status status) {
        this.zza = status;
        Objects.requireNonNull(zzaizVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaja
    public final void zza(PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Object... objArr) {
        onVerificationStateChangedCallbacks.onVerificationFailed(zzaib.zza(this.zza));
    }
}
