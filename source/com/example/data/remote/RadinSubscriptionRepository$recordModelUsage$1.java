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
@DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {321}, m = "recordModelUsage-yxL6bBk", n = {"config", "currentSub", "path", "uid", "ref", "updates", "slot", "serverOffsetMs", "serverNowMs"}, nl = {322}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "J$0", "J$1"}, v = 2)
final class RadinSubscriptionRepository$recordModelUsage$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RadinSubscriptionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RadinSubscriptionRepository$recordModelUsage$1(RadinSubscriptionRepository radinSubscriptionRepository, Continuation<? super RadinSubscriptionRepository$recordModelUsage$1> continuation) {
        super(continuation);
        this.this$0 = radinSubscriptionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8664recordModelUsageyxL6bBk = this.this$0.m8664recordModelUsageyxL6bBk(0, null, 0L, null, this);
        return objM8664recordModelUsageyxL6bBk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8664recordModelUsageyxL6bBk : Result.m9344boximpl(objM8664recordModelUsageyxL6bBk);
    }
}
