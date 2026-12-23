package com.example.ui.theme;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Shapes;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0002\b\rH\u0007b\u0002\b\rb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u000e\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"LocalRadinColors", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/example/ui/theme/RadinExtraColors;", "getLocalRadinColors", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalRadinConfig", "Lcom/example/ui/theme/RadinThemeConfig;", "getLocalRadinConfig", "RadinBotTheme", "", "config", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/example/ui/theme/RadinThemeConfig;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ThemeKt {
    private static final ProvidableCompositionLocal<RadinExtraColors> LocalRadinColors = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.example.ui.theme.ThemeKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ThemeKt.LocalRadinColors$lambda$0();
        }
    });
    private static final ProvidableCompositionLocal<RadinThemeConfig> LocalRadinConfig = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.example.ui.theme.ThemeKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ThemeKt.LocalRadinConfig$lambda$0();
        }
    });

    static final Unit RadinBotTheme$lambda$1(RadinThemeConfig radinThemeConfig, Function2 function2, int i, int i2, Composer composer, int i3) {
        RadinBotTheme(radinThemeConfig, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final RadinExtraColors LocalRadinColors$lambda$0() {
        return new RadinExtraColors(0L, 0L, 0L, 0L, 0L, false, 0.0f, 0, 255, null);
    }

    public static final ProvidableCompositionLocal<RadinExtraColors> getLocalRadinColors() {
        return LocalRadinColors;
    }

    static final RadinThemeConfig LocalRadinConfig$lambda$0() {
        return new RadinThemeConfig(null, null, null, 0.0f, null, null, 0.0f, false, 255, null);
    }

    public static final ProvidableCompositionLocal<RadinThemeConfig> getLocalRadinConfig() {
        return LocalRadinConfig;
    }

    public static final void RadinBotTheme(RadinThemeConfig radinThemeConfig, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        final RadinThemeConfig radinThemeConfig2;
        int i3;
        boolean z;
        final ColorScheme colorSchemeM2358lightColorScheme_VG5OTI$default;
        int i4;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(601639613);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RadinBotTheme)N(config,content)46@1731L21,142@5475L223,138@5299L399:Theme.kt#75kw8w");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                radinThemeConfig2 = radinThemeConfig;
                if (composerStartRestartGroup.changed(radinThemeConfig2)) {
                    i4 = 4;
                }
                i3 = i4 | i;
            } else {
                radinThemeConfig2 = radinThemeConfig;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            radinThemeConfig2 = radinThemeConfig;
            i3 = i;
        }
        int i5 = 16;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                i3 &= -15;
                radinThemeConfig2 = new RadinThemeConfig(null, null, null, 0.0f, null, null, 0.0f, false, 255, null);
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(601639613, i3, -1, "com.example.ui.theme.RadinBotTheme (Theme.kt:45)");
            }
            boolean zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0);
            String themeMode = radinThemeConfig2.getThemeMode();
            if (Intrinsics.areEqual(themeMode, "light")) {
                z = false;
            } else {
                z = Intrinsics.areEqual(themeMode, "dark") ? true : zIsSystemInDarkTheme;
            }
            RadinAccent radinAccentFromId = RadinAccent.INSTANCE.fromId(radinThemeConfig2.getAccentId());
            long primaryDark = z ? radinAccentFromId.getPrimaryDark() : radinAccentFromId.getPrimaryLight();
            long secondaryDark = z ? radinAccentFromId.getSecondaryDark() : radinAccentFromId.getSecondaryLight();
            if (z) {
                long voidBlack = (radinAccentFromId == RadinAccent.NEON_BLUE || radinAccentFromId == RadinAccent.EMERALD) ? ColorKt.getVoidBlack() : Color.INSTANCE.m5349getWhite0d7_KjU();
                colorSchemeM2358lightColorScheme_VG5OTI$default = ColorSchemeKt.m2352darkColorScheme_VG5OTI$default(primaryDark, voidBlack, Color.m5311copywmQWz5c$default(primaryDark, 0.16f, 0.0f, 0.0f, 0.0f, 14, null), primaryDark, 0L, secondaryDark, Color.INSTANCE.m5349getWhite0d7_KjU(), ColorKt.getDarkSurface2(), ColorKt.getDarkOnSurface(), ColorKt.getElectricBlue(), 0L, 0L, 0L, ColorKt.getObsidianBlack(), ColorKt.getDarkOnSurface(), ColorKt.getObsidianBlack(), ColorKt.getDarkOnSurface(), ColorKt.getDarkSurface1(), ColorKt.getDarkOnSurfaceMuted(), 0L, 0L, 0L, ColorKt.getErrorRed(), Color.INSTANCE.m5349getWhite0d7_KjU(), 0L, 0L, ColorKt.getDarkBorder(), Color.m5311copywmQWz5c$default(ColorKt.getDarkBorder(), 0.55f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, ColorKt.getDarkSurface2(), ColorKt.getDarkSurface3(), androidx.compose.ui.graphics.ColorKt.Color(4280233554L), ColorKt.getDarkSurface1(), ColorKt.getVoidBlack(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 859315216, 65528, null);
            } else {
                colorSchemeM2358lightColorScheme_VG5OTI$default = ColorSchemeKt.m2358lightColorScheme_VG5OTI$default(primaryDark, Color.INSTANCE.m5349getWhite0d7_KjU(), Color.m5311copywmQWz5c$default(primaryDark, 0.12f, 0.0f, 0.0f, 0.0f, 14, null), primaryDark, 0L, secondaryDark, Color.INSTANCE.m5349getWhite0d7_KjU(), ColorKt.getLightSurface2(), ColorKt.getLightOnSurface(), ColorKt.getNeonBlue(), 0L, 0L, 0L, ColorKt.getLightBackground(), ColorKt.getLightOnSurface(), ColorKt.getLightBackground(), ColorKt.getLightOnSurface(), ColorKt.getLightSurface1(), ColorKt.getLightOnSurfaceMuted(), 0L, 0L, 0L, ColorKt.getErrorRed(), Color.INSTANCE.m5349getWhite0d7_KjU(), 0L, 0L, ColorKt.getLightBorder(), Color.m5311copywmQWz5c$default(ColorKt.getLightBorder(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, ColorKt.getLightSurface2(), ColorKt.getLightSurface3(), androidx.compose.ui.graphics.ColorKt.Color(4292469232L), ColorKt.getLightSurface1(), ColorKt.getLightBackground(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 859315216, 65528, null);
            }
            String buttonStyle = radinThemeConfig2.getButtonStyle();
            if (Intrinsics.areEqual(buttonStyle, "sharp")) {
                i5 = 8;
            } else if (!Intrinsics.areEqual(buttonStyle, "rounded")) {
                i5 = 28;
            }
            final Shapes shapes = new Shapes(null, RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(8.0f)), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f)), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(24.0f)), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(i5)), 1, null);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalLayoutDirection().provides(Intrinsics.areEqual(radinThemeConfig2.getLanguage(), "fa") ? LayoutDirection.Rtl : LayoutDirection.Ltr), LocalRadinColors.provides(new RadinExtraColors(primaryDark, secondaryDark, z ? ColorKt.getDarkBorder() : ColorKt.getLightBorder(), z ? ColorKt.getDarkSurface1() : ColorKt.getLightSurface1(), z ? ColorKt.getDarkSurface2() : ColorKt.getLightSurface2(), z, RangesKt.coerceIn(radinThemeConfig2.getPanelAlpha(), 0.65f, 1.0f), i5, null)), LocalRadinConfig.provides(radinThemeConfig2)}, ComposableLambdaKt.rememberComposableLambda(1005563389, true, new Function2() { // from class: com.example.ui.theme.ThemeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.RadinBotTheme$lambda$0(radinThemeConfig2, colorSchemeM2358lightColorScheme_VG5OTI$default, shapes, content, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.theme.ThemeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.RadinBotTheme$lambda$1(radinThemeConfig2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RadinBotTheme$lambda$0(RadinThemeConfig radinThemeConfig, ColorScheme colorScheme, Shapes shapes, Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C143@5485L207:Theme.kt#75kw8w");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1005563389, i, -1, "com.example.ui.theme.RadinBotTheme.<anonymous> (Theme.kt:143)");
            }
            MaterialThemeKt.MaterialTheme(colorScheme, shapes, TypeKt.buildRadinTypography(radinThemeConfig.getFontScale(), radinThemeConfig.getFontChoice()), function2, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
