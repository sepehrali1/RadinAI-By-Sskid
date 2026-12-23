package com.google.firebase.auth.internal;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzaib;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseError;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbd extends BroadcastReceiver {
    private final WeakReference zza;
    private final TaskCompletionSource zzb;

    zzbd(zzbe zzbeVar, Activity activity, TaskCompletionSource taskCompletionSource) {
        Objects.requireNonNull(zzbeVar);
        this.zza = new WeakReference(activity);
        this.zzb = taskCompletionSource;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (((Activity) this.zza.get()) == null) {
            Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
            this.zzb.trySetException(zzaib.zza(new Status(FirebaseError.ERROR_INTERNAL_ERROR, "Activity that started the web operation is no longer alive; see logcat for details")));
            zzbe.zze(context);
            return;
        }
        if (!intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            if (zzch.zzc(intent)) {
                this.zzb.trySetException(zzaib.zza(zzch.zza(intent)));
                zzbe.zze(context);
                return;
            } else {
                if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
                    this.zzb.trySetException(zzaib.zza(zzap.zza("WEB_CONTEXT_CANCELED")));
                    zzbe.zze(context);
                    return;
                }
                return;
            }
        }
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
        boolean zEquals = "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(stringExtra);
        TaskCompletionSource taskCompletionSource = this.zzb;
        if (zEquals) {
            taskCompletionSource.trySetResult(intent.getStringExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN"));
            zzbe.zze(context);
        } else {
            taskCompletionSource.trySetException(zzaib.zza(zzap.zza("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ')')));
        }
    }
}
