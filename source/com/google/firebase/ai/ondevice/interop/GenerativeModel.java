package com.google.firebase.ai.ondevice.interop;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: GenerativeModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ4\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\b\b\u0000\u0010\r*\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000fH¦@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\b\u001a\u00020\tH&J\u000e\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0017\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0019\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001b\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0014H&¨\u0006\u001f"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/GenerativeModel;", "", "isAvailable", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isThinkingModeAvailable", "generateContent", "Lcom/google/firebase/ai/ondevice/interop/GenerateContentResponse;", "request", "Lcom/google/firebase/ai/ondevice/interop/GenerateContentRequest;", "(Lcom/google/firebase/ai/ondevice/interop/GenerateContentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateObject", "Lcom/google/firebase/ai/ondevice/interop/GenerateObjectResponse;", ExifInterface.GPS_DIRECTION_TRUE, "schemaClass", "Lkotlin/reflect/KClass;", "(Lcom/google/firebase/ai/ondevice/interop/GenerateContentRequest;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countTokens", "Lcom/google/firebase/ai/ondevice/interop/CountTokensResponse;", "generateContentStream", "Lkotlinx/coroutines/flow/Flow;", "getBaseModelName", "", "getTokenLimit", "", "warmup", "", "checkStatus", "Lcom/google/firebase/ai/ondevice/interop/OnDeviceModelStatusInterop;", "download", "Lcom/google/firebase/ai/ondevice/interop/DownloadStatusInterop;", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public interface GenerativeModel {
    Object checkStatus(Continuation<? super OnDeviceModelStatusInterop> continuation);

    Object countTokens(GenerateContentRequest generateContentRequest, Continuation<? super CountTokensResponse> continuation);

    Flow<DownloadStatusInterop> download();

    Object generateContent(GenerateContentRequest generateContentRequest, Continuation<? super GenerateContentResponse> continuation);

    Flow<GenerateContentResponse> generateContentStream(GenerateContentRequest request);

    <T> Object generateObject(GenerateContentRequest generateContentRequest, KClass<T> kClass, Continuation<? super GenerateObjectResponse<T>> continuation);

    Object getBaseModelName(Continuation<? super String> continuation);

    Object getTokenLimit(Continuation<? super Integer> continuation);

    Object isAvailable(Continuation<? super Boolean> continuation);

    Object isThinkingModeAvailable(Continuation<? super Boolean> continuation);

    Object warmup(Continuation<? super Unit> continuation);
}
