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
@DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {664}, m = "adminCreateReferralCode-hUnOzRk", n = {"rawSecretCode", "label", "grantsRole", "grantsPlan", "normalized", "hash", "path", "uid", "payload", "maxUses"}, nl = {665}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0"}, v = 2)
final class RadinSubscriptionRepository$adminCreateReferralCode$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RadinSubscriptionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RadinSubscriptionRepository$adminCreateReferralCode$1(RadinSubscriptionRepository radinSubscriptionRepository, Continuation<? super RadinSubscriptionRepository$adminCreateReferralCode$1> continuation) {
        super(continuation);
        this.this$0 = radinSubscriptionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8656adminCreateReferralCodehUnOzRk = this.this$0.m8656adminCreateReferralCodehUnOzRk(null, null, null, null, 0L, this);
        return objM8656adminCreateReferralCodehUnOzRk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8656adminCreateReferralCodehUnOzRk : Result.m9344boximpl(objM8656adminCreateReferralCodehUnOzRk);
    }
}
