package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.collection.ArrayMap;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.internal.zzcc;
import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.io.files.FileSystemKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzajz {
    private static final Map zza = new ArrayMap();
    private static final Map zzb = new ArrayMap();

    public static String zza(String str) {
        zzajx zzajxVar;
        Map map = zza;
        synchronized (map) {
            zzajxVar = (zzajx) map.get(str);
        }
        if (zzajxVar != null) {
            return zzi(zzajxVar.zzb(), zzajxVar.zza(), zzajxVar.zzb().contains(ServerSentEventKt.COLON)).concat("emulator/auth/handler");
        }
        throw new IllegalStateException("Tried to get the emulator widget endpoint, but no emulator endpoint overrides found.");
    }

    public static String zzb(String str, String str2) {
        zzajx zzajxVar;
        Map map = zza;
        synchronized (map) {
            zzajxVar = (zzajx) map.get(str);
        }
        String strConcat = zzajxVar != null ? "".concat(zzi(zzajxVar.zzb(), zzajxVar.zza(), zzajxVar.zzb().contains(ServerSentEventKt.COLON))) : "https://";
        int i = zzcc.zza;
        if (!str2.equals("global")) {
            strConcat = strConcat + str2 + '-';
        }
        return strConcat.concat("identityplatform.googleapis.com/v2beta");
    }

    public static String zzc(String str) {
        zzajx zzajxVar;
        Map map = zza;
        synchronized (map) {
            zzajxVar = (zzajx) map.get(str);
        }
        return (zzajxVar != null ? "".concat(zzi(zzajxVar.zzb(), zzajxVar.zza(), zzajxVar.zzb().contains(ServerSentEventKt.COLON))) : "https://").concat("www.googleapis.com/identitytoolkit/v3/relyingparty");
    }

    public static String zzd(String str) {
        zzajx zzajxVar;
        Map map = zza;
        synchronized (map) {
            zzajxVar = (zzajx) map.get(str);
        }
        return (zzajxVar != null ? "".concat(zzi(zzajxVar.zzb(), zzajxVar.zza(), zzajxVar.zzb().contains(ServerSentEventKt.COLON))) : "https://").concat("identitytoolkit.googleapis.com/v2");
    }

    public static String zze(String str) {
        zzajx zzajxVar;
        Map map = zza;
        synchronized (map) {
            zzajxVar = (zzajx) map.get(str);
        }
        return (zzajxVar != null ? "".concat(zzi(zzajxVar.zzb(), zzajxVar.zza(), zzajxVar.zzb().contains(ServerSentEventKt.COLON))) : "https://").concat("securetoken.googleapis.com/v1");
    }

    public static void zzf(String str, zzajy zzajyVar) {
        Map map = zzb;
        synchronized (map) {
            if (map.containsKey(str)) {
                ((List) map.get(str)).add(new WeakReference(zzajyVar));
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new WeakReference(zzajyVar));
                map.put(str, arrayList);
            }
        }
    }

    public static void zzg(FirebaseApp firebaseApp, String str, int i) {
        String apiKey = firebaseApp.getOptions().getApiKey();
        Map map = zza;
        synchronized (map) {
            map.put(apiKey, new zzajx(str, i));
        }
        Map map2 = zzb;
        synchronized (map2) {
            if (map2.containsKey(apiKey)) {
                Iterator it = ((List) map2.get(apiKey)).iterator();
                boolean z = false;
                while (it.hasNext()) {
                    zzajy zzajyVar = (zzajy) ((WeakReference) it.next()).get();
                    if (zzajyVar != null) {
                        zzajyVar.zzl();
                        z = true;
                    }
                }
                if (!z) {
                    zza.remove(apiKey);
                }
            }
        }
    }

    public static boolean zzh(FirebaseApp firebaseApp) {
        return zza.containsKey(firebaseApp.getOptions().getApiKey());
    }

    private static String zzi(String str, int i, boolean z) {
        if (z) {
            return "http://[" + str + "]:" + i + FileSystemKt.UnixPathSeparator;
        }
        return "http://" + str + AbstractJsonLexerKt.COLON + i + FileSystemKt.UnixPathSeparator;
    }
}
