package com.example.viewmodel;

import com.example.data.local.RadinSettings;
import com.example.data.model.CloudSubscription;
import com.example.data.model.CloudSystemConfig;
import com.example.data.model.DualModelQuotaSnapshot;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: RadinViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "Lcom/example/data/model/DualModelQuotaSnapshot;", "sub", "Lcom/example/data/model/CloudSubscription;", "cfg", "Lcom/example/data/model/CloudSystemConfig;", "s", "Lcom/example/data/local/RadinSettings;", "serverNow", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.viewmodel.RadinViewModel$dualQuota$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class RadinViewModel$dualQuota$1 extends SuspendLambda implements Function5<CloudSubscription, CloudSystemConfig, RadinSettings, Long, Continuation<? super DualModelQuotaSnapshot>, Object> {
    /* synthetic */ long J$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ RadinViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RadinViewModel$dualQuota$1(RadinViewModel radinViewModel, Continuation<? super RadinViewModel$dualQuota$1> continuation) {
        super(5, continuation);
        this.this$0 = radinViewModel;
    }

    public final Object invoke(CloudSubscription cloudSubscription, CloudSystemConfig cloudSystemConfig, RadinSettings radinSettings, long j, Continuation<? super DualModelQuotaSnapshot> continuation) {
        RadinViewModel$dualQuota$1 radinViewModel$dualQuota$1 = new RadinViewModel$dualQuota$1(this.this$0, continuation);
        radinViewModel$dualQuota$1.L$0 = cloudSubscription;
        radinViewModel$dualQuota$1.L$1 = cloudSystemConfig;
        radinViewModel$dualQuota$1.L$2 = radinSettings;
        radinViewModel$dualQuota$1.J$0 = j;
        return radinViewModel$dualQuota$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Object invoke(CloudSubscription cloudSubscription, CloudSystemConfig cloudSystemConfig, RadinSettings radinSettings, Long l, Continuation<? super DualModelQuotaSnapshot> continuation) {
        return invoke(cloudSubscription, cloudSystemConfig, radinSettings, l.longValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CloudSubscription cloudSubscription = (CloudSubscription) this.L$0;
        CloudSystemConfig cloudSystemConfig = (CloudSystemConfig) this.L$1;
        RadinSettings radinSettings = (RadinSettings) this.L$2;
        long j = this.J$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.computeQuotaSnapshot(cloudSubscription, cloudSystemConfig, radinSettings.getActiveModelSlot(), j);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
