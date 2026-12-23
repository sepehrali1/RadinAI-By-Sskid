package com.example.data.remote;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RadinCloudRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
@DebugMetadata(c = "com.example.data.remote.RadinCloudRepository", f = "RadinCloudRepository.kt", i = {0, 0, 0, 0, 0, 0}, l = {347}, m = "addMemory-0E7RQCE", n = {"memoryId", "content", "path", "uid", "ref", "payload"}, nl = {348}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
final class RadinCloudRepository$addMemory$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RadinCloudRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RadinCloudRepository$addMemory$1(RadinCloudRepository radinCloudRepository, Continuation<? super RadinCloudRepository$addMemory$1> continuation) {
        super(continuation);
        this.this$0 = radinCloudRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8647addMemory0E7RQCE = this.this$0.m8647addMemory0E7RQCE(null, null, this);
        return objM8647addMemory0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8647addMemory0E7RQCE : Result.m9344boximpl(objM8647addMemory0E7RQCE);
    }
}
