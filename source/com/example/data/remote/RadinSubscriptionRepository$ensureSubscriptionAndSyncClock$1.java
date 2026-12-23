package com.example.data.remote;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Publishing;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
@DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4}, l = {66, 68, 88, 101, Publishing.API_SHORT_NAME_FIELD_NUMBER}, m = "ensureSubscriptionAndSyncClock-0E7RQCE", n = {"displayName", "email", "path", "uid", "ref", "safeName", "displayName", "email", "path", "uid", "ref", "safeName", "<unused var>", "displayName", "email", "path", "uid", "ref", "safeName", "snap", "payload", "primaryAdmin", "displayName", "email", "path", "uid", "ref", "safeName", "snap", "updates", "displayName", "email", "path", "uid", "ref", "safeName", "snap"}, nl = {67, RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH, 91, Publishing.API_SHORT_NAME_FIELD_NUMBER, 104}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 2)
final class RadinSubscriptionRepository$ensureSubscriptionAndSyncClock$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RadinSubscriptionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RadinSubscriptionRepository$ensureSubscriptionAndSyncClock$1(RadinSubscriptionRepository radinSubscriptionRepository, Continuation<? super RadinSubscriptionRepository$ensureSubscriptionAndSyncClock$1> continuation) {
        super(continuation);
        this.this$0 = radinSubscriptionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8663ensureSubscriptionAndSyncClock0E7RQCE = this.this$0.m8663ensureSubscriptionAndSyncClock0E7RQCE(null, null, this);
        return objM8663ensureSubscriptionAndSyncClock0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8663ensureSubscriptionAndSyncClock0E7RQCE : Result.m9344boximpl(objM8663ensureSubscriptionAndSyncClock0E7RQCE);
    }
}
