package com.google.firebase.ai.ondevice.interop;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenerateObjectResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/GenerateObjectResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "instances", "", "<init>", "(Ljava/util/List;)V", "instance", "(Ljava/lang/Object;)V", "getInstances", "()Ljava/util/List;", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GenerateObjectResponse<T> {
    private final List<T> instances;

    /* JADX WARN: Multi-variable type inference failed */
    public GenerateObjectResponse(List<? extends T> instances) {
        Intrinsics.checkNotNullParameter(instances, "instances");
        this.instances = instances;
    }

    public final List<T> getInstances() {
        return this.instances;
    }

    public GenerateObjectResponse(T t) {
        this(CollectionsKt.listOf(t));
    }
}
