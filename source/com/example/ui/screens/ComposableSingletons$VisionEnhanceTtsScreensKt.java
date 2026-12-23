package com.example.ui.screens;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.ShareKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisionEnhanceTtsScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$VisionEnhanceTtsScreensKt {
    public static final ComposableSingletons$VisionEnhanceTtsScreensKt INSTANCE = new ComposableSingletons$VisionEnhanceTtsScreensKt();

    /* JADX INFO: renamed from: lambda$-168711532, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f68lambda$168711532 = ComposableLambdaKt.composableLambdaInstance(-168711532, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$VisionEnhanceTtsScreensKt.lambda__168711532$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1589408643, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f67lambda$1589408643 = ComposableLambdaKt.composableLambdaInstance(-1589408643, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$VisionEnhanceTtsScreensKt.lambda__1589408643$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1080868541, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f66lambda$1080868541 = ComposableLambdaKt.composableLambdaInstance(-1080868541, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$VisionEnhanceTtsScreensKt.lambda__1080868541$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1080868541$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8743getLambda$1080868541$app() {
        return f66lambda$1080868541;
    }

    /* JADX INFO: renamed from: getLambda$-1589408643$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8744getLambda$1589408643$app() {
        return f67lambda$1589408643;
    }

    /* JADX INFO: renamed from: getLambda$-168711532$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8745getLambda$168711532$app() {
        return f68lambda$168711532;
    }

    static final Unit lambda__168711532$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C463@20921L21:VisionEnhanceTtsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-168711532, i, -1, "com.example.ui.screens.ComposableSingletons$VisionEnhanceTtsScreensKt.lambda$-168711532.<anonymous> (VisionEnhanceTtsScreens.kt:463)");
            }
            TextKt.m3156TextNvy7gAk("فارسی (fa-IR)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1589408643$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C468@21124L23:VisionEnhanceTtsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1589408643, i, -1, "com.example.ui.screens.ComposableSingletons$VisionEnhanceTtsScreensKt.lambda$-1589408643.<anonymous> (VisionEnhanceTtsScreens.kt:468)");
            }
            TextKt.m3156TextNvy7gAk("English (en-US)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1080868541$lambda$0(RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C538@25003L86:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1080868541, i, -1, "com.example.ui.screens.ComposableSingletons$VisionEnhanceTtsScreensKt.lambda$-1080868541.<anonymous> (VisionEnhanceTtsScreens.kt:538)");
            }
            IconKt.m2604Iconww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
