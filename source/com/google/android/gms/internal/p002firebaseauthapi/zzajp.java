package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.auth.PhoneAuthProvider;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzajp {
    private static final Map zza = new ArrayMap();

    public static PhoneAuthProvider.OnVerificationStateChangedCallbacks zza(String str, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, zzajc zzajcVar) {
        zze(str, zzajcVar);
        return new zzajn(onVerificationStateChangedCallbacks, str);
    }

    public static void zzc() {
        zza.clear();
    }

    public static boolean zzd(String str, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Activity activity, Executor executor) {
        Map map = zza;
        if (!map.containsKey(str)) {
            zze(str, null);
            return false;
        }
        zzajo zzajoVar = (zzajo) map.get(str);
        if (DefaultClock.getInstance().currentTimeMillis() - zzajoVar.zzb >= 120000) {
            zze(str, null);
            return false;
        }
        zzajc zzajcVar = zzajoVar.zza;
        if (zzajcVar == null) {
            return true;
        }
        zzajcVar.zzh(onVerificationStateChangedCallbacks, activity, executor, str);
        return true;
    }

    private static void zze(String str, zzajc zzajcVar) {
        zza.put(str, new zzajo(zzajcVar, DefaultClock.getInstance().currentTimeMillis()));
    }
}
