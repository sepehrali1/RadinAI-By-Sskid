package com.google.firebase.auth.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.p002firebaseauthapi.zzaib;
import com.google.android.gms.internal.p002firebaseauthapi.zzamn;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbm {
    private static final com.google.android.gms.internal.p002firebaseauthapi.zzah zza = com.google.android.gms.internal.p002firebaseauthapi.zzah.zzi("firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", "timestamp");
    private static final zzbm zzb = new zzbm();
    private Task zzc;
    private Task zzd;
    private long zze = 0;

    private zzbm() {
    }

    public static zzbm zzc() {
        return zzb;
    }

    private static final void zzf(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        com.google.android.gms.internal.p002firebaseauthapi.zzah zzahVar = zza;
        int size = zzahVar.size();
        for (int i = 0; i < size; i++) {
            editorEdit.remove((String) zzahVar.get(i));
        }
        editorEdit.commit();
    }

    public final Task zza() {
        if (DefaultClock.getInstance().currentTimeMillis() - this.zze < DurationKt.MILLIS_IN_HOUR) {
            return this.zzc;
        }
        return null;
    }

    public final Task zzb() {
        if (DefaultClock.getInstance().currentTimeMillis() - this.zze < DurationKt.MILLIS_IN_HOUR) {
            return this.zzd;
        }
        return null;
    }

    public final void zzd(Context context) {
        Preconditions.checkNotNull(context);
        zzf(context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        this.zzc = null;
        this.zze = 0L;
    }

    public final void zze(FirebaseAuth firebaseAuth) {
        Preconditions.checkNotNull(firebaseAuth);
        SharedPreferences sharedPreferences = firebaseAuth.getApp().getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0);
        if (firebaseAuth.getApp().getName().equals(sharedPreferences.getString("firebaseAppName", ""))) {
            Task taskForResult = null;
            if (!sharedPreferences.contains("verifyAssertionRequest")) {
                if (!sharedPreferences.contains("recaptchaToken")) {
                    if (sharedPreferences.contains("statusCode")) {
                        Status status = new Status(sharedPreferences.getInt("statusCode", 17062), sharedPreferences.getString("statusMessage", ""));
                        this.zze = sharedPreferences.getLong("timestamp", 0L);
                        zzf(sharedPreferences);
                        this.zzc = Tasks.forException(zzaib.zza(status));
                        return;
                    }
                    return;
                }
                String string = sharedPreferences.getString("recaptchaToken", "");
                String string2 = sharedPreferences.getString("operation", "");
                this.zze = sharedPreferences.getLong("timestamp", 0L);
                if (string2.hashCode() == -214796028 && string2.equals("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA")) {
                    taskForResult = Tasks.forResult(string);
                }
                this.zzd = taskForResult;
                zzf(sharedPreferences);
                return;
            }
            zzamn zzamnVar = (zzamn) SafeParcelableSerializer.deserializeFromString(sharedPreferences.getString("verifyAssertionRequest", ""), zzamn.CREATOR);
            String string3 = sharedPreferences.getString("operation", "");
            String string4 = sharedPreferences.getString("tenantId", null);
            String string5 = sharedPreferences.getString("firebaseUserUid", "");
            this.zze = sharedPreferences.getLong("timestamp", 0L);
            if (string4 != null) {
                firebaseAuth.setTenantId(string4);
                zzamnVar.zzf(string4);
            }
            int iHashCode = string3.hashCode();
            if (iHashCode != -98509410) {
                if (iHashCode != 175006864) {
                    if (iHashCode == 1450464913 && string3.equals("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN")) {
                        this.zzc = firebaseAuth.signInWithCredential(com.google.firebase.auth.zzd.zzb(zzamnVar));
                    } else {
                        this.zzc = null;
                    }
                } else if (string3.equals("com.google.firebase.auth.internal.NONGMSCORE_LINK") && firebaseAuth.getCurrentUser().getUid().equals(string5)) {
                    this.zzc = firebaseAuth.zze(firebaseAuth.getCurrentUser(), com.google.firebase.auth.zzd.zzb(zzamnVar));
                } else {
                    this.zzc = null;
                }
            } else if (string3.equals("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE") && firebaseAuth.getCurrentUser().getUid().equals(string5)) {
                this.zzc = firebaseAuth.zzg(firebaseAuth.getCurrentUser(), com.google.firebase.auth.zzd.zzb(zzamnVar));
            } else {
                this.zzc = null;
            }
            zzf(sharedPreferences);
        }
    }
}
