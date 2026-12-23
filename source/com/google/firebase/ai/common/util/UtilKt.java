package com.google.firebase.ai.common.util;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0004"}, d2 = {"fullModelName", "", "name", "trimmedModelName", "com.google.firebase-ai-logic-firebase-ai"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class UtilKt {
    public static final String fullModelName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = StringsKt.contains$default((CharSequence) name, (CharSequence) DomExceptionUtils.SEPARATOR, false, 2, (Object) null) ? name : null;
        return str == null ? "models/" + name : str;
    }

    public static final String trimmedModelName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (String) CollectionsKt.last(StringsKt.split$default((CharSequence) name, new String[]{DomExceptionUtils.SEPARATOR}, false, 0, 6, (Object) null));
    }
}
