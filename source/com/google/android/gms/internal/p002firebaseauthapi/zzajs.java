package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzajs extends zzahz {
    final /* synthetic */ zzajv zza;
    private final String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzajs(zzajv zzajvVar, zzahz zzahzVar, String str) {
        super(zzahzVar);
        Objects.requireNonNull(zzajvVar);
        this.zza = zzajvVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahz, com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzb(String str) {
        zzajv.zzb.d("onCodeSent", new Object[0]);
        zzajv zzajvVar = this.zza;
        HashMap map = zzajvVar.zze;
        String str2 = this.zzb;
        zzaju zzajuVar = (zzaju) map.get(str2);
        if (zzajuVar == null) {
            return;
        }
        Iterator it = zzajuVar.zzb.iterator();
        while (it.hasNext()) {
            ((zzahz) it.next()).zzb(str);
        }
        zzajuVar.zzg = true;
        zzajuVar.zzd = str;
        if (zzajuVar.zza <= 0) {
            zzajvVar.zzo(str2);
        } else if (!zzajuVar.zzc) {
            zzajvVar.zzn(str2);
        } else {
            if (zzx.zzd(zzajuVar.zze)) {
                return;
            }
            zzajv.zzf(zzajvVar, str2);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahz, com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzh(Status status) {
        zzajv.zzb.e("SMS verification code request failed: " + CommonStatusCodes.getStatusCodeString(status.getStatusCode()) + ' ' + status.getStatusMessage(), new Object[0]);
        zzajv zzajvVar = this.zza;
        HashMap map = zzajvVar.zze;
        String str = this.zzb;
        zzaju zzajuVar = (zzaju) map.get(str);
        if (zzajuVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(zzajuVar.zzb);
        zzajvVar.zzj(str);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zzahz) arrayList.get(i)).zzh(status);
        }
    }
}
