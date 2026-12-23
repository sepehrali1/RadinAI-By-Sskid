package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzg zzc;
    final /* synthetic */ String zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzf(long j, zzg zzgVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = j;
        this.zzc = zzgVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzf zzfVar = new zzf(this.zzb, this.zzc, this.zzd, continuation);
        zzfVar.zze = obj;
        return zzfVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzf) create((zzgr) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        if (r15 != r1) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws com.google.android.recaptcha.internal.zzcg {
        /*
            r14 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.zza
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> Lf
            goto L3b
        Lf:
            r0 = move-exception
            r15 = r0
            r6 = r15
            goto L47
        L13:
            java.lang.Object r14 = r14.zze
            com.google.android.recaptcha.internal.zzcg r14 = (com.google.android.recaptcha.internal.zzcg) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L72
        L1b:
            kotlin.ResultKt.throwOnFailure(r15)
            java.lang.Object r15 = r14.zze
            com.google.android.recaptcha.internal.zzgr r15 = (com.google.android.recaptcha.internal.zzgr) r15
            long r3 = r14.zzb     // Catch: java.lang.Exception -> Lf
            com.google.android.recaptcha.internal.zze r0 = new com.google.android.recaptcha.internal.zze     // Catch: java.lang.Exception -> Lf
            com.google.android.recaptcha.internal.zzg r5 = r14.zzc     // Catch: java.lang.Exception -> Lf
            java.lang.String r6 = r14.zzd     // Catch: java.lang.Exception -> Lf
            r7 = 0
            r0.<init>(r15, r5, r6, r7)     // Catch: java.lang.Exception -> Lf
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0     // Catch: java.lang.Exception -> Lf
            r15 = r14
            kotlin.coroutines.Continuation r15 = (kotlin.coroutines.Continuation) r15     // Catch: java.lang.Exception -> Lf
            r14.zza = r2     // Catch: java.lang.Exception -> Lf
            java.lang.Object r15 = kotlinx.coroutines.TimeoutKt.withTimeout(r3, r0, r15)     // Catch: java.lang.Exception -> Lf
            if (r15 == r1) goto L70
        L3b:
            kotlin.Result r15 = (kotlin.Result) r15     // Catch: java.lang.Exception -> Lf
            java.lang.Object r15 = r15.getValue()     // Catch: java.lang.Exception -> Lf
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> Lf
            com.google.android.recaptcha.internal.zzxx r15 = (com.google.android.recaptcha.internal.zzxx) r15     // Catch: java.lang.Exception -> Lf
            return r15
        L47:
            com.google.android.recaptcha.internal.zzcg r7 = new com.google.android.recaptcha.internal.zzcg
            com.google.android.recaptcha.internal.zzce r8 = com.google.android.recaptcha.internal.zzce.zzb
            com.google.android.recaptcha.internal.zzcd r9 = com.google.android.recaptcha.internal.zzcd.zzaa
            java.lang.String r10 = r6.getMessage()
            r12 = 8
            r13 = 0
            r11 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13)
            com.google.android.recaptcha.internal.zzcg r15 = com.google.android.recaptcha.internal.zzh.zza(r6, r7)
            com.google.android.recaptcha.internal.zzg r2 = r14.zzc
            java.lang.String r3 = r14.zzd
            long r4 = r14.zzb
            r7 = r14
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r14.zze = r15
            r0 = 2
            r14.zza = r0
            java.lang.Object r14 = r2.zze(r3, r4, r6, r7)
            if (r14 != r1) goto L71
        L70:
            return r1
        L71:
            r14 = r15
        L72:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzf.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
