package com.google.firebase.auth.internal;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzalg;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaTasksClient;
import java.util.List;
import java.util.Objects;
import kotlinx.io.files.FileSystemKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbu implements Continuation {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbw zzb;

    zzbu(zzbw zzbwVar, String str) {
        this.zza = str;
        Objects.requireNonNull(zzbwVar);
        this.zzb = zzbwVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* bridge */ /* synthetic */ Object then(Task task) throws Exception {
        if (!task.isSuccessful()) {
            return Tasks.forException(new zzbt((String) Preconditions.checkNotNull(((Exception) Preconditions.checkNotNull(task.getException())).getMessage())));
        }
        zzalg zzalgVar = (zzalg) task.getResult();
        String strZzc = zzalgVar.zzc();
        if (com.google.android.gms.internal.p002firebaseauthapi.zzx.zzd(strZzc)) {
            return Tasks.forException(new zzbt("No Recaptcha Enterprise siteKey configured for tenant/project ".concat(String.valueOf(this.zza))));
        }
        List listZzc = com.google.android.gms.internal.p002firebaseauthapi.zzw.zza(com.google.android.gms.internal.p002firebaseauthapi.zzj.zzc(FileSystemKt.UnixPathSeparator)).zzc(strZzc);
        String str = listZzc.size() != 4 ? null : (String) listZzc.get(3);
        if (TextUtils.isEmpty(str)) {
            return Tasks.forException(new Exception("Invalid siteKey format ".concat(String.valueOf(strZzc))));
        }
        if (Log.isLoggable("RecaptchaHandler", 4)) {
            Log.i("RecaptchaHandler", "Successfully obtained site key for tenant ".concat(String.valueOf(this.zza)));
        }
        zzbw zzbwVar = this.zzb;
        Task<RecaptchaTasksClient> taskFetchTaskClient = Recaptcha.fetchTaskClient((Application) zzbwVar.zza.getApplicationContext(), str);
        zzbw.zzd(zzbwVar, zzalgVar, taskFetchTaskClient, this.zza);
        return taskFetchTaskClient;
    }
}
