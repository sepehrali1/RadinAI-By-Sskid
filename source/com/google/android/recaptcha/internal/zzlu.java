package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlu extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlu(zzly zzlyVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzlyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzlu zzluVar = new zzlu(this.zzb, continuation);
        zzluVar.zzc = obj;
        return zzluVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlu) create((zzhk) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
    
        if (r11.zzb.zzn().zzc(com.google.android.recaptcha.internal.zzmc.zzb, r11) == r0) goto L19;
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
            if (r1 == 0) goto L14
            java.lang.Object r4 = r11.zzc
            com.google.android.recaptcha.internal.zzhk r4 = (com.google.android.recaptcha.internal.zzhk) r4
            kotlin.ResultKt.throwOnFailure(r12)
            if (r1 == r3) goto L40
            goto L61
        L14:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.zzc
            com.google.android.recaptcha.internal.zzhk r12 = (com.google.android.recaptcha.internal.zzhk) r12
            com.google.android.recaptcha.internal.zzly r1 = r11.zzb
            com.google.android.recaptcha.internal.zzdj r1 = r1.zzn()
            r4 = 3
            com.google.android.recaptcha.internal.zzmc[] r4 = new com.google.android.recaptcha.internal.zzmc[r4]
            r5 = 0
            com.google.android.recaptcha.internal.zzmc r6 = com.google.android.recaptcha.internal.zzmc.zzd
            r4[r5] = r6
            com.google.android.recaptcha.internal.zzmc r5 = com.google.android.recaptcha.internal.zzmc.zzc
            r4[r3] = r5
            com.google.android.recaptcha.internal.zzmc r5 = com.google.android.recaptcha.internal.zzmc.zzb
            r4[r2] = r5
            r5 = r11
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r11.zzc = r12
            r11.zza = r3
            java.lang.Object r1 = r1.zzb(r4, r5)
            if (r1 == r0) goto L84
            r4 = r12
            r12 = r1
        L40:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L4b
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L4b:
            com.google.android.recaptcha.internal.zzly r12 = r11.zzb
            com.google.android.recaptcha.internal.zzdj r12 = r12.zzn()
            com.google.android.recaptcha.internal.zzmc r1 = com.google.android.recaptcha.internal.zzmc.zzb
            r5 = r11
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r11.zzc = r4
            r11.zza = r2
            java.lang.Object r12 = r12.zzc(r1, r5)
            if (r12 != r0) goto L61
            goto L84
        L61:
            com.google.android.recaptcha.internal.zzly r11 = r11.zzb
            r12 = 0
            kotlinx.coroutines.CompletableDeferred r0 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(r12, r3, r12)
            r11.zza = r0
            com.google.android.recaptcha.internal.zzcr r0 = com.google.android.recaptcha.internal.zzly.zzl(r11)
            kotlinx.coroutines.CoroutineScope r5 = r0.zza()
            com.google.android.recaptcha.internal.zzlt r0 = new com.google.android.recaptcha.internal.zzlt
            r0.<init>(r4, r11, r12)
            r8 = r0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzlu.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
