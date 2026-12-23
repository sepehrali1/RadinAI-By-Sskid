package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaha extends zzajc {
    private final zzalt zza;

    public zzaha(String str, String str2, String str3, String str4) {
        super(15);
        zzals zzalsVarZzg = zzalt.zzg();
        zzalsVarZzg.zzd(str);
        zzalsVarZzg.zza(str2);
        zzalsVarZzg.zzc(str4);
        zzalsVarZzg.zzb("apple.com");
        zzalsVarZzg.zze(zzaku.ACCESS_TOKEN);
        this.zza = zzalsVarZzg.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final String zza() {
        return "revokeAccessToken";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajc
    public final void zzb() {
        zzl(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final void zzc(TaskCompletionSource taskCompletionSource, zzaia zzaiaVar) {
        this.zzk = new zzajb(this, taskCompletionSource);
        zzaiaVar.zzr(this.zza, this.zzf);
    }
}
