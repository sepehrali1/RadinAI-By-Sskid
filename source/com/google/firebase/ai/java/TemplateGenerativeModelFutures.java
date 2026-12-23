package com.google.firebase.ai.java;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.concurrent.futures.SuspendToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.ai.TemplateGenerativeModel;
import com.google.firebase.ai.type.GenerateContentResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.reactive.ReactiveFlowKt;
import org.reactivestreams.Publisher;

/* JADX INFO: compiled from: TemplateGenerativeModelFutures.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\nH&J*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\nH&J\b\u0010\r\u001a\u00020\u000eH&¨\u0006\u0011"}, d2 = {"Lcom/google/firebase/ai/java/TemplateGenerativeModelFutures;", "", "<init>", "()V", "generateContent", "Lcom/google/common/util/concurrent/ListenableFuture;", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "templateId", "", "inputs", "", "generateContentStream", "Lorg/reactivestreams/Publisher;", "getGenerativeModel", "Lcom/google/firebase/ai/TemplateGenerativeModel;", "FuturesImpl", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class TemplateGenerativeModelFutures {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final TemplateGenerativeModelFutures from(TemplateGenerativeModel templateGenerativeModel) {
        return INSTANCE.from(templateGenerativeModel);
    }

    public abstract ListenableFuture<GenerateContentResponse> generateContent(String templateId, Map<String, ? extends Object> inputs);

    public abstract Publisher<GenerateContentResponse> generateContentStream(String templateId, Map<String, ? extends Object> inputs);

    /* JADX INFO: renamed from: getGenerativeModel */
    public abstract TemplateGenerativeModel getModel();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TemplateGenerativeModelFutures.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0016J*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/google/firebase/ai/java/TemplateGenerativeModelFutures$FuturesImpl;", "Lcom/google/firebase/ai/java/TemplateGenerativeModelFutures;", "model", "Lcom/google/firebase/ai/TemplateGenerativeModel;", "<init>", "(Lcom/google/firebase/ai/TemplateGenerativeModel;)V", "generateContent", "Lcom/google/common/util/concurrent/ListenableFuture;", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "templateId", "", "inputs", "", "", "generateContentStream", "Lorg/reactivestreams/Publisher;", "getGenerativeModel", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final class FuturesImpl extends TemplateGenerativeModelFutures {
        private final TemplateGenerativeModel model;

        public FuturesImpl(TemplateGenerativeModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.model = model;
        }

        @Override // com.google.firebase.ai.java.TemplateGenerativeModelFutures
        public ListenableFuture<GenerateContentResponse> generateContent(String templateId, Map<String, ? extends Object> inputs) {
            Intrinsics.checkNotNullParameter(templateId, "templateId");
            Intrinsics.checkNotNullParameter(inputs, "inputs");
            return SuspendToFutureAdapter.launchFuture$default(SuspendToFutureAdapter.INSTANCE, null, false, new TemplateGenerativeModelFutures$FuturesImpl$generateContent$1(this, templateId, inputs, null), 3, null);
        }

        @Override // com.google.firebase.ai.java.TemplateGenerativeModelFutures
        public Publisher<GenerateContentResponse> generateContentStream(String templateId, Map<String, ? extends Object> inputs) {
            Intrinsics.checkNotNullParameter(templateId, "templateId");
            Intrinsics.checkNotNullParameter(inputs, "inputs");
            return ReactiveFlowKt.asPublisher$default(this.model.generateContentStream(templateId, inputs), null, 1, null);
        }

        @Override // com.google.firebase.ai.java.TemplateGenerativeModelFutures
        /* JADX INFO: renamed from: getGenerativeModel, reason: from getter */
        public TemplateGenerativeModel getModel() {
            return this.model;
        }
    }

    /* JADX INFO: compiled from: TemplateGenerativeModelFutures.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ai/java/TemplateGenerativeModelFutures$Companion;", "", "<init>", "()V", "from", "Lcom/google/firebase/ai/java/TemplateGenerativeModelFutures;", "model", "Lcom/google/firebase/ai/TemplateGenerativeModel;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TemplateGenerativeModelFutures from(TemplateGenerativeModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            return new FuturesImpl(model);
        }
    }
}
