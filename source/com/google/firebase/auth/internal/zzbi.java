package com.google.firebase.auth.internal;

import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.internal.p002firebaseauthapi.zzaec;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbi {
    private static final Logger zza = new Logger("JSONParser", new String[0]);

    static List zza(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objZzd = jSONArray.get(i);
            if (objZzd instanceof JSONArray) {
                objZzd = zza((JSONArray) objZzd);
            } else if (objZzd instanceof JSONObject) {
                objZzd = zzd((JSONObject) objZzd);
            }
            arrayList.add(objZzd);
        }
        return arrayList;
    }

    public static Map zzb(String str) {
        Preconditions.checkNotEmpty(str);
        List listZzc = com.google.android.gms.internal.p002firebaseauthapi.zzw.zza(com.google.android.gms.internal.p002firebaseauthapi.zzj.zzc('.')).zzc(str);
        if (listZzc.size() < 2) {
            zza.e("Invalid idToken ".concat(String.valueOf(str)), new Object[0]);
            return new HashMap();
        }
        Map mapZzc = zzc(new String(Base64Utils.decodeUrlSafeNoPadding((String) listZzc.get(1)), StandardCharsets.UTF_8));
        return mapZzc == null ? new HashMap() : mapZzc;
    }

    public static Map zzc(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject != JSONObject.NULL) {
                return zzd(jSONObject);
            }
            return null;
        } catch (Exception e) {
            Log.d("JSONParser", "Failed to parse JSONObject into Map.");
            throw new zzaec(e);
        }
    }

    static Map zzd(JSONObject jSONObject) throws JSONException {
        ArrayMap arrayMap = new ArrayMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objZzd = jSONObject.get(next);
            if (objZzd instanceof JSONArray) {
                objZzd = zza((JSONArray) objZzd);
            } else if (objZzd instanceof JSONObject) {
                objZzd = zzd((JSONObject) objZzd);
            }
            arrayMap.put(next, objZzd);
        }
        return arrayMap;
    }
}
