package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzn extends zzl implements Serializable {
    private final Pattern zza;

    public final String toString() {
        return this.zza.toString();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzl
    public final zzk zza(CharSequence charSequence) {
        return new zzm(this.zza.matcher(charSequence));
    }

    zzn(Pattern pattern) {
        pattern.getClass();
        this.zza = pattern;
    }
}
