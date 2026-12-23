package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.util.Strings;
import com.google.firebase.auth.zzaq;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzakx implements zzain {
    private static final String zza = "zzakx";
    private zzakz zzb;

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzain
    public final /* bridge */ /* synthetic */ zzain zza(String str) throws zzagb {
        zzakz zzakzVar;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("users")) {
                this.zzb = new zzakz();
                return this;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("users");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                zzakzVar = new zzakz(new ArrayList());
            } else {
                ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                boolean z = false;
                int i = 0;
                while (i < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    arrayList.add(jSONObject2 == null ? new zzaky() : new zzaky(Strings.emptyToNull(jSONObject2.optString("localId", null)), Strings.emptyToNull(jSONObject2.optString("email", null)), jSONObject2.optBoolean("emailVerified", z), Strings.emptyToNull(jSONObject2.optString("displayName", null)), Strings.emptyToNull(jSONObject2.optString("photoUrl", null)), zzalo.zza(jSONObject2.optJSONArray("providerUserInfo")), Strings.emptyToNull(jSONObject2.optString("rawPassword", null)), Strings.emptyToNull(jSONObject2.optString(HintConstants.AUTOFILL_HINT_PHONE_NUMBER, null)), jSONObject2.optLong("createdAt", 0L), jSONObject2.optLong("lastLoginAt", 0L), false, null, zzalm.zzg(jSONObject2.optJSONArray("mfaInfo")), zzaq.zza(jSONObject2.optJSONArray("passkeyInfo"))));
                    i++;
                    z = false;
                }
                zzakzVar = new zzakz(arrayList);
            }
            this.zzb = zzakzVar;
            return this;
        } catch (NullPointerException | JSONException e) {
            throw zzamy.zza(e, zza, str);
        }
    }

    public final List zzb() {
        return this.zzb.zza();
    }
}
