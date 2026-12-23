package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzgc extends SuspendLambda implements Function2 {
    Object zza;
    double zzb;
    int zzc;
    final /* synthetic */ zzge zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ String zzf;
    final /* synthetic */ RecaptchaAction zzg;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzgc(zzge zzgeVar, long j, String str, RecaptchaAction recaptchaAction, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzgeVar;
        this.zze = j;
        this.zzf = str;
        this.zzg = recaptchaAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgc zzgcVar = new zzgc(this.zzd, this.zze, this.zzf, this.zzg, continuation);
        zzgcVar.zzh = obj;
        return zzgcVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgc) create((zzhk) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe A[Catch: Exception -> 0x013d, zzcg -> 0x0150, PHI: r2 r5
  0x00fe: PHI (r2v14 java.lang.Object) = (r2v13 java.lang.Object), (r2v27 java.lang.Object) binds: [B:43:0x00fc, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r5v5 com.google.android.recaptcha.internal.zzhk) = (r5v4 com.google.android.recaptcha.internal.zzhk), (r5v9 com.google.android.recaptcha.internal.zzhk) binds: [B:43:0x00fc, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {zzcg -> 0x0150, Exception -> 0x013d, blocks: (B:10:0x001e, B:49:0x0128, B:13:0x002b, B:46:0x0115, B:16:0x0038, B:44:0x00fe, B:19:0x0048, B:42:0x00ed, B:22:0x0056, B:36:0x00c3, B:39:0x00d4, B:25:0x0067, B:33:0x00af, B:28:0x0075, B:30:0x0085, B:52:0x012e, B:53:0x013c), top: B:59:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0115 A[Catch: Exception -> 0x013d, zzcg -> 0x0150, PHI: r2 r3 r5
  0x0115: PHI (r2v16 com.google.android.recaptcha.internal.zzyg) = (r2v15 com.google.android.recaptcha.internal.zzyg), (r2v30 com.google.android.recaptcha.internal.zzyg) binds: [B:45:0x0113, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x0115: PHI (r3v4 java.lang.Object) = (r3v3 java.lang.Object), (r3v8 java.lang.Object) binds: [B:45:0x0113, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x0115: PHI (r5v6 com.google.android.recaptcha.internal.zzhk) = (r5v5 com.google.android.recaptcha.internal.zzhk), (r5v10 com.google.android.recaptcha.internal.zzhk) binds: [B:45:0x0113, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {zzcg -> 0x0150, Exception -> 0x013d, blocks: (B:10:0x001e, B:49:0x0128, B:13:0x002b, B:46:0x0115, B:16:0x0038, B:44:0x00fe, B:19:0x0048, B:42:0x00ed, B:22:0x0056, B:36:0x00c3, B:39:0x00d4, B:25:0x0067, B:33:0x00af, B:28:0x0075, B:30:0x0085, B:52:0x012e, B:53:0x013c), top: B:59:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0127  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        Object objZzl;
        double d;
        zzhk zzhkVar2;
        Object objZza;
        double d2;
        zzxn zzxnVar;
        Object objZzm;
        zzhk zzhkVar3;
        Object objZza2;
        zzyg zzygVar;
        Object objZzo;
        zzyg zzygVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzhkVar = (zzhk) this.zzh;
                zzge zzgeVar = this.zzd;
                if (!Intrinsics.areEqual(zzgeVar.zzb, zzdv.zzb)) {
                    throw new zzcg(zzce.zzb, zzcd.zzas, null, null, 12, null);
                }
                double d3 = this.zze;
                double d4 = 0.45d * d3;
                this.zzh = zzhkVar;
                this.zza = zzhkVar;
                double d5 = d3 * 0.55d;
                this.zzb = d5;
                this.zzc = 1;
                objZzl = zzgeVar.zza.zzl(this.zzf, (long) d4, this);
                if (objZzl != coroutine_suspended) {
                    d = d5;
                    zzhkVar2 = zzhkVar;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                d = this.zzb;
                zzhkVar = (zzhk) this.zza;
                zzhk zzhkVar4 = (zzhk) this.zzh;
                ResultKt.throwOnFailure(obj);
                zzhkVar2 = zzhkVar4;
                objZzl = obj;
            } else {
                if (i == 2) {
                    d2 = this.zzb;
                    zzhk zzhkVar5 = (zzhk) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    zzhkVar2 = zzhkVar5;
                    objZza = obj;
                    zzxx zzxxVar = (zzxx) objZza;
                    zzge zzgeVar2 = this.zzd;
                    zzfp zzfpVar = zzgeVar2.zza;
                    RecaptchaAction recaptchaAction = this.zzg;
                    zzxnVar = zzgeVar2.zzc;
                    if (zzxnVar == null) {
                        zzxnVar = null;
                    }
                    zzye zzyeVarZzk = zzfpVar.zzk(recaptchaAction, zzxxVar, zzxnVar);
                    this.zzh = zzhkVar2;
                    this.zza = zzhkVar2;
                    this.zzc = 3;
                    objZzm = zzgeVar2.zza.zzm(zzyeVarZzk, (long) d2, this);
                    if (objZzm != coroutine_suspended) {
                        zzhkVar3 = zzhkVar2;
                        this.zzh = zzhkVar3;
                        this.zza = null;
                        this.zzc = 4;
                        objZza2 = ((zzhf) objZzm).zza(zzhkVar2, this);
                        if (objZza2 != coroutine_suspended) {
                            zzygVar = (zzyg) objZza2;
                            this.zzh = zzygVar;
                            this.zza = zzhkVar3;
                            this.zzc = 5;
                            objZzo = this.zzd.zza.zzo(zzygVar, this);
                            if (objZzo != coroutine_suspended) {
                                this.zzh = zzygVar;
                                this.zza = null;
                                this.zzc = 6;
                                if (zzhj.zzb(zzhkVar3, (zzhf) objZzo, this) != coroutine_suspended) {
                                    zzygVar2 = zzygVar;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    zzhk zzhkVar6 = (zzhk) this.zza;
                    zzhkVar3 = (zzhk) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    zzhkVar2 = zzhkVar6;
                    objZzm = obj;
                    this.zzh = zzhkVar3;
                    this.zza = null;
                    this.zzc = 4;
                    objZza2 = ((zzhf) objZzm).zza(zzhkVar2, this);
                    if (objZza2 != coroutine_suspended) {
                        zzygVar = (zzyg) objZza2;
                        this.zzh = zzygVar;
                        this.zza = zzhkVar3;
                        this.zzc = 5;
                        objZzo = this.zzd.zza.zzo(zzygVar, this);
                        if (objZzo != coroutine_suspended) {
                            this.zzh = zzygVar;
                            this.zza = null;
                            this.zzc = 6;
                            if (zzhj.zzb(zzhkVar3, (zzhf) objZzo, this) != coroutine_suspended) {
                                zzygVar2 = zzygVar;
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 4) {
                    zzhk zzhkVar7 = (zzhk) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    zzhkVar3 = zzhkVar7;
                    objZza2 = obj;
                    zzygVar = (zzyg) objZza2;
                    this.zzh = zzygVar;
                    this.zza = zzhkVar3;
                    this.zzc = 5;
                    objZzo = this.zzd.zza.zzo(zzygVar, this);
                    if (objZzo != coroutine_suspended) {
                        this.zzh = zzygVar;
                        this.zza = null;
                        this.zzc = 6;
                        if (zzhj.zzb(zzhkVar3, (zzhf) objZzo, this) != coroutine_suspended) {
                            zzygVar2 = zzygVar;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 5) {
                    zzhk zzhkVar8 = (zzhk) this.zza;
                    zzyg zzygVar3 = (zzyg) this.zzh;
                    ResultKt.throwOnFailure(obj);
                    zzhkVar3 = zzhkVar8;
                    zzygVar = zzygVar3;
                    objZzo = obj;
                    this.zzh = zzygVar;
                    this.zza = null;
                    this.zzc = 6;
                    if (zzhj.zzb(zzhkVar3, (zzhf) objZzo, this) != coroutine_suspended) {
                        zzygVar2 = zzygVar;
                    }
                    return coroutine_suspended;
                }
                zzygVar2 = (zzyg) this.zzh;
                ResultKt.throwOnFailure(obj);
            }
            return zzygVar2.zzj();
            this.zzh = zzhkVar2;
            this.zza = null;
            this.zzb = d;
            this.zzc = 2;
            objZza = ((zzhf) objZzl).zza(zzhkVar, this);
            if (objZza != coroutine_suspended) {
                d2 = d;
                zzxx zzxxVar2 = (zzxx) objZza;
                zzge zzgeVar3 = this.zzd;
                zzfp zzfpVar2 = zzgeVar3.zza;
                RecaptchaAction recaptchaAction2 = this.zzg;
                zzxnVar = zzgeVar3.zzc;
                if (zzxnVar == null) {
                    zzxnVar = null;
                }
                zzye zzyeVarZzk2 = zzfpVar2.zzk(recaptchaAction2, zzxxVar2, zzxnVar);
                this.zzh = zzhkVar2;
                this.zza = zzhkVar2;
                this.zzc = 3;
                objZzm = zzgeVar3.zza.zzm(zzyeVarZzk2, (long) d2, this);
                if (objZzm != coroutine_suspended) {
                    zzhkVar3 = zzhkVar2;
                    this.zzh = zzhkVar3;
                    this.zza = null;
                    this.zzc = 4;
                    objZza2 = ((zzhf) objZzm).zza(zzhkVar2, this);
                    if (objZza2 != coroutine_suspended) {
                        zzygVar = (zzyg) objZza2;
                        this.zzh = zzygVar;
                        this.zza = zzhkVar3;
                        this.zzc = 5;
                        objZzo = this.zzd.zza.zzo(zzygVar, this);
                        if (objZzo != coroutine_suspended) {
                            this.zzh = zzygVar;
                            this.zza = null;
                            this.zzc = 6;
                            if (zzhj.zzb(zzhkVar3, (zzhf) objZzo, this) != coroutine_suspended) {
                                zzygVar2 = zzygVar;
                                return zzygVar2.zzj();
                            }
                        }
                    }
                }
            }
            return coroutine_suspended;
        } catch (zzcg e) {
            throw e;
        } catch (Exception e2) {
            throw new zzcg(zzce.zzb, zzcd.zzaC, e2.getMessage(), null, 8, null);
        }
    }
}
