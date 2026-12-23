package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzeo extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzeq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzeo(zzeq zzeqVar, long j, RecaptchaAction recaptchaAction, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzeqVar;
        this.zzc = j;
        this.zzd = recaptchaAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeo zzeoVar = new zzeo(this.zzb, this.zzc, this.zzd, continuation);
        zzeoVar.zze = obj;
        return zzeoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeo) create((zzgr) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0063 A[Catch: Exception -> 0x0073, zzcg -> 0x0087, TryCatch #2 {zzcg -> 0x0087, Exception -> 0x0073, blocks: (B:5:0x000b, B:16:0x0057, B:19:0x0063, B:20:0x0071, B:8:0x0013, B:13:0x0041, B:11:0x001f), top: B:28:0x0007 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzgr zzgrVar;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i != 0) {
                if (i != 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    zzgrVar = (zzgr) this.zze;
                    ResultKt.throwOnFailure(obj);
                }
                str = (String) obj;
                if (str.length() != 0) {
                    return str;
                }
                throw new zzcg(zzce.zzb, zzcd.zzaW, null, null, 12, null);
            }
            ResultKt.throwOnFailure(obj);
            zzgrVar = (zzgr) this.zze;
            zzeq zzeqVar = this.zzb;
            long j = this.zzc;
            RecaptchaAction recaptchaAction = this.zzd;
            zzeq.zzd(zzeqVar, j, recaptchaAction);
            this.zze = zzgrVar;
            this.zza = 1;
            obj = zzeqVar.zzb.zza(zzgrVar.zza().zzb(), recaptchaAction, j, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            this.zze = null;
            this.zza = 2;
            obj = ((zzhg) obj).zza(zzgrVar.zza(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = (String) obj;
            if (str.length() != 0) {
                return str;
            }
            throw new zzcg(zzce.zzb, zzcd.zzaW, null, null, 12, null);
        } catch (zzcg e) {
            throw e;
        } catch (Exception e2) {
            throw new zzcg(zzce.zzb, zzcd.zzX, e2.getMessage(), null, 8, null);
        }
    }
}
