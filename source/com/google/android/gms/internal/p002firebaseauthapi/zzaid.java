package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.common.net.HttpHeaders;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.zzap;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaid extends AsyncTask {
    private static final Logger zza = new Logger("FirebaseAuth", "GetAuthDomainTask");
    private final String zzb;
    private final String zzc;
    private final WeakReference zzd;
    private final Uri.Builder zze;
    private final String zzf;
    private final FirebaseApp zzg;

    public zzaid(String str, String str2, Intent intent, FirebaseApp firebaseApp, zzaif zzaifVar) {
        this.zzb = Preconditions.checkNotEmpty(str);
        this.zzg = (FirebaseApp) Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(intent);
        String strCheckNotEmpty = Preconditions.checkNotEmpty(intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY"));
        Uri.Builder builderBuildUpon = Uri.parse(zzaifVar.zzc(strCheckNotEmpty)).buildUpon();
        builderBuildUpon.appendPath("getProjectConfig").appendQueryParameter("key", strCheckNotEmpty).appendQueryParameter("androidPackageName", str).appendQueryParameter("sha1Cert", (String) Preconditions.checkNotNull(str2));
        this.zzc = builderBuildUpon.build().toString();
        this.zzd = new WeakReference(zzaifVar);
        this.zze = zzaifVar.zzb(intent, str, str2);
        this.zzf = intent.getStringExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN");
    }

    static boolean zza(String str) {
        try {
            String host = new URI("https://" + str).getHost();
            return host != null && (host.endsWith("firebaseapp.com") || host.endsWith("web.app"));
        } catch (URISyntaxException e) {
            zza.e("Error parsing URL for auth domain check: " + str + ". " + e.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void onPostExecute(zzaic zzaicVar) {
        String strZzc;
        String strZzd;
        Uri.Builder builder;
        zzaif zzaifVar = (zzaif) this.zzd.get();
        if (zzaicVar != null) {
            strZzc = zzaicVar.zzc();
            strZzd = zzaicVar.zzd();
        } else {
            strZzc = null;
            strZzd = null;
        }
        if (zzaifVar == null) {
            zza.e("An error has occurred: the handler reference has returned null.", new Object[0]);
        } else if (TextUtils.isEmpty(strZzc) || (builder = this.zze) == null) {
            zzaifVar.zze(this.zzb, zzap.zza(strZzd));
        } else {
            builder.authority(strZzc);
            zzaifVar.zzf(builder.build(), this.zzb, FirebaseAuth.getInstance(this.zzg).zzD());
        }
    }

    private static byte[] zzc(InputStream inputStream, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[128];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        String strZza;
        try {
            try {
                URL url = new URL(this.zzc);
                zzaif zzaifVar = (zzaif) this.zzd.get();
                HttpURLConnection httpURLConnectionZzd = zzaifVar.zzd(url);
                httpURLConnectionZzd.addRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json; charset=UTF-8");
                httpURLConnectionZzd.setConnectTimeout(10000);
                httpURLConnectionZzd.setReadTimeout(60000);
                new zzaiq(zzaifVar.zza(), this.zzg, zzaio.zza().zzb()).zza(httpURLConnectionZzd);
                int responseCode = httpURLConnectionZzd.getResponseCode();
                if (responseCode != 200) {
                    try {
                        if (httpURLConnectionZzd.getResponseCode() >= 400) {
                            InputStream errorStream = httpURLConnectionZzd.getErrorStream();
                            strZza = errorStream == null ? "WEB_INTERNAL_ERROR:Could not retrieve the authDomain for this project but did not receive an error response from the network request. Please try again." : zzail.zza(new String(zzc(errorStream, 128)));
                        } else {
                            strZza = null;
                        }
                    } catch (IOException e) {
                        zza.w("Error parsing error message from response body in getErrorMessageFromBody. ".concat(e.toString()), new Object[0]);
                    }
                    zza.e(String.format("Error getting project config. Failed with %s %s", strZza, Integer.valueOf(responseCode)), new Object[0]);
                    return zzaic.zzb(strZza);
                }
                zzale zzaleVar = new zzale();
                zzaleVar.zzb(new String(zzc(httpURLConnectionZzd.getInputStream(), 128)));
                String str = this.zzf;
                if (!TextUtils.isEmpty(str)) {
                    return !zzaleVar.zzc().contains(str) ? zzaic.zzb("UNAUTHORIZED_DOMAIN") : zzaic.zza(str);
                }
                for (String str2 : zzaleVar.zzc()) {
                    if (zza(str2)) {
                        return zzaic.zza(str2);
                    }
                }
                return null;
            } catch (IOException e2) {
                zza.e("IOException occurred: ".concat(String.valueOf(e2.getMessage())), new Object[0]);
                return null;
            }
        } catch (zzagb e3) {
            zza.e("ConversionException encountered: ".concat(String.valueOf(e3.getMessage())), new Object[0]);
            return null;
        } catch (NullPointerException e4) {
            zza.e("Null pointer encountered: ".concat(String.valueOf(e4.getMessage())), new Object[0]);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onCancelled(Object obj) {
        onPostExecute(null);
    }
}
