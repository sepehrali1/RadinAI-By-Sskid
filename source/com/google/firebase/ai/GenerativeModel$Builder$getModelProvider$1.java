package com.google.firebase.ai;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: GenerativeModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
final /* synthetic */ class GenerativeModel$Builder$getModelProvider$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    GenerativeModel$Builder$getModelProvider$1(Object obj) {
        super(0, obj, NetworkStatusChecker.class, "isDeviceOnline", "isDeviceOnline()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((NetworkStatusChecker) this.receiver).isDeviceOnline());
    }
}
