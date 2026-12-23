package com.google.firebase.auth;

import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.internal.zzcg;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaf extends zzad implements zzcg {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaf(FirebaseAuth firebaseAuth) {
        super(firebaseAuth);
        Objects.requireNonNull(firebaseAuth);
    }

    @Override // com.google.firebase.auth.internal.zzav
    public final void zzb(Status status) {
    }
}
