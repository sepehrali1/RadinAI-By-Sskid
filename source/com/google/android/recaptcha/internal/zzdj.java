package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdj {
    private Object zza;
    private final Mutex zzb = MutexKt.Mutex$default(false, 1, null);

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zza(Object obj, Continuation continuation) {
        zzdg zzdgVar;
        Mutex mutex;
        if (continuation instanceof zzdg) {
            zzdgVar = (zzdg) continuation;
            int i = zzdgVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdgVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdgVar = new zzdg(this, continuation);
            }
        } else {
            zzdgVar = new zzdg(this, continuation);
        }
        Object obj2 = zzdgVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdgVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            mutex = this.zzb;
            zzdgVar.zze = (zzmc) obj;
            zzdgVar.zza = mutex;
            zzdgVar.zzd = 1;
            if (mutex.lock(null, zzdgVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) zzdgVar.zza;
            zzmc zzmcVar = zzdgVar.zze;
            ResultKt.throwOnFailure(obj2);
            mutex = mutex2;
            obj = zzmcVar;
        }
        try {
            return Boxing.boxBoolean(Intrinsics.areEqual(this.zza, obj));
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzb(Object[] objArr, Continuation continuation) {
        zzdh zzdhVar;
        Mutex mutex;
        if (continuation instanceof zzdh) {
            zzdhVar = (zzdh) continuation;
            int i = zzdhVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdhVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdhVar = new zzdh(this, continuation);
            }
        } else {
            zzdhVar = new zzdh(this, continuation);
        }
        Object obj = zzdhVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdhVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.zzb;
            zzdhVar.zze = (zzmc[]) objArr;
            zzdhVar.zza = mutex;
            zzdhVar.zzd = 1;
            if (mutex.lock(null, zzdhVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) zzdhVar.zza;
            zzmc[] zzmcVarArr = zzdhVar.zze;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            objArr = zzmcVarArr;
        }
        try {
            return Boxing.boxBoolean(ArraysKt.contains(objArr, this.zza));
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzc(Object obj, Continuation continuation) {
        zzdi zzdiVar;
        Mutex mutex;
        if (continuation instanceof zzdi) {
            zzdiVar = (zzdi) continuation;
            int i = zzdiVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdiVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdiVar = new zzdi(this, continuation);
            }
        } else {
            zzdiVar = new zzdi(this, continuation);
        }
        Object obj2 = zzdiVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdiVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            mutex = this.zzb;
            zzdiVar.zze = (zzmc) obj;
            zzdiVar.zza = mutex;
            zzdiVar.zzd = 1;
            if (mutex.lock(null, zzdiVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) zzdiVar.zza;
            zzmc zzmcVar = zzdiVar.zze;
            ResultKt.throwOnFailure(obj2);
            mutex = mutex2;
            obj = zzmcVar;
        }
        try {
            this.zza = obj;
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }
}
