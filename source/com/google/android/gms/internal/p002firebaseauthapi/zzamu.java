package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzamu implements zzaim {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private boolean zzf;
    private String zzg;

    private zzamu() {
    }

    public static zzamu zzb(String str, String str2, boolean z) {
        zzamu zzamuVar = new zzamu();
        zzamuVar.zzb = Preconditions.checkNotEmpty(str);
        zzamuVar.zzc = Preconditions.checkNotEmpty(str2);
        zzamuVar.zzf = z;
        return zzamuVar;
    }

    public static zzamu zzc(String str, String str2, boolean z) {
        zzamu zzamuVar = new zzamu();
        zzamuVar.zza = Preconditions.checkNotEmpty(str);
        zzamuVar.zzd = Preconditions.checkNotEmpty(str2);
        zzamuVar.zzf = z;
        return zzamuVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaim
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(this.zzd)) {
            jSONObject.put("sessionInfo", this.zzb);
            jSONObject.put("code", this.zzc);
        } else {
            jSONObject.put(HintConstants.AUTOFILL_HINT_PHONE_NUMBER, this.zza);
            jSONObject.put("temporaryProof", this.zzd);
        }
        String str = this.zze;
        if (str != null) {
            jSONObject.put("idToken", str);
        }
        if (!this.zzf) {
            jSONObject.put("operation", 2);
        }
        String str2 = this.zzg;
        if (str2 != null) {
            jSONObject.put("tenantId", str2);
        }
        return jSONObject.toString();
    }

    public final void zzd(String str) {
        this.zze = str;
    }

    public final void zze(String str) {
        this.zzg = str;
    }
}
