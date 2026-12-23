package com.example.data.remote;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import com.example.data.model.SpeedMode;
import com.google.firebase.Firebase;
import com.google.firebase.ai.Chat;
import com.google.firebase.ai.FirebaseAI;
import com.google.firebase.ai.FirebaseAIKt;
import com.google.firebase.ai.GenerativeModel;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.ContentKt;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.GenerationConfig;
import com.google.firebase.ai.type.GenerationConfigKt;
import com.google.firebase.ai.type.ImageConfig;
import com.google.firebase.ai.type.QuotaExceededException;
import com.google.firebase.ai.type.RequestTimeoutException;
import com.google.firebase.ai.type.ResponseModality;
import com.google.firebase.ai.type.ServerException;
import com.google.firebase.ai.type.ThinkingConfig;
import com.google.firebase.ai.type.ThinkingConfigKt;
import com.google.firebase.ai.type.ThinkingLevel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: GeminiEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0002J\u0014\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014H\u0002JR\u0010\u0015\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\"\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cH\u0082@¢\u0006\u0002\u0010\u001eJx\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00052\u0006\u0010&\u001a\u00020\f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010.\u001a\u00020\u0011J4\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\b\b\u0002\u0010!\u001a\u00020\"2\n\b\u0002\u00101\u001a\u0004\u0018\u00010(H\u0086@¢\u0006\u0002\u00102J:\u00103\u001a\u00020(2\u0006\u00100\u001a\u00020\f2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\n\b\u0002\u0010:\u001a\u0004\u0018\u00010(H\u0086@¢\u0006\u0002\u0010;R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bÊ\u0001\f\b=\u0012\b\b>\u0012\u0004\b\u0003\u0010\u0000¨\u0006<"}, d2 = {"Lcom/example/data/remote/GeminiEngine;", "", "<init>", "()V", "availableModels", "", "Lcom/example/data/remote/AvailableModelInfo;", "getAvailableModels", "()Ljava/util/List;", "buildTextModel", "Lcom/google/firebase/ai/GenerativeModel;", "modelName", "", "level", "Lcom/google/firebase/ai/type/ThinkingLevel;", "systemInstructionText", "isTransientFailure", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "runWithFallback", ExifInterface.GPS_DIRECTION_TRUE, "primary", "fallback", "primaryTimeoutMs", "", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Lcom/google/firebase/ai/GenerativeModel;Lcom/google/firebase/ai/GenerativeModel;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamChat", "Lkotlinx/coroutines/flow/Flow;", "speedMode", "Lcom/example/data/model/SpeedMode;", "systemInstruction", "history", "Lcom/google/firebase/ai/type/Content;", "userPrompt", "attachedBitmap", "Landroid/graphics/Bitmap;", "attachedPdfBytes", "", "attachedPdfMime", "attachedTextSnippet", "forcedModelId", "allowFallback", "generateSingleText", "prompt", "bitmap", "(Ljava/lang/String;Ljava/lang/String;Lcom/example/data/model/SpeedMode;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateImage", "modelOption", "Lcom/example/data/remote/ImageModelOption;", "aspectRatio", "Lcom/example/data/remote/ImageAspectOption;", "imageSize", "Lcom/example/data/remote/ImageSizeOption;", "referenceBitmap", "(Ljava/lang/String;Lcom/example/data/remote/ImageModelOption;Lcom/example/data/remote/ImageAspectOption;Lcom/example/data/remote/ImageSizeOption;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GeminiEngine {
    public static final int $stable = 8;
    private final List<AvailableModelInfo> availableModels = CollectionsKt.listOf((Object[]) new AvailableModelInfo[]{new AvailableModelInfo("gemini-4-hydrogen", "Gemini 4 Hydrogen", "مدل اصلی چت، استدلال، تحلیل تصویر و فایل", "Flagship chat, reasoning, vision & files", "LOW / MEDIUM / HIGH"), new AvailableModelInfo("gemini-3.5-flash-lite", "Gemini 3.5 Flash-Lite", "پاسخ فوق\u200cسریع و پشتیبان خودکار در ترافیک بالا", "Ultra-fast responses & automatic failover", "MINIMAL / LOW / MEDIUM / HIGH"), new AvailableModelInfo("gemini-3.8-flash", "Gemini 3.8 Flash", "مدل چندمنظوره سریع جایگزین", "General-purpose fast multimodal model", "LOW / MEDIUM / HIGH"), new AvailableModelInfo("gemini-nano-banana-2.1", "Gemini Nano Banana 2.1", "تولید و ویرایش تصویر با کیفیت بالا (1K / 2K / 4K)", "Image generation & editing (1K / 2K / 4K)", "MINIMAL / MEDIUM / HIGH"), new AvailableModelInfo("gemini-3-pro-image", "Gemini 3 Pro Image", "تولید تصویر حرفه\u200cای و متن دقیق در تصویر", "Studio-grade image creation & typography", "Default"), new AvailableModelInfo("gemini-3.1-flash-lite-image", "Gemini 3.1 Flash-Lite Image", "تولید سریع تصویر با تأخیر کم", "Fast low-latency image synthesis", "Default"), new AvailableModelInfo("gemini-3.1-flash-tts-preview", "Gemini 3.1 Flash TTS", "تبدیل متن به گفتار پیشرفته", "Expressive neural text-to-speech", "Audio")});

    /* JADX INFO: compiled from: GeminiEngine.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SpeedMode.values().length];
            try {
                iArr[SpeedMode.FAST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpeedMode.SMART.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpeedMode.DEEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.example.data.remote.GeminiEngine$runWithFallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiEngine.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.remote.GeminiEngine", f = "GeminiEngine.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {170, 180}, m = "runWithFallback", n = {"primary", "fallback", "block", "primaryTimeoutMs", "primary", "fallback", "block", "primaryTimeoutMs"}, nl = {171, -1}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"}, v = 2)
    static final class AnonymousClass1<T> extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiEngine.this.runWithFallback(null, null, 0L, null, this);
        }
    }

    public final List<AvailableModelInfo> getAvailableModels() {
        return this.availableModels;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GenerativeModel buildTextModel(String modelName, final ThinkingLevel level, final String systemInstructionText) {
        return FirebaseAI.generativeModel$default(FirebaseAIKt.getAi(Firebase.INSTANCE), modelName, GenerationConfigKt.generationConfig(new Function1() { // from class: com.example.data.remote.GeminiEngine$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiEngine.buildTextModel$lambda$0(level, (GenerationConfig.Builder) obj);
            }
        }), null, null, null, ContentKt.content$default(null, new Function1() { // from class: com.example.data.remote.GeminiEngine$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiEngine.buildTextModel$lambda$1(systemInstructionText, (Content.Builder) obj);
            }
        }, 1, null), null, 92, null);
    }

    static final Unit buildTextModel$lambda$0(final ThinkingLevel thinkingLevel, GenerationConfig.Builder generationConfig) {
        Intrinsics.checkNotNullParameter(generationConfig, "$this$generationConfig");
        generationConfig.thinkingConfig = ThinkingConfigKt.thinkingConfig(new Function1() { // from class: com.example.data.remote.GeminiEngine$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiEngine.buildTextModel$lambda$0$0(thinkingLevel, (ThinkingConfig.Builder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTextModel$lambda$0$0(ThinkingLevel thinkingLevel, ThinkingConfig.Builder thinkingConfig) {
        Intrinsics.checkNotNullParameter(thinkingConfig, "$this$thinkingConfig");
        thinkingConfig.thinkingLevel = thinkingLevel;
        return Unit.INSTANCE;
    }

    static final Unit buildTextModel$lambda$1(String str, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        content.addText(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTransientFailure(Exception e) {
        if ((e instanceof RequestTimeoutException) || (e instanceof QuotaExceededException)) {
            return true;
        }
        if (e instanceof ServerException) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            String lowerCase = message.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str = lowerCase;
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "app check", false, 2, (Object) null) && !GeminiEngineKt.NON_TRANSIENT_HTTP_REGEX.containsMatchIn(str)) {
                if (!GeminiEngineKt.TRANSIENT_HTTP_REGEX.containsMatchIn(str)) {
                    List list = GeminiEngineKt.TRANSIENT_PHRASES;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                            }
                        }
                    }
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object runWithFallback(GenerativeModel generativeModel, GenerativeModel generativeModel2, long j, Function2<? super GenerativeModel, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeout;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C04892 c04892 = new C04892(function2, generativeModel, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(generativeModel);
                anonymousClass1.L$1 = generativeModel2;
                anonymousClass1.L$2 = function2;
                anonymousClass1.J$0 = j;
                anonymousClass1.label = 1;
                Object objWithTimeout2 = TimeoutKt.withTimeout(j, c04892, anonymousClass1);
                return objWithTimeout2 == coroutine_suspended ? coroutine_suspended : objWithTimeout2;
            }
            if (i == 1) {
                long j2 = anonymousClass1.J$0;
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = anonymousClass1.J$0;
            ResultKt.throwOnFailure(obj);
            return obj;
        } catch (TimeoutCancellationException e) {
            JobKt.ensureActive(anonymousClass1.get$context());
            Log.w("GeminiEngine", "Primary timed out after " + j + "ms; trying fallback", e);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(function2, generativeModel2, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(generativeModel);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(generativeModel2);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(function2);
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 2;
            objWithTimeout = TimeoutKt.withTimeout(35000L, anonymousClass3, anonymousClass1);
            if (objWithTimeout == coroutine_suspended) {
                return objWithTimeout;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            if (!isTransientFailure(e3)) {
                throw e3;
            }
            Log.w("GeminiEngine", "Primary transient failure; trying fallback", e3);
            AnonymousClass3 anonymousClass4 = new AnonymousClass3(function2, generativeModel2, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(generativeModel);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(generativeModel2);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(function2);
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 2;
            objWithTimeout = TimeoutKt.withTimeout(35000L, anonymousClass4, anonymousClass1);
            if (objWithTimeout == coroutine_suspended) {
                return objWithTimeout;
            }
        }
    }

    static /* synthetic */ Object runWithFallback$default(GeminiEngine geminiEngine, GenerativeModel generativeModel, GenerativeModel generativeModel2, long j, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 25000;
        }
        return geminiEngine.runWithFallback(generativeModel, generativeModel2, j, function2, continuation);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.example.data.remote.GeminiEngine$runWithFallback$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiEngine.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.GeminiEngine$runWithFallback$2", f = "GeminiEngine.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C04892<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function2<GenerativeModel, Continuation<? super T>, Object> $block;
        final /* synthetic */ GenerativeModel $primary;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C04892(Function2<? super GenerativeModel, ? super Continuation<? super T>, ? extends Object> function2, GenerativeModel generativeModel, Continuation<? super C04892> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$primary = generativeModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04892(this.$block, this.$primary, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((C04892) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function2<GenerativeModel, Continuation<? super T>, Object> function2 = this.$block;
            GenerativeModel generativeModel = this.$primary;
            this.label = 1;
            Object objInvoke = function2.invoke(generativeModel, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.example.data.remote.GeminiEngine$runWithFallback$3, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiEngine.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.GeminiEngine$runWithFallback$3", f = "GeminiEngine.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass3<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function2<GenerativeModel, Continuation<? super T>, Object> $block;
        final /* synthetic */ GenerativeModel $fallback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function2<? super GenerativeModel, ? super Continuation<? super T>, ? extends Object> function2, GenerativeModel generativeModel, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$fallback = generativeModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$block, this.$fallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function2<GenerativeModel, Continuation<? super T>, Object> function2 = this.$block;
            GenerativeModel generativeModel = this.$fallback;
            this.label = 1;
            Object objInvoke = function2.invoke(generativeModel, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    public static /* synthetic */ Flow streamChat$default(GeminiEngine geminiEngine, SpeedMode speedMode, String str, List list, String str2, Bitmap bitmap, byte[] bArr, String str3, String str4, String str5, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            bitmap = null;
        }
        if ((i & 32) != 0) {
            bArr = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        if ((i & 128) != 0) {
            str4 = null;
        }
        if ((i & 256) != 0) {
            str5 = null;
        }
        if ((i & 512) != 0) {
            z = true;
        }
        return geminiEngine.streamChat(speedMode, str, list, str2, bitmap, bArr, str3, str4, str5, z);
    }

    /* JADX INFO: renamed from: com.example.data.remote.GeminiEngine$streamChat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiEngine.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.GeminiEngine$streamChat$1", f = "GeminiEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {230, 253}, m = "invokeSuspend", n = {"$this$flow", "chosenModelId", "chosenLevel", "primary", "fallback", "messageContent", "accumulated", "timeoutMs", "succeededPrimary", "$this$flow", "chosenModelId", "chosenLevel", "primary", "fallback", "messageContent", "accumulated", "timeoutMs", "succeededPrimary"}, nl = {240, 264}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0"}, v = 2)
    static final class C04901 extends SuspendLambda implements Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $allowFallback;
        final /* synthetic */ Bitmap $attachedBitmap;
        final /* synthetic */ byte[] $attachedPdfBytes;
        final /* synthetic */ String $attachedPdfMime;
        final /* synthetic */ String $attachedTextSnippet;
        final /* synthetic */ String $forcedModelId;
        final /* synthetic */ List<Content> $history;
        final /* synthetic */ SpeedMode $speedMode;
        final /* synthetic */ String $systemInstruction;
        final /* synthetic */ String $userPrompt;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        final /* synthetic */ GeminiEngine this$0;

        /* JADX INFO: renamed from: com.example.data.remote.GeminiEngine$streamChat$1$WhenMappings */
        /* JADX INFO: compiled from: GeminiEngine.kt */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SpeedMode.values().length];
                try {
                    iArr[SpeedMode.FAST.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SpeedMode.SMART.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SpeedMode.DEEP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04901(String str, SpeedMode speedMode, GeminiEngine geminiEngine, String str2, boolean z, Bitmap bitmap, byte[] bArr, String str3, String str4, String str5, List<Content> list, Continuation<? super C04901> continuation) {
            super(2, continuation);
            this.$forcedModelId = str;
            this.$speedMode = speedMode;
            this.this$0 = geminiEngine;
            this.$systemInstruction = str2;
            this.$allowFallback = z;
            this.$attachedBitmap = bitmap;
            this.$attachedPdfBytes = bArr;
            this.$attachedPdfMime = str3;
            this.$attachedTextSnippet = str4;
            this.$userPrompt = str5;
            this.$history = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04901 c04901 = new C04901(this.$forcedModelId, this.$speedMode, this.this$0, this.$systemInstruction, this.$allowFallback, this.$attachedBitmap, this.$attachedPdfBytes, this.$attachedPdfMime, this.$attachedTextSnippet, this.$userPrompt, this.$history, continuation);
            c04901.L$0 = obj;
            return c04901;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super String> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04901) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x027d  */
        /* JADX WARN: Code duplicated, block: B:106:0x0287  */
        /* JADX WARN: Code duplicated, block: B:108:0x028a  */
        /* JADX WARN: Code duplicated, block: B:23:0x0093  */
        /* JADX WARN: Code duplicated, block: B:25:0x009f  */
        /* JADX WARN: Code duplicated, block: B:33:0x00af  */
        /* JADX WARN: Code duplicated, block: B:79:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:99:0x0239  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            int i;
            String str;
            ThinkingLevel thinkingLevel;
            GenerativeModel generativeModelBuildTextModel;
            GenerativeModel generativeModelBuildTextModel2;
            Content content;
            long j;
            ThinkingLevel thinkingLevel2;
            String str2;
            String str3;
            int i2;
            String str4;
            StringBuilder sb;
            String str5;
            String str6;
            String str7;
            long j2;
            int i3;
            int i4;
            String str8;
            StringBuilder sb2;
            Content content2;
            GenerativeModel generativeModel;
            StringBuilder sb3;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i5 = this.label;
            try {
                if (i5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str9 = this.$forcedModelId;
                    if (str9 == null) {
                        i = WhenMappings.$EnumSwitchMapping$0[this.$speedMode.ordinal()];
                        if (i == 1) {
                            str = "gemini-3.5-flash-lite";
                        } else {
                            if (i == 2 && i != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            str9 = "gemini-4-hydrogen";
                            str = str9;
                        }
                    } else {
                        if (StringsKt.isBlank(str9)) {
                            str9 = null;
                        }
                        if (str9 == null) {
                            i = WhenMappings.$EnumSwitchMapping$0[this.$speedMode.ordinal()];
                            if (i == 1) {
                                if (i == 2) {
                                }
                                str9 = "gemini-4-hydrogen";
                                str = str9;
                            } else {
                                str = "gemini-3.5-flash-lite";
                            }
                        } else {
                            str = str9;
                        }
                    }
                    String str10 = str;
                    if (StringsKt.contains$default((CharSequence) str10, (CharSequence) "flash-lite", false, 2, (Object) null) && this.$speedMode == SpeedMode.FAST) {
                        thinkingLevel = ThinkingLevel.MINIMAL;
                    } else {
                        thinkingLevel = (!(StringsKt.contains$default((CharSequence) str10, (CharSequence) "flash-lite", false, 2, (Object) null) && this.$speedMode == SpeedMode.SMART) && this.$speedMode == SpeedMode.DEEP) ? ThinkingLevel.HIGH : ThinkingLevel.LOW;
                    }
                    ThinkingLevel thinkingLevel3 = thinkingLevel;
                    generativeModelBuildTextModel = this.this$0.buildTextModel(str, thinkingLevel3, this.$systemInstruction);
                    generativeModelBuildTextModel2 = this.this$0.buildTextModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, this.$systemInstruction);
                    final Bitmap bitmap = this.$attachedBitmap;
                    final byte[] bArr = this.$attachedPdfBytes;
                    final String str11 = this.$attachedPdfMime;
                    final String str12 = this.$attachedTextSnippet;
                    final String str13 = this.$userPrompt;
                    content = ContentKt.content("user", new Function1() { // from class: com.example.data.remote.GeminiEngine$streamChat$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return GeminiEngine.C04901.invokeSuspend$lambda$1(bitmap, bArr, str11, str12, str13, (Content.Builder) obj2);
                        }
                    });
                    j = this.$speedMode == SpeedMode.DEEP ? 60000L : 25000L;
                    StringBuilder sb4 = new StringBuilder();
                    try {
                        thinkingLevel2 = thinkingLevel3;
                        try {
                            str6 = "GeminiEngine";
                            str5 = "; falling back to Flash-Lite";
                            i2 = 0;
                            try {
                                this.L$0 = flowCollector;
                                this.L$1 = str;
                                this.L$2 = SpillingKt.nullOutSpilledVariable(thinkingLevel2);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(generativeModelBuildTextModel);
                                this.L$4 = generativeModelBuildTextModel2;
                                this.L$5 = content;
                                this.L$6 = sb4;
                                this.J$0 = j;
                                this.I$0 = 0;
                                i4 = 1;
                                this.label = 1;
                                if (TimeoutKt.withTimeout(j, new C00841(generativeModelBuildTextModel, this.$history, content, sb4, flowCollector, null), this) != coroutine_suspended) {
                                    content = content;
                                    sb = sb4;
                                    generativeModelBuildTextModel2 = generativeModelBuildTextModel2;
                                    str8 = str;
                                    generativeModelBuildTextModel = generativeModelBuildTextModel;
                                    j2 = j;
                                    Content content3 = content;
                                    sb2 = sb;
                                    content2 = content3;
                                    j = j2;
                                    generativeModel = generativeModelBuildTextModel2;
                                    if (i4 == 0) {
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(thinkingLevel2);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(generativeModelBuildTextModel);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(generativeModel);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(content2);
                                        this.L$6 = sb2;
                                        this.J$0 = j;
                                        this.I$0 = i4;
                                        this.label = 2;
                                        if (TimeoutKt.withTimeout(35000L, new AnonymousClass2(generativeModel, this.$history, content2, sb2, flowCollector, null), this) != coroutine_suspended) {
                                            sb3 = sb2;
                                            sb2 = sb3;
                                        }
                                    }
                                }
                            } catch (TimeoutCancellationException e) {
                                e = e;
                                str4 = str;
                                sb = sb4;
                                generativeModelBuildTextModel2 = generativeModelBuildTextModel2;
                                str3 = str6;
                                str2 = str5;
                                JobKt.ensureActive(get$context());
                                if (this.$allowFallback) {
                                }
                                throw e;
                            } catch (Exception e2) {
                                e = e2;
                                sb = sb4;
                                generativeModelBuildTextModel2 = generativeModelBuildTextModel2;
                                str7 = str;
                                generativeModelBuildTextModel = generativeModelBuildTextModel;
                                j2 = j;
                                i3 = i2;
                                if (this.$allowFallback) {
                                }
                                throw e;
                            }
                        } catch (TimeoutCancellationException e3) {
                            e = e3;
                            str5 = "; falling back to Flash-Lite";
                            str6 = "GeminiEngine";
                            i2 = 0;
                            str4 = str;
                            sb = sb4;
                        } catch (Exception e4) {
                            e = e4;
                            str5 = "; falling back to Flash-Lite";
                            str6 = "GeminiEngine";
                            i2 = 0;
                            sb = sb4;
                            str7 = str;
                            generativeModelBuildTextModel = generativeModelBuildTextModel;
                            j2 = j;
                            i3 = i2;
                            if (this.$allowFallback) {
                            }
                            throw e;
                        }
                    } catch (TimeoutCancellationException e5) {
                        e = e5;
                        thinkingLevel2 = thinkingLevel3;
                        str2 = "; falling back to Flash-Lite";
                        str3 = "GeminiEngine";
                        i2 = 0;
                        String str14 = str;
                        generativeModelBuildTextModel = generativeModelBuildTextModel;
                        str4 = str14;
                        content = content;
                        sb = sb4;
                        generativeModelBuildTextModel2 = generativeModelBuildTextModel2;
                    } catch (Exception e6) {
                        e = e6;
                        thinkingLevel2 = thinkingLevel3;
                    }
                    return coroutine_suspended;
                }
                if (i5 == 1) {
                    int i6 = this.I$0;
                    j2 = this.J$0;
                    sb = (StringBuilder) this.L$6;
                    content = (Content) this.L$5;
                    generativeModelBuildTextModel2 = (GenerativeModel) this.L$4;
                    generativeModelBuildTextModel = (GenerativeModel) this.L$3;
                    thinkingLevel2 = (ThinkingLevel) this.L$2;
                    str8 = (String) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        i4 = 1;
                        Content content4 = content;
                        sb2 = sb;
                        content2 = content4;
                    } catch (TimeoutCancellationException e7) {
                        e = e7;
                        i2 = i6;
                        str2 = "; falling back to Flash-Lite";
                        j = j2;
                        str3 = "GeminiEngine";
                        str4 = str8;
                        JobKt.ensureActive(get$context());
                        if (this.$allowFallback || sb.length() > 0 || Intrinsics.areEqual(str4, "gemini-3.5-flash-lite")) {
                            throw e;
                        }
                        Log.w(str3, "Chat stream timed out on " + str4 + str2, e);
                        Content content5 = content;
                        sb2 = sb;
                        content2 = content5;
                        str8 = str4;
                        generativeModel = generativeModelBuildTextModel2;
                        i4 = i2;
                        if (i4 == 0) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(thinkingLevel2);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(generativeModelBuildTextModel);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(generativeModel);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(content2);
                            this.L$6 = sb2;
                            this.J$0 = j;
                            this.I$0 = i4;
                            this.label = 2;
                            if (TimeoutKt.withTimeout(35000L, new AnonymousClass2(generativeModel, this.$history, content2, sb2, flowCollector, null), this) != coroutine_suspended) {
                                sb3 = sb2;
                                sb2 = sb3;
                            }
                            return coroutine_suspended;
                        }
                        if (!StringsKt.isBlank(sb2)) {
                            throw new IllegalStateException("Model returned an empty response.");
                        }
                        return Unit.INSTANCE;
                    } catch (Exception e8) {
                        e = e8;
                        i3 = i6;
                        str5 = "; falling back to Flash-Lite";
                        str7 = str8;
                        str6 = "GeminiEngine";
                        if (this.$allowFallback || sb.length() > 0 || !this.this$0.isTransientFailure(e) || Intrinsics.areEqual(str7, "gemini-3.5-flash-lite")) {
                            throw e;
                        }
                        Log.w(str6, "Chat stream hit transient error on " + str7 + str5, e);
                        Content content6 = content;
                        sb2 = sb;
                        content2 = content6;
                        str8 = str7;
                        i4 = i3;
                    }
                    j = j2;
                    generativeModel = generativeModelBuildTextModel2;
                    if (i4 == 0) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(thinkingLevel2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(generativeModelBuildTextModel);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(generativeModel);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(content2);
                        this.L$6 = sb2;
                        this.J$0 = j;
                        this.I$0 = i4;
                        this.label = 2;
                        if (TimeoutKt.withTimeout(35000L, new AnonymousClass2(generativeModel, this.$history, content2, sb2, flowCollector, null), this) != coroutine_suspended) {
                            sb3 = sb2;
                        }
                        return coroutine_suspended;
                    }
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sb3 = (StringBuilder) this.L$6;
                    ResultKt.throwOnFailure(obj);
                }
                sb2 = sb3;
                if (!StringsKt.isBlank(sb2)) {
                    throw new IllegalStateException("Model returned an empty response.");
                }
                return Unit.INSTANCE;
            } catch (CancellationException e9) {
                throw e9;
            }
        }

        static final Unit invokeSuspend$lambda$1(Bitmap bitmap, byte[] bArr, String str, String str2, String str3, Content.Builder builder) {
            String str4;
            if (bitmap != null) {
                builder.addImage(bitmap);
            }
            if (bArr != null && (str4 = str) != null && !StringsKt.isBlank(str4)) {
                builder.addInlineData(bArr, str);
            }
            StringBuilder sb = new StringBuilder();
            String str5 = str2;
            if (str5 != null && !StringsKt.isBlank(str5)) {
                sb.append(str2);
                sb.append("\n\n");
            }
            sb.append(str3);
            builder.addText(sb.toString());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.data.remote.GeminiEngine$streamChat$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: GeminiEngine.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.GeminiEngine$streamChat$1$1", f = "GeminiEngine.kt", i = {0}, l = {232}, m = "invokeSuspend", n = {"chat"}, nl = {239}, s = {"L$0"}, v = 2)
        static final class C00841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<String> $$this$flow;
            final /* synthetic */ StringBuilder $accumulated;
            final /* synthetic */ List<Content> $history;
            final /* synthetic */ Content $messageContent;
            final /* synthetic */ GenerativeModel $primary;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00841(GenerativeModel generativeModel, List<Content> list, Content content, StringBuilder sb, FlowCollector<? super String> flowCollector, Continuation<? super C00841> continuation) {
                super(2, continuation);
                this.$primary = generativeModel;
                this.$history = list;
                this.$messageContent = content;
                this.$accumulated = sb;
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00841(this.$primary, this.$history, this.$messageContent, this.$accumulated, this.$$this$flow, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Chat chatStartChat = this.$primary.startChat(this.$history);
                    Flow<GenerateContentResponse> flowSendMessageStream = chatStartChat.sendMessageStream(this.$messageContent);
                    final StringBuilder sb = this.$accumulated;
                    final FlowCollector<String> flowCollector = this.$$this$flow;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(chatStartChat);
                    this.label = 1;
                    if (flowSendMessageStream.collect(new FlowCollector() { // from class: com.example.data.remote.GeminiEngine.streamChat.1.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((GenerateContentResponse) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(GenerateContentResponse generateContentResponse, Continuation<? super Unit> continuation) {
                            String text = generateContentResponse.getText();
                            String str = text;
                            if (str != null && str.length() != 0) {
                                sb.append(text);
                                FlowCollector<String> flowCollector2 = flowCollector;
                                String string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                Object objEmit = flowCollector2.emit(string, continuation);
                                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                            }
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.data.remote.GeminiEngine$streamChat$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: GeminiEngine.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.GeminiEngine$streamChat$1$2", f = "GeminiEngine.kt", i = {0}, l = {255}, m = "invokeSuspend", n = {"chat"}, nl = {262}, s = {"L$0"}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<String> $$this$flow;
            final /* synthetic */ StringBuilder $accumulated;
            final /* synthetic */ GenerativeModel $fallback;
            final /* synthetic */ List<Content> $history;
            final /* synthetic */ Content $messageContent;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(GenerativeModel generativeModel, List<Content> list, Content content, StringBuilder sb, FlowCollector<? super String> flowCollector, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$fallback = generativeModel;
                this.$history = list;
                this.$messageContent = content;
                this.$accumulated = sb;
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$fallback, this.$history, this.$messageContent, this.$accumulated, this.$$this$flow, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Chat chatStartChat = this.$fallback.startChat(this.$history);
                    Flow<GenerateContentResponse> flowSendMessageStream = chatStartChat.sendMessageStream(this.$messageContent);
                    final StringBuilder sb = this.$accumulated;
                    final FlowCollector<String> flowCollector = this.$$this$flow;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(chatStartChat);
                    this.label = 1;
                    if (flowSendMessageStream.collect(new FlowCollector() { // from class: com.example.data.remote.GeminiEngine.streamChat.1.2.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((GenerateContentResponse) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(GenerateContentResponse generateContentResponse, Continuation<? super Unit> continuation) {
                            String text = generateContentResponse.getText();
                            String str = text;
                            if (str != null && str.length() != 0) {
                                sb.append(text);
                                FlowCollector<String> flowCollector2 = flowCollector;
                                String string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                Object objEmit = flowCollector2.emit(string, continuation);
                                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                            }
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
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
    }

    public final Flow<String> streamChat(SpeedMode speedMode, String systemInstruction, List<Content> history, String userPrompt, Bitmap attachedBitmap, byte[] attachedPdfBytes, String attachedPdfMime, String attachedTextSnippet, String forcedModelId, boolean allowFallback) {
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        Intrinsics.checkNotNullParameter(systemInstruction, "systemInstruction");
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(userPrompt, "userPrompt");
        return FlowKt.flow(new C04901(forcedModelId, speedMode, this, systemInstruction, allowFallback, attachedBitmap, attachedPdfBytes, attachedPdfMime, attachedTextSnippet, userPrompt, history, null));
    }

    public static /* synthetic */ Object generateSingleText$default(GeminiEngine geminiEngine, String str, String str2, SpeedMode speedMode, Bitmap bitmap, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            speedMode = SpeedMode.SMART;
        }
        SpeedMode speedMode2 = speedMode;
        if ((i & 8) != 0) {
            bitmap = null;
        }
        return geminiEngine.generateSingleText(str, str2, speedMode2, bitmap, continuation);
    }

    public final Object generateSingleText(final String str, String str2, SpeedMode speedMode, final Bitmap bitmap, Continuation<? super String> continuation) {
        GenerativeModel generativeModelBuildTextModel;
        int i = WhenMappings.$EnumSwitchMapping$0[speedMode.ordinal()];
        if (i == 1) {
            generativeModelBuildTextModel = buildTextModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, str2);
        } else if (i == 2) {
            generativeModelBuildTextModel = buildTextModel("gemini-4-hydrogen", ThinkingLevel.LOW, str2);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            generativeModelBuildTextModel = buildTextModel("gemini-4-hydrogen", ThinkingLevel.HIGH, str2);
        }
        return runWithFallback(generativeModelBuildTextModel, buildTextModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, str2), speedMode == SpeedMode.DEEP ? 60000L : 25000L, new C04882(ContentKt.content$default(null, new Function1() { // from class: com.example.data.remote.GeminiEngine$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiEngine.generateSingleText$lambda$0(bitmap, str, (Content.Builder) obj);
            }
        }, 1, null), null), continuation);
    }

    static final Unit generateSingleText$lambda$0(Bitmap bitmap, String str, Content.Builder content) {
        Intrinsics.checkNotNullParameter(content, "$this$content");
        if (bitmap != null) {
            content.addImage(bitmap);
        }
        content.addText(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.example.data.remote.GeminiEngine$generateSingleText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiEngine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "model", "Lcom/google/firebase/ai/GenerativeModel;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.GeminiEngine$generateSingleText$2", f = "GeminiEngine.kt", i = {0}, l = {292}, m = "invokeSuspend", n = {"model"}, nl = {293}, s = {"L$0"}, v = 2)
    static final class C04882 extends SuspendLambda implements Function2<GenerativeModel, Continuation<? super String>, Object> {
        final /* synthetic */ Content $input;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04882(Content content, Continuation<? super C04882> continuation) {
            super(2, continuation);
            this.$input = content;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04882 c04882 = new C04882(this.$input, continuation);
            c04882.L$0 = obj;
            return c04882;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(GenerativeModel generativeModel, Continuation<? super String> continuation) {
            return ((C04882) create(generativeModel, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GenerativeModel generativeModel = (GenerativeModel) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(generativeModel);
                this.label = 1;
                obj = generativeModel.generateContent(this.$input, new Content[0], this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String text = ((GenerateContentResponse) obj).getText();
            if (text != null) {
                if (StringsKt.isBlank(text)) {
                    text = null;
                }
                if (text != null) {
                    return text;
                }
            }
            throw new IllegalStateException("Model returned an empty response.");
        }
    }

    public static /* synthetic */ Object generateImage$default(GeminiEngine geminiEngine, String str, ImageModelOption imageModelOption, ImageAspectOption imageAspectOption, ImageSizeOption imageSizeOption, Bitmap bitmap, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            bitmap = null;
        }
        return geminiEngine.generateImage(str, imageModelOption, imageAspectOption, imageSizeOption, bitmap, continuation);
    }

    public final Object generateImage(String str, ImageModelOption imageModelOption, final ImageAspectOption imageAspectOption, final ImageSizeOption imageSizeOption, Bitmap bitmap, Continuation<? super Bitmap> continuation) {
        return TimeoutKt.withTimeout(65000L, new AnonymousClass2(bitmap, FirebaseAI.generativeModel$default(FirebaseAIKt.getAi(Firebase.INSTANCE), imageModelOption.getModelId(), GenerationConfigKt.generationConfig(new Function1() { // from class: com.example.data.remote.GeminiEngine$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiEngine.generateImage$lambda$0(imageAspectOption, imageSizeOption, (GenerationConfig.Builder) obj);
            }
        }), null, null, null, null, null, 124, null), str, null), continuation);
    }

    static final Unit generateImage$lambda$0(ImageAspectOption imageAspectOption, ImageSizeOption imageSizeOption, GenerationConfig.Builder generationConfig) {
        Intrinsics.checkNotNullParameter(generationConfig, "$this$generationConfig");
        generationConfig.responseModalities = CollectionsKt.listOf(ResponseModality.IMAGE);
        generationConfig.imageConfig = ImageConfig.INSTANCE.builder().setAspectRatio(imageAspectOption.getSdkRatio()).setImageSize(imageSizeOption.getSdkSize()).build();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.example.data.remote.GeminiEngine$generateImage$2, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.GeminiEngine$generateImage$2", f = "GeminiEngine.kt", i = {}, l = {318, 325}, m = "invokeSuspend", n = {}, nl = {325, 317}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ GenerativeModel $model;
        final /* synthetic */ String $prompt;
        final /* synthetic */ Bitmap $referenceBitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Bitmap bitmap, GenerativeModel generativeModel, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$referenceBitmap = bitmap;
            this.$model = generativeModel;
            this.$prompt = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$referenceBitmap, this.$model, this.$prompt, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            if (r7 == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
        
            if (r7 == r0) goto L18;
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
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L53
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L42
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                android.graphics.Bitmap r7 = r6.$referenceBitmap
                com.google.firebase.ai.GenerativeModel r1 = r6.$model
                if (r7 == 0) goto L45
                java.lang.String r2 = r6.$prompt
                com.example.data.remote.GeminiEngine$generateImage$2$$ExternalSyntheticLambda0 r5 = new com.example.data.remote.GeminiEngine$generateImage$2$$ExternalSyntheticLambda0
                r5.<init>()
                com.google.firebase.ai.type.Content r7 = com.google.firebase.ai.type.ContentKt.content$default(r3, r5, r4, r3)
                r2 = 0
                com.google.firebase.ai.type.Content[] r2 = new com.google.firebase.ai.type.Content[r2]
                r5 = r6
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r6.label = r4
                java.lang.Object r7 = r1.generateContent(r7, r2, r5)
                if (r7 != r0) goto L42
                goto L52
            L42:
                com.google.firebase.ai.type.GenerateContentResponse r7 = (com.google.firebase.ai.type.GenerateContentResponse) r7
                goto L55
            L45:
                java.lang.String r7 = r6.$prompt
                r4 = r6
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r6.label = r2
                java.lang.Object r7 = r1.generateContent(r7, r4)
                if (r7 != r0) goto L53
            L52:
                return r0
            L53:
                com.google.firebase.ai.type.GenerateContentResponse r7 = (com.google.firebase.ai.type.GenerateContentResponse) r7
            L55:
                java.util.List r6 = r7.getCandidates()
                java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r6)
                com.google.firebase.ai.type.Candidate r6 = (com.google.firebase.ai.type.Candidate) r6
                if (r6 == 0) goto L95
                com.google.firebase.ai.type.Content r6 = r6.getContent()
                if (r6 == 0) goto L95
                java.util.List r6 = r6.getParts()
                if (r6 == 0) goto L95
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                java.util.Collection r7 = (java.util.Collection) r7
                java.util.Iterator r6 = r6.iterator()
            L7a:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L8c
                java.lang.Object r0 = r6.next()
                boolean r1 = r0 instanceof com.google.firebase.ai.type.ImagePart
                if (r1 == 0) goto L7a
                r7.add(r0)
                goto L7a
            L8c:
                java.util.List r7 = (java.util.List) r7
                java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r7)
                r3 = r6
                com.google.firebase.ai.type.ImagePart r3 = (com.google.firebase.ai.type.ImagePart) r3
            L95:
                if (r3 == 0) goto L9e
                android.graphics.Bitmap r6 = r3.getImage()
                if (r6 == 0) goto L9e
                return r6
            L9e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "No image was returned by the model."
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.data.remote.GeminiEngine.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final Unit invokeSuspend$lambda$0(Bitmap bitmap, String str, Content.Builder builder) {
            builder.addImage(bitmap);
            builder.addText(str);
            return Unit.INSTANCE;
        }
    }
}
