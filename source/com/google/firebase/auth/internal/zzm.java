package com.google.firebase.auth.internal;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzm extends zzi {
    private String zza;
    private String zzb;
    private String zzc;

    zzm() {
    }

    @Override // com.google.firebase.auth.internal.zzi
    public final zzi zza(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.firebase.auth.internal.zzi
    public final zzi zzb(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.firebase.auth.internal.zzi
    public final zzi zzc(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.firebase.auth.internal.zzi
    public final zzj zzd() {
        return new zzo(this.zza, this.zzb, this.zzc, null);
    }
}
