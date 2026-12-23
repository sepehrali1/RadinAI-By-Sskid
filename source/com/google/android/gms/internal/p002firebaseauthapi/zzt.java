package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzt extends zzu {
    final /* synthetic */ zzk zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzt(zzw zzwVar, CharSequence charSequence, zzk zzkVar) {
        super(zzwVar, charSequence);
        this.zza = zzkVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzu
    final int zzc(int i) {
        return ((zzm) this.zza).zza.end();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzu
    final int zzd(int i) {
        Matcher matcher = ((zzm) this.zza).zza;
        if (matcher.find(i)) {
            return matcher.start();
        }
        return -1;
    }
}
