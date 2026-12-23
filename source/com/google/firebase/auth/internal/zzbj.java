package com.google.firebase.auth.internal;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzalm;
import com.google.android.gms.internal.p002firebaseauthapi.zzaml;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.TotpMultiFactorInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbj {
    public static MultiFactorInfo zza(zzalm zzalmVar) {
        if (zzalmVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(zzalmVar.zzf())) {
            return new PhoneMultiFactorInfo(zzalmVar.zze(), zzalmVar.zzd(), zzalmVar.zza(), Preconditions.checkNotEmpty(zzalmVar.zzf()));
        }
        if (zzalmVar.zzc() != null) {
            return new TotpMultiFactorInfo(zzalmVar.zze(), zzalmVar.zzd(), zzalmVar.zza(), (zzaml) Preconditions.checkNotNull(zzalmVar.zzc(), "totpInfo cannot be null."));
        }
        return null;
    }

    public static List zzb(List list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MultiFactorInfo multiFactorInfoZza = zza((zzalm) it.next());
            if (multiFactorInfoZza != null) {
                arrayList.add(multiFactorInfoZza);
            }
        }
        return arrayList;
    }
}
