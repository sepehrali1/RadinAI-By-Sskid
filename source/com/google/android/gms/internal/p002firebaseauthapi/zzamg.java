package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzamg implements zzamc {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private zzaka zzg;

    private zzamg(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.zza = Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty("phone");
        this.zzb = str3;
        this.zzc = str4;
        this.zzd = str5;
        this.zze = str6;
        this.zzf = str7;
    }

    public static zzamg zzb(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Preconditions.checkNotEmpty(str2);
        return new zzamg(str, "phone", str2, str3, str4, str5, str6, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaim
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("idToken", this.zza);
        jSONObject.put("mfaProvider", 1);
        String str = this.zzb;
        if (str != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(HintConstants.AUTOFILL_HINT_PHONE_NUMBER, str);
            String str2 = this.zzd;
            if (!TextUtils.isEmpty(str2)) {
                jSONObject2.put("recaptchaToken", str2);
            }
            String str3 = this.zze;
            if (!TextUtils.isEmpty(str3)) {
                jSONObject2.put("playIntegrityToken", str3);
            }
            zzaka zzakaVar = this.zzg;
            if (zzakaVar != null) {
                jSONObject2.put("autoRetrievalInfo", zzakaVar.zza());
            }
            String str4 = this.zzf;
            if (str4 != null) {
                zzamy.zzc(jSONObject2, "captchaResponse", str4);
            } else {
                jSONObject2.put("clientType", "CLIENT_TYPE_ANDROID");
            }
            jSONObject.put("phoneEnrollmentInfo", jSONObject2);
        }
        if (!TextUtils.isEmpty(null)) {
            jSONObject.put("tenantId", (Object) null);
        }
        return jSONObject.toString();
    }

    public final String zzc() {
        return this.zzc;
    }

    public final void zzd(zzaka zzakaVar) {
        this.zzg = zzakaVar;
    }
}
