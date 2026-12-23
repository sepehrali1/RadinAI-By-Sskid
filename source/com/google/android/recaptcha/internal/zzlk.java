package com.google.android.recaptcha.internal;

import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzly zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlk(zzly zzlyVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzlyVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzlk zzlkVar = new zzlk(this.zzb, this.zzc, continuation);
        zzlkVar.zzd = obj;
        return zzlkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlk) create((zzhk) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x012c  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9345constructorimpl;
        zzhk zzhkVar;
        Object objZza;
        Object objZza2;
        Object objZzu;
        Object objAwait;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i != 0) {
                if (i == 1) {
                    zzhkVar = (zzhk) this.zzd;
                    ResultKt.throwOnFailure(obj);
                    objZza = obj;
                } else if (i == 2) {
                    zzhkVar = (zzhk) this.zzd;
                    ResultKt.throwOnFailure(obj);
                    objZza2 = obj;
                    if (!((Boolean) objZza2).booleanValue()) {
                        this.zzd = zzhkVar;
                        this.zza = 3;
                        objZzu = zzly.zzu(this.zzb, this);
                        if (objZzu == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.zzd = null;
                        this.zza = 4;
                        if (((zzhg) objZzu).zza(zzhkVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.zzd = null;
                    this.zza = 5;
                    if (this.zzb.zzz().await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    zzly zzlyVar = this.zzb;
                    Map map = zzlyVar.zzd;
                    String str = this.zzc;
                    map.put(str, completableDeferredCompletableDeferred$default);
                    zzze zzzeVarZzf = zzzf.zzf();
                    zzzeVarZzf.zze(str);
                    byte[] bArrZzd = ((zzzf) zzzeVarZzf.zzk()).zzd();
                    BuildersKt__Builders_commonKt.launch$default(zzlyVar.zzD().zzb(), null, null, new zzlj(zzlyVar, zzpp.zzh().zzi(bArrZzd, 0, bArrZzd.length), null), 3, null);
                    this.zza = 6;
                    objAwait = completableDeferredCompletableDeferred$default.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    zzhkVar = (zzhk) this.zzd;
                    ResultKt.throwOnFailure(obj);
                    objZzu = obj;
                    this.zzd = null;
                    this.zza = 4;
                    if (((zzhg) objZzu).zza(zzhkVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.zzd = null;
                    this.zza = 5;
                    if (this.zzb.zzz().await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    CompletableDeferred completableDeferredCompletableDeferred$default2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    zzly zzlyVar2 = this.zzb;
                    Map map2 = zzlyVar2.zzd;
                    String str2 = this.zzc;
                    map2.put(str2, completableDeferredCompletableDeferred$default2);
                    zzze zzzeVarZzf2 = zzzf.zzf();
                    zzzeVarZzf2.zze(str2);
                    byte[] bArrZzd2 = ((zzzf) zzzeVarZzf2.zzk()).zzd();
                    BuildersKt__Builders_commonKt.launch$default(zzlyVar2.zzD().zzb(), null, null, new zzlj(zzlyVar2, zzpp.zzh().zzi(bArrZzd2, 0, bArrZzd2.length), null), 3, null);
                    this.zza = 6;
                    objAwait = completableDeferredCompletableDeferred$default2.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 4) {
                    ResultKt.throwOnFailure(obj);
                    this.zzd = null;
                    this.zza = 5;
                    if (this.zzb.zzz().await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    CompletableDeferred completableDeferredCompletableDeferred$default3 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    zzly zzlyVar3 = this.zzb;
                    Map map3 = zzlyVar3.zzd;
                    String str3 = this.zzc;
                    map3.put(str3, completableDeferredCompletableDeferred$default3);
                    zzze zzzeVarZzf3 = zzzf.zzf();
                    zzzeVarZzf3.zze(str3);
                    byte[] bArrZzd3 = ((zzzf) zzzeVarZzf3.zzk()).zzd();
                    BuildersKt__Builders_commonKt.launch$default(zzlyVar3.zzD().zzb(), null, null, new zzlj(zzlyVar3, zzpp.zzh().zzi(bArrZzd3, 0, bArrZzd3.length), null), 3, null);
                    this.zza = 6;
                    objAwait = completableDeferredCompletableDeferred$default3.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i != 5) {
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                } else {
                    ResultKt.throwOnFailure(obj);
                    CompletableDeferred completableDeferredCompletableDeferred$default4 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    zzly zzlyVar4 = this.zzb;
                    Map map4 = zzlyVar4.zzd;
                    String str4 = this.zzc;
                    map4.put(str4, completableDeferredCompletableDeferred$default4);
                    zzze zzzeVarZzf4 = zzzf.zzf();
                    zzzeVarZzf4.zze(str4);
                    byte[] bArrZzd4 = ((zzzf) zzzeVarZzf4.zzk()).zzd();
                    BuildersKt__Builders_commonKt.launch$default(zzlyVar4.zzD().zzb(), null, null, new zzlj(zzlyVar4, zzpp.zzh().zzi(bArrZzd4, 0, bArrZzd4.length), null), 3, null);
                    this.zza = 6;
                    objAwait = completableDeferredCompletableDeferred$default4.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                zzxx zzxxVar = (zzxx) objAwait;
                zzxw zzxwVarZzf = zzxx.zzf();
                zzxwVarZzf.zze(this.zzc);
                zzya zzyaVarZzf = zzyb.zzf();
                zzyaVarZzf.zze(zzxxVar.zzl());
                zzxwVarZzf.zzr(zzyaVarZzf);
                zzxy zzxyVarZzf = zzxz.zzf();
                zzxyVarZzf.zze(zzxxVar.zzj());
                zzxyVarZzf.zzf(zzxxVar.zzM());
                zzxwVarZzf.zzs(zzxyVarZzf);
                Result.Companion companion = Result.INSTANCE;
                objM9345constructorimpl = Result.m9345constructorimpl(zzxwVarZzf.zzk());
                return Result.m9344boximpl(objM9345constructorimpl);
            }
            ResultKt.throwOnFailure(obj);
            zzhkVar = (zzhk) this.zzd;
            this.zzd = zzhkVar;
            this.zza = 1;
            objZza = this.zzb.zzn().zza(zzmc.zzd, this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objZza).booleanValue()) {
                zzcg zzcgVar = new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null);
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m9344boximpl(Result.m9345constructorimpl(ResultKt.createFailure(zzcgVar)));
            }
            this.zzd = zzhkVar;
            this.zza = 2;
            objZza2 = this.zzb.zzn().zza(zzmc.zzc, this);
            if (objZza2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (!((Boolean) objZza2).booleanValue()) {
                this.zzd = zzhkVar;
                this.zza = 3;
                objZzu = zzly.zzu(this.zzb, this);
                if (objZzu == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.zzd = null;
                this.zza = 4;
                if (((zzhg) objZzu).zza(zzhkVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.zzd = null;
            this.zza = 5;
            if (this.zzb.zzz().await(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            CompletableDeferred completableDeferredCompletableDeferred$default5 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            zzly zzlyVar5 = this.zzb;
            Map map5 = zzlyVar5.zzd;
            String str5 = this.zzc;
            map5.put(str5, completableDeferredCompletableDeferred$default5);
            zzze zzzeVarZzf5 = zzzf.zzf();
            zzzeVarZzf5.zze(str5);
            byte[] bArrZzd5 = ((zzzf) zzzeVarZzf5.zzk()).zzd();
            BuildersKt__Builders_commonKt.launch$default(zzlyVar5.zzD().zzb(), null, null, new zzlj(zzlyVar5, zzpp.zzh().zzi(bArrZzd5, 0, bArrZzd5.length), null), 3, null);
            this.zza = 6;
            objAwait = completableDeferredCompletableDeferred$default5.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzxx zzxxVar2 = (zzxx) objAwait;
            zzxw zzxwVarZzf2 = zzxx.zzf();
            zzxwVarZzf2.zze(this.zzc);
            zzya zzyaVarZzf2 = zzyb.zzf();
            zzyaVarZzf2.zze(zzxxVar2.zzl());
            zzxwVarZzf2.zzr(zzyaVarZzf2);
            zzxy zzxyVarZzf2 = zzxz.zzf();
            zzxyVarZzf2.zze(zzxxVar2.zzj());
            zzxyVarZzf2.zzf(zzxxVar2.zzM());
            zzxwVarZzf2.zzs(zzxyVarZzf2);
            Result.Companion companion3 = Result.INSTANCE;
            objM9345constructorimpl = Result.m9345constructorimpl(zzxwVarZzf2.zzk());
            return Result.m9344boximpl(objM9345constructorimpl);
        } catch (Exception e) {
            zzcg zzcgVarZza = zzh.zza(e, new zzcg(zzce.zzb, zzcd.zzW, e.getMessage(), null, 8, null));
            zzly zzlyVar6 = this.zzb;
            CompletableDeferred completableDeferred = (CompletableDeferred) zzlyVar6.zzd.remove(this.zzc);
            if (completableDeferred != null) {
                Boxing.boxBoolean(completableDeferred.completeExceptionally(zzcgVarZza));
            }
            Result.Companion companion4 = Result.INSTANCE;
            objM9345constructorimpl = Result.m9345constructorimpl(ResultKt.createFailure(zzcgVarZza));
        }
    }
}
