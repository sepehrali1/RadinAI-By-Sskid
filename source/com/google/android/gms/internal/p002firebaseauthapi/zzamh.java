package com.google.android.gms.internal.p002firebaseauthapi;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzamh extends zzamd {
    private static final String zza = "zzamh";
    private String zzb;

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamd, com.google.android.gms.internal.p002firebaseauthapi.zzain
    public final /* bridge */ /* synthetic */ zzain zza(String str) throws zzagb {
        zzd(str);
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamd
    /* JADX INFO: renamed from: zzb */
    public final /* bridge */ /* synthetic */ zzamd zza(String str) throws zzagb {
        zzd(str);
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamd
    public final String zzc() {
        return this.zzb;
    }

    public final zzamh zzd(String str) throws zzagb {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("phoneSessionInfo");
            if (jSONObjectOptJSONObject != null) {
                this.zzb = zzx.zza(jSONObjectOptJSONObject.optString("sessionInfo"));
            }
            return this;
        } catch (NullPointerException | JSONException e) {
            throw zzamy.zza(e, zza, str);
        }
    }
}
