package com.example.data.remote;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import okhttp3.internal.ws.WebSocketProtocol;
import org.json.JSONException;

/* JADX INFO: compiled from: RadinCloudRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
@DebugMetadata(c = "com.example.data.remote.RadinCloudRepository", f = "RadinCloudRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {WebSocketProtocol.PAYLOAD_SHORT, 136, 148}, m = "upsertConversation-bMdYcbs", n = {"conversationId", LinkHeader.Parameters.Title, "speedMode", "projectId", "personalityId", "path", "uid", "ref", "safeTitle", "safeMode", "messageCount", "conversationId", LinkHeader.Parameters.Title, "speedMode", "projectId", "personalityId", "path", "uid", "ref", "safeTitle", "safeMode", "existing", "updates", "messageCount", "conversationId", LinkHeader.Parameters.Title, "speedMode", "projectId", "personalityId", "path", "uid", "ref", "safeTitle", "safeMode", "existing", "payload", "messageCount"}, nl = {127, 138, 150}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0"}, v = 2)
final class RadinCloudRepository$upsertConversation$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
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
    RadinCloudRepository$upsertConversation$1(RadinCloudRepository radinCloudRepository, Continuation<? super RadinCloudRepository$upsertConversation$1> continuation) {
        super(continuation);
        this.this$0 = radinCloudRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8654upsertConversationbMdYcbs = this.this$0.m8654upsertConversationbMdYcbs(null, null, null, null, 0, null, this);
        return objM8654upsertConversationbMdYcbs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8654upsertConversationbMdYcbs : Result.m9344boximpl(objM8654upsertConversationbMdYcbs);
    }
}
