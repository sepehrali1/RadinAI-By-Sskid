package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzg zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzb(zzg zzgVar, String str, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgVar;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzb zzbVar = new zzb(this.zzb, this.zzc, this.zzd, continuation);
        zzbVar.zze = obj;
        return zzbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzb) create((zzhk) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r12 != r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        if (r12 == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.zza
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L17
            if (r1 == r2) goto L13
            kotlin.ResultKt.throwOnFailure(r12)
            goto L75
        L13:
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L60
            goto L57
        L17:
            java.lang.Object r1 = r11.zze
            com.google.android.recaptcha.internal.zzhk r1 = (com.google.android.recaptcha.internal.zzhk) r1
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L60
            goto L48
        L1f:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.zze
            r1 = r12
            com.google.android.recaptcha.internal.zzhk r1 = (com.google.android.recaptcha.internal.zzhk) r1
            com.google.android.recaptcha.internal.zzg r8 = r11.zzb     // Catch: java.lang.Exception -> L60
            java.lang.String r9 = r11.zzc     // Catch: java.lang.Exception -> L60
            long r6 = r11.zzd     // Catch: java.lang.Exception -> L60
            r12 = r11
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12     // Catch: java.lang.Exception -> L60
            r11.zze = r1     // Catch: java.lang.Exception -> L60
            r11.zza = r3     // Catch: java.lang.Exception -> L60
            int r12 = r8.zzj()     // Catch: java.lang.Exception -> L60
            com.google.android.recaptcha.internal.zzf r5 = new com.google.android.recaptcha.internal.zzf     // Catch: java.lang.Exception -> L60
            r10 = 0
            r5.<init>(r6, r8, r9, r10)     // Catch: java.lang.Exception -> L60
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5     // Catch: java.lang.Exception -> L60
            com.google.android.recaptcha.internal.zzhf r3 = new com.google.android.recaptcha.internal.zzhf     // Catch: java.lang.Exception -> L60
            r3.<init>(r12, r5, r4)     // Catch: java.lang.Exception -> L60
            if (r3 == r0) goto L74
            r12 = r3
        L48:
            com.google.android.recaptcha.internal.zzhf r12 = (com.google.android.recaptcha.internal.zzhf) r12     // Catch: java.lang.Exception -> L60
            r3 = r11
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.lang.Exception -> L60
            r11.zze = r4     // Catch: java.lang.Exception -> L60
            r11.zza = r2     // Catch: java.lang.Exception -> L60
            java.lang.Object r12 = r12.zza(r1, r3)     // Catch: java.lang.Exception -> L60
            if (r12 == r0) goto L74
        L57:
            com.google.android.recaptcha.internal.zzxx r12 = (com.google.android.recaptcha.internal.zzxx) r12     // Catch: java.lang.Exception -> L60
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Exception -> L60
            java.lang.Object r11 = kotlin.Result.m9345constructorimpl(r12)     // Catch: java.lang.Exception -> L60
            goto L79
        L60:
            kotlin.Result$Companion r12 = kotlin.Result.INSTANCE
            com.google.android.recaptcha.internal.zzg r12 = r11.zzb
            java.lang.String r1 = r11.zzc
            r2 = r11
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r11.zze = r4
            r3 = 3
            r11.zza = r3
            java.lang.Object r12 = r12.zza(r1, r2)
            if (r12 != r0) goto L75
        L74:
            return r0
        L75:
            java.lang.Object r11 = kotlin.Result.m9345constructorimpl(r12)
        L79:
            kotlin.Result r11 = kotlin.Result.m9344boximpl(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzb.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
