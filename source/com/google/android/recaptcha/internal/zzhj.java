package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, Function2 function2, Continuation continuation) {
        return function2.invoke(new zzhk(zzhhVar), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, Continuation continuation) {
        zzhi zzhiVar;
        if (continuation instanceof zzhi) {
            zzhiVar = (zzhi) continuation;
            int i = zzhiVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhiVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzhiVar = new zzhi(continuation);
            }
        } else {
            zzhiVar = new zzhi(continuation);
        }
        Object obj = zzhiVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhiVar.zzb;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                zzhiVar.zzb = 1;
                if (zzhfVar.zza(zzhkVar, zzhiVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        } catch (Exception unused) {
            return Unit.INSTANCE;
        }
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, Continuation continuation) {
        Object objZza = zzhgVar.zza(zzgrVar.zza(), continuation);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : Unit.INSTANCE;
    }

    public static final Object zzd(int i, int i2, Function2 function2, Continuation continuation) {
        return new zzhf(i, function2, Boxing.boxInt(i2));
    }

    public static final Object zze(zzhk zzhkVar, int i, Function2 function2, Continuation continuation) {
        return new zzhf(i, function2, null).zza(zzhkVar, continuation);
    }
}
