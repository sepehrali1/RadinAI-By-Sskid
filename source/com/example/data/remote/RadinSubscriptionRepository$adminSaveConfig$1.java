package com.example.data.remote;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
@DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {627}, m = "adminSaveConfig-gIAlu-s", n = {"config", "path", "safeCreatorName", "rawHandle", "safeTelegram", "safeOfficialMsg", "payload"}, nl = {628}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 2)
final class RadinSubscriptionRepository$adminSaveConfig$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RadinSubscriptionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RadinSubscriptionRepository$adminSaveConfig$1(RadinSubscriptionRepository radinSubscriptionRepository, Continuation<? super RadinSubscriptionRepository$adminSaveConfig$1> continuation) {
        super(continuation);
        this.this$0 = radinSubscriptionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8659adminSaveConfiggIAlus = this.this$0.m8659adminSaveConfiggIAlus(null, this);
        return objM8659adminSaveConfiggIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8659adminSaveConfiggIAlus : Result.m9344boximpl(objM8659adminSaveConfiggIAlus);
    }
}
