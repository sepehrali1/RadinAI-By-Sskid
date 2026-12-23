package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnDeviceConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/google/firebase/ai/OnDeviceModelOption;", "", Values.VECTOR_MAP_VECTORS_KEY, "", "<init>", "(Ljava/lang/String;)V", "toString", "equals", "", "other", "hashCode", "", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class OnDeviceModelOption {
    private final String value;
    public static final OnDeviceModelOption STABLE = new OnDeviceModelOption("stable");
    public static final OnDeviceModelOption PREVIEW = new OnDeviceModelOption("preview");
    public static final OnDeviceModelOption PREVIEW_FAST = new OnDeviceModelOption("preview_fast");

    private OnDeviceModelOption(String str) {
        this.value = str;
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        return (other instanceof OnDeviceModelOption) && Intrinsics.areEqual(this.value, ((OnDeviceModelOption) other).value);
    }

    public int hashCode() {
        return this.value.hashCode();
    }
}
