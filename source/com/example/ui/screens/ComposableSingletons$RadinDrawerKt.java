package com.example.ui.screens;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.SearchKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RadinDrawer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$RadinDrawerKt {
    public static final ComposableSingletons$RadinDrawerKt INSTANCE = new ComposableSingletons$RadinDrawerKt();

    /* JADX INFO: renamed from: lambda$-1330874498, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f57lambda$1330874498 = ComposableLambdaKt.composableLambdaInstance(-1330874498, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$RadinDrawerKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$RadinDrawerKt.lambda__1330874498$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1330874498$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8734getLambda$1330874498$app() {
        return f57lambda$1330874498;
    }

    static final Unit lambda__1330874498$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C166@7424L53:RadinDrawer.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1330874498, i, -1, "com.example.ui.screens.ComposableSingletons$RadinDrawerKt.lambda$-1330874498.<anonymous> (RadinDrawer.kt:166)");
            }
            IconKt.m2604Iconww6aTOc(SearchKt.getSearch(Icons.Rounded.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
