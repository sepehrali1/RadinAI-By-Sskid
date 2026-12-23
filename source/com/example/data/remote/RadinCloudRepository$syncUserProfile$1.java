package com.example.data.remote;

import androidx.compose.ui.spatial.RectListKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RadinCloudRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
@DebugMetadata(c = "com.example.data.remote.RadinCloudRepository", f = "RadinCloudRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {49, RectListKt.BitOffsetForGesturable, 74}, m = "syncUserProfile-hUnOzRk", n = {"displayName", "email", "photoUrl", "preferredLanguage", "assistantName", "path", "uid", "ref", "displayName", "email", "photoUrl", "preferredLanguage", "assistantName", "path", "uid", "ref", "existing", "safeName", "safeLang", "safeAssistant", "updates", "displayName", "email", "photoUrl", "preferredLanguage", "assistantName", "path", "uid", "ref", "existing", "safeName", "safeLang", "safeAssistant", "payload"}, nl = {50, 64, 76}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12"}, v = 2)
final class RadinCloudRepository$syncUserProfile$1 extends ContinuationImpl {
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
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RadinCloudRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RadinCloudRepository$syncUserProfile$1(RadinCloudRepository radinCloudRepository, Continuation<? super RadinCloudRepository$syncUserProfile$1> continuation) {
        super(continuation);
        this.this$0 = radinCloudRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8653syncUserProfilehUnOzRk = this.this$0.m8653syncUserProfilehUnOzRk(null, null, null, null, null, this);
        return objM8653syncUserProfilehUnOzRk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8653syncUserProfilehUnOzRk : Result.m9344boximpl(objM8653syncUserProfilehUnOzRk);
    }
}
