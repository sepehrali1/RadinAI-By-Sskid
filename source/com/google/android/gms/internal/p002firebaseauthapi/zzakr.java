package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzakr implements zzakl {
    private String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;

    zzakr(String str, String str2, String str3, String str4, String str5) {
        this.zza = Preconditions.checkNotEmpty(str);
        this.zzb = Preconditions.checkNotEmpty(str2);
        this.zzc = Preconditions.checkNotEmpty(str3);
        this.zzd = Preconditions.checkNotEmpty(str4);
        this.zze = str5;
    }

    public static zzakr zzc(String str, String str2, String str3, String str4, String str5) {
        return new zzakr(str, str2, str3, str4, str5);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaim
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("idToken", this.zza);
        String str = this.zzb;
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("displayName", str);
        }
        JSONObject jSONObject2 = new JSONObject();
        String str2 = this.zzc;
        if (!TextUtils.isEmpty(str2)) {
            jSONObject2.put("sessionInfo", str2);
        }
        String str3 = this.zzd;
        if (!TextUtils.isEmpty(str3)) {
            jSONObject2.put("verificationCode", str3);
        }
        jSONObject.put("totpVerificationInfo", jSONObject2);
        String str4 = this.zze;
        if (!TextUtils.isEmpty(str4)) {
            jSONObject.put("tenantId", str4);
        }
        return jSONObject.toString();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakl
    public final /* synthetic */ zzakl zzb(String str) {
        this.zza = str;
        return this;
    }
}
