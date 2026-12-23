package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzalx implements zzaim {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private final zzamk zzg = new zzamk(null);
    private final zzamk zzh = new zzamk(null);
    private String zzi;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaim
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("returnSecureToken", true);
        zzamk zzamkVar = this.zzh;
        int i = 0;
        if (!zzamkVar.zza().isEmpty()) {
            List listZza = zzamkVar.zza();
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < listZza.size(); i2++) {
                jSONArray.put(listZza.get(i2));
            }
            jSONObject.put("deleteProvider", jSONArray);
        }
        List listZza2 = this.zzg.zza();
        int size = listZza2.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < listZza2.size(); i3++) {
            String str = (String) listZza2.get(i3);
            switch (str.hashCode()) {
                case -333046776:
                    if (str.equals("DISPLAY_NAME")) {
                        i = 2;
                    }
                    break;
                case 66081660:
                    if (str.equals("EMAIL")) {
                        i = 1;
                    }
                    break;
                case 1939891618:
                    if (str.equals("PHOTO_URL")) {
                        i = 4;
                    }
                    break;
                case 1999612571:
                    if (str.equals("PASSWORD")) {
                        i = 5;
                    }
                    break;
                default:
                    break;
            }
            iArr[i3] = i;
        }
        if (size > 0) {
            JSONArray jSONArray2 = new JSONArray();
            while (i < size) {
                jSONArray2.put(iArr[i]);
                i++;
            }
            jSONObject.put("deleteAttribute", jSONArray2);
        }
        String str2 = this.zza;
        if (str2 != null) {
            jSONObject.put("idToken", str2);
        }
        String str3 = this.zzc;
        if (str3 != null) {
            jSONObject.put("email", str3);
        }
        String str4 = this.zzd;
        if (str4 != null) {
            jSONObject.put("password", str4);
        }
        String str5 = this.zzb;
        if (str5 != null) {
            jSONObject.put("displayName", str5);
        }
        String str6 = this.zzf;
        if (str6 != null) {
            jSONObject.put("photoUrl", str6);
        }
        String str7 = this.zze;
        if (str7 != null) {
            jSONObject.put("oobCode", str7);
        }
        String str8 = this.zzi;
        if (str8 != null) {
            jSONObject.put("tenantId", str8);
        }
        return jSONObject.toString();
    }

    public final zzalx zzb(String str) {
        Preconditions.checkNotEmpty(str);
        this.zzh.zza().add(str);
        return this;
    }

    public final zzalx zzc(String str) {
        if (str == null) {
            this.zzg.zza().add("DISPLAY_NAME");
            return this;
        }
        this.zzb = str;
        return this;
    }

    public final zzalx zzd(String str) {
        if (str == null) {
            this.zzg.zza().add("EMAIL");
            return this;
        }
        this.zzc = str;
        return this;
    }

    public final zzalx zze(String str) {
        this.zza = Preconditions.checkNotEmpty(str);
        return this;
    }

    public final zzalx zzf(String str) {
        this.zze = Preconditions.checkNotEmpty(str);
        return this;
    }

    public final zzalx zzg(String str) {
        if (str == null) {
            this.zzg.zza().add("PASSWORD");
            return this;
        }
        this.zzd = str;
        return this;
    }

    public final zzalx zzh(String str) {
        if (str == null) {
            this.zzg.zza().add("PHOTO_URL");
            return this;
        }
        this.zzf = str;
        return this;
    }

    public final zzalx zzi(String str) {
        this.zzi = str;
        return this;
    }

    public final String zzj() {
        return this.zzb;
    }

    public final String zzk() {
        return this.zzc;
    }

    public final String zzl() {
        return this.zzd;
    }

    public final String zzm() {
        return this.zzf;
    }

    public final boolean zzn(String str) {
        Preconditions.checkNotEmpty(str);
        return this.zzg.zza().contains(str);
    }
}
