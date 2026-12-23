package com.google.android.recaptcha.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzif {
    private final Lazy zza;

    public zzif() {
        int i = zzby.zza;
        this.zza = LazyKt.lazy(zzie.zza);
    }

    public static final /* synthetic */ zzhm zza(zzif zzifVar) {
        return (zzhm) zzifVar.zza.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object zzc(zzif zzifVar, zzcy zzcyVar, zzye zzyeVar, Continuation continuation) {
        zzic zzicVar;
        if (continuation instanceof zzic) {
            zzicVar = (zzic) continuation;
            int i = zzicVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzicVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzicVar = new zzic(zzifVar, continuation);
            }
        } else {
            zzicVar = new zzic(zzifVar, continuation);
        }
        Object obj = zzicVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzicVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        zzid zzidVar = new zzid(zzifVar, zzcyVar, zzyeVar, null);
        zzicVar.zzc = 1;
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(zzidVar, zzicVar);
        return objCoroutineScope == coroutine_suspended ? coroutine_suspended : objCoroutineScope;
    }

    public final Object zzb(zzcy zzcyVar, zzye zzyeVar, Continuation continuation) {
        return zzc(this, zzcyVar, zzyeVar, continuation);
    }
}
