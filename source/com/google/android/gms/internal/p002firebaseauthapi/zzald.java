package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.util.Strings;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzald implements zzain {
    private static final String zza = "zzald";
    private String zzb;

    public zzald() {
    }

    public zzald(String str) {
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzain
    public final /* bridge */ /* synthetic */ zzain zza(String str) throws zzagb {
        try {
            this.zzb = Strings.emptyToNull(new JSONObject(str).optString("producerProjectNumber"));
            return this;
        } catch (NullPointerException | JSONException e) {
            throw zzamy.zza(e, zza, str);
        }
    }

    public final String zzb() {
        return this.zzb;
    }
}
