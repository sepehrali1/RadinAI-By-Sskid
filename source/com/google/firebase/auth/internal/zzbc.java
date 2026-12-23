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
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbc extends BroadcastReceiver {
    final /* synthetic */ zzbe zza;
    private final WeakReference zzb;
    private final TaskCompletionSource zzc;
    private final FirebaseAuth zzd;
    private final FirebaseUser zze;

    zzbc(zzbe zzbeVar, Activity activity, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        Objects.requireNonNull(zzbeVar);
        this.zza = zzbeVar;
        this.zzb = new WeakReference(activity);
        this.zzc = taskCompletionSource;
        this.zzd = firebaseAuth;
        this.zze = firebaseUser;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (((Activity) this.zzb.get()) == null) {
            Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
            this.zzc.trySetException(zzaib.zza(new Status(FirebaseError.ERROR_INTERNAL_ERROR, "Activity that started the web operation is no longer alive; see logcat for details")));
            zzbe.zze(context);
            return;
        }
        if (!intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            if (zzch.zzc(intent)) {
                this.zzc.trySetException(zzaib.zza(zzch.zza(intent)));
                zzbe.zze(context);
                return;
            } else {
                if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
                    this.zzc.trySetException(zzaib.zza(zzap.zza("WEB_CONTEXT_CANCELED")));
                    zzbe.zze(context);
                    return;
                }
                return;
            }
        }
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
        if ("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(stringExtra)) {
            zzbe zzbeVar = this.zza;
            TaskCompletionSource taskCompletionSource = this.zzc;
            this.zzd.signInWithCredential(zzbe.zzi(intent)).addOnSuccessListener(new zzax(zzbeVar, taskCompletionSource, context)).addOnFailureListener(new zzaw(zzbeVar, taskCompletionSource, context));
            return;
        }
        if ("com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(stringExtra)) {
            zzbe zzbeVar2 = this.zza;
            TaskCompletionSource taskCompletionSource2 = this.zzc;
            this.zze.linkWithCredential(zzbe.zzi(intent)).addOnSuccessListener(new zzaz(zzbeVar2, taskCompletionSource2, context)).addOnFailureListener(new zzay(zzbeVar2, taskCompletionSource2, context));
        } else if ("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(stringExtra)) {
            zzbe zzbeVar3 = this.zza;
            TaskCompletionSource taskCompletionSource3 = this.zzc;
            this.zze.reauthenticateAndRetrieveData(zzbe.zzi(intent)).addOnSuccessListener(new zzbb(zzbeVar3, taskCompletionSource3, context)).addOnFailureListener(new zzba(zzbeVar3, taskCompletionSource3, context));
        } else {
            this.zzc.trySetException(zzaib.zza(zzap.zza("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ')')));
        }
    }
}
