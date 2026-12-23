package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcelable;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthMultiFactorException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.TotpMultiFactorInfo;
import com.google.firebase.auth.internal.zzae;
import com.google.firebase.auth.internal.zzal;
import com.google.firebase.auth.internal.zzan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzajb implements zzais {
    private final zzajc zza;
    private final TaskCompletionSource zzb;

    public zzajb(zzajc zzajcVar, TaskCompletionSource taskCompletionSource) {
        this.zza = zzajcVar;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzais
    public final void zza(Object obj, Status status) {
        TaskCompletionSource taskCompletionSource = this.zzb;
        Preconditions.checkNotNull(taskCompletionSource, "completion source cannot be null");
        if (status == null) {
            taskCompletionSource.trySetResult(obj);
            return;
        }
        zzajc zzajcVar = this.zza;
        if (zzajcVar.zzu == null) {
            AuthCredential authCredential = zzajcVar.zzr;
            if (authCredential != null) {
                taskCompletionSource.trySetException(zzaib.zzb(status, authCredential, zzajcVar.zzs, zzajcVar.zzt));
                return;
            } else {
                taskCompletionSource.trySetException(zzaib.zza(status));
                return;
            }
        }
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(zzajcVar.zzg);
        zzaee zzaeeVar = zzajcVar.zzu;
        FirebaseUser firebaseUser = ("reauthenticateWithCredential".equals(zzajcVar.zza()) || "reauthenticateWithCredentialWithData".equals(zzajcVar.zza())) ? zzajcVar.zzh : null;
        int i = zzaib.zzb;
        zzaeeVar.getClass();
        Pair pair = (Pair) zzaib.zza.get(17078);
        String str = (String) pair.first;
        String str2 = (String) pair.second;
        Parcelable.Creator<zzal> creator = zzal.CREATOR;
        List<MultiFactorInfo> listZzc = zzaeeVar.zzc();
        ArrayList arrayList = new ArrayList();
        for (MultiFactorInfo multiFactorInfo : listZzc) {
            if (multiFactorInfo instanceof PhoneMultiFactorInfo) {
                arrayList.add((PhoneMultiFactorInfo) multiFactorInfo);
            }
        }
        List<MultiFactorInfo> listZzc2 = zzaeeVar.zzc();
        ArrayList arrayList2 = new ArrayList();
        for (MultiFactorInfo multiFactorInfo2 : listZzc2) {
            if (multiFactorInfo2 instanceof TotpMultiFactorInfo) {
                arrayList2.add((TotpMultiFactorInfo) multiFactorInfo2);
            }
        }
        taskCompletionSource.trySetException(new FirebaseAuthMultiFactorException(str, str2, new zzal(arrayList, zzan.zzc(zzaeeVar.zzc(), zzaeeVar.zzb()), firebaseAuth.getApp().getName(), zzaeeVar.zza(), (zzae) firebaseUser, arrayList2)));
    }
}
