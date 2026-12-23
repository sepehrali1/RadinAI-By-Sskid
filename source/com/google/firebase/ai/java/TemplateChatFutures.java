package com.google.firebase.ai.java;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.concurrent.futures.SuspendToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.ai.TemplateChat;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.GenerateContentResponse;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.reactive.ReactiveFlowKt;
import org.reactivestreams.Publisher;

/* JADX INFO: compiled from: TemplateChatFutures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\u000b\u001a\u00020\fH&¨\u0006\u000f"}, d2 = {"Lcom/google/firebase/ai/java/TemplateChatFutures;", "", "<init>", "()V", "sendMessage", "Lcom/google/common/util/concurrent/ListenableFuture;", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "Lcom/google/firebase/ai/type/Content;", "sendMessageStream", "Lorg/reactivestreams/Publisher;", "getTemplateChat", "Lcom/google/firebase/ai/TemplateChat;", "FuturesImpl", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class TemplateChatFutures {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final TemplateChatFutures from(TemplateChat templateChat) {
        return INSTANCE.from(templateChat);
    }

    public abstract TemplateChat getTemplateChat();

    public abstract ListenableFuture<GenerateContentResponse> sendMessage(Content prompt);

    public abstract Publisher<GenerateContentResponse> sendMessageStream(Content prompt);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TemplateChatFutures.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/ai/java/TemplateChatFutures$FuturesImpl;", "Lcom/google/firebase/ai/java/TemplateChatFutures;", "templateChat", "Lcom/google/firebase/ai/TemplateChat;", "<init>", "(Lcom/google/firebase/ai/TemplateChat;)V", "sendMessage", "Lcom/google/common/util/concurrent/ListenableFuture;", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "Lcom/google/firebase/ai/type/Content;", "sendMessageStream", "Lorg/reactivestreams/Publisher;", "getTemplateChat", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final class FuturesImpl extends TemplateChatFutures {
        private final TemplateChat templateChat;

        public FuturesImpl(TemplateChat templateChat) {
            Intrinsics.checkNotNullParameter(templateChat, "templateChat");
            this.templateChat = templateChat;
        }

        @Override // com.google.firebase.ai.java.TemplateChatFutures
        public ListenableFuture<GenerateContentResponse> sendMessage(Content prompt) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new TemplateChatFutures$FuturesImpl$sendMessage$1(this, prompt, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.TemplateChatFutures
        public Publisher<GenerateContentResponse> sendMessageStream(Content prompt) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            return ReactiveFlowKt.asPublisher$default(this.templateChat.sendMessageStream(prompt), null, 1, null);
        }

        @Override // com.google.firebase.ai.java.TemplateChatFutures
        public TemplateChat getTemplateChat() {
            return this.templateChat;
        }
    }

    /* JADX INFO: compiled from: TemplateChatFutures.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ai/java/TemplateChatFutures$Companion;", "", "<init>", "()V", "from", "Lcom/google/firebase/ai/java/TemplateChatFutures;", "templateChat", "Lcom/google/firebase/ai/TemplateChat;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TemplateChatFutures from(TemplateChat templateChat) {
            Intrinsics.checkNotNullParameter(templateChat, "templateChat");
            return new FuturesImpl(templateChat);
        }
    }
}
