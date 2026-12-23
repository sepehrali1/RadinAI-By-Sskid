package com.example.viewmodel;

import com.example.data.model.CloudPersonality;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RadinViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$5$2", f = "RadinViewModel.kt", i = {0, 0}, l = {1187}, m = "emit", n = {"globalList", "gp"}, nl = {1189}, s = {"L$0", "L$2"}, v = 2)
final class RadinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RadinViewModel.AnonymousClass5.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    RadinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1(RadinViewModel.AnonymousClass5.AnonymousClass2<? super T> anonymousClass2, Continuation<? super RadinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((List<CloudPersonality>) null, (Continuation<? super Unit>) this);
    }
}
