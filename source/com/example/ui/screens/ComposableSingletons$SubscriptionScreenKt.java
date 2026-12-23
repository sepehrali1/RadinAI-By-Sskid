package com.example.ui.screens;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.AdminPanelSettingsKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubscriptionScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$SubscriptionScreenKt {
    public static final ComposableSingletons$SubscriptionScreenKt INSTANCE = new ComposableSingletons$SubscriptionScreenKt();

    /* JADX INFO: renamed from: lambda$-1490058803, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f65lambda$1490058803 = ComposableLambdaKt.composableLambdaInstance(-1490058803, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$SubscriptionScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$SubscriptionScreenKt.lambda__1490058803$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1490058803$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8742getLambda$1490058803$app() {
        return f65lambda$1490058803;
    }

    static final Unit lambda__1490058803$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C258@13081L65,259@13167L38,260@13226L60:SubscriptionScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1490058803, i, -1, "com.example.ui.screens.ComposableSingletons$SubscriptionScreenKt.lambda$-1490058803.<anonymous> (SubscriptionScreen.kt:258)");
            }
            IconKt.m2604Iconww6aTOc(AdminPanelSettingsKt.getAdminPanelSettings(Icons.Rounded.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk("OPEN RADIN ADMIN PANEL", null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572870, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
