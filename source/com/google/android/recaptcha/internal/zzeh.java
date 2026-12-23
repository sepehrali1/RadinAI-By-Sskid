package com.google.android.recaptcha.internal;

import android.app.Application;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.api.ApiException;
import com.google.android.recaptcha.RecaptchaException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeh {
    private final Application zza;
    private final Mutex zzb = MutexKt.Mutex$default(false, 1, null);
    private zzeq zzc;
    private final Lazy zzd;

    public zzeh(Application application) {
        this.zza = application;
        int i = zzby.zza;
        this.zzd = LazyKt.lazy(zzef.zza);
        zzdp.zza(application);
    }

    public static /* synthetic */ Object zzd(zzeh zzehVar, String str, long j, zzdw zzdwVar, zzdq zzdqVar, Continuation continuation, int i, Object obj) throws RecaptchaException, TimeoutCancellationException, ApiException {
        if ((i & 8) != 0) {
            zzdqVar = zzdq.zza;
        }
        zzdq zzdqVar2 = zzdqVar;
        if ((i & 2) != 0) {
            j = 10000;
        }
        return zzehVar.zzc(str, j, null, zzdqVar2, continuation);
    }

    public static final /* synthetic */ void zzf(zzeh zzehVar, long j) throws zzcg {
        if (j < 5000) {
            throw new zzcg(zzce.zzj, zzcd.zzI, null, null, 12, null);
        }
        if (ContextCompat.checkSelfPermission(zzehVar.zza, "android.permission.INTERNET") != 0) {
            throw new zzcg(zzce.zzc, zzcd.zzao, null, null, 12, null);
        }
    }

    public final zzcr zza() {
        return (zzcr) this.zzd.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object zzc(String str, long j, zzdw zzdwVar, zzdq zzdqVar, Continuation continuation) throws Throwable {
        zzea zzeaVar;
        Mutex mutex;
        zzdq zzdqVar2;
        long j2;
        String str2;
        Mutex mutex2;
        int i;
        if (continuation instanceof zzea) {
            zzeaVar = (zzea) continuation;
            int i2 = zzeaVar.zzg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzeaVar.zzg = i2 - Integer.MIN_VALUE;
            } else {
                zzeaVar = new zzea(this, continuation);
            }
        } else {
            zzeaVar = new zzea(this, continuation);
        }
        Object objInvoke = zzeaVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzeaVar.zzg;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Mutex mutex3 = this.zzb;
                zzeaVar.zza = str;
                zzeaVar.zzb = null;
                zzeaVar.zzh = zzdqVar;
                zzeaVar.zzc = mutex3;
                zzeaVar.zzd = j;
                zzeaVar.zzg = 1;
                if (mutex3.lock(null, zzeaVar) != coroutine_suspended) {
                    mutex = mutex3;
                    zzdqVar2 = zzdqVar;
                    j2 = j;
                    str2 = str;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) zzeaVar.zza;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    zzeq zzeqVar = (zzeq) objInvoke;
                    mutex2.unlock(null);
                    return zzeqVar;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            long j3 = zzeaVar.zzd;
            Mutex mutex4 = (Mutex) zzeaVar.zzc;
            zzdq zzdqVar3 = zzeaVar.zzh;
            Object obj = zzeaVar.zzb;
            str2 = (String) zzeaVar.zza;
            ResultKt.throwOnFailure(objInvoke);
            j2 = j3;
            mutex = mutex4;
            zzdqVar2 = zzdqVar3;
            if (Intrinsics.areEqual(zzdqVar2, zzdq.zza)) {
                i = 3;
            } else {
                i = Intrinsics.areEqual(zzdqVar2, zzdq.zzb) ? 4 : 2;
            }
            zzed zzedVar = new zzed(this, str2, null, zzdqVar2, j2, null);
            zzeaVar.zza = mutex;
            zzeaVar.zzb = null;
            zzeaVar.zzh = null;
            zzeaVar.zzc = null;
            zzeaVar.zzg = 2;
            objInvoke = zzedVar.invoke(new zzhh(str2, i), zzeaVar);
            if (objInvoke != coroutine_suspended) {
                mutex2 = mutex;
                zzeq zzeqVar2 = (zzeq) objInvoke;
                mutex2.unlock(null);
                return zzeqVar2;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }
}
