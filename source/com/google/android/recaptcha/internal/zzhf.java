package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhf {
    private final Function2 zza;
    private final Integer zzb;
    private final int zzc;

    public zzhf(int i, Function2 function2, Integer num) {
        this.zzc = i;
        this.zza = function2;
        this.zzb = num;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zza(zzhk zzhkVar, Continuation continuation) throws zzcg {
        zzhe zzheVar;
        zzcg e;
        zzgr zzgrVar;
        if (continuation instanceof zzhe) {
            zzheVar = (zzhe) continuation;
            int i = zzheVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzheVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzheVar = new zzhe(this, continuation);
            }
        } else {
            zzheVar = new zzhe(this, continuation);
        }
        Object objInvoke = zzheVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzheVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            zzgr zzgrVar2 = new zzgr(zzhkVar, this.zzc, this.zzb);
            try {
                Function2 function2 = this.zza;
                zzheVar.zzd = zzgrVar2;
                zzheVar.zzc = 1;
                objInvoke = function2.invoke(zzgrVar2, zzheVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzgrVar = zzgrVar2;
            } catch (zzcg e2) {
                e = e2;
                zzgrVar = zzgrVar2;
                zzgrVar.zzc(e);
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzgrVar = zzheVar.zzd;
            try {
                ResultKt.throwOnFailure(objInvoke);
            } catch (zzcg e3) {
                e = e3;
                zzgrVar.zzc(e);
                throw e;
            }
        }
        zzgrVar.zzb();
        return objInvoke;
    }
}
