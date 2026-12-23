package com.example.ui.screens;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.State;
import com.example.data.local.MessageEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.ui.screens.ChatScreenKt$ChatScreen$2$1", f = "ChatScreen.kt", i = {0}, l = {153}, m = "invokeSuspend", n = {"total"}, nl = {155}, s = {"I$0"}, v = 2)
final class ChatScreenKt$ChatScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $isGenerating$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ State<List<MessageEntity>> $messages$delegate;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$2$1(LazyListState lazyListState, State<? extends List<MessageEntity>> state, State<Boolean> state2, Continuation<? super ChatScreenKt$ChatScreen$2$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$messages$delegate = state;
        this.$isGenerating$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$2$1(this.$listState, this.$messages$delegate, this.$isGenerating$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int size = ChatScreenKt.ChatScreen$lambda$1(this.$messages$delegate).size() + (ChatScreenKt.ChatScreen$lambda$2(this.$isGenerating$delegate) ? 1 : 0);
            if (size > 0) {
                this.I$0 = size;
                this.label = 1;
                if (LazyListState.animateScrollToItem$default(this.$listState, RangesKt.coerceAtLeast(size - 1, 0), 0, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
