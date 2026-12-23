package com.google.android.gms.internal.p002firebaseauthapi;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzamd implements zzain {
    private static final String zza = "zzamd";

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzain
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public zzamd zza(String str) throws zzagb {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optJSONObject("phoneSessionInfo") != null) {
                zzamh zzamhVar = new zzamh();
                zzamhVar.zzd(str);
                return zzamhVar;
            }
            if (jSONObject.optJSONObject("totpSessionInfo") == null) {
                throw new IllegalArgumentException("Missing phoneSessionInfo or totpSessionInfo.");
            }
            zzamj zzamjVar = new zzamj();
            zzamjVar.zzg(str);
            return zzamjVar;
        } catch (NullPointerException | JSONException e) {
            throw zzamy.zza(e, zza, str);
        }
    }

    public String zzc() {
        return null;
    }
}
