package com.google.firebase.auth.internal;

import com.google.android.gms.common.api.internal.BackgroundDetector;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzcd implements BackgroundDetector.BackgroundStateChangeListener {
    final /* synthetic */ zzce zza;

    zzcd(zzce zzceVar) {
        Objects.requireNonNull(zzceVar);
        this.zza = zzceVar;
    }

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    public final void onBackgroundStateChanged(boolean z) {
        zzce zzceVar = this.zza;
        if (z) {
            zzceVar.zzc = true;
            zzceVar.zzc();
        } else {
            zzceVar.zzc = false;
            if (zzceVar.zzg()) {
                zzceVar.zzb.zzd();
            }
        }
    }
}
