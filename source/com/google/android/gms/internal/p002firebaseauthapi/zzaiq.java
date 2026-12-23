package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Tasks;
import com.google.common.net.HttpHeaders;
import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.AppCheckTokenResult;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.zzag;
import com.google.firebase.heartbeatinfo.HeartBeatController;
import java.net.URLConnection;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaiq {
    private final Context zza;
    private zzajk zzb;
    private final String zzc;
    private final FirebaseApp zzd;
    private boolean zze = false;
    private String zzf;

    public zzaiq(Context context, FirebaseApp firebaseApp, String str) {
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzd = (FirebaseApp) Preconditions.checkNotNull(firebaseApp);
        this.zzc = String.format("Android/%s/%s", "Fallback", str);
    }

    public final void zza(URLConnection uRLConnection) {
        HeartBeatController heartBeatController;
        String str;
        InteropAppCheckTokenProvider interopAppCheckTokenProvider;
        String token;
        boolean z = this.zze;
        String str2 = this.zzc;
        String strConcat = z ? String.valueOf(str2).concat("/FirebaseUI-Android") : String.valueOf(str2).concat("/FirebaseCore-Android");
        if (this.zzb == null) {
            Context context = this.zza;
            this.zzb = new zzajk(context, context.getPackageName());
        }
        uRLConnection.setRequestProperty("X-Android-Package", this.zzb.zzb());
        uRLConnection.setRequestProperty("X-Android-Cert", this.zzb.zza());
        uRLConnection.setRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, zzair.zza());
        uRLConnection.setRequestProperty("X-Client-Version", strConcat);
        uRLConnection.setRequestProperty("X-Firebase-Locale", this.zzf);
        FirebaseApp firebaseApp = this.zzd;
        uRLConnection.setRequestProperty("X-Firebase-GMPID", firebaseApp.getOptions().getApplicationId());
        zzag zzagVarZzd = zzag.zzd(firebaseApp);
        if (zzagVarZzd == null || (heartBeatController = (HeartBeatController) zzagVarZzd.zzg().get()) == null) {
            str = null;
        } else {
            try {
                str = (String) Tasks.await(heartBeatController.getHeartBeatsHeader());
            } catch (InterruptedException | ExecutionException e) {
                Log.w("LocalRequestInterceptor", "Unable to get heartbeats: ".concat(String.valueOf(e.getMessage())));
                str = null;
            }
        }
        uRLConnection.setRequestProperty("X-Firebase-Client", str);
        zzag zzagVarZzd2 = zzag.zzd(this.zzd);
        if (zzagVarZzd2 == null || (interopAppCheckTokenProvider = (InteropAppCheckTokenProvider) zzagVarZzd2.zzf().get()) == null) {
            token = null;
        } else {
            try {
                AppCheckTokenResult appCheckTokenResult = (AppCheckTokenResult) Tasks.await(interopAppCheckTokenProvider.getToken(false));
                if (appCheckTokenResult.getError() != null) {
                    Log.w("LocalRequestInterceptor", "Error getting App Check token; using placeholder token instead. Error: " + String.valueOf(appCheckTokenResult.getError()));
                }
                token = appCheckTokenResult.getToken();
            } catch (InterruptedException | ExecutionException e2) {
                Log.e("LocalRequestInterceptor", "Unexpected error getting App Check token: ".concat(String.valueOf(e2.getMessage())));
                token = null;
            }
        }
        if (!TextUtils.isEmpty(token)) {
            uRLConnection.setRequestProperty("X-Firebase-AppCheck", token);
        }
        this.zzf = null;
    }

    public final void zzb(String str) {
        this.zze = !TextUtils.isEmpty(str);
    }

    public final void zzc(String str) {
        this.zzf = str;
    }
}
