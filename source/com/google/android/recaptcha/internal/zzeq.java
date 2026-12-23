package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaTasksClient;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeq implements RecaptchaClient, RecaptchaTasksClient {
    private static final Regex zza = new Regex("^[a-zA-Z0-9/_]{1,100}$");
    private final zzdw zzb;
    private final String zzc;
    private final zzhh zzd;
    private final Lazy zze;

    public zzeq(zzdw zzdwVar, String str, zzhh zzhhVar) {
        this.zzb = zzdwVar;
        this.zzc = str;
        this.zzd = zzhhVar;
        int i = zzby.zza;
        this.zze = LazyKt.lazy(zzep.zza);
    }

    public static final /* synthetic */ void zzd(zzeq zzeqVar, long j, RecaptchaAction recaptchaAction) throws zzcg {
        zzcg zzcgVar = !zza.matches(recaptchaAction.getAction()) ? new zzcg(zzce.zzg, zzcd.zzh, null, null, 12, null) : null;
        if (j < 5000) {
            zzcgVar = new zzcg(zzce.zzb, zzcd.zzI, null, null, 12, null);
        }
        if (zzcgVar != null) {
            throw zzcgVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zze(RecaptchaAction recaptchaAction, long j, Continuation continuation) {
        zzek zzekVar;
        if (continuation instanceof zzek) {
            zzekVar = (zzek) continuation;
            int i = zzekVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzekVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzekVar = new zzek(this, continuation);
            }
        } else {
            zzekVar = new zzek(this, continuation);
        }
        Object objInvoke = zzekVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzekVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            zzhh zzhhVar = this.zzd;
            zzem zzemVar = new zzem(this, j, recaptchaAction, null);
            zzekVar.zzc = 1;
            objInvoke = zzemVar.invoke(zzhhVar, zzekVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        return ((Result) objInvoke).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* JADX INFO: renamed from: execute-0E7RQCE */
    public final Object mo8914execute0E7RQCE(RecaptchaAction recaptchaAction, long j, Continuation<? super Result<String>> continuation) {
        zzei zzeiVar;
        if (continuation instanceof zzei) {
            zzeiVar = (zzei) continuation;
            int i = zzeiVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeiVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzeiVar = new zzei(this, continuation);
            }
        } else {
            zzeiVar = new zzei(this, continuation);
        }
        Object obj = zzeiVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeiVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        zzeiVar.zzc = 1;
        Object objZze = zze(recaptchaAction, j, zzeiVar);
        return objZze == coroutine_suspended ? coroutine_suspended : objZze;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    /* JADX INFO: renamed from: execute-gIAlu-s */
    public final Object mo8915executegIAlus(RecaptchaAction recaptchaAction, Continuation<? super Result<String>> continuation) {
        zzej zzejVar;
        if (continuation instanceof zzej) {
            zzejVar = (zzej) continuation;
            int i = zzejVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzejVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzejVar = new zzej(this, continuation);
            }
        } else {
            zzejVar = new zzej(this, continuation);
        }
        Object obj = zzejVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzejVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getValue();
        }
        ResultKt.throwOnFailure(obj);
        zzejVar.zzc = 1;
        Object objMo8914execute0E7RQCE = mo8914execute0E7RQCE(recaptchaAction, 10000L, zzejVar);
        return objMo8914execute0E7RQCE == coroutine_suspended ? coroutine_suspended : objMo8914execute0E7RQCE;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction) {
        return zzbv.zza(BuildersKt__Builders_commonKt.async$default(((zzcr) this.zze.getValue()).zzb(), null, null, new zzen(this, recaptchaAction, 10000L, null), 3, null));
    }

    public final String zzc() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction recaptchaAction, long j) {
        return zzbv.zza(BuildersKt__Builders_commonKt.async$default(((zzcr) this.zze.getValue()).zzb(), null, null, new zzen(this, recaptchaAction, j, null), 3, null));
    }
}
