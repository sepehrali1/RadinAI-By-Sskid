package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.core.content.ContextCompat;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.firebase.auth.PhoneAuthCredential;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzajv {
    private static final Pattern zza = Pattern.compile("(?<!\\d)\\d{6}(?!\\d)");
    private static final Logger zzb = new Logger("FirebaseAuth", "SmsRetrieverHelper");
    private final Context zzc;
    private final ScheduledExecutorService zzd;
    private final HashMap zze = new HashMap();

    zzajv(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.zzc = context;
        this.zzd = scheduledExecutorService;
    }

    static String zzb(String str) {
        Matcher matcher = zza.matcher(str);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    static /* bridge */ /* synthetic */ void zzf(zzajv zzajvVar, String str) {
        zzaju zzajuVar = (zzaju) zzajvVar.zze.get(str);
        if (zzajuVar == null || zzx.zzd(zzajuVar.zzd) || zzx.zzd(zzajuVar.zze)) {
            return;
        }
        List list = zzajuVar.zzb;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzahz) it.next()).zzs(PhoneAuthCredential.zzc(zzajuVar.zzd, zzajuVar.zze));
        }
        zzajuVar.zzh = true;
    }

    private static String zzm(String str, String str2) {
        String str3 = str + ' ' + str2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str3.getBytes(StandardCharsets.UTF_8));
            String strSubstring = Base64.encodeToString(Arrays.copyOf(messageDigest.digest(), 9), 3).substring(0, 11);
            zzb.d("Package: " + str + " -- Hash: " + strSubstring, new Object[0]);
            return strSubstring;
        } catch (NoSuchAlgorithmException e) {
            zzb.e("NoSuchAlgorithm: ".concat(String.valueOf(e.getMessage())), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzn(String str) {
        zzaju zzajuVar = (zzaju) this.zze.get(str);
        if (zzajuVar == null || zzajuVar.zzh || zzx.zzd(zzajuVar.zzd)) {
            return;
        }
        zzb.w("Timed out waiting for SMS.", new Object[0]);
        Iterator it = zzajuVar.zzb.iterator();
        while (it.hasNext()) {
            ((zzahz) it.next()).zza(zzajuVar.zzd);
        }
        zzajuVar.zzi = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzo(String str) {
        zzaju zzajuVar = (zzaju) this.zze.get(str);
        if (zzajuVar == null) {
            return;
        }
        if (!zzajuVar.zzi) {
            zzn(str);
        }
        zzj(str);
    }

    final String zzc() {
        try {
            Context context = this.zzc;
            String packageName = context.getPackageName();
            String strZzm = zzm(packageName, (Build.VERSION.SDK_INT < 28 ? Wrappers.packageManager(context).getPackageInfo(packageName, 64).signatures : Wrappers.packageManager(context).getPackageInfo(packageName, GroupFlagsKt.HasRecompositionRequiredFlag).signingInfo.getApkContentsSigners())[0].toCharsString());
            if (strZzm != null) {
                return strZzm;
            }
            zzb.e("Hash generation failed.", new Object[0]);
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            zzb.e("Unable to find package to obtain hash.", new Object[0]);
            return null;
        }
    }

    final void zzi(zzahz zzahzVar, String str) {
        zzaju zzajuVar = (zzaju) this.zze.get(str);
        if (zzajuVar == null) {
            return;
        }
        zzajuVar.zzb.add(zzahzVar);
        if (zzajuVar.zzg) {
            zzahzVar.zzb(zzajuVar.zzd);
        }
        if (zzajuVar.zzh) {
            zzahzVar.zzs(PhoneAuthCredential.zzc(zzajuVar.zzd, zzajuVar.zze));
        }
        if (zzajuVar.zzi) {
            zzahzVar.zza(zzajuVar.zzd);
        }
    }

    final void zzj(String str) {
        HashMap map = this.zze;
        zzaju zzajuVar = (zzaju) map.get(str);
        if (zzajuVar == null) {
            return;
        }
        ScheduledFuture scheduledFuture = zzajuVar.zzf;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            zzajuVar.zzf.cancel(false);
        }
        zzajuVar.zzb.clear();
        map.remove(str);
    }

    final void zzk(final String str, zzahz zzahzVar, long j, boolean z) {
        zzaju zzajuVar = new zzaju(j, z);
        HashMap map = this.zze;
        map.put(str, zzajuVar);
        zzi(zzahzVar, str);
        zzaju zzajuVar2 = (zzaju) map.get(str);
        long j2 = zzajuVar2.zza;
        if (j2 <= 0) {
            zzb.w("Timeout of 0 specified; SmsRetriever will not start.", new Object[0]);
            return;
        }
        zzajuVar2.zzf = this.zzd.schedule(new Runnable() { // from class: com.google.android.gms.internal.firebase-auth-api.zzajq
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzo(str);
            }
        }, j2, TimeUnit.SECONDS);
        if (!zzajuVar2.zzc) {
            zzb.w("SMS auto-retrieval unavailable; SmsRetriever will not start.", new Object[0]);
            return;
        }
        zzajt zzajtVar = new zzajt(this, str);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SmsRetriever.SMS_RETRIEVED_ACTION);
        Context context = this.zzc;
        ContextCompat.registerReceiver(context.getApplicationContext(), zzajtVar, intentFilter, 2);
        SmsRetriever.getClient(context).startSmsRetriever().addOnFailureListener(new zzajr(this));
    }

    final boolean zzl(String str) {
        return this.zze.get(str) != null;
    }
}
