package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzakc extends zzals {
    private String zza;
    private String zzb;
    private String zzc;
    private zzaku zzd;
    private String zze;

    zzakc() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzals
    public final zzals zza(String str) {
        if (str == null) {
            throw new NullPointerException("Null idToken");
        }
        this.zze = str;
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzals
    public final zzals zzb(String str) {
        this.zza = "apple.com";
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzals
    public final zzals zzc(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzals
    public final zzals zzd(String str) {
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzals
    public final zzals zze(zzaku zzakuVar) {
        this.zzd = zzakuVar;
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzals
    public final zzalt zzf() {
        String str;
        zzaku zzakuVar;
        String str2;
        String str3 = this.zza;
        if (str3 != null && (str = this.zzc) != null && (zzakuVar = this.zzd) != null && (str2 = this.zze) != null) {
            return new zzake(str3, this.zzb, str, zzakuVar, str2, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" providerId");
        }
        if (this.zzc == null) {
            sb.append(" token");
        }
        if (this.zzd == null) {
            sb.append(" tokenType");
        }
        if (this.zze == null) {
            sb.append(" idToken");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
