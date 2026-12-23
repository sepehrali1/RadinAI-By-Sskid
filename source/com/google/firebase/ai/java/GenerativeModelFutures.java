package com.google.firebase.ai.java;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.concurrent.futures.SuspendToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.ai.GenerativeModel;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.CountTokensResponse;
import com.google.firebase.ai.type.GenerateContentResponse;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.reactive.ReactiveFlowKt;
import org.reactivestreams.Publisher;

/* JADX INFO: compiled from: GenerativeModelFutures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\n\"\u00020\bH&¢\u0006\u0002\u0010\u000bJ/\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\n\"\u00020\bH&¢\u0006\u0002\u0010\u000eJ/\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\n\"\u00020\bH&¢\u0006\u0002\u0010\u000bJ\b\u0010\u0011\u001a\u00020\u0012H&J\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H&J\b\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0019"}, d2 = {"Lcom/google/firebase/ai/java/GenerativeModelFutures;", "", "<init>", "()V", "generateContent", "Lcom/google/common/util/concurrent/ListenableFuture;", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "Lcom/google/firebase/ai/type/Content;", "prompts", "", "(Lcom/google/firebase/ai/type/Content;[Lcom/google/firebase/ai/type/Content;)Lcom/google/common/util/concurrent/ListenableFuture;", "generateContentStream", "Lorg/reactivestreams/Publisher;", "(Lcom/google/firebase/ai/type/Content;[Lcom/google/firebase/ai/type/Content;)Lorg/reactivestreams/Publisher;", "countTokens", "Lcom/google/firebase/ai/type/CountTokensResponse;", "startChat", "Lcom/google/firebase/ai/java/ChatFutures;", "history", "", "getGenerativeModel", "Lcom/google/firebase/ai/GenerativeModel;", "FuturesImpl", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class GenerativeModelFutures {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final GenerativeModelFutures from(GenerativeModel generativeModel) {
        return INSTANCE.from(generativeModel);
    }

    public abstract ListenableFuture<CountTokensResponse> countTokens(Content prompt, Content... prompts);

    public abstract ListenableFuture<GenerateContentResponse> generateContent(Content prompt, Content... prompts);

    public abstract Publisher<GenerateContentResponse> generateContentStream(Content prompt, Content... prompts);

    /* JADX INFO: renamed from: getGenerativeModel */
    public abstract GenerativeModel getModel();

    public abstract ChatFutures startChat();

    public abstract ChatFutures startChat(List<Content> history);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: GenerativeModelFutures.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\f\"\u00020\nH\u0016¢\u0006\u0002\u0010\rJ/\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\f\"\u00020\nH\u0016¢\u0006\u0002\u0010\u0010J/\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\f\"\u00020\nH\u0016¢\u0006\u0002\u0010\rJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/ai/java/GenerativeModelFutures$FuturesImpl;", "Lcom/google/firebase/ai/java/GenerativeModelFutures;", "model", "Lcom/google/firebase/ai/GenerativeModel;", "<init>", "(Lcom/google/firebase/ai/GenerativeModel;)V", "generateContent", "Lcom/google/common/util/concurrent/ListenableFuture;", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "Lcom/google/firebase/ai/type/Content;", "prompts", "", "(Lcom/google/firebase/ai/type/Content;[Lcom/google/firebase/ai/type/Content;)Lcom/google/common/util/concurrent/ListenableFuture;", "generateContentStream", "Lorg/reactivestreams/Publisher;", "(Lcom/google/firebase/ai/type/Content;[Lcom/google/firebase/ai/type/Content;)Lorg/reactivestreams/Publisher;", "countTokens", "Lcom/google/firebase/ai/type/CountTokensResponse;", "startChat", "Lcom/google/firebase/ai/java/ChatFutures;", "history", "", "getGenerativeModel", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final class FuturesImpl extends GenerativeModelFutures {
        private final GenerativeModel model;

        public FuturesImpl(GenerativeModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.model = model;
        }

        @Override // com.google.firebase.ai.java.GenerativeModelFutures
        public ListenableFuture<GenerateContentResponse> generateContent(Content prompt, Content... prompts) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            Intrinsics.checkNotNullParameter(prompts, "prompts");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new GenerativeModelFutures$FuturesImpl$generateContent$1(this, prompt, prompts, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.GenerativeModelFutures
        public Publisher<GenerateContentResponse> generateContentStream(Content prompt, Content... prompts) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            Intrinsics.checkNotNullParameter(prompts, "prompts");
            return ReactiveFlowKt.asPublisher$default(this.model.generateContentStream(prompt, (Content[]) Arrays.copyOf(prompts, prompts.length)), null, 1, null);
        }

        @Override // com.google.firebase.ai.java.GenerativeModelFutures
        public ListenableFuture<CountTokensResponse> countTokens(Content prompt, Content... prompts) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            Intrinsics.checkNotNullParameter(prompts, "prompts");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new GenerativeModelFutures$FuturesImpl$countTokens$1(this, prompt, prompts, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.GenerativeModelFutures
        public ChatFutures startChat() {
            return startChat(CollectionsKt.emptyList());
        }

        @Override // com.google.firebase.ai.java.GenerativeModelFutures
        public ChatFutures startChat(List<Content> history) {
            Intrinsics.checkNotNullParameter(history, "history");
            return ChatFutures.INSTANCE.from(this.model.startChat(history));
        }

        @Override // com.google.firebase.ai.java.GenerativeModelFutures
        /* JADX INFO: renamed from: getGenerativeModel, reason: from getter */
        public GenerativeModel getModel() {
            return this.model;
        }
    }

    /* JADX INFO: compiled from: GenerativeModelFutures.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ai/java/GenerativeModelFutures$Companion;", "", "<init>", "()V", "from", "Lcom/google/firebase/ai/java/GenerativeModelFutures;", "model", "Lcom/google/firebase/ai/GenerativeModel;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final GenerativeModelFutures from(GenerativeModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            return new FuturesImpl(model);
        }
    }
}
