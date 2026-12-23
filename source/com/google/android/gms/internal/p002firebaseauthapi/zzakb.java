package com.google.android.gms.internal.p002firebaseauthapi;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzakb extends zzalp {
    private final String zza;
    private final String zzb;

    zzakb(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzalp) {
            zzalp zzalpVar = (zzalp) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzalpVar.zzb()) : zzalpVar.zzb() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(zzalpVar.zza()) : zzalpVar.zza() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        return "RecaptchaEnforcementState{provider=" + this.zza + ", enforcementState=" + this.zzb + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalp
    final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalp
    final String zzb() {
        return this.zza;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }
}
