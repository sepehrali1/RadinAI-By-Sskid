package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzel extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzeq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzel(zzeq zzeqVar, long j, RecaptchaAction recaptchaAction, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzeqVar;
        this.zzc = j;
        this.zzd = recaptchaAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzel zzelVar = new zzel(this.zzb, this.zzc, this.zzd, continuation);
        zzelVar.zze = obj;
        return zzelVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzel) create((zzhk) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9345constructorimpl;
        zzhk zzhkVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i != 0) {
                if (i != 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    zzhkVar = (zzhk) this.zze;
                    ResultKt.throwOnFailure(obj);
                }
                objM9345constructorimpl = Result.m9345constructorimpl(obj);
                return Result.m9344boximpl(objM9345constructorimpl);
            }
            ResultKt.throwOnFailure(obj);
            zzhkVar = (zzhk) this.zze;
            Result.Companion companion = Result.INSTANCE;
            zzeq zzeqVar = this.zzb;
            long j = this.zzc;
            RecaptchaAction recaptchaAction = this.zzd;
            zzel zzelVar = this;
            this.zze = zzhkVar;
            this.zza = 1;
            obj = new zzhf(9, new zzeo(zzeqVar, j, recaptchaAction, null), null);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            this.zze = null;
            this.zza = 2;
            obj = ((zzhf) obj).zza(zzhkVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            objM9345constructorimpl = Result.m9345constructorimpl(obj);
        } catch (zzcg e) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9345constructorimpl = Result.m9345constructorimpl(ResultKt.createFailure(e.zzc()));
        }
        return Result.m9344boximpl(objM9345constructorimpl);
    }
}
