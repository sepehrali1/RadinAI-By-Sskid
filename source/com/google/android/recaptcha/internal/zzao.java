package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzao extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzar zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzao(zzar zzarVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzarVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzao zzaoVar = new zzao(this.zzb, this.zzc, continuation);
        zzaoVar.zzd = obj;
        return zzaoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzao) create((zzhk) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        if (r8 != r0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (r8 == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.zza
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r8)
            goto L54
        Lf:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L13
            goto L42
        L13:
            r8 = move-exception
            goto L45
        L15:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.zzd
            com.google.android.recaptcha.internal.zzhk r8 = (com.google.android.recaptcha.internal.zzhk) r8
            com.google.android.recaptcha.internal.zzar r1 = r7.zzb     // Catch: java.lang.Exception -> L13
            int r3 = r1.zza()     // Catch: java.lang.Exception -> L13
            com.google.android.recaptcha.internal.zzan r4 = new com.google.android.recaptcha.internal.zzan     // Catch: java.lang.Exception -> L13
            java.lang.String r5 = r7.zzc     // Catch: java.lang.Exception -> L13
            r6 = 0
            r4.<init>(r1, r5, r6)     // Catch: java.lang.Exception -> L13
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4     // Catch: java.lang.Exception -> L13
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L13
            r7.zza = r2     // Catch: java.lang.Exception -> L13
            com.google.android.recaptcha.internal.zzhf r2 = new com.google.android.recaptcha.internal.zzhf     // Catch: java.lang.Exception -> L13
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)     // Catch: java.lang.Exception -> L13
            r5 = 37
            r2.<init>(r5, r4, r3)     // Catch: java.lang.Exception -> L13
            java.lang.Object r8 = r2.zza(r8, r1)     // Catch: java.lang.Exception -> L13
            if (r8 == r0) goto L53
        L42:
            com.google.android.recaptcha.internal.zzat r8 = (com.google.android.recaptcha.internal.zzat) r8     // Catch: java.lang.Exception -> L13
            return r8
        L45:
            com.google.android.recaptcha.internal.zzar r1 = r7.zzb
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r3 = 2
            r7.zza = r3
            java.lang.Object r8 = r1.zzg(r8, r2)
            if (r8 != r0) goto L54
        L53:
            return r0
        L54:
            com.google.android.recaptcha.internal.zzat r8 = (com.google.android.recaptcha.internal.zzat) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzao.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
