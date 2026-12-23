package com.google.android.gms.internal.p002firebaseauthapi;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzake extends zzalt {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final zzaku zzd;
    private final String zze;

    /* synthetic */ zzake(String str, String str2, String str3, zzaku zzakuVar, String str4, zzakd zzakdVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = zzakuVar;
        this.zze = str4;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzalt) {
            zzalt zzaltVar = (zzalt) obj;
            if (this.zza.equals(zzaltVar.zzd()) && ((str = this.zzb) != null ? str.equals(zzaltVar.zze()) : zzaltVar.zze() == null) && this.zzc.equals(zzaltVar.zzf()) && this.zzd.equals(zzaltVar.zzb()) && this.zze.equals(zzaltVar.zzc())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        String str = this.zzb;
        return this.zze.hashCode() ^ (((((((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode()) * 1000003);
    }

    public final String toString() {
        return "RevokeTokenRequest{providerId=" + this.zza + ", tenantId=" + this.zzb + ", token=" + this.zzc + ", tokenType=" + this.zzd.toString() + ", idToken=" + this.zze + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalt
    public final zzaku zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalt
    public final String zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalt
    public final String zzd() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalt
    public final String zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalt
    public final String zzf() {
        return this.zzc;
    }
}
