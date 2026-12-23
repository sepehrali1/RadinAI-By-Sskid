package com.example.ui.screens;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.RefreshKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateHubAndStudios.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$CreateHubAndStudiosKt {
    public static final ComposableSingletons$CreateHubAndStudiosKt INSTANCE = new ComposableSingletons$CreateHubAndStudiosKt();

    /* JADX INFO: renamed from: lambda$-770117146, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f52lambda$770117146 = ComposableLambdaKt.composableLambdaInstance(-770117146, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$CreateHubAndStudiosKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$CreateHubAndStudiosKt.lambda__770117146$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-770117146$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8729getLambda$770117146$app() {
        return f52lambda$770117146;
    }

    static final Unit lambda__770117146$lambda$0(RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C456@20777L96:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-770117146, i, -1, "com.example.ui.screens.ComposableSingletons$CreateHubAndStudiosKt.lambda$-770117146.<anonymous> (CreateHubAndStudios.kt:456)");
            }
            IconKt.m2604Iconww6aTOc(RefreshKt.getRefresh(Icons.Outlined.INSTANCE), "Regenerate", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
