package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.GenerateContentResponse;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: Emitters.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.Chat$sendMessageStream$$inlined$transform$1", f = "Chat.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class Chat$sendMessageStream$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super GenerateContentResponse>, Continuation<? super Unit>, Object> {
    final /* synthetic */ LinkedList $tempHistory$inlined;
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ Chat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Chat$sendMessageStream$$inlined$transform$1(Flow flow, Continuation continuation, Chat chat, LinkedList linkedList) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = chat;
        this.$tempHistory$inlined = linkedList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Chat$sendMessageStream$$inlined$transform$1 chat$sendMessageStream$$inlined$transform$1 = new Chat$sendMessageStream$$inlined$transform$1(this.$this_transform, continuation, this.this$0, this.$tempHistory$inlined);
        chat$sendMessageStream$$inlined$transform$1.L$0 = obj;
        return chat$sendMessageStream$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super GenerateContentResponse> flowCollector, Continuation<? super Unit> continuation) {
        return ((Chat$sendMessageStream$$inlined$transform$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.Chat$sendMessageStream$$inlined$transform$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Emitters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ FlowCollector<GenerateContentResponse> $$this$flow;
        final /* synthetic */ LinkedList $tempHistory$inlined;
        final /* synthetic */ Chat this$0;

        /* JADX INFO: renamed from: com.google.firebase.ai.Chat$sendMessageStream$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @DebugMetadata(c = "com.google.firebase.ai.Chat$sendMessageStream$$inlined$transform$1$1", f = "Chat.kt", i = {}, l = {39}, m = "emit", n = {}, s = {}, v = 1)
        public static final class C01071 extends ContinuationImpl {
            int label;
            /* synthetic */ Object result;

            public C01071(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector, Chat chat, LinkedList linkedList) {
            this.this$0 = chat;
            this.$tempHistory$inlined = linkedList;
            this.$$this$flow = flowCollector;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            C01071 c01071;
            if (continuation instanceof C01071) {
                c01071 = (C01071) continuation;
                if ((c01071.label & Integer.MIN_VALUE) != 0) {
                    c01071.label -= Integer.MIN_VALUE;
                } else {
                    c01071 = new C01071(continuation);
                }
            } else {
                c01071 = new C01071(continuation);
            }
            Object obj = c01071.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = c01071.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Chat chat = this.this$0;
                LinkedList linkedList = this.$tempHistory$inlined;
                c01071.label = 1;
                if (chat.automaticFunctionExecutingTransform(this.$$this$flow, linkedList, (GenerateContentResponse) t, c01071) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            this.label = 1;
            if (this.$this_transform.collect(new AnonymousClass1(flowCollector, this.this$0, this.$tempHistory$inlined), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
