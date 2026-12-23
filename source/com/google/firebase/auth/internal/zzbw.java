package com.google.firebase.auth.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzalg;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Marker;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbw {
    final FirebaseApp zza;
    final FirebaseAuth zzb;
    private final Object zzc = new Object();
    private final Map zzd = new HashMap();
    private zzalg zze;

    public zzbw(FirebaseApp firebaseApp, FirebaseAuth firebaseAuth) {
        this.zza = firebaseApp;
        this.zzb = firebaseAuth;
    }

    static /* bridge */ /* synthetic */ void zzd(zzbw zzbwVar, zzalg zzalgVar, Task task, String str) {
        synchronized (zzbwVar.zzc) {
            zzbwVar.zze = zzalgVar;
            zzbwVar.zzd.put(str, task);
        }
    }

    private static String zzg(String str) {
        return com.google.android.gms.internal.p002firebaseauthapi.zzx.zzd(str) ? Marker.ANY_MARKER : str;
    }

    final Task zza(String str) {
        Task task;
        synchronized (this.zzc) {
            task = (Task) this.zzd.get(str);
        }
        return task;
    }

    public final Task zzb(String str, Boolean bool, RecaptchaAction recaptchaAction) {
        String strZzg = zzg(str);
        Task taskZza = zza(strZzg);
        if (bool.booleanValue() || taskZza == null) {
            taskZza = zzc(strZzg, bool);
        }
        return taskZza.continueWithTask(new zzbv(this, recaptchaAction));
    }

    public final Task zzc(String str, Boolean bool) {
        Task taskZza;
        String strZzg = zzg(str);
        return (bool.booleanValue() || (taskZza = zza(strZzg)) == null) ? this.zzb.zzd("RECAPTCHA_ENTERPRISE").continueWithTask(new zzbu(this, strZzg)) : taskZza;
    }

    public final boolean zze(String str) {
        String strZzb;
        Preconditions.checkNotNull("PHONE_PROVIDER");
        zzalg zzalgVar = this.zze;
        if (zzalgVar == null || (strZzb = zzalgVar.zzb("PHONE_PROVIDER")) == null) {
            return false;
        }
        return strZzb.equals("AUDIT");
    }

    public final boolean zzf(String str) {
        boolean z;
        String strZzb;
        synchronized (this.zzc) {
            zzalg zzalgVar = this.zze;
            z = false;
            if (zzalgVar != null && (strZzb = zzalgVar.zzb(str)) != null && (strZzb.equals("ENFORCE") || strZzb.equals("AUDIT"))) {
                z = true;
            }
        }
        return z;
    }
}
