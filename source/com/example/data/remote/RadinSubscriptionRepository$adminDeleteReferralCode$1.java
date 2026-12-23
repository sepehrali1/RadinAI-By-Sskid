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
@DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository", f = "RadinSubscriptionRepository.kt", i = {0, 0}, l = {694}, m = "adminDeleteReferralCode-gIAlu-s", n = {"codeHash", "path"}, nl = {695}, s = {"L$0", "L$1"}, v = 2)
final class RadinSubscriptionRepository$adminDeleteReferralCode$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RadinSubscriptionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RadinSubscriptionRepository$adminDeleteReferralCode$1(RadinSubscriptionRepository radinSubscriptionRepository, Continuation<? super RadinSubscriptionRepository$adminDeleteReferralCode$1> continuation) {
        super(continuation);
        this.this$0 = radinSubscriptionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8657adminDeleteReferralCodegIAlus = this.this$0.m8657adminDeleteReferralCodegIAlus(null, this);
        return objM8657adminDeleteReferralCodegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8657adminDeleteReferralCodegIAlus : Result.m9344boximpl(objM8657adminDeleteReferralCodegIAlus);
    }
}
