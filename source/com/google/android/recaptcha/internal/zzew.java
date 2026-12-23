package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzew extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfp zzd;
    final /* synthetic */ zzgr zze;
    final /* synthetic */ zzye zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzew(long j, zzfp zzfpVar, zzgr zzgrVar, zzye zzyeVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = j;
        this.zzd = zzfpVar;
        this.zze = zzgrVar;
        this.zzf = zzyeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzew(this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzew) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws zzcg {
        Ref.ObjectRef objectRef;
        Object objZzc;
        Ref.ObjectRef objectRef2;
        Exception e;
        zzcg zzcgVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            objectRef2 = (Ref.ObjectRef) this.zza;
            try {
                ResultKt.throwOnFailure(obj);
                objectRef = objectRef2;
                objZzc = obj;
            } catch (Exception e2) {
                e = e2;
                zzcgVar = (zzcg) objectRef2.element;
                if (zzcgVar == null) {
                    throw zzfp.zzd(this.zzd, e);
                }
                throw zzcgVar;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            objectRef = new Ref.ObjectRef();
            try {
                this.zza = objectRef;
                this.zzb = 1;
                objZzc = zzcx.zzc(this.zzc, 20, 100L, 1000L, 2.0d, new zzev(this.zze, this.zzd, this.zzf, objectRef, null), this);
                if (objZzc == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e3) {
                e = e3;
                objectRef2 = objectRef;
                zzcgVar = (zzcg) objectRef2.element;
                if (zzcgVar == null) {
                    throw zzfp.zzd(this.zzd, e);
                }
                throw zzcgVar;
            }
        }
        return (zzyg) objZzc;
    }
}
