package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import com.google.common.net.HttpHeaders;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzajj {
    public static void zza(String str, zzajh zzajhVar, zzain zzainVar, zzaiq zzaiqVar) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(60000);
            zzaiqVar.zza(httpURLConnection);
            zzc(httpURLConnection, zzajhVar, zzainVar);
        } catch (SocketTimeoutException unused) {
            zzajhVar.zza("TIMEOUT");
        } catch (UnknownHostException unused2) {
            zzajhVar.zza("<<Network Error>>");
        } catch (IOException e) {
            zzajhVar.zza(e.getMessage());
        }
    }

    public static void zzb(String str, zzaim zzaimVar, zzajh zzajhVar, zzain zzainVar, zzaiq zzaiqVar) {
        try {
            Preconditions.checkNotNull(zzaimVar);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoOutput(true);
            byte[] bytes = zzaimVar.zza().getBytes(Charset.defaultCharset());
            int length = bytes.length;
            httpURLConnection.setFixedLengthStreamingMode(length);
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(60000);
            zzaiqVar.zza(httpURLConnection);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream(), length);
            try {
                bufferedOutputStream.write(bytes, 0, length);
                bufferedOutputStream.close();
                zzc(httpURLConnection, zzajhVar, zzainVar);
            } catch (Throwable th) {
                try {
                    bufferedOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (NullPointerException e) {
            e = e;
            zzajhVar.zza(e.getMessage());
        } catch (SocketTimeoutException unused) {
            zzajhVar.zza("TIMEOUT");
        } catch (UnknownHostException unused2) {
            zzajhVar.zza("<<Network Error>>");
        } catch (IOException e2) {
            e = e2;
            zzajhVar.zza(e.getMessage());
        } catch (JSONException e3) {
            e = e3;
            zzajhVar.zza(e.getMessage());
        }
    }

    private static void zzc(HttpURLConnection httpURLConnection, zzajh zzajhVar, zzain zzainVar) {
        zzain zzainVarZza;
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                InputStream inputStream = zzd(responseCode) ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                bufferedReader.close();
                String string = sb.toString();
                if (zzd(responseCode)) {
                    int i = zzail.zza;
                    if (zzainVar == null) {
                        zzainVarZza = null;
                    } else {
                        try {
                            zzainVarZza = zzainVar.zza(string);
                        } catch (Exception e) {
                            throw new zzagb("Json conversion failed! ".concat(String.valueOf(e.getMessage())), e);
                        }
                    }
                    zzajhVar.zzb(zzainVarZza);
                } else {
                    zzajhVar.zza(zzail.zza(string));
                }
            } catch (Throwable th3) {
                httpURLConnection.disconnect();
                throw th3;
            }
        } catch (zzagb e2) {
            e = e2;
            zzajhVar.zza(e.getMessage());
        } catch (SocketTimeoutException unused) {
            zzajhVar.zza("TIMEOUT");
        } catch (IOException e3) {
            e = e3;
            zzajhVar.zza(e.getMessage());
        }
        httpURLConnection.disconnect();
    }

    private static final boolean zzd(int i) {
        return i >= 200 && i < 300;
    }
}
