package com.google.firebase.ai.common;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.ai.common.util.KtorKt;
import com.google.firebase.ai.type.GenerateContentResponse;
import io.ktor.client.HttpClient;
import io.ktor.client.statement.HttpResponse;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: APIController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "", "R", "Lcom/google/firebase/ai/type/Response;", "Lkotlinx/coroutines/channels/ProducerScope;", "com/google/firebase/ai/common/APIController$postStream$2"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
@DebugMetadata(c = "com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1", f = "APIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
public final class APIController$templateGenerateContentStream$$inlined$postStream$1 extends SuspendLambda implements Function2<ProducerScope<? super GenerateContentResponse.Internal>, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateGenerateContentRequest $request$inlined;
    final /* synthetic */ HttpClient $this_postStream;
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ APIController this$0;
    final /* synthetic */ APIController this$0$inline_fun;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public APIController$templateGenerateContentStream$$inlined$postStream$1(HttpClient httpClient, String str, APIController aPIController, Continuation continuation, APIController aPIController2, TemplateGenerateContentRequest templateGenerateContentRequest) {
        super(2, continuation);
        this.$this_postStream = httpClient;
        this.$url = str;
        this.this$0$inline_fun = aPIController;
        this.this$0 = aPIController2;
        this.$request$inlined = templateGenerateContentRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        APIController$templateGenerateContentStream$$inlined$postStream$1 aPIController$templateGenerateContentStream$$inlined$postStream$1 = new APIController$templateGenerateContentStream$$inlined$postStream$1(this.$this_postStream, this.$url, this.this$0$inline_fun, continuation, this.this$0, this.$request$inlined);
        aPIController$templateGenerateContentStream$$inlined$postStream$1.L$0 = obj;
        return aPIController$templateGenerateContentStream$$inlined$postStream$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super GenerateContentResponse.Internal> producerScope, Continuation<? super Unit> continuation) {
        return ((APIController$templateGenerateContentStream$$inlined$postStream$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: APIController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/google/firebase/ai/common/APIController$postStream$2$1"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1", f = "APIController.kt", i = {0}, l = {334, 337}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240"}, s = {"L$2"}, v = 1)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProducerScope<GenerateContentResponse.Internal> $$this$channelFlow;
        final /* synthetic */ TemplateGenerateContentRequest $request$inlined;
        final /* synthetic */ HttpClient $this_postStream;
        final /* synthetic */ String $url;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ APIController this$0;
        final /* synthetic */ APIController this$0$inline_fun;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HttpClient httpClient, String str, APIController aPIController, ProducerScope producerScope, Continuation continuation, APIController aPIController2, TemplateGenerateContentRequest templateGenerateContentRequest) {
            super(2, continuation);
            this.$this_postStream = httpClient;
            this.$url = str;
            this.this$0$inline_fun = aPIController;
            this.this$0 = aPIController2;
            this.$request$inlined = templateGenerateContentRequest;
            this.$$this$channelFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_postStream, this.$url, this.this$0$inline_fun, this.$$this$channelFlow, continuation, this.this$0, this.$request$inlined);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: APIController.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", "it", "Lio/ktor/client/statement/HttpResponse;", "com/google/firebase/ai/common/APIController$postStream$2$1$2"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @DebugMetadata(c = "com.google.firebase.ai.common.APIController$postStream$2$1$2", f = "APIController.kt", i = {0}, l = {338, 340, 343}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
        public static final class C01131 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
            final /* synthetic */ ProducerScope<GenerateContentResponse.Internal> $$this$channelFlow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01131(ProducerScope producerScope, Continuation continuation) {
                super(2, continuation);
                this.$$this$channelFlow = producerScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01131 c01131 = new C01131(this.$$this$channelFlow, continuation);
                c01131.L$0 = obj;
                return c01131;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
                return ((C01131) create(httpResponse, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ktor.kt */
            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/channels/ProducerScope;", "com/google/firebase/ai/common/util/KtorKt$decodeToFlow$1", "com/google/firebase/ai/common/APIController$postStream$2$1$2$invokeSuspend$$inlined$decodeToFlow$1"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            @DebugMetadata(c = "com.google.firebase.ai.common.util.KtorKt$decodeToFlow$1", f = "ktor.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            public static final class C01141 extends SuspendLambda implements Function2<ProducerScope<? super GenerateContentResponse.Internal>, Continuation<? super Unit>, Object> {
                final /* synthetic */ ByteReadChannel $channel;
                final /* synthetic */ Json $this_decodeToFlow;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01141(ByteReadChannel byteReadChannel, Json json, Continuation continuation) {
                    super(2, continuation);
                    this.$channel = byteReadChannel;
                    this.$this_decodeToFlow = json;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C01141 c01141 = new C01141(this.$channel, this.$this_decodeToFlow, continuation);
                    c01141.L$0 = obj;
                    return c01141;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ProducerScope<? super GenerateContentResponse.Internal> producerScope, Continuation<? super Unit> continuation) {
                    return ((C01141) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: renamed from: com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ktor.kt */
                @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "", "com/google/firebase/ai/common/util/KtorKt$decodeToFlow$1$1", "com/google/firebase/ai/common/APIController$postStream$2$1$2$invokeSuspend$$inlined$decodeToFlow$1$1"}, k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                @DebugMetadata(c = "com.google.firebase.ai.common.util.KtorKt$decodeToFlow$1$1", f = "ktor.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                public static final class C01151 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                    final /* synthetic */ ProducerScope<GenerateContentResponse.Internal> $$this$channelFlow;
                    final /* synthetic */ Json $this_decodeToFlow;
                    /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C01151(ProducerScope producerScope, Json json, Continuation continuation) {
                        super(2, continuation);
                        this.$this_decodeToFlow = json;
                        this.$$this$channelFlow = producerScope;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C01151 c01151 = new C01151(this.$$this$channelFlow, this.$this_decodeToFlow, continuation);
                        c01151.L$0 = obj;
                        return c01151;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(String str, Continuation<? super Unit> continuation) {
                        return ((C01151) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            String strRemovePrefix = StringsKt.removePrefix((String) this.L$0, (CharSequence) "data:");
                            ProducerScope<GenerateContentResponse.Internal> producerScope = this.$$this$channelFlow;
                            Json json = this.$this_decodeToFlow;
                            json.getSerializersModule();
                            Object objDecodeFromString = json.decodeFromString(GenerateContentResponse.Internal.INSTANCE.serializer(), strRemovePrefix);
                            this.label = 1;
                            if (producerScope.send((GenerateContentResponse.Internal) objDecodeFromString, this) == coroutine_suspended) {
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
                        ProducerScope producerScope = (ProducerScope) this.L$0;
                        this.label = 1;
                        if (KtorKt.onEachLine(this.$channel, new C01151(producerScope, this.$this_decodeToFlow, null), this) == coroutine_suspended) {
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

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
            
                if (r7.collect(new com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1.AnonymousClass1.C01131.AnonymousClass2(), r6) == r0) goto L20;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r6.label
                    r2 = 0
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L2a
                    if (r1 == r5) goto L22
                    if (r1 == r4) goto L1e
                    if (r1 != r3) goto L16
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L74
                L16:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1e:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L4e
                L22:
                    java.lang.Object r1 = r6.L$0
                    io.ktor.client.statement.HttpResponse r1 = (io.ktor.client.statement.HttpResponse) r1
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L40
                L2a:
                    kotlin.ResultKt.throwOnFailure(r7)
                    java.lang.Object r7 = r6.L$0
                    r1 = r7
                    io.ktor.client.statement.HttpResponse r1 = (io.ktor.client.statement.HttpResponse) r1
                    r7 = r6
                    kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                    r6.L$0 = r1
                    r6.label = r5
                    java.lang.Object r7 = com.google.firebase.ai.common.APIControllerKt.access$validateResponse(r1, r7)
                    if (r7 != r0) goto L40
                    goto L73
                L40:
                    r7 = r6
                    kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                    r6.L$0 = r2
                    r6.label = r4
                    java.lang.Object r7 = io.ktor.client.statement.HttpResponseKt.bodyAsChannel(r1, r7)
                    if (r7 != r0) goto L4e
                    goto L73
                L4e:
                    io.ktor.utils.io.ByteReadChannel r7 = (io.ktor.utils.io.ByteReadChannel) r7
                    kotlinx.serialization.json.Json r1 = com.google.firebase.ai.common.APIControllerKt.getJSON()
                    com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1$1$1 r4 = new com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1$1$1
                    r4.<init>(r7, r1, r2)
                    kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
                    kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.channelFlow(r4)
                    com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1$1$2 r1 = new com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1$1$2
                    kotlinx.coroutines.channels.ProducerScope<com.google.firebase.ai.type.GenerateContentResponse$Internal> r2 = r6.$$this$channelFlow
                    r1.<init>()
                    kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                    r2 = r6
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    r6.label = r3
                    java.lang.Object r6 = r7.collect(r1, r2)
                    if (r6 != r0) goto L74
                L73:
                    return r0
                L74:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1.AnonymousClass1.C01131.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x007c, code lost:
        
            if (new io.ktor.client.statement.HttpStatement(r3, r4).execute(new com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1.AnonymousClass1.C01131(r7.$$this$channelFlow, null), r7) == r0) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7f
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                java.lang.Object r1 = r7.L$2
                io.ktor.client.request.HttpRequestBuilder r1 = (io.ktor.client.request.HttpRequestBuilder) r1
                java.lang.Object r3 = r7.L$1
                io.ktor.client.request.HttpRequestBuilder r3 = (io.ktor.client.request.HttpRequestBuilder) r3
                java.lang.Object r4 = r7.L$0
                io.ktor.client.HttpClient r4 = (io.ktor.client.HttpClient) r4
                kotlin.ResultKt.throwOnFailure(r8)
                goto L55
            L2a:
                kotlin.ResultKt.throwOnFailure(r8)
                io.ktor.client.HttpClient r4 = r7.$this_postStream
                java.lang.String r8 = r7.$url
                com.google.firebase.ai.common.APIController r1 = r7.this$0$inline_fun
                io.ktor.client.request.HttpRequestBuilder r5 = new io.ktor.client.request.HttpRequestBuilder
                r5.<init>()
                io.ktor.http.HttpMethod$Companion r6 = io.ktor.http.HttpMethod.INSTANCE
                io.ktor.http.HttpMethod r6 = r6.getPost()
                r5.setMethod(r6)
                io.ktor.client.request.HttpRequestKt.url(r5, r8)
                r7.L$0 = r4
                r7.L$1 = r5
                r7.L$2 = r5
                r7.label = r3
                java.lang.Object r8 = com.google.firebase.ai.common.APIController.access$applyHeaderProvider(r1, r5, r7)
                if (r8 != r0) goto L53
                goto L7e
            L53:
                r1 = r5
                r3 = r1
            L55:
                com.google.firebase.ai.common.APIController r8 = r7.this$0
                com.google.firebase.ai.common.TemplateGenerateContentRequest r5 = r7.$request$inlined
                com.google.firebase.ai.common.Request r5 = (com.google.firebase.ai.common.Request) r5
                com.google.firebase.ai.common.APIController.access$applyCommonConfiguration(r8, r1, r5)
                io.ktor.client.statement.HttpStatement r8 = new io.ktor.client.statement.HttpStatement
                r8.<init>(r3, r4)
                com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1$1 r1 = new com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1$1$1
                kotlinx.coroutines.channels.ProducerScope<com.google.firebase.ai.type.GenerateContentResponse$Internal> r3 = r7.$$this$channelFlow
                r4 = 0
                r1.<init>(r3, r4)
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                r3 = r7
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r7.L$0 = r4
                r7.L$1 = r4
                r7.L$2 = r4
                r7.label = r2
                java.lang.Object r7 = r8.execute(r1, r3)
                if (r7 != r0) goto L7f
            L7e:
                return r0
            L7f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.ai.common.APIController$templateGenerateContentStream$$inlined$postStream$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            BuildersKt__Builders_commonKt.launch$default(producerScope, new CoroutineName("postStream"), null, new AnonymousClass1(this.$this_postStream, this.$url, this.this$0$inline_fun, producerScope, null, this.this$0, this.$request$inlined), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
