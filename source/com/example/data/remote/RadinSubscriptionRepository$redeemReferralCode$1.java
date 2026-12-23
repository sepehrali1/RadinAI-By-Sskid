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
@DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {190, 210, 260}, m = "redeemReferralCode-yxL6bBk", n = {"rawCode", "displayName", "email", "normalized", "codeHash", "path", "uid", "codeRef", "subRef", "isFa", "rawCode", "displayName", "email", "normalized", "codeHash", "path", "uid", "codeRef", "subRef", "codeSnap", "codeObj", "isFa", "rawCode", "displayName", "email", "normalized", "codeHash", "path", "uid", "codeRef", "subRef", "codeSnap", "codeObj", "existingSub", "batch", "isFa"}, nl = {191, 211, 261}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "Z$0"}, v = 2)
final class RadinSubscriptionRepository$redeemReferralCode$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RadinSubscriptionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RadinSubscriptionRepository$redeemReferralCode$1(RadinSubscriptionRepository radinSubscriptionRepository, Continuation<? super RadinSubscriptionRepository$redeemReferralCode$1> continuation) {
        super(continuation);
        this.this$0 = radinSubscriptionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8665redeemReferralCodeyxL6bBk = this.this$0.m8665redeemReferralCodeyxL6bBk(null, null, null, false, this);
        return objM8665redeemReferralCodeyxL6bBk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8665redeemReferralCodeyxL6bBk : Result.m9344boximpl(objM8665redeemReferralCodeyxL6bBk);
    }
}
