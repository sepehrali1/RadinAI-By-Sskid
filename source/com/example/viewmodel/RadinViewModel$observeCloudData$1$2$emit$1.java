package com.example.viewmodel;

import com.example.data.model.CloudConversation;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RadinViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.viewmodel.RadinViewModel$observeCloudData$1$2", f = "RadinViewModel.kt", i = {0, 0, 1, 1, 1, 1}, l = {266, 269}, m = "emit", n = {"remoteList", "rc", "remoteList", "rc", ImagesContract.LOCAL, "remoteUpdated"}, nl = {267, 284}, s = {"L$0", "L$2", "L$0", "L$2", "L$3", "J$0"}, v = 2)
final class RadinViewModel$observeCloudData$1$2$emit$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RadinViewModel.C05291.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    RadinViewModel$observeCloudData$1$2$emit$1(RadinViewModel.C05291.AnonymousClass2<? super T> anonymousClass2, Continuation<? super RadinViewModel$observeCloudData$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((List<CloudConversation>) null, (Continuation<? super Unit>) this);
    }
}
