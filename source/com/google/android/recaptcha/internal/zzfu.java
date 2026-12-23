package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzfu extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzgb zzb;
    final /* synthetic */ long zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfu(zzgb zzgbVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgbVar;
        this.zzc = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfu zzfuVar = new zzfu(this.zzb, this.zzc, continuation);
        zzfuVar.zzd = obj;
        return zzfuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfu) create((zzhk) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076 A[Catch: Exception -> 0x0013, TRY_ENTER, TryCatch #0 {Exception -> 0x0013, blocks: (B:6:0x000f, B:19:0x0062, B:24:0x0076, B:25:0x0084, B:16:0x004a), top: B:43:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        long jLongValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzhkVar = (zzhk) this.zzd;
                this.zzd = zzhkVar;
                this.zza = 1;
                obj = this.zzb.zzq(this.zzc, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                zzhkVar = (zzhk) this.zzd;
                ResultKt.throwOnFailure(obj);
            } else if (i != 2) {
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                zzgb zzgbVar = this.zzb;
                this.zza = 3;
                obj = zzgbVar.zzp(new zzft(this.zzc, zzgbVar, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            jLongValue = this.zzc - ((Number) obj).longValue();
            if (jLongValue >= 500) {
                return Boxing.boxLong(jLongValue);
            }
            throw new zzcg(zzce.zzc, zzcd.zzas, null, null, 12, null);
            this.zzd = null;
            this.zza = 2;
            if (((zzhg) obj).zza(zzhkVar, this) != coroutine_suspended) {
                zzgb zzgbVar2 = this.zzb;
                this.zza = 3;
                obj = zzgbVar2.zzp(new zzft(this.zzc, zzgbVar2, null), this);
                if (obj == coroutine_suspended) {
                }
                jLongValue = this.zzc - ((Number) obj).longValue();
                if (jLongValue >= 500) {
                    return Boxing.boxLong(jLongValue);
                }
                throw new zzcg(zzce.zzc, zzcd.zzas, null, null, 12, null);
            }
            return coroutine_suspended;
        } catch (Exception e) {
            zzcg zzcgVar = e instanceof zzcg ? (zzcg) e : null;
            if (zzcgVar == null) {
                zzcgVar = new zzcg(zzce.zzc, zzcd.zzas, e.getMessage(), null, 8, null);
            }
            zzgb zzgbVar3 = this.zzb;
            if (!Intrinsics.areEqual(zzgbVar3.zze(), zzdv.zzd) && !Intrinsics.areEqual(zzgbVar3.zze(), zzdv.zzc)) {
                throw zzcgVar;
            }
            zzcg zzcgVar2 = zzgbVar3.zzd;
            if (zzcgVar2 != null) {
                throw zzcgVar2;
            }
            throw zzcgVar;
        }
    }
}
