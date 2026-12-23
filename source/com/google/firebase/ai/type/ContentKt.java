package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Content.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a+\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"content", "Lcom/google/firebase/ai/type/Content;", "role", "", "init", "Lkotlin/Function1;", "Lcom/google/firebase/ai/type/Content$Builder;", "", "Lkotlin/ExtensionFunctionType;", "com.google.firebase-ai-logic-firebase-ai"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ContentKt {
    public static /* synthetic */ Content content$default(String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "user";
        }
        return content(str, function1);
    }

    public static final Content content(String str, Function1<? super Content.Builder, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Content.Builder builder = new Content.Builder();
        builder.role = str;
        init.invoke(builder);
        return builder.build();
    }
}
