package com.google.firebase.ai;

import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.Candidate;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.ContentKt;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.InvalidStateException;
import com.google.firebase.ai.type.Part;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: TemplateChat.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B=\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00172\u0006\u0010\u0013\u001a\u00020\nJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00172\u0006\u0010\u0013\u001a\u00020\u0005J\u001e\u0010\u0018\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aH\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ2\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120 2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010!\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u0010\"J\f\u0010#\u001a\u00020\u001e*\u00020\nH\u0002J\b\u0010$\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/google/firebase/ai/TemplateChat;", "", "model", "Lcom/google/firebase/ai/TemplateGenerativeModel;", "templateId", "", "inputs", "", "history", "", "Lcom/google/firebase/ai/type/Content;", "<init>", "(Lcom/google/firebase/ai/TemplateGenerativeModel;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V", "getHistory", "()Ljava/util/List;", "lock", "Ljava/util/concurrent/Semaphore;", "sendMessage", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "(Lcom/google/firebase/ai/type/Content;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendMessageStream", "Lkotlinx/coroutines/flow/Flow;", "sendMessageWithFunctionHandling", "tempHistory", "", "sendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "automaticFunctionExecutingTransform", "", "transformer", "Lkotlinx/coroutines/flow/FlowCollector;", "response", "(Lkotlinx/coroutines/flow/FlowCollector;Ljava/util/List;Lcom/google/firebase/ai/type/GenerateContentResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assertComesFromUser", "attemptLock", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TemplateChat {
    private final List<Content> history;
    private final Map<String, Object> inputs;
    private Semaphore lock;
    private final TemplateGenerativeModel model;
    private final String templateId;

    /* JADX INFO: renamed from: com.google.firebase.ai.TemplateChat$automaticFunctionExecutingTransform$1, reason: invalid class name */
    /* JADX INFO: compiled from: TemplateChat.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.TemplateChat", f = "TemplateChat.kt", i = {0, 0, 0, 0, 2, 2, 3, 3}, l = {131, 140, 142, 146}, m = "automaticFunctionExecutingTransform", n = {"transformer", "tempHistory", "functionCallParts", "destination$iv$iv", "tempHistory", "functionCallParts", "tempHistory", "response"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TemplateChat.this.automaticFunctionExecutingTransform(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.TemplateChat$sendMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TemplateChat.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.TemplateChat", f = "TemplateChat.kt", i = {}, l = {FirestoreIndexValueWriter.INDEX_TYPE_MAP}, m = "sendMessage", n = {}, s = {}, v = 1)
    static final class C05531 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05531(Continuation<? super C05531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TemplateChat.this.sendMessage((Content) null, this);
        }
    }

    public TemplateChat(TemplateGenerativeModel model, String templateId, Map<String, ? extends Object> inputs, List<Content> history) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Intrinsics.checkNotNullParameter(history, "history");
        this.model = model;
        this.templateId = templateId;
        this.inputs = inputs;
        this.history = history;
        this.lock = new Semaphore(1);
    }

    public /* synthetic */ TemplateChat(TemplateGenerativeModel templateGenerativeModel, String str, Map map, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(templateGenerativeModel, str, map, (i & 8) != 0 ? new ArrayList() : arrayList);
    }

    public final List<Content> getHistory() {
        return this.history;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.concurrent.Semaphore] */
    public final Object sendMessage(Content content, Continuation<? super GenerateContentResponse> continuation) {
        C05531 c05531;
        if (continuation instanceof C05531) {
            c05531 = (C05531) continuation;
            if ((c05531.label & Integer.MIN_VALUE) != 0) {
                c05531.label -= Integer.MIN_VALUE;
            } else {
                c05531 = new C05531(continuation);
            }
        } else {
            c05531 = new C05531(continuation);
        }
        Object objSendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai = c05531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05531.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objSendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai);
                assertComesFromUser(content);
                attemptLock();
                List listListOf = CollectionsKt.listOf(content);
                c05531.label = 1;
                objSendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai = sendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai(listListOf, c05531);
                if (objSendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai);
            }
            this = this.lock;
            this.release();
            return objSendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai;
        } catch (Throwable th) {
            this.lock.release();
            throw th;
        }
    }

    static final Unit sendMessage$lambda$0(String str, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addText(str);
        return Unit.INSTANCE;
    }

    public final Object sendMessage(final String str, Continuation<? super GenerateContentResponse> continuation) {
        return sendMessage(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.TemplateChat$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateChat.sendMessage$lambda$0(str, (Content.Builder) obj);
            }
        }, 1, null), continuation);
    }

    public final Flow<GenerateContentResponse> sendMessageStream(Content prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        assertComesFromUser(prompt);
        attemptLock();
        Flow<GenerateContentResponse> flowGenerateContentWithHistoryStream$com_google_firebase_ai_logic_firebase_ai = this.model.generateContentWithHistoryStream$com_google_firebase_ai_logic_firebase_ai(this.templateId, this.inputs, CollectionsKt.plus((Collection<? extends Content>) this.history, prompt));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        return FlowKt.onCompletion(FlowKt.onEach(flowGenerateContentWithHistoryStream$com_google_firebase_ai_logic_firebase_ai, new C05541(arrayList2, null)), new AnonymousClass2(arrayList, prompt, arrayList2, null));
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.TemplateChat$sendMessageStream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TemplateChat.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lcom/google/firebase/ai/type/GenerateContentResponse;"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.TemplateChat$sendMessageStream$1", f = "TemplateChat.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C05541 extends SuspendLambda implements Function2<GenerateContentResponse, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Part> $responseParts;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05541(List<Part> list, Continuation<? super C05541> continuation) {
            super(2, continuation);
            this.$responseParts = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05541 c05541 = new C05541(this.$responseParts, continuation);
            c05541.L$0 = obj;
            return c05541;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(GenerateContentResponse generateContentResponse, Continuation<? super Unit> continuation) {
            return ((C05541) create(generateContentResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$responseParts.addAll(((Candidate) CollectionsKt.first((List) ((GenerateContentResponse) this.L$0).getCandidates())).getContent().getParts());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.TemplateChat$sendMessageStream$2, reason: invalid class name */
    /* JADX INFO: compiled from: TemplateChat.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.TemplateChat$sendMessageStream$2", f = "TemplateChat.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super GenerateContentResponse>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Content $prompt;
        final /* synthetic */ List<Part> $responseParts;
        final /* synthetic */ List<Content> $tempHistory;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<Content> list, Content content, List<Part> list2, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$tempHistory = list;
            this.$prompt = content;
            this.$responseParts = list2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super GenerateContentResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = TemplateChat.this.new AnonymousClass2(this.$tempHistory, this.$prompt, this.$responseParts, continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                TemplateChat.this.lock.release();
                if (th == null) {
                    this.$tempHistory.add(this.$prompt);
                    List<Content> list = this.$tempHistory;
                    final List<Part> list2 = this.$responseParts;
                    list.add(ContentKt.content("model", new Function1() { // from class: com.google.firebase.ai.TemplateChat$sendMessageStream$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TemplateChat.AnonymousClass2.invokeSuspend$lambda$0(list2, (Content.Builder) obj2);
                        }
                    }));
                    TemplateChat.this.getHistory().addAll(this.$tempHistory);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        static final Unit invokeSuspend$lambda$0(List list, Content.Builder builder) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                builder.parts.add((Part) it.next());
            }
            return Unit.INSTANCE;
        }
    }

    static final Unit sendMessageStream$lambda$0(String str, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addText(str);
        return Unit.INSTANCE;
    }

    public final Flow<GenerateContentResponse> sendMessageStream(final String prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return sendMessageStream(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.TemplateChat$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateChat.sendMessageStream$lambda$0(prompt, (Content.Builder) obj);
            }
        }, 1, null));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ee -> B:42:0x00ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai(java.util.List<com.google.firebase.ai.type.Content> r10, kotlin.coroutines.Continuation<? super com.google.firebase.ai.type.GenerateContentResponse> r11) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.TemplateChat.sendMessageWithFunctionHandling$com_google_firebase_ai_logic_firebase_ai(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x0121  */
    /* JADX WARN: Code duplicated, block: B:49:0x0141  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlinx.coroutines.flow.FlowCollector, kotlinx.coroutines.flow.FlowCollector<? super com.google.firebase.ai.type.GenerateContentResponse>] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object, kotlinx.coroutines.flow.FlowCollector] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0141 -> B:50:0x0146). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object automaticFunctionExecutingTransform(kotlinx.coroutines.flow.FlowCollector<? super com.google.firebase.ai.type.GenerateContentResponse> r12, java.util.List<com.google.firebase.ai.type.Content> r13, com.google.firebase.ai.type.GenerateContentResponse r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.TemplateChat.automaticFunctionExecutingTransform(kotlinx.coroutines.flow.FlowCollector, java.util.List, com.google.firebase.ai.type.GenerateContentResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void assertComesFromUser(Content content) {
        if (Intrinsics.areEqual(content.getRole(), "function")) {
            Log.w("TemplateChat", "The 'function' role is deprecated and will be removed in a future release. Please use the 'user' role instead.");
        } else if (!Intrinsics.areEqual(content.getRole(), "user")) {
            throw new InvalidStateException("Chat prompts should come from the 'user' role.", null, 2, null);
        }
    }

    private final void attemptLock() {
        if (!this.lock.tryAcquire()) {
            throw new InvalidStateException("This chat instance currently has an ongoing request, please wait for it to complete before sending more messages", null, 2, null);
        }
    }
}
