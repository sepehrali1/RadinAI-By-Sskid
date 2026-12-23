package com.google.firebase.ai;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.ContentKt;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.InvalidStateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Chat.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\u0011\u001a\u00020\u0006J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\u0011\u001a\u00020\u0013J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\u0011\u001a\u00020\u0015J2\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001e\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u001fJ\f\u0010 \u001a\u00020\u001a*\u00020\u0006H\u0002J\b\u0010!\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/google/firebase/ai/Chat;", "", "model", "Lcom/google/firebase/ai/GenerativeModel;", "history", "", "Lcom/google/firebase/ai/type/Content;", "<init>", "(Lcom/google/firebase/ai/GenerativeModel;Ljava/util/List;)V", "getHistory", "()Ljava/util/List;", "lock", "Ljava/util/concurrent/Semaphore;", "turns", "", "sendMessage", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "prompt", "(Lcom/google/firebase/ai/type/Content;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendMessageStream", "Lkotlinx/coroutines/flow/Flow;", "automaticFunctionExecutingTransform", "", "transformer", "Lkotlinx/coroutines/flow/FlowCollector;", "tempHistory", "response", "(Lkotlinx/coroutines/flow/FlowCollector;Ljava/util/List;Lcom/google/firebase/ai/type/GenerateContentResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assertComesFromUser", "attemptLock", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class Chat {
    private final List<Content> history;
    private Semaphore lock;
    private final GenerativeModel model;
    private int turns;

    /* JADX INFO: renamed from: com.google.firebase.ai.Chat$automaticFunctionExecutingTransform$1, reason: invalid class name */
    /* JADX INFO: compiled from: Chat.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.Chat", f = "Chat.kt", i = {0, 0, 0, 0, 2, 2, 3, 3}, l = {224, 229, 231, 235}, m = "automaticFunctionExecutingTransform", n = {"transformer", "tempHistory", "functionCallParts", "destination$iv$iv", "tempHistory", "functionCallParts", "tempHistory", "response"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$1"}, v = 1)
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
            return Chat.this.automaticFunctionExecutingTransform(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.Chat$sendMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Chat.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.Chat", f = "Chat.kt", i = {0, 1, 1}, l = {76, 90}, m = "sendMessage", n = {"tempHistory", "tempHistory", "destination$iv$iv"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class C05521 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C05521(Continuation<? super C05521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Chat.this.sendMessage((Content) null, this);
        }
    }

    public Chat(GenerativeModel model, List<Content> history) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(history, "history");
        this.model = model;
        this.history = history;
        this.lock = new Semaphore(1);
    }

    public /* synthetic */ Chat(GenerativeModel generativeModel, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(generativeModel, (i & 2) != 0 ? new ArrayList() : arrayList);
    }

    public final List<Content> getHistory() {
        return this.history;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f A[PHI: r13 r14
  0x004f: PHI (r13v3 java.util.List) = (r13v28 java.util.List), (r13v35 java.util.List) binds: [B:23:0x009f, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x004f: PHI (r14v4 java.lang.Object) = (r14v13 java.lang.Object), (r14v1 java.lang.Object) binds: [B:23:0x009f, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00db A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:13:0x003a, B:56:0x016d, B:50:0x014d, B:52:0x0153, B:57:0x0174, B:22:0x0062, B:25:0x00a3, B:26:0x00d5, B:28:0x00db, B:30:0x00e3, B:31:0x00e7, B:46:0x012a, B:34:0x00f0, B:36:0x0101, B:38:0x0108, B:49:0x0139, B:41:0x0112, B:42:0x0116, B:44:0x011c, B:58:0x0183, B:59:0x018d, B:18:0x004c, B:21:0x005a), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f0 A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:13:0x003a, B:56:0x016d, B:50:0x014d, B:52:0x0153, B:57:0x0174, B:22:0x0062, B:25:0x00a3, B:26:0x00d5, B:28:0x00db, B:30:0x00e3, B:31:0x00e7, B:46:0x012a, B:34:0x00f0, B:36:0x0101, B:38:0x0108, B:49:0x0139, B:41:0x0112, B:42:0x0116, B:44:0x011c, B:58:0x0183, B:59:0x018d, B:18:0x004c, B:21:0x005a), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0101 A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:13:0x003a, B:56:0x016d, B:50:0x014d, B:52:0x0153, B:57:0x0174, B:22:0x0062, B:25:0x00a3, B:26:0x00d5, B:28:0x00db, B:30:0x00e3, B:31:0x00e7, B:46:0x012a, B:34:0x00f0, B:36:0x0101, B:38:0x0108, B:49:0x0139, B:41:0x0112, B:42:0x0116, B:44:0x011c, B:58:0x0183, B:59:0x018d, B:18:0x004c, B:21:0x005a), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0108 A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:13:0x003a, B:56:0x016d, B:50:0x014d, B:52:0x0153, B:57:0x0174, B:22:0x0062, B:25:0x00a3, B:26:0x00d5, B:28:0x00db, B:30:0x00e3, B:31:0x00e7, B:46:0x012a, B:34:0x00f0, B:36:0x0101, B:38:0x0108, B:49:0x0139, B:41:0x0112, B:42:0x0116, B:44:0x011c, B:58:0x0183, B:59:0x018d, B:18:0x004c, B:21:0x005a), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x011c A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:13:0x003a, B:56:0x016d, B:50:0x014d, B:52:0x0153, B:57:0x0174, B:22:0x0062, B:25:0x00a3, B:26:0x00d5, B:28:0x00db, B:30:0x00e3, B:31:0x00e7, B:46:0x012a, B:34:0x00f0, B:36:0x0101, B:38:0x0108, B:49:0x0139, B:41:0x0112, B:42:0x0116, B:44:0x011c, B:58:0x0183, B:59:0x018d, B:18:0x004c, B:21:0x005a), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0139 A[Catch: all -> 0x018e, TRY_ENTER, TryCatch #0 {all -> 0x018e, blocks: (B:13:0x003a, B:56:0x016d, B:50:0x014d, B:52:0x0153, B:57:0x0174, B:22:0x0062, B:25:0x00a3, B:26:0x00d5, B:28:0x00db, B:30:0x00e3, B:31:0x00e7, B:46:0x012a, B:34:0x00f0, B:36:0x0101, B:38:0x0108, B:49:0x0139, B:41:0x0112, B:42:0x0116, B:44:0x011c, B:58:0x0183, B:59:0x018d, B:18:0x004c, B:21:0x005a), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0153 A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:13:0x003a, B:56:0x016d, B:50:0x014d, B:52:0x0153, B:57:0x0174, B:22:0x0062, B:25:0x00a3, B:26:0x00d5, B:28:0x00db, B:30:0x00e3, B:31:0x00e7, B:46:0x012a, B:34:0x00f0, B:36:0x0101, B:38:0x0108, B:49:0x0139, B:41:0x0112, B:42:0x0116, B:44:0x011c, B:58:0x0183, B:59:0x018d, B:18:0x004c, B:21:0x005a), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x016c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174 A[Catch: all -> 0x018e, TryCatch #0 {all -> 0x018e, blocks: (B:13:0x003a, B:56:0x016d, B:50:0x014d, B:52:0x0153, B:57:0x0174, B:22:0x0062, B:25:0x00a3, B:26:0x00d5, B:28:0x00db, B:30:0x00e3, B:31:0x00e7, B:46:0x012a, B:34:0x00f0, B:36:0x0101, B:38:0x0108, B:49:0x0139, B:41:0x0112, B:42:0x0116, B:44:0x011c, B:58:0x0183, B:59:0x018d, B:18:0x004c, B:21:0x005a), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:1: B:42:0x0116->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x016c -> B:56:0x016d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sendMessage(com.google.firebase.ai.type.Content r13, kotlin.coroutines.Continuation<? super com.google.firebase.ai.type.GenerateContentResponse> r14) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.Chat.sendMessage(com.google.firebase.ai.type.Content, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final Unit sendMessage$lambda$2(String str, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addText(str);
        return Unit.INSTANCE;
    }

    public final Object sendMessage(final String str, Continuation<? super GenerateContentResponse> continuation) {
        return sendMessage(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.Chat$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Chat.sendMessage$lambda$2(str, (Content.Builder) obj);
            }
        }, 1, null), continuation);
    }

    static final Unit sendMessage$lambda$3(Bitmap bitmap, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addImage(bitmap);
        return Unit.INSTANCE;
    }

    public final Object sendMessage(final Bitmap bitmap, Continuation<? super GenerateContentResponse> continuation) {
        return sendMessage(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.Chat$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Chat.sendMessage$lambda$3(bitmap, (Content.Builder) obj);
            }
        }, 1, null), continuation);
    }

    public final Flow<GenerateContentResponse> sendMessageStream(Content prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        assertComesFromUser(prompt);
        attemptLock();
        List listPlus = CollectionsKt.plus((Collection<? extends Content>) this.history, prompt);
        GenerativeModel generativeModel = this.model;
        Content content = (Content) CollectionsKt.first(listPlus);
        Content[] contentArr = (Content[]) CollectionsKt.drop(listPlus, 1).toArray(new Content[0]);
        Flow<GenerateContentResponse> flowGenerateContentStream = generativeModel.generateContentStream(content, (Content[]) Arrays.copyOf(contentArr, contentArr.length));
        LinkedList linkedList = new LinkedList();
        linkedList.add(prompt);
        return FlowKt.onCompletion(FlowKt.flow(new Chat$sendMessageStream$$inlined$transform$1(flowGenerateContentStream, null, this, linkedList)), new AnonymousClass2(linkedList, null));
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.Chat$sendMessageStream$2, reason: invalid class name */
    /* JADX INFO: compiled from: Chat.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.Chat$sendMessageStream$2", f = "Chat.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super GenerateContentResponse>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ LinkedList<Content> $tempHistory;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LinkedList<Content> linkedList, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$tempHistory = linkedList;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super GenerateContentResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = Chat.this.new AnonymousClass2(this.$tempHistory, continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                Chat.this.turns = 0;
                Chat.this.lock.release();
                if (th == null) {
                    Chat.this.getHistory().addAll(this.$tempHistory);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static final Unit sendMessageStream$lambda$1(String str, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addText(str);
        return Unit.INSTANCE;
    }

    public final Flow<GenerateContentResponse> sendMessageStream(final String prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return sendMessageStream(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.Chat$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Chat.sendMessageStream$lambda$1(prompt, (Content.Builder) obj);
            }
        }, 1, null));
    }

    static final Unit sendMessageStream$lambda$2(Bitmap bitmap, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addImage(bitmap);
        return Unit.INSTANCE;
    }

    public final Flow<GenerateContentResponse> sendMessageStream(final Bitmap prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return sendMessageStream(ContentKt.content$default(null, new Function1() { // from class: com.google.firebase.ai.Chat$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Chat.sendMessageStream$lambda$2(prompt, (Content.Builder) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x0132  */
    /* JADX WARN: Code duplicated, block: B:51:0x0152  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlinx.coroutines.flow.FlowCollector, kotlinx.coroutines.flow.FlowCollector<? super com.google.firebase.ai.type.GenerateContentResponse>] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, kotlinx.coroutines.flow.FlowCollector] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0152 -> B:52:0x0157). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object automaticFunctionExecutingTransform(kotlinx.coroutines.flow.FlowCollector<? super com.google.firebase.ai.type.GenerateContentResponse> r12, java.util.List<com.google.firebase.ai.type.Content> r13, com.google.firebase.ai.type.GenerateContentResponse r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.Chat.automaticFunctionExecutingTransform(kotlinx.coroutines.flow.FlowCollector, java.util.List, com.google.firebase.ai.type.GenerateContentResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void assertComesFromUser(Content content) {
        if (Intrinsics.areEqual(content.getRole(), "function")) {
            Log.w("Chat", "The 'function' role is deprecated and will be removed in a future release. Please use the 'user' role instead.");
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
