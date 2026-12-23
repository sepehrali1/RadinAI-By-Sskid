package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.ondevice.interop.DownloadStatusInterop;
import com.google.firebase.ai.ondevice.interop.OnDeviceModelStatusInterop;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: GenerativeModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u000e\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/google/firebase/ai/OnDeviceExtension;", "", "onDeviceGenerativeModel", "Lcom/google/firebase/ai/ondevice/interop/GenerativeModel;", "<init>", "(Lcom/google/firebase/ai/ondevice/interop/GenerativeModel;)V", "checkStatus", "Lcom/google/firebase/ai/OnDeviceModelStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "download", "Lkotlinx/coroutines/flow/Flow;", "Lcom/google/firebase/ai/DownloadStatus;", "warmUp", "", "getModelName", "", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class OnDeviceExtension {
    private final com.google.firebase.ai.ondevice.interop.GenerativeModel onDeviceGenerativeModel;

    /* JADX INFO: renamed from: com.google.firebase.ai.OnDeviceExtension$checkStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: GenerativeModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.google.firebase.ai.OnDeviceExtension", f = "GenerativeModel.kt", i = {}, l = {466}, m = "checkStatus", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnDeviceExtension.this.checkStatus(this);
        }
    }

    public OnDeviceExtension(com.google.firebase.ai.ondevice.interop.GenerativeModel onDeviceGenerativeModel) {
        Intrinsics.checkNotNullParameter(onDeviceGenerativeModel, "onDeviceGenerativeModel");
        this.onDeviceGenerativeModel = onDeviceGenerativeModel;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object checkStatus(Continuation<? super OnDeviceModelStatus> continuation) {
        AnonymousClass1 anonymousClass1;
        OnDeviceModelStatus.Companion companion;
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
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OnDeviceModelStatus.Companion companion2 = OnDeviceModelStatus.INSTANCE;
            com.google.firebase.ai.ondevice.interop.GenerativeModel generativeModel = this.onDeviceGenerativeModel;
            anonymousClass1.L$0 = companion2;
            anonymousClass1.label = 1;
            Object objCheckStatus = generativeModel.checkStatus(anonymousClass1);
            if (objCheckStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objCheckStatus;
            companion = companion2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (OnDeviceModelStatus.Companion) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return companion.fromInterop$com_google_firebase_ai_logic_firebase_ai((OnDeviceModelStatusInterop) obj);
    }

    public final Flow<DownloadStatus> download() {
        final Flow<DownloadStatusInterop> flowDownload = this.onDeviceGenerativeModel.download();
        return new Flow<DownloadStatus>() { // from class: com.google.firebase.ai.OnDeviceExtension$download$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super DownloadStatus> flowCollector, Continuation continuation) {
                Object objCollect = flowDownload.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.google.firebase.ai.OnDeviceExtension$download$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.google.firebase.ai.OnDeviceExtension$download$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
                @DebugMetadata(c = "com.google.firebase.ai.OnDeviceExtension$download$$inlined$map$1$2", f = "GenerativeModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        DownloadStatus downloadStatusFromInterop$com_google_firebase_ai_logic_firebase_ai = DownloadStatus.INSTANCE.fromInterop$com_google_firebase_ai_logic_firebase_ai((DownloadStatusInterop) obj);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(downloadStatusFromInterop$com_google_firebase_ai_logic_firebase_ai, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }

    public final Object warmUp(Continuation<? super Unit> continuation) {
        Object objWarmup = this.onDeviceGenerativeModel.warmup(continuation);
        return objWarmup == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWarmup : Unit.INSTANCE;
    }

    public final Object getModelName(Continuation<? super String> continuation) {
        return this.onDeviceGenerativeModel.getBaseModelName(continuation);
    }
}
