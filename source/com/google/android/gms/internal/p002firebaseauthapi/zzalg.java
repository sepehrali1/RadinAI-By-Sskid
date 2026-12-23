package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Strings;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzalg implements zzain {
    private static final String zza = "zzalg";
    private String zzb;
    private zzah zzc;

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzain
    public final /* bridge */ /* synthetic */ zzain zza(String str) throws zzagb {
        zzah zzahVarZzh;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.zzb = Strings.emptyToNull(jSONObject.optString("recaptchaKey"));
            if (jSONObject.has("recaptchaEnforcementState")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recaptchaEnforcementState");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    zzahVarZzh = zzah.zzh();
                } else {
                    zzae zzaeVar = new zzae();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        zzaeVar.zzb(jSONObject2 == null ? new zzakb(null, null) : new zzakb(Strings.emptyToNull(jSONObject2.optString("provider")), Strings.emptyToNull(jSONObject2.optString("enforcementState"))));
                    }
                    zzahVarZzh = zzaeVar.zzc();
                }
                this.zzc = zzahVarZzh;
            }
            return this;
        } catch (NullPointerException | JSONException e) {
            throw zzamy.zza(e, zza, str);
        }
    }

    public final String zzb(String str) {
        Preconditions.checkNotEmpty(str);
        zzah zzahVar = this.zzc;
        if (zzahVar == null || zzahVar.isEmpty()) {
            return null;
        }
        zzah zzahVar2 = this.zzc;
        int size = zzahVar2.size();
        for (int i = 0; i < size; i++) {
            zzalp zzalpVar = (zzalp) zzahVar2.get(i);
            String strZza = zzalpVar.zza();
            String strZzb = zzalpVar.zzb();
            if (strZza != null && strZzb != null && strZzb.equals(str)) {
                return zzalpVar.zza();
            }
        }
        return null;
    }

    public final String zzc() {
        return this.zzb;
    }
}
