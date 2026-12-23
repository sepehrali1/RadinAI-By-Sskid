package com.example.viewmodel;

import com.example.data.local.RadinSettings;
import com.example.data.model.RadinPersonalitiesKt;
import com.example.data.model.RadinPersonality;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: RadinViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\n"}, d2 = {"<anonymous>", "Lcom/example/data/model/RadinPersonality;", "s", "Lcom/example/data/local/RadinSettings;", "custom", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.viewmodel.RadinViewModel$activePersonality$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class RadinViewModel$activePersonality$1 extends SuspendLambda implements Function3<RadinSettings, List<? extends RadinPersonality>, Continuation<? super RadinPersonality>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    RadinViewModel$activePersonality$1(Continuation<? super RadinViewModel$activePersonality$1> continuation) {
        super(3, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(RadinSettings radinSettings, List<RadinPersonality> list, Continuation<? super RadinPersonality> continuation) {
        RadinViewModel$activePersonality$1 radinViewModel$activePersonality$1 = new RadinViewModel$activePersonality$1(continuation);
        radinViewModel$activePersonality$1.L$0 = radinSettings;
        radinViewModel$activePersonality$1.L$1 = list;
        return radinViewModel$activePersonality$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(RadinSettings radinSettings, List<? extends RadinPersonality> list, Continuation<? super RadinPersonality> continuation) {
        return invoke2(radinSettings, (List<RadinPersonality>) list, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RadinSettings radinSettings = (RadinSettings) this.L$0;
        List list = (List) this.L$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return RadinPersonalitiesKt.findPersonalityById(radinSettings.getSelectedPersonalityId(), list);
    }
}
