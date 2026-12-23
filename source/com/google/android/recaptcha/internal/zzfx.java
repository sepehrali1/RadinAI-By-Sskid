package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzfx extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ CompletableDeferred zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfx(zzgb zzgbVar, long j, CompletableDeferred completableDeferred, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, continuation);
        zzfxVar.zzf = obj;
        return zzfxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfx) create((zzgr) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0087 A[Catch: zzcg -> 0x0017, PHI: r1 r10
  0x0087: PHI (r1v7 com.google.android.recaptcha.internal.zzgr) = (r1v6 com.google.android.recaptcha.internal.zzgr), (r1v14 com.google.android.recaptcha.internal.zzgr) binds: [B:29:0x0085, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE]
  0x0087: PHI (r10v12 java.lang.Object) = (r10v11 java.lang.Object), (r10v0 java.lang.Object) binds: [B:29:0x0085, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {zzcg -> 0x0017, blocks: (B:7:0x0012, B:33:0x009c, B:12:0x001e, B:30:0x0087, B:15:0x0026, B:28:0x006d, B:18:0x0032, B:25:0x0057, B:21:0x003e), top: B:39:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzgr zzgrVar;
        zzgr zzgrVar2;
        zzgr zzgrVar3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzgrVar = (zzgr) this.zzf;
                this.zzf = zzgrVar;
                this.zza = zzgrVar;
                this.zzb = 1;
                obj = this.zzc.zza.zzp(this.zzd, this);
                if (obj != coroutine_suspended) {
                    zzgrVar2 = zzgrVar;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                zzgrVar = (zzgr) this.zza;
                zzgrVar2 = (zzgr) this.zzf;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    zzgrVar3 = (zzgr) this.zzf;
                    ResultKt.throwOnFailure(obj);
                    zzxn zzxnVar = (zzxn) obj;
                    zzgb zzgbVar = this.zzc;
                    zzgbVar.zze = zzxnVar;
                    this.zzf = zzgrVar3;
                    this.zzb = 3;
                    obj = zzgbVar.zza.zzn(zzxnVar, this.zzd, this);
                    if (obj != coroutine_suspended) {
                        this.zzf = null;
                        this.zzb = 4;
                        if (((zzhg) obj).zza(zzgrVar3.zza(), this) == coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    zzgrVar3 = (zzgr) this.zzf;
                    ResultKt.throwOnFailure(obj);
                    this.zzf = null;
                    this.zzb = 4;
                    if (((zzhg) obj).zza(zzgrVar3.zza(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            this.zzc.zzf = zzdv.zzb;
            return Boxing.boxBoolean(this.zze.complete(Unit.INSTANCE));
            this.zzf = zzgrVar2;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            if (obj != coroutine_suspended) {
                zzgrVar3 = zzgrVar2;
                zzxn zzxnVar2 = (zzxn) obj;
                zzgb zzgbVar2 = this.zzc;
                zzgbVar2.zze = zzxnVar2;
                this.zzf = zzgrVar3;
                this.zzb = 3;
                obj = zzgbVar2.zza.zzn(zzxnVar2, this.zzd, this);
                if (obj != coroutine_suspended) {
                    this.zzf = null;
                    this.zzb = 4;
                    if (((zzhg) obj).zza(zzgrVar3.zza(), this) == coroutine_suspended) {
                    }
                    this.zzc.zzf = zzdv.zzb;
                    return Boxing.boxBoolean(this.zze.complete(Unit.INSTANCE));
                }
            }
            return coroutine_suspended;
        } catch (zzcg e) {
            this.zzc.zzd = e;
            throw e;
        }
    }
}
