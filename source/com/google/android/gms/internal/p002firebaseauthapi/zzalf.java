package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzalf implements zzaim {
    private final String zza;
    private final String zzb = "CLIENT_TYPE_ANDROID";
    private final String zzc = "RECAPTCHA_ENTERPRISE";

    private zzalf(String str, String str2) {
        this.zza = str;
    }

    public static zzalf zzb(String str, String str2) {
        return new zzalf(str, "RECAPTCHA_ENTERPRISE");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaim
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.zza;
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("tenantId", str);
        }
        String str2 = this.zzb;
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("clientType", str2);
        }
        String str3 = this.zzc;
        if (!TextUtils.isEmpty(str3)) {
            jSONObject.put("recaptchaVersion", str3);
        }
        return jSONObject.toString();
    }

    public final String zzc() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zzc;
    }

    public final String zze() {
        return this.zza;
    }
}
