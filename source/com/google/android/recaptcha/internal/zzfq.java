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
final class zzfq extends SuspendLambda implements Function2 {
    Object zza;
    double zzb;
    int zzc;
    final /* synthetic */ zzgb zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ String zzf;
    final /* synthetic */ RecaptchaAction zzg;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfq(zzgb zzgbVar, long j, String str, RecaptchaAction recaptchaAction, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzgbVar;
        this.zze = j;
        this.zzf = str;
        this.zzg = recaptchaAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfq zzfqVar = new zzfq(this.zzd, this.zze, this.zzf, this.zzg, continuation);
        zzfqVar.zzh = obj;
        return zzfqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfq) create((zzhk) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0135 A[Catch: Exception -> 0x0152, zzcg -> 0x0166, PHI: r1 r3 r12
  0x0135: PHI (r1v25 com.google.android.recaptcha.internal.zzhk) = (r1v22 com.google.android.recaptcha.internal.zzhk), (r1v27 com.google.android.recaptcha.internal.zzhk) binds: [B:49:0x0133, B:6:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r3v20 com.google.android.recaptcha.internal.zzyg) = (r3v19 com.google.android.recaptcha.internal.zzyg), (r3v22 com.google.android.recaptcha.internal.zzyg) binds: [B:49:0x0133, B:6:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r12v26 java.lang.Object) = (r12v25 java.lang.Object), (r12v0 java.lang.Object) binds: [B:49:0x0133, B:6:0x0019] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {zzcg -> 0x0166, Exception -> 0x0152, blocks: (B:54:0x014a, B:55:0x014d, B:6:0x0019, B:50:0x0135, B:9:0x0022, B:48:0x011c, B:12:0x002f, B:45:0x0109, B:15:0x003a, B:39:0x00de, B:42:0x00ef, B:18:0x0049, B:36:0x00c9, B:21:0x0052, B:33:0x009a, B:24:0x005e, B:30:0x0087, B:27:0x006a), top: B:63:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0148  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzhk zzhkVar3;
        double d;
        zzhk zzhkVar4;
        zzhk zzhkVar5;
        zzxn zzxnVar;
        zzhk zzhkVar6;
        zzhk zzhkVar7;
        zzyg zzygVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.zzc) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    zzhkVar = (zzhk) this.zzh;
                    zzgb zzgbVar = this.zzd;
                    long j = this.zze;
                    zzfq zzfqVar = this;
                    this.zzh = zzhkVar;
                    this.zza = zzhkVar;
                    this.zzc = 1;
                    obj = new zzhg(new zzfu(zzgbVar, j, null));
                    if (obj != coroutine_suspended) {
                        zzhkVar2 = zzhkVar;
                        this.zzh = zzhkVar2;
                        this.zza = null;
                        this.zzc = 2;
                        obj = ((zzhg) obj).zza(zzhkVar, this);
                        if (obj != coroutine_suspended) {
                            zzhkVar3 = zzhkVar2;
                            double dLongValue = ((Number) obj).longValue();
                            double d2 = 0.45d * dLongValue;
                            this.zzh = zzhkVar3;
                            this.zza = zzhkVar3;
                            d = dLongValue * 0.55d;
                            this.zzb = d;
                            this.zzc = 3;
                            obj = this.zzd.zza.zzl(this.zzf, (long) d2, this);
                            if (obj != coroutine_suspended) {
                                zzhkVar4 = zzhkVar3;
                                this.zzh = zzhkVar4;
                                this.zza = null;
                                this.zzb = d;
                                this.zzc = 4;
                                obj = ((zzhf) obj).zza(zzhkVar3, this);
                                if (obj != coroutine_suspended) {
                                    zzhkVar5 = zzhkVar4;
                                    zzxx zzxxVar = (zzxx) obj;
                                    zzgb zzgbVar2 = this.zzd;
                                    zzfp zzfpVar = zzgbVar2.zza;
                                    RecaptchaAction recaptchaAction = this.zzg;
                                    zzxnVar = zzgbVar2.zze;
                                    if (zzxnVar == null) {
                                        zzxnVar = null;
                                    }
                                    zzye zzyeVarZzk = zzfpVar.zzk(recaptchaAction, zzxxVar, zzxnVar);
                                    this.zzh = zzhkVar5;
                                    this.zza = zzhkVar5;
                                    this.zzc = 5;
                                    obj = zzgbVar2.zza.zzm(zzyeVarZzk, (long) d, this);
                                    if (obj != coroutine_suspended) {
                                        zzhkVar6 = zzhkVar5;
                                        this.zzh = zzhkVar6;
                                        this.zza = null;
                                        this.zzc = 6;
                                        obj = ((zzhf) obj).zza(zzhkVar5, this);
                                        if (obj != coroutine_suspended) {
                                            zzhkVar7 = zzhkVar6;
                                            zzygVar = (zzyg) obj;
                                            this.zzh = zzygVar;
                                            this.zza = zzhkVar7;
                                            this.zzc = 7;
                                            obj = this.zzd.zza.zzo(zzygVar, this);
                                            if (obj != coroutine_suspended) {
                                                this.zzh = zzygVar;
                                                this.zza = null;
                                                this.zzc = 8;
                                                if (zzhj.zzb(zzhkVar7, (zzhf) obj, this) != coroutine_suspended) {
                                                    return zzygVar.zzj();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    zzhkVar = (zzhk) this.zza;
                    zzhkVar2 = (zzhk) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    this.zzh = zzhkVar2;
                    this.zza = null;
                    this.zzc = 2;
                    obj = ((zzhg) obj).zza(zzhkVar, this);
                    if (obj != coroutine_suspended) {
                        zzhkVar3 = zzhkVar2;
                        double dLongValue2 = ((Number) obj).longValue();
                        double d3 = 0.45d * dLongValue2;
                        this.zzh = zzhkVar3;
                        this.zza = zzhkVar3;
                        d = dLongValue2 * 0.55d;
                        this.zzb = d;
                        this.zzc = 3;
                        obj = this.zzd.zza.zzl(this.zzf, (long) d3, this);
                        if (obj != coroutine_suspended) {
                            zzhkVar4 = zzhkVar3;
                            this.zzh = zzhkVar4;
                            this.zza = null;
                            this.zzb = d;
                            this.zzc = 4;
                            obj = ((zzhf) obj).zza(zzhkVar3, this);
                            if (obj != coroutine_suspended) {
                                zzhkVar5 = zzhkVar4;
                                zzxx zzxxVar2 = (zzxx) obj;
                                zzgb zzgbVar3 = this.zzd;
                                zzfp zzfpVar2 = zzgbVar3.zza;
                                RecaptchaAction recaptchaAction2 = this.zzg;
                                zzxnVar = zzgbVar3.zze;
                                if (zzxnVar == null) {
                                    zzxnVar = null;
                                }
                                zzye zzyeVarZzk2 = zzfpVar2.zzk(recaptchaAction2, zzxxVar2, zzxnVar);
                                this.zzh = zzhkVar5;
                                this.zza = zzhkVar5;
                                this.zzc = 5;
                                obj = zzgbVar3.zza.zzm(zzyeVarZzk2, (long) d, this);
                                if (obj != coroutine_suspended) {
                                    zzhkVar6 = zzhkVar5;
                                    this.zzh = zzhkVar6;
                                    this.zza = null;
                                    this.zzc = 6;
                                    obj = ((zzhf) obj).zza(zzhkVar5, this);
                                    if (obj != coroutine_suspended) {
                                        zzhkVar7 = zzhkVar6;
                                        zzygVar = (zzyg) obj;
                                        this.zzh = zzygVar;
                                        this.zza = zzhkVar7;
                                        this.zzc = 7;
                                        obj = this.zzd.zza.zzo(zzygVar, this);
                                        if (obj != coroutine_suspended) {
                                            this.zzh = zzygVar;
                                            this.zza = null;
                                            this.zzc = 8;
                                            if (zzhj.zzb(zzhkVar7, (zzhf) obj, this) != coroutine_suspended) {
                                                return zzygVar.zzj();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 2:
                    zzhkVar3 = (zzhk) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    double dLongValue3 = ((Number) obj).longValue();
                    double d4 = 0.45d * dLongValue3;
                    this.zzh = zzhkVar3;
                    this.zza = zzhkVar3;
                    d = dLongValue3 * 0.55d;
                    this.zzb = d;
                    this.zzc = 3;
                    obj = this.zzd.zza.zzl(this.zzf, (long) d4, this);
                    if (obj != coroutine_suspended) {
                        zzhkVar4 = zzhkVar3;
                        this.zzh = zzhkVar4;
                        this.zza = null;
                        this.zzb = d;
                        this.zzc = 4;
                        obj = ((zzhf) obj).zza(zzhkVar3, this);
                        if (obj != coroutine_suspended) {
                            zzhkVar5 = zzhkVar4;
                            zzxx zzxxVar3 = (zzxx) obj;
                            zzgb zzgbVar4 = this.zzd;
                            zzfp zzfpVar3 = zzgbVar4.zza;
                            RecaptchaAction recaptchaAction3 = this.zzg;
                            zzxnVar = zzgbVar4.zze;
                            if (zzxnVar == null) {
                                zzxnVar = null;
                            }
                            zzye zzyeVarZzk3 = zzfpVar3.zzk(recaptchaAction3, zzxxVar3, zzxnVar);
                            this.zzh = zzhkVar5;
                            this.zza = zzhkVar5;
                            this.zzc = 5;
                            obj = zzgbVar4.zza.zzm(zzyeVarZzk3, (long) d, this);
                            if (obj != coroutine_suspended) {
                                zzhkVar6 = zzhkVar5;
                                this.zzh = zzhkVar6;
                                this.zza = null;
                                this.zzc = 6;
                                obj = ((zzhf) obj).zza(zzhkVar5, this);
                                if (obj != coroutine_suspended) {
                                    zzhkVar7 = zzhkVar6;
                                    zzygVar = (zzyg) obj;
                                    this.zzh = zzygVar;
                                    this.zza = zzhkVar7;
                                    this.zzc = 7;
                                    obj = this.zzd.zza.zzo(zzygVar, this);
                                    if (obj != coroutine_suspended) {
                                        this.zzh = zzygVar;
                                        this.zza = null;
                                        this.zzc = 8;
                                        if (zzhj.zzb(zzhkVar7, (zzhf) obj, this) != coroutine_suspended) {
                                            return zzygVar.zzj();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 3:
                    d = this.zzb;
                    zzhkVar3 = (zzhk) this.zza;
                    zzhkVar4 = (zzhk) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    this.zzh = zzhkVar4;
                    this.zza = null;
                    this.zzb = d;
                    this.zzc = 4;
                    obj = ((zzhf) obj).zza(zzhkVar3, this);
                    if (obj != coroutine_suspended) {
                        zzhkVar5 = zzhkVar4;
                        zzxx zzxxVar4 = (zzxx) obj;
                        zzgb zzgbVar5 = this.zzd;
                        zzfp zzfpVar4 = zzgbVar5.zza;
                        RecaptchaAction recaptchaAction4 = this.zzg;
                        zzxnVar = zzgbVar5.zze;
                        if (zzxnVar == null) {
                            zzxnVar = null;
                        }
                        zzye zzyeVarZzk4 = zzfpVar4.zzk(recaptchaAction4, zzxxVar4, zzxnVar);
                        this.zzh = zzhkVar5;
                        this.zza = zzhkVar5;
                        this.zzc = 5;
                        obj = zzgbVar5.zza.zzm(zzyeVarZzk4, (long) d, this);
                        if (obj != coroutine_suspended) {
                            zzhkVar6 = zzhkVar5;
                            this.zzh = zzhkVar6;
                            this.zza = null;
                            this.zzc = 6;
                            obj = ((zzhf) obj).zza(zzhkVar5, this);
                            if (obj != coroutine_suspended) {
                                zzhkVar7 = zzhkVar6;
                                zzygVar = (zzyg) obj;
                                this.zzh = zzygVar;
                                this.zza = zzhkVar7;
                                this.zzc = 7;
                                obj = this.zzd.zza.zzo(zzygVar, this);
                                if (obj != coroutine_suspended) {
                                    this.zzh = zzygVar;
                                    this.zza = null;
                                    this.zzc = 8;
                                    if (zzhj.zzb(zzhkVar7, (zzhf) obj, this) != coroutine_suspended) {
                                        return zzygVar.zzj();
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 4:
                    d = this.zzb;
                    zzhkVar5 = (zzhk) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    zzxx zzxxVar5 = (zzxx) obj;
                    zzgb zzgbVar6 = this.zzd;
                    zzfp zzfpVar5 = zzgbVar6.zza;
                    RecaptchaAction recaptchaAction5 = this.zzg;
                    zzxnVar = zzgbVar6.zze;
                    if (zzxnVar == null) {
                        zzxnVar = null;
                    }
                    zzye zzyeVarZzk5 = zzfpVar5.zzk(recaptchaAction5, zzxxVar5, zzxnVar);
                    this.zzh = zzhkVar5;
                    this.zza = zzhkVar5;
                    this.zzc = 5;
                    obj = zzgbVar6.zza.zzm(zzyeVarZzk5, (long) d, this);
                    if (obj != coroutine_suspended) {
                        zzhkVar6 = zzhkVar5;
                        this.zzh = zzhkVar6;
                        this.zza = null;
                        this.zzc = 6;
                        obj = ((zzhf) obj).zza(zzhkVar5, this);
                        if (obj != coroutine_suspended) {
                            zzhkVar7 = zzhkVar6;
                            zzygVar = (zzyg) obj;
                            this.zzh = zzygVar;
                            this.zza = zzhkVar7;
                            this.zzc = 7;
                            obj = this.zzd.zza.zzo(zzygVar, this);
                            if (obj != coroutine_suspended) {
                                this.zzh = zzygVar;
                                this.zza = null;
                                this.zzc = 8;
                                if (zzhj.zzb(zzhkVar7, (zzhf) obj, this) != coroutine_suspended) {
                                    return zzygVar.zzj();
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 5:
                    zzhkVar5 = (zzhk) this.zza;
                    zzhkVar6 = (zzhk) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    this.zzh = zzhkVar6;
                    this.zza = null;
                    this.zzc = 6;
                    obj = ((zzhf) obj).zza(zzhkVar5, this);
                    if (obj != coroutine_suspended) {
                        zzhkVar7 = zzhkVar6;
                        zzygVar = (zzyg) obj;
                        this.zzh = zzygVar;
                        this.zza = zzhkVar7;
                        this.zzc = 7;
                        obj = this.zzd.zza.zzo(zzygVar, this);
                        if (obj != coroutine_suspended) {
                            this.zzh = zzygVar;
                            this.zza = null;
                            this.zzc = 8;
                            if (zzhj.zzb(zzhkVar7, (zzhf) obj, this) != coroutine_suspended) {
                                return zzygVar.zzj();
                            }
                        }
                    }
                    return coroutine_suspended;
                case 6:
                    zzhkVar7 = (zzhk) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    zzygVar = (zzyg) obj;
                    this.zzh = zzygVar;
                    this.zza = zzhkVar7;
                    this.zzc = 7;
                    obj = this.zzd.zza.zzo(zzygVar, this);
                    if (obj != coroutine_suspended) {
                        this.zzh = zzygVar;
                        this.zza = null;
                        this.zzc = 8;
                        if (zzhj.zzb(zzhkVar7, (zzhf) obj, this) != coroutine_suspended) {
                            return zzygVar.zzj();
                        }
                    }
                    return coroutine_suspended;
                case 7:
                    zzhkVar7 = (zzhk) this.zza;
                    zzygVar = (zzyg) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    this.zzh = zzygVar;
                    this.zza = null;
                    this.zzc = 8;
                    if (zzhj.zzb(zzhkVar7, (zzhf) obj, this) != coroutine_suspended) {
                        return zzygVar.zzj();
                    }
                    return coroutine_suspended;
                default:
                    zzygVar = (zzyg) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    return zzygVar.zzj();
            }
        } catch (zzcg e) {
            throw e;
        } catch (Exception e2) {
            throw new zzcg(zzce.zzb, zzcd.zzaB, e2.getMessage(), null, 8, null);
        }
    }
}
