package com.google.firebase.auth.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.p002firebaseauthapi.zzaec;
import com.google.android.gms.internal.p002firebaseauthapi.zzalh;
import com.google.android.gms.internal.p002firebaseauthapi.zzaml;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuthProvider;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.TotpMultiFactorGenerator;
import com.google.firebase.auth.TotpMultiFactorInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzcb {
    private final Context zza;
    private final String zzb;
    private final SharedPreferences zzc;
    private final Logger zzd;

    public zzcb(Context context, String str) {
        Preconditions.checkNotNull(context);
        String strCheckNotEmpty = Preconditions.checkNotEmpty(str);
        this.zzb = strCheckNotEmpty;
        Context applicationContext = context.getApplicationContext();
        this.zza = applicationContext;
        this.zzc = applicationContext.getSharedPreferences(String.format("com.google.firebase.auth.api.Store.%s", strCheckNotEmpty), 0);
        this.zzd = new Logger("StorageHelpers", new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final zzae zzg(JSONObject jSONObject) {
        zzae zzaeVar;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        Object obj;
        Object totpMultiFactorInfo;
        zzag zzagVar;
        zzae zzaeVar2 = null;
        try {
            String string = jSONObject.getString("cachedTokenState");
            String string2 = jSONObject.getString("applicationName");
            boolean z = jSONObject.getBoolean("anonymous");
            String str = ExifInterface.GPS_MEASUREMENT_2D;
            String string3 = jSONObject.getString("version");
            if (string3 != null) {
                str = string3;
            }
            JSONArray jSONArray3 = jSONObject.getJSONArray("userInfos");
            int length = jSONArray3.length();
            if (length == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(length);
            int i = 0;
            while (i < length) {
                zzaeVar = zzaeVar2;
                try {
                    try {
                        String string4 = jSONArray3.getString(i);
                        Parcelable.Creator<zzaa> creator = zzaa.CREATOR;
                        try {
                            JSONObject jSONObject2 = new JSONObject(string4);
                            arrayList.add(new zzaa(jSONObject2.optString("userId"), jSONObject2.optString("providerId"), jSONObject2.optString("email"), jSONObject2.optString(HintConstants.AUTOFILL_HINT_PHONE_NUMBER), jSONObject2.optString("displayName"), jSONObject2.optString("photoUrl"), jSONObject2.optBoolean("isEmailVerified"), jSONObject2.optString("rawUserInfo")));
                            i++;
                            zzaeVar2 = zzaeVar;
                        } catch (JSONException e) {
                            Log.d("DefaultAuthUserInfo", "Failed to unpack UserInfo from JSON");
                            throw new zzaec(e);
                        }
                    } catch (JSONException e2) {
                        e = e2;
                    }
                } catch (zzaec e3) {
                    e = e3;
                } catch (ArrayIndexOutOfBoundsException e4) {
                    e = e4;
                } catch (IllegalArgumentException e5) {
                    e = e5;
                }
            }
            zzae zzaeVar3 = zzaeVar2;
            zzae zzaeVar4 = new zzae(FirebaseApp.getInstance(string2), arrayList);
            if (!TextUtils.isEmpty(string)) {
                zzaeVar4.zzi(zzalh.zzd(string));
            }
            if (!z) {
                zzaeVar4.zzo();
            }
            zzaeVar4.zzn(str);
            if (jSONObject.has("userMetadata")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("userMetadata");
                Parcelable.Creator<zzag> creator2 = zzag.CREATOR;
                if (jSONObject3 == null) {
                    zzagVar = zzaeVar3;
                } else {
                    try {
                        zzagVar = new zzag(jSONObject3.getLong("lastSignInTimestamp"), jSONObject3.getLong("creationTimestamp"));
                    } catch (JSONException unused) {
                        zzagVar = zzaeVar3;
                    }
                }
                if (zzagVar != 0) {
                    zzaeVar4.zzt(zzagVar);
                }
            }
            if (jSONObject.has("userMultiFactorInfo") && (jSONArray2 = jSONObject.getJSONArray("userMultiFactorInfo")) != null) {
                List arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject4 = new JSONObject(jSONArray2.getString(i2));
                    String strOptString = jSONObject4.optString(MultiFactorInfo.FACTOR_ID_KEY);
                    if ("phone".equals(strOptString)) {
                        Parcelable.Creator<PhoneMultiFactorInfo> creator3 = PhoneMultiFactorInfo.CREATOR;
                        if (!jSONObject4.has("enrollmentTimestamp")) {
                            throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a PhoneMultiFactorInfo instance.");
                        }
                        totpMultiFactorInfo = new PhoneMultiFactorInfo(jSONObject4.optString("uid"), jSONObject4.optString("displayName"), jSONObject4.optLong("enrollmentTimestamp"), jSONObject4.optString(HintConstants.AUTOFILL_HINT_PHONE_NUMBER));
                    } else {
                        if (Objects.equals(strOptString, TotpMultiFactorGenerator.FACTOR_ID)) {
                            Parcelable.Creator<TotpMultiFactorInfo> creator4 = TotpMultiFactorInfo.CREATOR;
                            if (!jSONObject4.has("enrollmentTimestamp")) {
                                throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
                            }
                            long jOptLong = jSONObject4.optLong("enrollmentTimestamp");
                            if (jSONObject4.opt("totpInfo") == null) {
                                throw new IllegalArgumentException("A totpInfo is required to build a TotpMultiFactorInfo instance.");
                            }
                            totpMultiFactorInfo = new TotpMultiFactorInfo(jSONObject4.optString("uid"), jSONObject4.optString("displayName"), jOptLong, new zzaml());
                        } else {
                            obj = zzaeVar3;
                        }
                        arrayList2.add(obj);
                    }
                    obj = totpMultiFactorInfo;
                    arrayList2.add(obj);
                }
                zzaeVar4.zzk(arrayList2);
            }
            if (jSONObject.has("passkeyInfo") && (jSONArray = jSONObject.getJSONArray("passkeyInfo")) != null) {
                List arrayList3 = new ArrayList();
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    arrayList3.add(com.google.firebase.auth.zzaq.zzb(new JSONObject(jSONArray.getString(i3))));
                }
                zzaeVar4.zzj(arrayList3);
            }
            return zzaeVar4;
        } catch (zzaec | ArrayIndexOutOfBoundsException | IllegalArgumentException | JSONException e6) {
            e = e6;
            zzaeVar = null;
        }
        this.zzd.wtf(e);
        return zzaeVar;
    }

    private final String zzh(String str) {
        String string = this.zzc.getString(str, null);
        if (string != null) {
            return string.startsWith("ENCRYPTED:") ? zzca.zza(this.zza, this.zzb).zzb(string.substring(10)) : string;
        }
        return null;
    }

    private final void zzi(String str) {
        this.zzc.edit().remove(str).apply();
    }

    private final void zzj(String str, String str2) {
        String strZzc = zzca.zza(this.zza, this.zzb).zzc(str2);
        if (strZzc != null) {
            SharedPreferences sharedPreferences = this.zzc;
            sharedPreferences.edit().putString(str, "ENCRYPTED:".concat(strZzc)).apply();
        }
    }

    public final FirebaseUser zza() {
        String strZzh = zzh("com.google.firebase.auth.FIREBASE_USER");
        if (TextUtils.isEmpty(strZzh)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strZzh);
            if (jSONObject.has("type") && "com.google.firebase.auth.internal.DefaultFirebaseUser".equalsIgnoreCase(jSONObject.optString("type"))) {
                return zzg(jSONObject);
            }
        } catch (Exception unused) {
            this.zzd.i("Failed to restore user data from persistent storage.", new Object[0]);
        }
        return null;
    }

    public final zzalh zzb(FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(firebaseUser);
        String strZzh = zzh(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", firebaseUser.getUid()));
        if (strZzh == null) {
            return null;
        }
        try {
            return zzalh.zzd(strZzh);
        } catch (zzaec unused) {
            this.zzd.i("Failed to restore token data from persistent storage.", new Object[0]);
            return null;
        }
    }

    public final void zzc() {
        zzi("com.google.firebase.auth.FIREBASE_USER");
    }

    public final void zzd(FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(firebaseUser);
        zzi(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", firebaseUser.getUid()));
    }

    public final void zze(FirebaseUser firebaseUser) {
        String string;
        Preconditions.checkNotNull(firebaseUser);
        JSONObject jSONObject = new JSONObject();
        if (firebaseUser instanceof zzae) {
            zzae zzaeVar = (zzae) firebaseUser;
            try {
                jSONObject.put("cachedTokenState", zzaeVar.zzf());
                jSONObject.put("applicationName", zzaeVar.zza().getName());
                jSONObject.put("type", "com.google.firebase.auth.internal.DefaultFirebaseUser");
                if (zzaeVar.zzq() != null) {
                    JSONArray jSONArray = new JSONArray();
                    List listZzq = zzaeVar.zzq();
                    int size = listZzq.size();
                    if (listZzq.size() > 30) {
                        this.zzd.w("Provider user info list size larger than max size, truncating list to %d. Actual list size: %d", 30, Integer.valueOf(listZzq.size()));
                        size = 30;
                    }
                    boolean zEquals = false;
                    for (int i = 0; i < size; i++) {
                        zzaa zzaaVar = (zzaa) listZzq.get(i);
                        zEquals |= zzaaVar.getProviderId().equals(FirebaseAuthProvider.PROVIDER_ID);
                        if (i == size - 1 && !zEquals) {
                            break;
                        }
                        jSONArray.put(zzaaVar.zzb());
                    }
                    if (!zEquals) {
                        int i2 = size - 1;
                        while (true) {
                            if (i2 >= listZzq.size() || i2 < 0) {
                                Logger logger = this.zzd;
                                logger.w("Malformed user object! No Firebase Auth provider id found. Provider user info list size: %d, trimmed size: %d", Integer.valueOf(listZzq.size()), Integer.valueOf(size));
                                if (listZzq.size() >= 5) {
                                    break;
                                }
                                StringBuilder sb = new StringBuilder("Provider user info list:\n");
                                Iterator it = listZzq.iterator();
                                while (it.hasNext()) {
                                    sb.append(String.format("Provider - %s\n", ((zzaa) it.next()).getProviderId()));
                                }
                                logger.w(sb.toString(), new Object[0]);
                                break;
                            }
                            zzaa zzaaVar2 = (zzaa) listZzq.get(i2);
                            if (zzaaVar2.getProviderId().equals(FirebaseAuthProvider.PROVIDER_ID)) {
                                jSONArray.put(zzaaVar2.zzb());
                                break;
                            } else {
                                if (i2 == listZzq.size() - 1) {
                                    jSONArray.put(zzaaVar2.zzb());
                                }
                                i2++;
                            }
                        }
                    }
                    jSONObject.put("userInfos", jSONArray);
                }
                jSONObject.put("anonymous", zzaeVar.isAnonymous());
                jSONObject.put("version", ExifInterface.GPS_MEASUREMENT_2D);
                if (zzaeVar.getMetadata() != null) {
                    jSONObject.put("userMetadata", ((zzag) zzaeVar.getMetadata()).zza());
                }
                List<MultiFactorInfo> enrolledFactors = new zzaj(zzaeVar).getEnrolledFactors();
                if (!enrolledFactors.isEmpty()) {
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i3 = 0; i3 < enrolledFactors.size(); i3++) {
                        jSONArray2.put(enrolledFactors.get(i3).toJson());
                    }
                    jSONObject.put("userMultiFactorInfo", jSONArray2);
                }
                List listZzg = zzaeVar.zzg();
                if (listZzg != null && !listZzg.isEmpty()) {
                    JSONArray jSONArray3 = new JSONArray();
                    for (int i4 = 0; i4 < listZzg.size(); i4++) {
                        jSONArray3.put(com.google.firebase.auth.zzaq.zzc((com.google.firebase.auth.zzaq) listZzg.get(i4)));
                    }
                    jSONObject.put("passkeyInfo", jSONArray3);
                }
                string = jSONObject.toString();
            } catch (Exception e) {
                this.zzd.wtf("Failed to turn object into JSON", e, new Object[0]);
                throw new zzaec(e);
            }
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        zzj("com.google.firebase.auth.FIREBASE_USER", string);
    }

    public final void zzf(FirebaseUser firebaseUser, zzalh zzalhVar) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzalhVar);
        zzj(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", firebaseUser.getUid()), zzalhVar.zzh());
    }
}
