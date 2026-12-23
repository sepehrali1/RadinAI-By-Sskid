package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzajt extends BroadcastReceiver {
    final /* synthetic */ zzajv zza;
    private final String zzb;

    public zzajt(zzajv zzajvVar, String str) {
        Objects.requireNonNull(zzajvVar);
        this.zza = zzajvVar;
        this.zzb = str;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (SmsRetriever.SMS_RETRIEVED_ACTION.equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            if (((Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")).getStatusCode() == 0) {
                String str = (String) extras.get(SmsRetriever.EXTRA_SMS_MESSAGE);
                zzajv zzajvVar = this.zza;
                String str2 = this.zzb;
                zzaju zzajuVar = (zzaju) zzajvVar.zze.get(str2);
                if (zzajuVar == null) {
                    zzajv.zzb.e("Verification code received with no active retrieval session.", new Object[0]);
                } else {
                    zzajuVar.zze = zzajv.zzb(str);
                    if (zzajuVar.zze == null) {
                        zzajv.zzb.e("Unable to extract verification code.", new Object[0]);
                    } else if (!zzx.zzd(zzajuVar.zzd)) {
                        zzajv.zzf(zzajvVar, str2);
                    }
                }
            }
            context.getApplicationContext().unregisterReceiver(this);
        }
    }
}
