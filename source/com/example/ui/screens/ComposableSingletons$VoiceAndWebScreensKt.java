package com.example.ui.screens;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.MicKt;
import androidx.compose.material.icons.outlined.StopKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceAndWebScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$VoiceAndWebScreensKt {
    public static final ComposableSingletons$VoiceAndWebScreensKt INSTANCE = new ComposableSingletons$VoiceAndWebScreensKt();
    private static Function2<Composer, Integer, Unit> lambda$306112397 = ComposableLambdaKt.composableLambdaInstance(306112397, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$VoiceAndWebScreensKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$VoiceAndWebScreensKt.lambda_306112397$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1294409028 = ComposableLambdaKt.composableLambdaInstance(1294409028, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$VoiceAndWebScreensKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$VoiceAndWebScreensKt.lambda_1294409028$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-470631999, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f70lambda$470631999 = ComposableLambdaKt.composableLambdaInstance(-470631999, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$VoiceAndWebScreensKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$VoiceAndWebScreensKt.lambda__470631999$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1938537058, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f69lambda$1938537058 = ComposableLambdaKt.composableLambdaInstance(-1938537058, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$VoiceAndWebScreensKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$VoiceAndWebScreensKt.lambda__1938537058$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1938537058$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8746getLambda$1938537058$app() {
        return f69lambda$1938537058;
    }

    /* JADX INFO: renamed from: getLambda$-470631999$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8747getLambda$470631999$app() {
        return f70lambda$470631999;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1294409028$app() {
        return lambda$1294409028;
    }

    public final Function2<Composer, Integer, Unit> getLambda$306112397$app() {
        return lambda$306112397;
    }

    static final Unit lambda_306112397$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C175@7366L13:VoiceAndWebScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(306112397, i, -1, "com.example.ui.screens.ComposableSingletons$VoiceAndWebScreensKt.lambda$306112397.<anonymous> (VoiceAndWebScreens.kt:175)");
            }
            TextKt.m3156TextNvy7gAk("فارسی", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1294409028$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C180@7561L15:VoiceAndWebScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1294409028, i, -1, "com.example.ui.screens.ComposableSingletons$VoiceAndWebScreensKt.lambda$1294409028.<anonymous> (VoiceAndWebScreens.kt:180)");
            }
            TextKt.m3156TextNvy7gAk("English", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__470631999$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C281@11967L86:VoiceAndWebScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-470631999, i, -1, "com.example.ui.screens.ComposableSingletons$VoiceAndWebScreensKt.lambda$-470631999.<anonymous> (VoiceAndWebScreens.kt:281)");
            }
            IconKt.m2604Iconww6aTOc(MicKt.getMic(Icons.Outlined.INSTANCE), "Talk", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(30.0f)), 0L, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1938537058$lambda$0(RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C290@12353L74:VoiceAndWebScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1938537058, i, -1, "com.example.ui.screens.ComposableSingletons$VoiceAndWebScreensKt.lambda$-1938537058.<anonymous> (VoiceAndWebScreens.kt:290)");
            }
            IconKt.m2604Iconww6aTOc(StopKt.getStop(Icons.Outlined.INSTANCE), "Stop", (Modifier) null, Color.INSTANCE.m5349getWhite0d7_KjU(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
