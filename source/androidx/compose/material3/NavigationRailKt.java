package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material3.internal.MappedInteractionSource;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.material3.tokens.NavigationRailBaselineItemTokens;
import androidx.compose.material3.tokens.NavigationRailCollapsedTokens;
import androidx.compose.material3.tokens.NavigationRailVerticalItemTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.util.ListUtilsKt;
import androidx.profileinstaller.ProfileVerifier;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aw\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0081\u0001\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\n2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00132\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015¢\u0006\u0002\b\n2\b\b\u0002\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0002\u0010\u001e\u001a\u007f\u0010\u001f\u001a\u00020\u00012\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\n2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\n2\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\n2\u0013\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015¢\u0006\u0002\b\n2\u0006\u0010\u0019\u001a\u00020\u00132\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00152\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0015H\u0003¢\u0006\u0002\u0010%\u001a5\u0010&\u001a\u00020'*\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100\u001aM\u00101\u001a\u00020'*\u00020(2\u0006\u00102\u001a\u00020*2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u00103\u001a\u00020#H\u0002¢\u0006\u0004\b4\u00105\"\u000e\u00106\u001a\u000207X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00108\u001a\u000207X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u000207X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010:\u001a\u000207X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010;\u001a\u00020<X\u0080\u0004¢\u0006\n\n\u0002\u0010?\u001a\u0004\b=\u0010>\"\u0010\u0010@\u001a\u00020<X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?\"\u0016\u0010A\u001a\u00020<X\u0080\u0004¢\u0006\n\n\u0002\u0010?\u001a\u0004\bB\u0010>\"\u0016\u0010C\u001a\u00020<X\u0080\u0004¢\u0006\n\n\u0002\u0010?\u001a\u0004\bD\u0010>\"\u0016\u0010E\u001a\u00020<X\u0080\u0004¢\u0006\n\n\u0002\u0010?\u001a\u0004\bF\u0010>\"\u0010\u0010G\u001a\u00020<X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?\"\u0010\u0010H\u001a\u00020<X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?\"\u0010\u0010I\u001a\u00020<X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?\"\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020L0KX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010N¨\u0006O²\u0006\n\u0010P\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010Q\u001a\u00020\u0005X\u008a\u0084\u0002"}, d2 = {"NavigationRail", "", "modifier", "Landroidx/compose/ui/Modifier;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "header", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "content", "NavigationRail-qi6gXK8", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "NavigationRailItem", "selected", "", "onClick", "Lkotlin/Function0;", NavigationRailKt.IconLayoutIdTag, "enabled", NavigationRailKt.LabelLayoutIdTag, "alwaysShowLabel", "colors", "Landroidx/compose/material3/NavigationRailItemColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/NavigationRailItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "NavigationRailItemLayout", NavigationRailKt.IndicatorRippleLayoutIdTag, NavigationRailKt.IndicatorLayoutIdTag, "alphaAnimationProgress", "", "sizeAnimationProgress", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "placeIcon", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "iconPlaceable", "Landroidx/compose/ui/layout/Placeable;", "indicatorRipplePlaceable", "indicatorPlaceable", "constraints", "Landroidx/compose/ui/unit/Constraints;", "placeIcon-X9ElhV4", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "placeLabelAndIcon", "labelPlaceable", "animationProgress", "placeLabelAndIcon-zUg2_y0", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JZF)Landroidx/compose/ui/layout/MeasureResult;", "IndicatorRippleLayoutIdTag", "", "IndicatorLayoutIdTag", "IconLayoutIdTag", "LabelLayoutIdTag", "NavigationRailVerticalPadding", "Landroidx/compose/ui/unit/Dp;", "getNavigationRailVerticalPadding", "()F", "F", "NavigationRailHeaderPadding", "NavigationRailItemWidth", "getNavigationRailItemWidth", "NavigationRailItemHeight", "getNavigationRailItemHeight", "NavigationRailItemVerticalPadding", "getNavigationRailItemVerticalPadding", "IndicatorHorizontalPadding", "IndicatorVerticalPaddingWithLabel", "IndicatorVerticalPaddingNoLabel", "LocalNavigationRailOverride", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material3/NavigationRailOverride;", "getLocalNavigationRailOverride", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "material3", "iconColor", "textColor"}, k = 2, mv = {2, 0, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class NavigationRailKt {
    private static final String IconLayoutIdTag = "icon";
    private static final String IndicatorLayoutIdTag = "indicator";
    private static final String IndicatorRippleLayoutIdTag = "indicatorRipple";
    private static final String LabelLayoutIdTag = "label";
    private static final float NavigationRailVerticalPadding = Dp.m8124constructorimpl(4.0f);
    private static final float NavigationRailHeaderPadding = Dp.m8124constructorimpl(8.0f);
    private static final float NavigationRailItemWidth = NavigationRailCollapsedTokens.INSTANCE.m4006getNarrowContainerWidthD9Ej5fM();
    private static final float NavigationRailItemHeight = NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM();
    private static final float NavigationRailItemVerticalPadding = Dp.m8124constructorimpl(4.0f);
    private static final float IndicatorHorizontalPadding = Dp.m8124constructorimpl(Dp.m8124constructorimpl(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM() - NavigationRailBaselineItemTokens.INSTANCE.m4002getIconSizeD9Ej5fM()) / 2.0f);
    private static final float IndicatorVerticalPaddingWithLabel = Dp.m8124constructorimpl(Dp.m8124constructorimpl(NavigationRailVerticalItemTokens.INSTANCE.m4018getActiveIndicatorHeightD9Ej5fM() - NavigationRailBaselineItemTokens.INSTANCE.m4002getIconSizeD9Ej5fM()) / 2.0f);
    private static final float IndicatorVerticalPaddingNoLabel = Dp.m8124constructorimpl(Dp.m8124constructorimpl(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM() - NavigationRailBaselineItemTokens.INSTANCE.m4002getIconSizeD9Ej5fM()) / 2.0f);
    private static final ProvidableCompositionLocal<NavigationRailOverride> LocalNavigationRailOverride = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DefaultNavigationRailOverride.INSTANCE;
        }
    }, 1, null);

    static final Unit NavigationRailItem$lambda$11(boolean z, Function0 function0, Function2 function2, Modifier modifier, boolean z2, Function2 function3, boolean z3, NavigationRailItemColors navigationRailItemColors, MutableInteractionSource mutableInteractionSource, int i, int i2, Composer composer, int i3) {
        NavigationRailItem(z, function0, function2, modifier, z2, function3, z3, navigationRailItemColors, mutableInteractionSource, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit NavigationRailItemLayout$lambda$18(Function2 function2, Function2 function3, Function2 function4, Function2 function5, boolean z, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        NavigationRailItemLayout(function2, function3, function4, function5, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NavigationRail_qi6gXK8$lambda$1(Modifier modifier, long j, long j2, Function3 function3, WindowInsets windowInsets, Function3 function4, int i, int i2, Composer composer, int i3) {
        m2782NavigationRailqi6gXK8(modifier, j, j2, function3, windowInsets, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0130  */
    /* JADX WARN: Code duplicated, block: B:105:0x0141  */
    /* JADX WARN: Code duplicated, block: B:108:0x014c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0179  */
    /* JADX WARN: Code duplicated, block: B:113:0x0185  */
    /* JADX WARN: Code duplicated, block: B:116:0x0193  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:91:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0106  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x011d  */
    /* JADX INFO: renamed from: NavigationRail-qi6gXK8, reason: not valid java name */
    public static final void m2782NavigationRailqi6gXK8(Modifier modifier, long j, long j2, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, WindowInsets windowInsets, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        long containerColor;
        long jM2346contentColorForek8zF_U;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function5;
        WindowInsets windowInsets2;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function6;
        int i4;
        boolean z;
        Modifier modifier3;
        final long j3;
        final long j4;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function7;
        final WindowInsets windowInsets3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        WindowInsets windowInsets4;
        long j5;
        long j6;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function8;
        Composer composerStartRestartGroup = composer.startRestartGroup(331386280);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavigationRail)N(modifier,containerColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,header,windowInsets,content)127@5999L7,*136@6318L16:NavigationRail.kt#uh7d8r");
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                containerColor = j;
                int i6 = composerStartRestartGroup.changed(containerColor) ? 32 : 16;
                i3 |= i6;
            } else {
                containerColor = j;
            }
            i3 |= i6;
        } else {
            containerColor = j;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                jM2346contentColorForek8zF_U = j2;
                int i7 = composerStartRestartGroup.changed(jM2346contentColorForek8zF_U) ? 256 : 128;
                i3 |= i7;
            } else {
                jM2346contentColorForek8zF_U = j2;
            }
            i3 |= i7;
        } else {
            jM2346contentColorForek8zF_U = j2;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                function5 = function3;
                i3 |= composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    windowInsets2 = windowInsets;
                    int i9 = composerStartRestartGroup.changed(windowInsets2) ? 16384 : 8192;
                    i3 |= i9;
                } else {
                    windowInsets2 = windowInsets;
                }
                i3 |= i9;
            } else {
                windowInsets2 = windowInsets;
            }
            if ((i2 & 32) != 0) {
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    function6 = function4;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i4 = 131072;
                    } else {
                        i4 = 65536;
                    }
                    i3 |= i4;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "121@5706L14,122@5748L31,124@5895L12");
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i5 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 2) != 0) {
                            containerColor = NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -113;
                        }
                        if ((i2 & 4) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                            i3 &= -897;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            modifier3 = companion;
                            windowInsets4 = NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                            j5 = containerColor;
                            j6 = jM2346contentColorForek8zF_U;
                            function8 = function5;
                        } else {
                            modifier3 = companion;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(331386280, i3, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:126)");
                        }
                        ProvidableCompositionLocal<NavigationRailOverride> providableCompositionLocal = LocalNavigationRailOverride;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(providableCompositionLocal);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ((NavigationRailOverride) objConsume).NavigationRail(new NavigationRailOverrideScope(modifier3, j5, j6, function8, windowInsets4, function6, null), composerStartRestartGroup, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j3 = j5;
                        j4 = j6;
                        function7 = function8;
                        windowInsets3 = windowInsets4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                        }
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        modifier3 = modifier2;
                    }
                    j5 = containerColor;
                    j6 = jM2346contentColorForek8zF_U;
                    function8 = function5;
                    windowInsets4 = windowInsets2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(331386280, i3, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:126)");
                    }
                    ProvidableCompositionLocal<NavigationRailOverride> providableCompositionLocal2 = LocalNavigationRailOverride;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(providableCompositionLocal2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ((NavigationRailOverride) objConsume2).NavigationRail(new NavigationRailOverrideScope(modifier3, j5, j6, function8, windowInsets4, function6, null), composerStartRestartGroup, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j3 = j5;
                    j4 = j6;
                    function7 = function8;
                    windowInsets3 = windowInsets4;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    j3 = containerColor;
                    j4 = jM2346contentColorForek8zF_U;
                    function7 = function5;
                    windowInsets3 = windowInsets2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRail_qi6gXK8$lambda$1(modifier4, j3, j4, function7, windowInsets3, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function6 = function4;
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "121@5706L14,122@5748L31,124@5895L12");
                if ((i & 1) != 0) {
                    if (i5 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        containerColor = NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                        i3 &= -897;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        modifier3 = companion;
                        windowInsets4 = NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                        j5 = containerColor;
                        j6 = jM2346contentColorForek8zF_U;
                        function8 = function5;
                    } else {
                        modifier3 = companion;
                        j5 = containerColor;
                        j6 = jM2346contentColorForek8zF_U;
                        function8 = function5;
                        windowInsets4 = windowInsets2;
                    }
                } else {
                    if (i5 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        containerColor = NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                        i3 &= -897;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        modifier3 = companion;
                        windowInsets4 = NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                        j5 = containerColor;
                        j6 = jM2346contentColorForek8zF_U;
                        function8 = function5;
                    } else {
                        modifier3 = companion;
                        j5 = containerColor;
                        j6 = jM2346contentColorForek8zF_U;
                        function8 = function5;
                        windowInsets4 = windowInsets2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(331386280, i3, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:126)");
                }
                ProvidableCompositionLocal<NavigationRailOverride> providableCompositionLocal3 = LocalNavigationRailOverride;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(providableCompositionLocal3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ((NavigationRailOverride) objConsume3).NavigationRail(new NavigationRailOverrideScope(modifier3, j5, j6, function8, windowInsets4, function6, null), composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = j5;
                j4 = j6;
                function7 = function8;
                windowInsets3 = windowInsets4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                j3 = containerColor;
                j4 = jM2346contentColorForek8zF_U;
                function7 = function5;
                windowInsets3 = windowInsets2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier5 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationRailKt.NavigationRail_qi6gXK8$lambda$1(modifier5, j3, j4, function7, windowInsets3, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function5 = function3;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                windowInsets2 = windowInsets;
                if (composerStartRestartGroup.changed(windowInsets2)) {
                }
                i3 |= i9;
            } else {
                windowInsets2 = windowInsets;
            }
            i3 |= i9;
        } else {
            windowInsets2 = windowInsets;
        }
        if ((i2 & 32) != 0) {
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                function6 = function4;
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i3 |= i4;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "121@5706L14,122@5748L31,124@5895L12");
                if ((i & 1) != 0) {
                    if (i5 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        containerColor = NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                        i3 &= -897;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        modifier3 = companion;
                        windowInsets4 = NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                        j5 = containerColor;
                        j6 = jM2346contentColorForek8zF_U;
                        function8 = function5;
                    } else {
                        modifier3 = companion;
                        j5 = containerColor;
                        j6 = jM2346contentColorForek8zF_U;
                        function8 = function5;
                        windowInsets4 = windowInsets2;
                    }
                } else {
                    if (i5 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        containerColor = NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                        i3 &= -897;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        modifier3 = companion;
                        windowInsets4 = NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                        j5 = containerColor;
                        j6 = jM2346contentColorForek8zF_U;
                        function8 = function5;
                    } else {
                        modifier3 = companion;
                        j5 = containerColor;
                        j6 = jM2346contentColorForek8zF_U;
                        function8 = function5;
                        windowInsets4 = windowInsets2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(331386280, i3, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:126)");
                }
                ProvidableCompositionLocal<NavigationRailOverride> providableCompositionLocal4 = LocalNavigationRailOverride;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(providableCompositionLocal4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ((NavigationRailOverride) objConsume4).NavigationRail(new NavigationRailOverrideScope(modifier3, j5, j6, function8, windowInsets4, function6, null), composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = j5;
                j4 = j6;
                function7 = function8;
                windowInsets3 = windowInsets4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                j3 = containerColor;
                j4 = jM2346contentColorForek8zF_U;
                function7 = function5;
                windowInsets3 = windowInsets2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier6 = modifier3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationRailKt.NavigationRail_qi6gXK8$lambda$1(modifier6, j3, j4, function7, windowInsets3, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        function6 = function4;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "121@5706L14,122@5748L31,124@5895L12");
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    containerColor = NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                    i3 &= -897;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    modifier3 = companion;
                    windowInsets4 = NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                    j5 = containerColor;
                    j6 = jM2346contentColorForek8zF_U;
                    function8 = function5;
                } else {
                    modifier3 = companion;
                    j5 = containerColor;
                    j6 = jM2346contentColorForek8zF_U;
                    function8 = function5;
                    windowInsets4 = windowInsets2;
                }
            } else {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    containerColor = NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                    i3 &= -897;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    modifier3 = companion;
                    windowInsets4 = NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                    j5 = containerColor;
                    j6 = jM2346contentColorForek8zF_U;
                    function8 = function5;
                } else {
                    modifier3 = companion;
                    j5 = containerColor;
                    j6 = jM2346contentColorForek8zF_U;
                    function8 = function5;
                    windowInsets4 = windowInsets2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(331386280, i3, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:126)");
            }
            ProvidableCompositionLocal<NavigationRailOverride> providableCompositionLocal5 = LocalNavigationRailOverride;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume5 = composerStartRestartGroup.consume(providableCompositionLocal5);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ((NavigationRailOverride) objConsume5).NavigationRail(new NavigationRailOverrideScope(modifier3, j5, j6, function8, windowInsets4, function6, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            j3 = j5;
            j4 = j6;
            function7 = function8;
            windowInsets3 = windowInsets4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            j3 = containerColor;
            j4 = jM2346contentColorForek8zF_U;
            function7 = function5;
            windowInsets3 = windowInsets2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier7 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NavigationRailKt.NavigationRail_qi6gXK8$lambda$1(modifier7, j3, j4, function7, windowInsets3, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0124  */
    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:105:0x012f  */
    /* JADX WARN: Code duplicated, block: B:107:0x013f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x015a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0161  */
    /* JADX WARN: Code duplicated, block: B:121:0x0164  */
    /* JADX WARN: Code duplicated, block: B:123:0x0167  */
    /* JADX WARN: Code duplicated, block: B:126:0x016c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0174  */
    /* JADX WARN: Code duplicated, block: B:129:0x0178  */
    /* JADX WARN: Code duplicated, block: B:130:0x017e  */
    /* JADX WARN: Code duplicated, block: B:133:0x018b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0198  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:144:0x0202  */
    /* JADX WARN: Code duplicated, block: B:147:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:150:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:154:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:159:0x0314  */
    /* JADX WARN: Code duplicated, block: B:160:0x0318  */
    /* JADX WARN: Code duplicated, block: B:163:0x033c  */
    /* JADX WARN: Code duplicated, block: B:164:0x033f  */
    /* JADX WARN: Code duplicated, block: B:167:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:169:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:172:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:173:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:176:0x042d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0435  */
    /* JADX WARN: Code duplicated, block: B:181:0x0452  */
    /* JADX WARN: Code duplicated, block: B:183:0x045a  */
    /* JADX WARN: Code duplicated, block: B:186:0x0499  */
    /* JADX WARN: Code duplicated, block: B:188:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:191:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0100  */
    /* JADX WARN: Code duplicated, block: B:93:0x0104  */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
    public static final void NavigationRailItem(final boolean z, final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, boolean z2, Function2<? super Composer, ? super Integer, Unit> function3, boolean z3, NavigationRailItemColors navigationRailItemColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        Function2<? super Composer, ? super Integer, Unit> function4;
        final Modifier modifier2;
        int i4;
        boolean z4;
        int i5;
        int i6;
        Function2<? super Composer, ? super Integer, Unit> function5;
        int i7;
        int i8;
        boolean z5;
        char c;
        int i9;
        int i10;
        int i11;
        boolean z6;
        final MutableInteractionSource mutableInteractionSource2;
        final boolean z7;
        Composer composer2;
        final boolean z8;
        final Function2<? super Composer, ? super Integer, Unit> function6;
        final NavigationRailItemColors navigationRailItemColors2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        NavigationRailItemColors navigationRailItemColorsColors;
        NavigationRailItemColors navigationRailItemColors3;
        boolean z9;
        boolean z10;
        Function2<? super Composer, ? super Integer, Unit> function7;
        int i12;
        MutableInteractionSource mutableInteractionSource3;
        final FiniteAnimationSpec finiteAnimationSpecValue;
        NavigationRailItemColors navigationRailItemColors4;
        Function2<? super Composer, ? super Integer, Unit> function8;
        ?? r7;
        ComposableLambda composableLambda;
        MutableInteractionSource mutableInteractionSource4;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM4432constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        float f;
        final State<Float> stateAnimateFloatAsState;
        float f2;
        final State<Float> stateAnimateFloatAsState2;
        long jM5059constructorimpl;
        boolean zChanged;
        Object objRememberedValue;
        final Shape value;
        boolean zChanged2;
        Object objRememberedValue2;
        boolean zChanged3;
        Object objRememberedValue3;
        Object objRememberedValue4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1620317701);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavigationRailItem)N(selected,onClick,icon,modifier,enabled,label,alwaysShowLabel,colors,interactionSource)213@9696L14,215@9752L618,245@11016L3249:NavigationRail.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
            function4 = function2;
        } else {
            function4 = function2;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
            }
        }
        int i13 = i2 & 8;
        if (i13 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        function5 = function3;
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        z5 = z3;
                        if ((i & 1572864) == 0) {
                            c = ' ';
                            if (composerStartRestartGroup.changed(z5)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                            i3 |= i9;
                        }
                        if ((i & 12582912) != 0) {
                            i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                        }
                        i10 = i2 & 256;
                        if (i10 != 0) {
                            if ((i & 100663296) == 0) {
                                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                    i11 = 67108864;
                                } else {
                                    i11 = GroupFlagsKt.HasAuxSlotFlag;
                                }
                                i3 |= i11;
                            }
                            if ((i3 & 38347923) != 38347922) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                                composerStartRestartGroup.startDefaults();
                                ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i13 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i4 != 0) {
                                        z4 = true;
                                    }
                                    if (i6 != 0) {
                                        function5 = null;
                                    }
                                    if (i8 != 0) {
                                        z5 = true;
                                    }
                                    if ((i2 & 128) != 0) {
                                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                        i3 &= -29360129;
                                    } else {
                                        navigationRailItemColorsColors = navigationRailItemColors;
                                    }
                                    if (i10 != 0) {
                                        navigationRailItemColors3 = navigationRailItemColorsColors;
                                        z9 = z4;
                                        z10 = z5;
                                        function7 = function5;
                                        mutableInteractionSource = null;
                                    } else {
                                        navigationRailItemColors3 = navigationRailItemColorsColors;
                                    }
                                    i12 = i3;
                                    Modifier modifier3 = modifier2;
                                    composerStartRestartGroup.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                                    }
                                    if (mutableInteractionSource == null) {
                                        composerStartRestartGroup.startReplaceGroup(253288608);
                                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                        }
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        composerStartRestartGroup.endReplaceGroup();
                                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1947832599);
                                        composerStartRestartGroup.endReplaceGroup();
                                        mutableInteractionSource3 = mutableInteractionSource;
                                    }
                                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                                    boolean z11 = z10;
                                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                                    if (function7 == null) {
                                        composerStartRestartGroup.startReplaceGroup(254215848);
                                        composerStartRestartGroup.endReplaceGroup();
                                        navigationRailItemColors4 = navigationRailItemColors3;
                                        function8 = function7;
                                        r7 = 1;
                                        composableLambda = null;
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(254215849);
                                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                                        final NavigationRailItemColors navigationRailItemColors5 = navigationRailItemColors3;
                                        final boolean z12 = z9;
                                        final Function2<? super Composer, ? super Integer, Unit> function9 = function7;
                                        navigationRailItemColors4 = navigationRailItemColors5;
                                        function8 = function9;
                                        r7 = 1;
                                        ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                invoke(composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer3, int i14) {
                                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                                    composer3.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                                }
                                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors5.m2779textColorWaAFU9c$material3(z, z12), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function9, composer3, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }

                                            private static final long invoke$lambda$0(State<Color> state) {
                                                return state.getValue().m5322unboximpl();
                                            }
                                        }, composerStartRestartGroup, 54);
                                        composerStartRestartGroup.endReplaceGroup();
                                        composableLambda = composableLambdaRememberComposableLambda2;
                                    }
                                    boolean z13 = z9;
                                    mutableInteractionSource4 = mutableInteractionSource3;
                                    Modifier modifierM1099defaultMinSizeVpY3zN4$default = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier3, z, mutableInteractionSource4, null, z13, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                                    float f3 = NavigationRailItemWidth;
                                    Modifier modifierM1121widthInVpY3zN4$default = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default, f3, 0.0f, 2, null);
                                    Alignment center = Alignment.INSTANCE.getCenter();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, r7);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default);
                                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composerStartRestartGroup.startReusableNode();
                                    if (composerStartRestartGroup.getInserting()) {
                                        composerStartRestartGroup.createNode(constructor);
                                    } else {
                                        composerStartRestartGroup.useNode();
                                    }
                                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!composerM4432constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4432constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                                    if (z) {
                                        f = 1.0f;
                                    } else {
                                        f = 0.0f;
                                    }
                                    NavigationRailItemColors navigationRailItemColors6 = navigationRailItemColors4;
                                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                                    if (z) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                    Object objConsume = composerStartRestartGroup.consume(localDensity);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    Density density = (Density) objConsume;
                                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density.mo425roundToPx0680j_4(f3) - density.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                                    Unit unit = Unit.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    final MappedInteractionSource mappedInteractionSource = (MappedInteractionSource) objRememberedValue;
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    if (function8 != null) {
                                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                    ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i14) {
                                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                            }
                                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors6, value), composerStartRestartGroup, 54);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    }
                                    Function0 function10 = (Function0) objRememberedValue2;
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    NavigationRailItemLayout(composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda4, composableLambdaRememberComposableLambda, composableLambda, z11, function10, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    composerStartRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    navigationRailItemColors2 = navigationRailItemColors6;
                                    composer2 = composerStartRestartGroup;
                                    z8 = z11;
                                    z7 = z13;
                                    mutableInteractionSource2 = mutableInteractionSource;
                                    modifier2 = modifier3;
                                    function6 = function8;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i2 & 128) != 0) {
                                        i3 &= -29360129;
                                    }
                                    navigationRailItemColors3 = navigationRailItemColors;
                                }
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                i12 = i3;
                                Modifier modifier4 = modifier2;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                                }
                                if (mutableInteractionSource == null) {
                                    composerStartRestartGroup.startReplaceGroup(253288608);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    composerStartRestartGroup.endReplaceGroup();
                                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1947832599);
                                    composerStartRestartGroup.endReplaceGroup();
                                    mutableInteractionSource3 = mutableInteractionSource;
                                }
                                finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                                boolean z14 = z10;
                                ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                                if (function7 == null) {
                                    composerStartRestartGroup.startReplaceGroup(254215848);
                                    composerStartRestartGroup.endReplaceGroup();
                                    navigationRailItemColors4 = navigationRailItemColors3;
                                    function8 = function7;
                                    r7 = 1;
                                    composableLambda = null;
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(254215849);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                                    final NavigationRailItemColors navigationRailItemColors7 = navigationRailItemColors3;
                                    final boolean z15 = z9;
                                    final Function2<? super Composer, ? super Integer, Unit> function11 = function7;
                                    navigationRailItemColors4 = navigationRailItemColors7;
                                    function8 = function11;
                                    r7 = 1;
                                    ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i14) {
                                            ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                            }
                                            ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors7.m2779textColorWaAFU9c$material3(z, z15), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11, composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }

                                        private static final long invoke$lambda$0(State<Color> state) {
                                            return state.getValue().m5322unboximpl();
                                        }
                                    }, composerStartRestartGroup, 54);
                                    composerStartRestartGroup.endReplaceGroup();
                                    composableLambda = composableLambdaRememberComposableLambda6;
                                }
                                boolean z16 = z9;
                                mutableInteractionSource4 = mutableInteractionSource3;
                                Modifier modifierM1099defaultMinSizeVpY3zN4$default2 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier4, z, mutableInteractionSource4, null, z16, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                                float f4 = NavigationRailItemWidth;
                                Modifier modifierM1121widthInVpY3zN4$default2 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default2, f4, 0.0f, 2, null);
                                Alignment center2 = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, r7);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default2);
                                constructor = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(constructor);
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                                Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!composerM4432constructorimpl.getInserting()) {
                                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                } else {
                                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                                if (z) {
                                    f = 1.0f;
                                } else {
                                    f = 0.0f;
                                }
                                NavigationRailItemColors navigationRailItemColors8 = navigationRailItemColors4;
                                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                                if (z) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                                ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                Density density2 = (Density) objConsume2;
                                jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density2.mo425roundToPx0680j_4(f4) - density2.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                                Unit unit2 = Unit.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                final MappedInteractionSource mappedInteractionSource2 = (MappedInteractionSource) objRememberedValue;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                if (function8 != null) {
                                    composerStartRestartGroup.startReplaceGroup(-1825624334);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                                    value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(-1825528978);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                                    value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                                ComposableLambda composableLambdaRememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i14) {
                                        ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                        }
                                        BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource2, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                ComposableLambda composableLambdaRememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors8, value), composerStartRestartGroup, 54);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                Function0 function12 = (Function0) objRememberedValue2;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                                zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3) {
                                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                } else {
                                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                NavigationRailItemLayout(composableLambdaRememberComposableLambda7, composableLambdaRememberComposableLambda8, composableLambdaRememberComposableLambda5, composableLambda, z14, function12, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                navigationRailItemColors2 = navigationRailItemColors8;
                                composer2 = composerStartRestartGroup;
                                z8 = z14;
                                z7 = z16;
                                mutableInteractionSource2 = mutableInteractionSource;
                                modifier2 = modifier4;
                                function6 = function8;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                mutableInteractionSource2 = mutableInteractionSource;
                                z7 = z4;
                                composer2 = composerStartRestartGroup;
                                z8 = z5;
                                function6 = function5;
                                navigationRailItemColors2 = navigationRailItemColors;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i3 |= 100663296;
                        if ((i3 & 38347923) != 38347922) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                            if ((i & 1) != 0) {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    navigationRailItemColorsColors = navigationRailItemColors;
                                }
                                if (i10 != 0) {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                    mutableInteractionSource = null;
                                } else {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                }
                            } else {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    navigationRailItemColorsColors = navigationRailItemColors;
                                }
                                if (i10 != 0) {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                    mutableInteractionSource = null;
                                } else {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                }
                            }
                            i12 = i3;
                            Modifier modifier5 = modifier2;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                            }
                            if (mutableInteractionSource == null) {
                                composerStartRestartGroup.startReplaceGroup(253288608);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1947832599);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                            boolean z17 = z10;
                            ComposableLambda composableLambdaRememberComposableLambda9 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                            if (function7 == null) {
                                composerStartRestartGroup.startReplaceGroup(254215848);
                                composerStartRestartGroup.endReplaceGroup();
                                navigationRailItemColors4 = navigationRailItemColors3;
                                function8 = function7;
                                r7 = 1;
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(254215849);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                                final NavigationRailItemColors navigationRailItemColors9 = navigationRailItemColors3;
                                final boolean z18 = z9;
                                final Function2<? super Composer, ? super Integer, Unit> function13 = function7;
                                navigationRailItemColors4 = navigationRailItemColors9;
                                function8 = function13;
                                r7 = 1;
                                ComposableLambda composableLambdaRememberComposableLambda10 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i14) {
                                        ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                        }
                                        ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors9.m2779textColorWaAFU9c$material3(z, z18), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function13, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }

                                    private static final long invoke$lambda$0(State<Color> state) {
                                        return state.getValue().m5322unboximpl();
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda10;
                            }
                            boolean z19 = z9;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            Modifier modifierM1099defaultMinSizeVpY3zN4$default3 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier5, z, mutableInteractionSource4, null, z19, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                            float f5 = NavigationRailItemWidth;
                            Modifier modifierM1121widthInVpY3zN4$default3 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default3, f5, 0.0f, 2, null);
                            Alignment center3 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, r7);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default3);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM4432constructorimpl.getInserting()) {
                                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            } else {
                                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                            if (z) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            NavigationRailItemColors navigationRailItemColors10 = navigationRailItemColors4;
                            stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                            if (z) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                            ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Density density3 = (Density) objConsume3;
                            jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density3.mo425roundToPx0680j_4(f5) - density3.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                            Unit unit3 = Unit.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final MappedInteractionSource mappedInteractionSource3 = (MappedInteractionSource) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (function8 != null) {
                                composerStartRestartGroup.startReplaceGroup(-1825624334);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                                value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1825528978);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                                value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            ComposableLambda composableLambdaRememberComposableLambda11 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                    }
                                    BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource3, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            ComposableLambda composableLambdaRememberComposableLambda12 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors10, value), composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            Function0 function14 = (Function0) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            NavigationRailItemLayout(composableLambdaRememberComposableLambda11, composableLambdaRememberComposableLambda12, composableLambdaRememberComposableLambda9, composableLambda, z17, function14, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            navigationRailItemColors2 = navigationRailItemColors10;
                            composer2 = composerStartRestartGroup;
                            z8 = z17;
                            z7 = z19;
                            mutableInteractionSource2 = mutableInteractionSource;
                            modifier2 = modifier5;
                            function6 = function8;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            mutableInteractionSource2 = mutableInteractionSource;
                            z7 = z4;
                            composer2 = composerStartRestartGroup;
                            z8 = z5;
                            function6 = function5;
                            navigationRailItemColors2 = navigationRailItemColors;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 1572864;
                    z5 = z3;
                    c = ' ';
                    if ((i & 12582912) != 0) {
                        i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                    }
                    i10 = i2 & 256;
                    if (i10 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i11 = 67108864;
                            } else {
                                i11 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i3 |= i11;
                        }
                        if ((i3 & 38347923) != 38347922) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                            if ((i & 1) != 0) {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    navigationRailItemColorsColors = navigationRailItemColors;
                                }
                                if (i10 != 0) {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                    mutableInteractionSource = null;
                                } else {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                }
                            } else {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    navigationRailItemColorsColors = navigationRailItemColors;
                                }
                                if (i10 != 0) {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                    mutableInteractionSource = null;
                                } else {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                }
                            }
                            i12 = i3;
                            Modifier modifier6 = modifier2;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                            }
                            if (mutableInteractionSource == null) {
                                composerStartRestartGroup.startReplaceGroup(253288608);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1947832599);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                            boolean z110 = z10;
                            ComposableLambda composableLambdaRememberComposableLambda13 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                            if (function7 == null) {
                                composerStartRestartGroup.startReplaceGroup(254215848);
                                composerStartRestartGroup.endReplaceGroup();
                                navigationRailItemColors4 = navigationRailItemColors3;
                                function8 = function7;
                                r7 = 1;
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(254215849);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                                final NavigationRailItemColors navigationRailItemColors11 = navigationRailItemColors3;
                                final boolean z111 = z9;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function7;
                                navigationRailItemColors4 = navigationRailItemColors11;
                                function8 = function15;
                                r7 = 1;
                                ComposableLambda composableLambdaRememberComposableLambda14 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i14) {
                                        ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                        }
                                        ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors11.m2779textColorWaAFU9c$material3(z, z111), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function15, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }

                                    private static final long invoke$lambda$0(State<Color> state) {
                                        return state.getValue().m5322unboximpl();
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda14;
                            }
                            boolean z112 = z9;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            Modifier modifierM1099defaultMinSizeVpY3zN4$default4 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier6, z, mutableInteractionSource4, null, z112, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                            float f6 = NavigationRailItemWidth;
                            Modifier modifierM1121widthInVpY3zN4$default4 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default4, f6, 0.0f, 2, null);
                            Alignment center4 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, r7);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default4);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM4432constructorimpl.getInserting()) {
                                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            } else {
                                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                            if (z) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            NavigationRailItemColors navigationRailItemColors12 = navigationRailItemColors4;
                            stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                            if (z) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                            ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Density density4 = (Density) objConsume4;
                            jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density4.mo425roundToPx0680j_4(f6) - density4.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                            Unit unit4 = Unit.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final MappedInteractionSource mappedInteractionSource4 = (MappedInteractionSource) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (function8 != null) {
                                composerStartRestartGroup.startReplaceGroup(-1825624334);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                                value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1825528978);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                                value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            ComposableLambda composableLambdaRememberComposableLambda15 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                    }
                                    BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource4, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            ComposableLambda composableLambdaRememberComposableLambda16 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors12, value), composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            Function0 function16 = (Function0) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            NavigationRailItemLayout(composableLambdaRememberComposableLambda15, composableLambdaRememberComposableLambda16, composableLambdaRememberComposableLambda13, composableLambda, z110, function16, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            navigationRailItemColors2 = navigationRailItemColors12;
                            composer2 = composerStartRestartGroup;
                            z8 = z110;
                            z7 = z112;
                            mutableInteractionSource2 = mutableInteractionSource;
                            modifier2 = modifier6;
                            function6 = function8;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            mutableInteractionSource2 = mutableInteractionSource;
                            z7 = z4;
                            composer2 = composerStartRestartGroup;
                            z8 = z5;
                            function6 = function5;
                            navigationRailItemColors2 = navigationRailItemColors;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 100663296;
                    if ((i3 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        }
                        i12 = i3;
                        Modifier modifier7 = modifier2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(253288608);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1947832599);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        boolean z113 = z10;
                        ComposableLambda composableLambdaRememberComposableLambda17 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(254215848);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationRailItemColors4 = navigationRailItemColors3;
                            function8 = function7;
                            r7 = 1;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(254215849);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                            final NavigationRailItemColors navigationRailItemColors13 = navigationRailItemColors3;
                            final boolean z114 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function17 = function7;
                            navigationRailItemColors4 = navigationRailItemColors13;
                            function8 = function17;
                            r7 = 1;
                            ComposableLambda composableLambdaRememberComposableLambda18 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                    }
                                    ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors13.m2779textColorWaAFU9c$material3(z, z114), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function17, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m5322unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda18;
                        }
                        boolean z115 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierM1099defaultMinSizeVpY3zN4$default5 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier7, z, mutableInteractionSource4, null, z115, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                        float f7 = NavigationRailItemWidth;
                        Modifier modifierM1121widthInVpY3zN4$default5 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default5, f7, 0.0f, 2, null);
                        Alignment center5 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center5, r7);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default5);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4432constructorimpl.getInserting()) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationRailItemColors navigationRailItemColors14 = navigationRailItemColors4;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity5 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume5 = composerStartRestartGroup.consume(localDensity5);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density5 = (Density) objConsume5;
                        jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density5.mo425roundToPx0680j_4(f7) - density5.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                        Unit unit5 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final MappedInteractionSource mappedInteractionSource5 = (MappedInteractionSource) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1825624334);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                            value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1825528978);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                            value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposableLambda composableLambdaRememberComposableLambda19 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource5, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda110 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors14, value), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function18 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationRailItemLayout(composableLambdaRememberComposableLambda19, composableLambdaRememberComposableLambda110, composableLambdaRememberComposableLambda17, composableLambda, z113, function18, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        navigationRailItemColors2 = navigationRailItemColors14;
                        composer2 = composerStartRestartGroup;
                        z8 = z113;
                        z7 = z115;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier7;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        mutableInteractionSource2 = mutableInteractionSource;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                        z8 = z5;
                        function6 = function5;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function5 = function3;
                i8 = i2 & 64;
                if (i8 != 0) {
                    z5 = z3;
                    if ((i & 1572864) == 0) {
                        c = ' ';
                        if (composerStartRestartGroup.changed(z5)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((i & 12582912) != 0) {
                        i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                    }
                    i10 = i2 & 256;
                    if (i10 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i11 = 67108864;
                            } else {
                                i11 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i3 |= i11;
                        }
                        if ((i3 & 38347923) != 38347922) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                            if ((i & 1) != 0) {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    navigationRailItemColorsColors = navigationRailItemColors;
                                }
                                if (i10 != 0) {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                    mutableInteractionSource = null;
                                } else {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                }
                            } else {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    navigationRailItemColorsColors = navigationRailItemColors;
                                }
                                if (i10 != 0) {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                    mutableInteractionSource = null;
                                } else {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                }
                            }
                            i12 = i3;
                            Modifier modifier8 = modifier2;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                            }
                            if (mutableInteractionSource == null) {
                                composerStartRestartGroup.startReplaceGroup(253288608);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1947832599);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                            boolean z116 = z10;
                            ComposableLambda composableLambdaRememberComposableLambda111 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                            if (function7 == null) {
                                composerStartRestartGroup.startReplaceGroup(254215848);
                                composerStartRestartGroup.endReplaceGroup();
                                navigationRailItemColors4 = navigationRailItemColors3;
                                function8 = function7;
                                r7 = 1;
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(254215849);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                                final NavigationRailItemColors navigationRailItemColors15 = navigationRailItemColors3;
                                final boolean z117 = z9;
                                final Function2<? super Composer, ? super Integer, Unit> function19 = function7;
                                navigationRailItemColors4 = navigationRailItemColors15;
                                function8 = function19;
                                r7 = 1;
                                ComposableLambda composableLambdaRememberComposableLambda112 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i14) {
                                        ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                        }
                                        ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors15.m2779textColorWaAFU9c$material3(z, z117), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function19, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }

                                    private static final long invoke$lambda$0(State<Color> state) {
                                        return state.getValue().m5322unboximpl();
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda112;
                            }
                            boolean z118 = z9;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            Modifier modifierM1099defaultMinSizeVpY3zN4$default6 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier8, z, mutableInteractionSource4, null, z118, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                            float f8 = NavigationRailItemWidth;
                            Modifier modifierM1121widthInVpY3zN4$default6 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default6, f8, 0.0f, 2, null);
                            Alignment center6 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center6, r7);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default6);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM4432constructorimpl.getInserting()) {
                                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            } else {
                                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                            if (z) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            NavigationRailItemColors navigationRailItemColors16 = navigationRailItemColors4;
                            stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                            if (z) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                            ProvidableCompositionLocal<Density> localDensity6 = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume6 = composerStartRestartGroup.consume(localDensity6);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Density density6 = (Density) objConsume6;
                            jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density6.mo425roundToPx0680j_4(f8) - density6.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                            Unit unit6 = Unit.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final MappedInteractionSource mappedInteractionSource6 = (MappedInteractionSource) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (function8 != null) {
                                composerStartRestartGroup.startReplaceGroup(-1825624334);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                                value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1825528978);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                                value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            ComposableLambda composableLambdaRememberComposableLambda113 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                    }
                                    BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource6, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            ComposableLambda composableLambdaRememberComposableLambda114 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors16, value), composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            Function0 function110 = (Function0) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            NavigationRailItemLayout(composableLambdaRememberComposableLambda113, composableLambdaRememberComposableLambda114, composableLambdaRememberComposableLambda111, composableLambda, z116, function110, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            navigationRailItemColors2 = navigationRailItemColors16;
                            composer2 = composerStartRestartGroup;
                            z8 = z116;
                            z7 = z118;
                            mutableInteractionSource2 = mutableInteractionSource;
                            modifier2 = modifier8;
                            function6 = function8;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            mutableInteractionSource2 = mutableInteractionSource;
                            z7 = z4;
                            composer2 = composerStartRestartGroup;
                            z8 = z5;
                            function6 = function5;
                            navigationRailItemColors2 = navigationRailItemColors;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 100663296;
                    if ((i3 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        }
                        i12 = i3;
                        Modifier modifier9 = modifier2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(253288608);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1947832599);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        boolean z119 = z10;
                        ComposableLambda composableLambdaRememberComposableLambda115 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(254215848);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationRailItemColors4 = navigationRailItemColors3;
                            function8 = function7;
                            r7 = 1;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(254215849);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                            final NavigationRailItemColors navigationRailItemColors17 = navigationRailItemColors3;
                            final boolean z1110 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function111 = function7;
                            navigationRailItemColors4 = navigationRailItemColors17;
                            function8 = function111;
                            r7 = 1;
                            ComposableLambda composableLambdaRememberComposableLambda116 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                    }
                                    ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors17.m2779textColorWaAFU9c$material3(z, z1110), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function111, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m5322unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda116;
                        }
                        boolean z1111 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierM1099defaultMinSizeVpY3zN4$default7 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier9, z, mutableInteractionSource4, null, z1111, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                        float f9 = NavigationRailItemWidth;
                        Modifier modifierM1121widthInVpY3zN4$default7 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default7, f9, 0.0f, 2, null);
                        Alignment center7 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(center7, r7);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default7);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4432constructorimpl.getInserting()) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationRailItemColors navigationRailItemColors18 = navigationRailItemColors4;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity7 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume7 = composerStartRestartGroup.consume(localDensity7);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density7 = (Density) objConsume7;
                        jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density7.mo425roundToPx0680j_4(f9) - density7.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                        Unit unit7 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final MappedInteractionSource mappedInteractionSource7 = (MappedInteractionSource) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1825624334);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                            value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1825528978);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                            value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposableLambda composableLambdaRememberComposableLambda117 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource7, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda118 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors18, value), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function112 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationRailItemLayout(composableLambdaRememberComposableLambda117, composableLambdaRememberComposableLambda118, composableLambdaRememberComposableLambda115, composableLambda, z119, function112, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        navigationRailItemColors2 = navigationRailItemColors18;
                        composer2 = composerStartRestartGroup;
                        z8 = z119;
                        z7 = z1111;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier9;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        mutableInteractionSource2 = mutableInteractionSource;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                        z8 = z5;
                        function6 = function5;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 1572864;
                z5 = z3;
                c = ' ';
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i11 = 67108864;
                        } else {
                            i11 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        }
                        i12 = i3;
                        Modifier modifier10 = modifier2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(253288608);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1947832599);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        boolean z1112 = z10;
                        ComposableLambda composableLambdaRememberComposableLambda119 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(254215848);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationRailItemColors4 = navigationRailItemColors3;
                            function8 = function7;
                            r7 = 1;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(254215849);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                            final NavigationRailItemColors navigationRailItemColors19 = navigationRailItemColors3;
                            final boolean z1113 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function113 = function7;
                            navigationRailItemColors4 = navigationRailItemColors19;
                            function8 = function113;
                            r7 = 1;
                            ComposableLambda composableLambdaRememberComposableLambda1110 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                    }
                                    ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors19.m2779textColorWaAFU9c$material3(z, z1113), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function113, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m5322unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda1110;
                        }
                        boolean z1114 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierM1099defaultMinSizeVpY3zN4$default8 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier10, z, mutableInteractionSource4, null, z1114, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                        float f10 = NavigationRailItemWidth;
                        Modifier modifierM1121widthInVpY3zN4$default8 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default8, f10, 0.0f, 2, null);
                        Alignment center8 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(center8, r7);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default8);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4432constructorimpl.getInserting()) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationRailItemColors navigationRailItemColors110 = navigationRailItemColors4;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity8 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume8 = composerStartRestartGroup.consume(localDensity8);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density8 = (Density) objConsume8;
                        jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density8.mo425roundToPx0680j_4(f10) - density8.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                        Unit unit8 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final MappedInteractionSource mappedInteractionSource8 = (MappedInteractionSource) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1825624334);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                            value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1825528978);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                            value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposableLambda composableLambdaRememberComposableLambda1111 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource8, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda1112 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors110, value), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function114 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationRailItemLayout(composableLambdaRememberComposableLambda1111, composableLambdaRememberComposableLambda1112, composableLambdaRememberComposableLambda119, composableLambda, z1112, function114, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        navigationRailItemColors2 = navigationRailItemColors110;
                        composer2 = composerStartRestartGroup;
                        z8 = z1112;
                        z7 = z1114;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier10;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        mutableInteractionSource2 = mutableInteractionSource;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                        z8 = z5;
                        function6 = function5;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i3 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    }
                    i12 = i3;
                    Modifier modifier11 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(253288608);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1947832599);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    boolean z1115 = z10;
                    ComposableLambda composableLambdaRememberComposableLambda1113 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(254215848);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationRailItemColors4 = navigationRailItemColors3;
                        function8 = function7;
                        r7 = 1;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(254215849);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                        final NavigationRailItemColors navigationRailItemColors111 = navigationRailItemColors3;
                        final boolean z1116 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function115 = function7;
                        navigationRailItemColors4 = navigationRailItemColors111;
                        function8 = function115;
                        r7 = 1;
                        ComposableLambda composableLambdaRememberComposableLambda1114 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                }
                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors111.m2779textColorWaAFU9c$material3(z, z1116), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function115, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m5322unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda1114;
                    }
                    boolean z1117 = z9;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierM1099defaultMinSizeVpY3zN4$default9 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier11, z, mutableInteractionSource4, null, z1117, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                    float f11 = NavigationRailItemWidth;
                    Modifier modifierM1121widthInVpY3zN4$default9 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default9, f11, 0.0f, 2, null);
                    Alignment center9 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(center9, r7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default9);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4432constructorimpl.getInserting()) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationRailItemColors navigationRailItemColors112 = navigationRailItemColors4;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity9 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume9 = composerStartRestartGroup.consume(localDensity9);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density9 = (Density) objConsume9;
                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density9.mo425roundToPx0680j_4(f11) - density9.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                    Unit unit9 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MappedInteractionSource mappedInteractionSource9 = (MappedInteractionSource) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposableLambda composableLambdaRememberComposableLambda1115 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource9, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda1116 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors112, value), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function116 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationRailItemLayout(composableLambdaRememberComposableLambda1115, composableLambdaRememberComposableLambda1116, composableLambdaRememberComposableLambda1113, composableLambda, z1115, function116, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    navigationRailItemColors2 = navigationRailItemColors112;
                    composer2 = composerStartRestartGroup;
                    z8 = z1115;
                    z7 = z1117;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier11;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableInteractionSource2 = mutableInteractionSource;
                    z7 = z4;
                    composer2 = composerStartRestartGroup;
                    z8 = z5;
                    function6 = function5;
                    navigationRailItemColors2 = navigationRailItemColors;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z4 = z2;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    function5 = function3;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    z5 = z3;
                    if ((i & 1572864) == 0) {
                        c = ' ';
                        if (composerStartRestartGroup.changed(z5)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((i & 12582912) != 0) {
                        i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                    }
                    i10 = i2 & 256;
                    if (i10 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i11 = 67108864;
                            } else {
                                i11 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i3 |= i11;
                        }
                        if ((i3 & 38347923) != 38347922) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                            if ((i & 1) != 0) {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    navigationRailItemColorsColors = navigationRailItemColors;
                                }
                                if (i10 != 0) {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                    mutableInteractionSource = null;
                                } else {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                }
                            } else {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    navigationRailItemColorsColors = navigationRailItemColors;
                                }
                                if (i10 != 0) {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                    mutableInteractionSource = null;
                                } else {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                }
                            }
                            i12 = i3;
                            Modifier modifier12 = modifier2;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                            }
                            if (mutableInteractionSource == null) {
                                composerStartRestartGroup.startReplaceGroup(253288608);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1947832599);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                            boolean z1118 = z10;
                            ComposableLambda composableLambdaRememberComposableLambda1117 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                            if (function7 == null) {
                                composerStartRestartGroup.startReplaceGroup(254215848);
                                composerStartRestartGroup.endReplaceGroup();
                                navigationRailItemColors4 = navigationRailItemColors3;
                                function8 = function7;
                                r7 = 1;
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(254215849);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                                final NavigationRailItemColors navigationRailItemColors113 = navigationRailItemColors3;
                                final boolean z1119 = z9;
                                final Function2<? super Composer, ? super Integer, Unit> function117 = function7;
                                navigationRailItemColors4 = navigationRailItemColors113;
                                function8 = function117;
                                r7 = 1;
                                ComposableLambda composableLambdaRememberComposableLambda1118 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i14) {
                                        ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                        }
                                        ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors113.m2779textColorWaAFU9c$material3(z, z1119), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function117, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }

                                    private static final long invoke$lambda$0(State<Color> state) {
                                        return state.getValue().m5322unboximpl();
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda1118;
                            }
                            boolean z11110 = z9;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            Modifier modifierM1099defaultMinSizeVpY3zN4$default10 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier12, z, mutableInteractionSource4, null, z11110, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                            float f12 = NavigationRailItemWidth;
                            Modifier modifierM1121widthInVpY3zN4$default10 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default10, f12, 0.0f, 2, null);
                            Alignment center10 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(center10, r7);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default10);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM4432constructorimpl.getInserting()) {
                                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            } else {
                                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                            if (z) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            NavigationRailItemColors navigationRailItemColors114 = navigationRailItemColors4;
                            stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                            if (z) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                            ProvidableCompositionLocal<Density> localDensity10 = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume10 = composerStartRestartGroup.consume(localDensity10);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Density density10 = (Density) objConsume10;
                            jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density10.mo425roundToPx0680j_4(f12) - density10.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                            Unit unit10 = Unit.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final MappedInteractionSource mappedInteractionSource10 = (MappedInteractionSource) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (function8 != null) {
                                composerStartRestartGroup.startReplaceGroup(-1825624334);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                                value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1825528978);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                                value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            ComposableLambda composableLambdaRememberComposableLambda1119 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                    }
                                    BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource10, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            ComposableLambda composableLambdaRememberComposableLambda11110 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors114, value), composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            Function0 function118 = (Function0) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            NavigationRailItemLayout(composableLambdaRememberComposableLambda1119, composableLambdaRememberComposableLambda11110, composableLambdaRememberComposableLambda1117, composableLambda, z1118, function118, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            navigationRailItemColors2 = navigationRailItemColors114;
                            composer2 = composerStartRestartGroup;
                            z8 = z1118;
                            z7 = z11110;
                            mutableInteractionSource2 = mutableInteractionSource;
                            modifier2 = modifier12;
                            function6 = function8;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            mutableInteractionSource2 = mutableInteractionSource;
                            z7 = z4;
                            composer2 = composerStartRestartGroup;
                            z8 = z5;
                            function6 = function5;
                            navigationRailItemColors2 = navigationRailItemColors;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 100663296;
                    if ((i3 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        }
                        i12 = i3;
                        Modifier modifier13 = modifier2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(253288608);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1947832599);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        boolean z11111 = z10;
                        ComposableLambda composableLambdaRememberComposableLambda11111 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(254215848);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationRailItemColors4 = navigationRailItemColors3;
                            function8 = function7;
                            r7 = 1;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(254215849);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                            final NavigationRailItemColors navigationRailItemColors115 = navigationRailItemColors3;
                            final boolean z11112 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function119 = function7;
                            navigationRailItemColors4 = navigationRailItemColors115;
                            function8 = function119;
                            r7 = 1;
                            ComposableLambda composableLambdaRememberComposableLambda11112 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                    }
                                    ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors115.m2779textColorWaAFU9c$material3(z, z11112), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function119, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m5322unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda11112;
                        }
                        boolean z11113 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierM1099defaultMinSizeVpY3zN4$default11 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier13, z, mutableInteractionSource4, null, z11113, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                        float f13 = NavigationRailItemWidth;
                        Modifier modifierM1121widthInVpY3zN4$default11 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default11, f13, 0.0f, 2, null);
                        Alignment center11 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(center11, r7);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default11);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4432constructorimpl.getInserting()) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationRailItemColors navigationRailItemColors116 = navigationRailItemColors4;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity11 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume11 = composerStartRestartGroup.consume(localDensity11);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density11 = (Density) objConsume11;
                        jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density11.mo425roundToPx0680j_4(f13) - density11.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                        Unit unit11 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final MappedInteractionSource mappedInteractionSource11 = (MappedInteractionSource) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1825624334);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                            value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1825528978);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                            value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposableLambda composableLambdaRememberComposableLambda11113 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource11, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda11114 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors116, value), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function1110 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationRailItemLayout(composableLambdaRememberComposableLambda11113, composableLambdaRememberComposableLambda11114, composableLambdaRememberComposableLambda11111, composableLambda, z11111, function1110, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        navigationRailItemColors2 = navigationRailItemColors116;
                        composer2 = composerStartRestartGroup;
                        z8 = z11111;
                        z7 = z11113;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier13;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        mutableInteractionSource2 = mutableInteractionSource;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                        z8 = z5;
                        function6 = function5;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 1572864;
                z5 = z3;
                c = ' ';
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i11 = 67108864;
                        } else {
                            i11 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        }
                        i12 = i3;
                        Modifier modifier14 = modifier2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(253288608);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1947832599);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        boolean z11114 = z10;
                        ComposableLambda composableLambdaRememberComposableLambda11115 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(254215848);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationRailItemColors4 = navigationRailItemColors3;
                            function8 = function7;
                            r7 = 1;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(254215849);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                            final NavigationRailItemColors navigationRailItemColors117 = navigationRailItemColors3;
                            final boolean z11115 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function1111 = function7;
                            navigationRailItemColors4 = navigationRailItemColors117;
                            function8 = function1111;
                            r7 = 1;
                            ComposableLambda composableLambdaRememberComposableLambda11116 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                    }
                                    ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors117.m2779textColorWaAFU9c$material3(z, z11115), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1111, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m5322unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda11116;
                        }
                        boolean z11116 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierM1099defaultMinSizeVpY3zN4$default12 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier14, z, mutableInteractionSource4, null, z11116, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                        float f14 = NavigationRailItemWidth;
                        Modifier modifierM1121widthInVpY3zN4$default12 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default12, f14, 0.0f, 2, null);
                        Alignment center12 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(center12, r7);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default12);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4432constructorimpl.getInserting()) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationRailItemColors navigationRailItemColors118 = navigationRailItemColors4;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity12 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume12 = composerStartRestartGroup.consume(localDensity12);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density12 = (Density) objConsume12;
                        jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density12.mo425roundToPx0680j_4(f14) - density12.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                        Unit unit12 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final MappedInteractionSource mappedInteractionSource12 = (MappedInteractionSource) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1825624334);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                            value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1825528978);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                            value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposableLambda composableLambdaRememberComposableLambda11117 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource12, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda11118 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors118, value), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function1112 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationRailItemLayout(composableLambdaRememberComposableLambda11117, composableLambdaRememberComposableLambda11118, composableLambdaRememberComposableLambda11115, composableLambda, z11114, function1112, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        navigationRailItemColors2 = navigationRailItemColors118;
                        composer2 = composerStartRestartGroup;
                        z8 = z11114;
                        z7 = z11116;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier14;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        mutableInteractionSource2 = mutableInteractionSource;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                        z8 = z5;
                        function6 = function5;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i3 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    }
                    i12 = i3;
                    Modifier modifier15 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(253288608);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1947832599);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    boolean z11117 = z10;
                    ComposableLambda composableLambdaRememberComposableLambda11119 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(254215848);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationRailItemColors4 = navigationRailItemColors3;
                        function8 = function7;
                        r7 = 1;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(254215849);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                        final NavigationRailItemColors navigationRailItemColors119 = navigationRailItemColors3;
                        final boolean z11118 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function1113 = function7;
                        navigationRailItemColors4 = navigationRailItemColors119;
                        function8 = function1113;
                        r7 = 1;
                        ComposableLambda composableLambdaRememberComposableLambda111110 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                }
                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors119.m2779textColorWaAFU9c$material3(z, z11118), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1113, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m5322unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda111110;
                    }
                    boolean z11119 = z9;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierM1099defaultMinSizeVpY3zN4$default13 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier15, z, mutableInteractionSource4, null, z11119, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                    float f15 = NavigationRailItemWidth;
                    Modifier modifierM1121widthInVpY3zN4$default13 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default13, f15, 0.0f, 2, null);
                    Alignment center13 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(center13, r7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default13);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4432constructorimpl.getInserting()) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationRailItemColors navigationRailItemColors1110 = navigationRailItemColors4;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity13 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume13 = composerStartRestartGroup.consume(localDensity13);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density13 = (Density) objConsume13;
                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density13.mo425roundToPx0680j_4(f15) - density13.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                    Unit unit13 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MappedInteractionSource mappedInteractionSource13 = (MappedInteractionSource) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposableLambda composableLambdaRememberComposableLambda111111 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource13, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda111112 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors1110, value), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function1114 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationRailItemLayout(composableLambdaRememberComposableLambda111111, composableLambdaRememberComposableLambda111112, composableLambdaRememberComposableLambda11119, composableLambda, z11117, function1114, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    navigationRailItemColors2 = navigationRailItemColors1110;
                    composer2 = composerStartRestartGroup;
                    z8 = z11117;
                    z7 = z11119;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier15;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableInteractionSource2 = mutableInteractionSource;
                    z7 = z4;
                    composer2 = composerStartRestartGroup;
                    z8 = z5;
                    function6 = function5;
                    navigationRailItemColors2 = navigationRailItemColors;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function5 = function3;
            i8 = i2 & 64;
            if (i8 != 0) {
                z5 = z3;
                if ((i & 1572864) == 0) {
                    c = ' ';
                    if (composerStartRestartGroup.changed(z5)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i11 = 67108864;
                        } else {
                            i11 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        }
                        i12 = i3;
                        Modifier modifier16 = modifier2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(253288608);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1947832599);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        boolean z111110 = z10;
                        ComposableLambda composableLambdaRememberComposableLambda111113 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(254215848);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationRailItemColors4 = navigationRailItemColors3;
                            function8 = function7;
                            r7 = 1;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(254215849);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                            final NavigationRailItemColors navigationRailItemColors1111 = navigationRailItemColors3;
                            final boolean z111111 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function1115 = function7;
                            navigationRailItemColors4 = navigationRailItemColors1111;
                            function8 = function1115;
                            r7 = 1;
                            ComposableLambda composableLambdaRememberComposableLambda111114 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                    }
                                    ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors1111.m2779textColorWaAFU9c$material3(z, z111111), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1115, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m5322unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda111114;
                        }
                        boolean z111112 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierM1099defaultMinSizeVpY3zN4$default14 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier16, z, mutableInteractionSource4, null, z111112, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                        float f16 = NavigationRailItemWidth;
                        Modifier modifierM1121widthInVpY3zN4$default14 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default14, f16, 0.0f, 2, null);
                        Alignment center14 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(center14, r7);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default14);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4432constructorimpl.getInserting()) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationRailItemColors navigationRailItemColors1112 = navigationRailItemColors4;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity14 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume14 = composerStartRestartGroup.consume(localDensity14);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density14 = (Density) objConsume14;
                        jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density14.mo425roundToPx0680j_4(f16) - density14.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                        Unit unit14 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final MappedInteractionSource mappedInteractionSource14 = (MappedInteractionSource) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1825624334);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                            value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1825528978);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                            value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposableLambda composableLambdaRememberComposableLambda111115 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource14, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda111116 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors1112, value), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function1116 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationRailItemLayout(composableLambdaRememberComposableLambda111115, composableLambdaRememberComposableLambda111116, composableLambdaRememberComposableLambda111113, composableLambda, z111110, function1116, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        navigationRailItemColors2 = navigationRailItemColors1112;
                        composer2 = composerStartRestartGroup;
                        z8 = z111110;
                        z7 = z111112;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier16;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        mutableInteractionSource2 = mutableInteractionSource;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                        z8 = z5;
                        function6 = function5;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i3 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    }
                    i12 = i3;
                    Modifier modifier17 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(253288608);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1947832599);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    boolean z111113 = z10;
                    ComposableLambda composableLambdaRememberComposableLambda111117 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(254215848);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationRailItemColors4 = navigationRailItemColors3;
                        function8 = function7;
                        r7 = 1;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(254215849);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                        final NavigationRailItemColors navigationRailItemColors1113 = navigationRailItemColors3;
                        final boolean z111114 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function1117 = function7;
                        navigationRailItemColors4 = navigationRailItemColors1113;
                        function8 = function1117;
                        r7 = 1;
                        ComposableLambda composableLambdaRememberComposableLambda111118 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                }
                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors1113.m2779textColorWaAFU9c$material3(z, z111114), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1117, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m5322unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda111118;
                    }
                    boolean z111115 = z9;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierM1099defaultMinSizeVpY3zN4$default15 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier17, z, mutableInteractionSource4, null, z111115, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                    float f17 = NavigationRailItemWidth;
                    Modifier modifierM1121widthInVpY3zN4$default15 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default15, f17, 0.0f, 2, null);
                    Alignment center15 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(center15, r7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default15);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4432constructorimpl.getInserting()) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationRailItemColors navigationRailItemColors1114 = navigationRailItemColors4;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity15 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume15 = composerStartRestartGroup.consume(localDensity15);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density15 = (Density) objConsume15;
                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density15.mo425roundToPx0680j_4(f17) - density15.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                    Unit unit15 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MappedInteractionSource mappedInteractionSource15 = (MappedInteractionSource) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposableLambda composableLambdaRememberComposableLambda111119 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource15, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda1111110 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors1114, value), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function1118 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationRailItemLayout(composableLambdaRememberComposableLambda111119, composableLambdaRememberComposableLambda1111110, composableLambdaRememberComposableLambda111117, composableLambda, z111113, function1118, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    navigationRailItemColors2 = navigationRailItemColors1114;
                    composer2 = composerStartRestartGroup;
                    z8 = z111113;
                    z7 = z111115;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier17;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableInteractionSource2 = mutableInteractionSource;
                    z7 = z4;
                    composer2 = composerStartRestartGroup;
                    z8 = z5;
                    function6 = function5;
                    navigationRailItemColors2 = navigationRailItemColors;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            z5 = z3;
            c = ' ';
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i11;
                }
                if ((i3 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    }
                    i12 = i3;
                    Modifier modifier18 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(253288608);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1947832599);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    boolean z111116 = z10;
                    ComposableLambda composableLambdaRememberComposableLambda1111111 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(254215848);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationRailItemColors4 = navigationRailItemColors3;
                        function8 = function7;
                        r7 = 1;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(254215849);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                        final NavigationRailItemColors navigationRailItemColors1115 = navigationRailItemColors3;
                        final boolean z111117 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function1119 = function7;
                        navigationRailItemColors4 = navigationRailItemColors1115;
                        function8 = function1119;
                        r7 = 1;
                        ComposableLambda composableLambdaRememberComposableLambda1111112 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                }
                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors1115.m2779textColorWaAFU9c$material3(z, z111117), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1119, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m5322unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda1111112;
                    }
                    boolean z111118 = z9;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierM1099defaultMinSizeVpY3zN4$default16 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier18, z, mutableInteractionSource4, null, z111118, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                    float f18 = NavigationRailItemWidth;
                    Modifier modifierM1121widthInVpY3zN4$default16 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default16, f18, 0.0f, 2, null);
                    Alignment center16 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(center16, r7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default16);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4432constructorimpl.getInserting()) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationRailItemColors navigationRailItemColors1116 = navigationRailItemColors4;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity16 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume16 = composerStartRestartGroup.consume(localDensity16);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density16 = (Density) objConsume16;
                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density16.mo425roundToPx0680j_4(f18) - density16.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                    Unit unit16 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MappedInteractionSource mappedInteractionSource16 = (MappedInteractionSource) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposableLambda composableLambdaRememberComposableLambda1111113 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource16, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda1111114 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors1116, value), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function11110 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationRailItemLayout(composableLambdaRememberComposableLambda1111113, composableLambdaRememberComposableLambda1111114, composableLambdaRememberComposableLambda1111111, composableLambda, z111116, function11110, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    navigationRailItemColors2 = navigationRailItemColors1116;
                    composer2 = composerStartRestartGroup;
                    z8 = z111116;
                    z7 = z111118;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier18;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableInteractionSource2 = mutableInteractionSource;
                    z7 = z4;
                    composer2 = composerStartRestartGroup;
                    z8 = z5;
                    function6 = function5;
                    navigationRailItemColors2 = navigationRailItemColors;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i3 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                        mutableInteractionSource = null;
                    } else {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                        mutableInteractionSource = null;
                    } else {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                    }
                }
                i12 = i3;
                Modifier modifier19 = modifier2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                }
                if (mutableInteractionSource == null) {
                    composerStartRestartGroup.startReplaceGroup(253288608);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1947832599);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                boolean z111119 = z10;
                ComposableLambda composableLambdaRememberComposableLambda1111115 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                if (function7 == null) {
                    composerStartRestartGroup.startReplaceGroup(254215848);
                    composerStartRestartGroup.endReplaceGroup();
                    navigationRailItemColors4 = navigationRailItemColors3;
                    function8 = function7;
                    r7 = 1;
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(254215849);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                    final NavigationRailItemColors navigationRailItemColors1117 = navigationRailItemColors3;
                    final boolean z1111110 = z9;
                    final Function2<? super Composer, ? super Integer, Unit> function11111 = function7;
                    navigationRailItemColors4 = navigationRailItemColors1117;
                    function8 = function11111;
                    r7 = 1;
                    ComposableLambda composableLambdaRememberComposableLambda1111116 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                            }
                            ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors1117.m2779textColorWaAFU9c$material3(z, z1111110), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11111, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        private static final long invoke$lambda$0(State<Color> state) {
                            return state.getValue().m5322unboximpl();
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda1111116;
                }
                boolean z1111111 = z9;
                mutableInteractionSource4 = mutableInteractionSource3;
                Modifier modifierM1099defaultMinSizeVpY3zN4$default17 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier19, z, mutableInteractionSource4, null, z1111111, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                float f19 = NavigationRailItemWidth;
                Modifier modifierM1121widthInVpY3zN4$default17 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default17, f19, 0.0f, 2, null);
                Alignment center17 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy17 = BoxKt.maybeCachedBoxMeasurePolicy(center17, r7);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default17);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4432constructorimpl.getInserting()) {
                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                NavigationRailItemColors navigationRailItemColors1118 = navigationRailItemColors4;
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                ProvidableCompositionLocal<Density> localDensity17 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume17 = composerStartRestartGroup.consume(localDensity17);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density17 = (Density) objConsume17;
                jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density17.mo425roundToPx0680j_4(f19) - density17.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                Unit unit17 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MappedInteractionSource mappedInteractionSource17 = (MappedInteractionSource) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (function8 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1825624334);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                    value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1825528978);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                    value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposableLambda composableLambdaRememberComposableLambda1111117 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i14) {
                        ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                        }
                        BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource17, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda1111118 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors1118, value), composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function0 function11112 = (Function0) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                NavigationRailItemLayout(composableLambdaRememberComposableLambda1111117, composableLambdaRememberComposableLambda1111118, composableLambdaRememberComposableLambda1111115, composableLambda, z111119, function11112, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                navigationRailItemColors2 = navigationRailItemColors1118;
                composer2 = composerStartRestartGroup;
                z8 = z111119;
                z7 = z1111111;
                mutableInteractionSource2 = mutableInteractionSource;
                modifier2 = modifier19;
                function6 = function8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                mutableInteractionSource2 = mutableInteractionSource;
                z7 = z4;
                composer2 = composerStartRestartGroup;
                z8 = z5;
                function6 = function5;
                navigationRailItemColors2 = navigationRailItemColors;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    function5 = function3;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    z5 = z3;
                    if ((i & 1572864) == 0) {
                        c = ' ';
                        if (composerStartRestartGroup.changed(z5)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((i & 12582912) != 0) {
                        i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                    }
                    i10 = i2 & 256;
                    if (i10 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i11 = 67108864;
                            } else {
                                i11 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i3 |= i11;
                        }
                        if ((i3 & 38347923) != 38347922) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                            if ((i & 1) != 0) {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    navigationRailItemColorsColors = navigationRailItemColors;
                                }
                                if (i10 != 0) {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                    mutableInteractionSource = null;
                                } else {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                }
                            } else {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    z4 = true;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                }
                                if ((i2 & 128) != 0) {
                                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    navigationRailItemColorsColors = navigationRailItemColors;
                                }
                                if (i10 != 0) {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                    mutableInteractionSource = null;
                                } else {
                                    navigationRailItemColors3 = navigationRailItemColorsColors;
                                    z9 = z4;
                                    z10 = z5;
                                    function7 = function5;
                                }
                            }
                            i12 = i3;
                            Modifier modifier110 = modifier2;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                            }
                            if (mutableInteractionSource == null) {
                                composerStartRestartGroup.startReplaceGroup(253288608);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1947832599);
                                composerStartRestartGroup.endReplaceGroup();
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                            boolean z1111112 = z10;
                            ComposableLambda composableLambdaRememberComposableLambda1111119 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                            if (function7 == null) {
                                composerStartRestartGroup.startReplaceGroup(254215848);
                                composerStartRestartGroup.endReplaceGroup();
                                navigationRailItemColors4 = navigationRailItemColors3;
                                function8 = function7;
                                r7 = 1;
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(254215849);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                                final NavigationRailItemColors navigationRailItemColors1119 = navigationRailItemColors3;
                                final boolean z1111113 = z9;
                                final Function2<? super Composer, ? super Integer, Unit> function11113 = function7;
                                navigationRailItemColors4 = navigationRailItemColors1119;
                                function8 = function11113;
                                r7 = 1;
                                ComposableLambda composableLambdaRememberComposableLambda11111110 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i14) {
                                        ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                        }
                                        ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors1119.m2779textColorWaAFU9c$material3(z, z1111113), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11113, composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }

                                    private static final long invoke$lambda$0(State<Color> state) {
                                        return state.getValue().m5322unboximpl();
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda11111110;
                            }
                            boolean z1111114 = z9;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            Modifier modifierM1099defaultMinSizeVpY3zN4$default18 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier110, z, mutableInteractionSource4, null, z1111114, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                            float f110 = NavigationRailItemWidth;
                            Modifier modifierM1121widthInVpY3zN4$default18 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default18, f110, 0.0f, 2, null);
                            Alignment center18 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy18 = BoxKt.maybeCachedBoxMeasurePolicy(center18, r7);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default18);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM4432constructorimpl.getInserting()) {
                                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            } else {
                                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                            if (z) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            NavigationRailItemColors navigationRailItemColors11110 = navigationRailItemColors4;
                            stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                            if (z) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                            ProvidableCompositionLocal<Density> localDensity18 = CompositionLocalsKt.getLocalDensity();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume18 = composerStartRestartGroup.consume(localDensity18);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Density density18 = (Density) objConsume18;
                            jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density18.mo425roundToPx0680j_4(f110) - density18.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                            Unit unit18 = Unit.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final MappedInteractionSource mappedInteractionSource18 = (MappedInteractionSource) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (function8 != null) {
                                composerStartRestartGroup.startReplaceGroup(-1825624334);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                                value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1825528978);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                                value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            ComposableLambda composableLambdaRememberComposableLambda11111111 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                    }
                                    BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource18, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            ComposableLambda composableLambdaRememberComposableLambda11111112 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors11110, value), composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            Function0 function11114 = (Function0) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            NavigationRailItemLayout(composableLambdaRememberComposableLambda11111111, composableLambdaRememberComposableLambda11111112, composableLambdaRememberComposableLambda1111119, composableLambda, z1111112, function11114, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            navigationRailItemColors2 = navigationRailItemColors11110;
                            composer2 = composerStartRestartGroup;
                            z8 = z1111112;
                            z7 = z1111114;
                            mutableInteractionSource2 = mutableInteractionSource;
                            modifier2 = modifier110;
                            function6 = function8;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            mutableInteractionSource2 = mutableInteractionSource;
                            z7 = z4;
                            composer2 = composerStartRestartGroup;
                            z8 = z5;
                            function6 = function5;
                            navigationRailItemColors2 = navigationRailItemColors;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 100663296;
                    if ((i3 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        }
                        i12 = i3;
                        Modifier modifier111 = modifier2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(253288608);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1947832599);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        boolean z1111115 = z10;
                        ComposableLambda composableLambdaRememberComposableLambda11111113 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(254215848);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationRailItemColors4 = navigationRailItemColors3;
                            function8 = function7;
                            r7 = 1;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(254215849);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                            final NavigationRailItemColors navigationRailItemColors11111 = navigationRailItemColors3;
                            final boolean z1111116 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function11115 = function7;
                            navigationRailItemColors4 = navigationRailItemColors11111;
                            function8 = function11115;
                            r7 = 1;
                            ComposableLambda composableLambdaRememberComposableLambda11111114 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                    }
                                    ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors11111.m2779textColorWaAFU9c$material3(z, z1111116), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11115, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m5322unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda11111114;
                        }
                        boolean z1111117 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierM1099defaultMinSizeVpY3zN4$default19 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier111, z, mutableInteractionSource4, null, z1111117, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                        float f111 = NavigationRailItemWidth;
                        Modifier modifierM1121widthInVpY3zN4$default19 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default19, f111, 0.0f, 2, null);
                        Alignment center19 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy19 = BoxKt.maybeCachedBoxMeasurePolicy(center19, r7);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default19);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4432constructorimpl.getInserting()) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationRailItemColors navigationRailItemColors11112 = navigationRailItemColors4;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity19 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume19 = composerStartRestartGroup.consume(localDensity19);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density19 = (Density) objConsume19;
                        jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density19.mo425roundToPx0680j_4(f111) - density19.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                        Unit unit19 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final MappedInteractionSource mappedInteractionSource19 = (MappedInteractionSource) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1825624334);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                            value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1825528978);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                            value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposableLambda composableLambdaRememberComposableLambda11111115 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource19, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda11111116 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors11112, value), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function11116 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationRailItemLayout(composableLambdaRememberComposableLambda11111115, composableLambdaRememberComposableLambda11111116, composableLambdaRememberComposableLambda11111113, composableLambda, z1111115, function11116, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        navigationRailItemColors2 = navigationRailItemColors11112;
                        composer2 = composerStartRestartGroup;
                        z8 = z1111115;
                        z7 = z1111117;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier111;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        mutableInteractionSource2 = mutableInteractionSource;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                        z8 = z5;
                        function6 = function5;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 1572864;
                z5 = z3;
                c = ' ';
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i11 = 67108864;
                        } else {
                            i11 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        }
                        i12 = i3;
                        Modifier modifier112 = modifier2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(253288608);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1947832599);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        boolean z1111118 = z10;
                        ComposableLambda composableLambdaRememberComposableLambda11111117 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(254215848);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationRailItemColors4 = navigationRailItemColors3;
                            function8 = function7;
                            r7 = 1;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(254215849);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                            final NavigationRailItemColors navigationRailItemColors11113 = navigationRailItemColors3;
                            final boolean z1111119 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function11117 = function7;
                            navigationRailItemColors4 = navigationRailItemColors11113;
                            function8 = function11117;
                            r7 = 1;
                            ComposableLambda composableLambdaRememberComposableLambda11111118 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                    }
                                    ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors11113.m2779textColorWaAFU9c$material3(z, z1111119), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11117, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m5322unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda11111118;
                        }
                        boolean z11111110 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierM1099defaultMinSizeVpY3zN4$default110 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier112, z, mutableInteractionSource4, null, z11111110, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                        float f112 = NavigationRailItemWidth;
                        Modifier modifierM1121widthInVpY3zN4$default110 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default110, f112, 0.0f, 2, null);
                        Alignment center110 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy110 = BoxKt.maybeCachedBoxMeasurePolicy(center110, r7);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default110);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4432constructorimpl.getInserting()) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationRailItemColors navigationRailItemColors11114 = navigationRailItemColors4;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity110 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume110 = composerStartRestartGroup.consume(localDensity110);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density110 = (Density) objConsume110;
                        jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density110.mo425roundToPx0680j_4(f112) - density110.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                        Unit unit110 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final MappedInteractionSource mappedInteractionSource110 = (MappedInteractionSource) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1825624334);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                            value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1825528978);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                            value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposableLambda composableLambdaRememberComposableLambda11111119 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource110, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda111111110 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors11114, value), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function11118 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationRailItemLayout(composableLambdaRememberComposableLambda11111119, composableLambdaRememberComposableLambda111111110, composableLambdaRememberComposableLambda11111117, composableLambda, z1111118, function11118, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        navigationRailItemColors2 = navigationRailItemColors11114;
                        composer2 = composerStartRestartGroup;
                        z8 = z1111118;
                        z7 = z11111110;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier112;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        mutableInteractionSource2 = mutableInteractionSource;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                        z8 = z5;
                        function6 = function5;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i3 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    }
                    i12 = i3;
                    Modifier modifier113 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(253288608);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1947832599);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    boolean z11111111 = z10;
                    ComposableLambda composableLambdaRememberComposableLambda111111111 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(254215848);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationRailItemColors4 = navigationRailItemColors3;
                        function8 = function7;
                        r7 = 1;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(254215849);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                        final NavigationRailItemColors navigationRailItemColors11115 = navigationRailItemColors3;
                        final boolean z11111112 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function11119 = function7;
                        navigationRailItemColors4 = navigationRailItemColors11115;
                        function8 = function11119;
                        r7 = 1;
                        ComposableLambda composableLambdaRememberComposableLambda111111112 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                }
                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors11115.m2779textColorWaAFU9c$material3(z, z11111112), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11119, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m5322unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda111111112;
                    }
                    boolean z11111113 = z9;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierM1099defaultMinSizeVpY3zN4$default111 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier113, z, mutableInteractionSource4, null, z11111113, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                    float f113 = NavigationRailItemWidth;
                    Modifier modifierM1121widthInVpY3zN4$default111 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default111, f113, 0.0f, 2, null);
                    Alignment center111 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111 = BoxKt.maybeCachedBoxMeasurePolicy(center111, r7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default111);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4432constructorimpl.getInserting()) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationRailItemColors navigationRailItemColors11116 = navigationRailItemColors4;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity111 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume111 = composerStartRestartGroup.consume(localDensity111);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density111 = (Density) objConsume111;
                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density111.mo425roundToPx0680j_4(f113) - density111.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                    Unit unit111 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MappedInteractionSource mappedInteractionSource111 = (MappedInteractionSource) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposableLambda composableLambdaRememberComposableLambda111111113 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource111, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda111111114 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors11116, value), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function111110 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationRailItemLayout(composableLambdaRememberComposableLambda111111113, composableLambdaRememberComposableLambda111111114, composableLambdaRememberComposableLambda111111111, composableLambda, z11111111, function111110, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    navigationRailItemColors2 = navigationRailItemColors11116;
                    composer2 = composerStartRestartGroup;
                    z8 = z11111111;
                    z7 = z11111113;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier113;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableInteractionSource2 = mutableInteractionSource;
                    z7 = z4;
                    composer2 = composerStartRestartGroup;
                    z8 = z5;
                    function6 = function5;
                    navigationRailItemColors2 = navigationRailItemColors;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function5 = function3;
            i8 = i2 & 64;
            if (i8 != 0) {
                z5 = z3;
                if ((i & 1572864) == 0) {
                    c = ' ';
                    if (composerStartRestartGroup.changed(z5)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i11 = 67108864;
                        } else {
                            i11 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        }
                        i12 = i3;
                        Modifier modifier114 = modifier2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(253288608);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1947832599);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        boolean z11111114 = z10;
                        ComposableLambda composableLambdaRememberComposableLambda111111115 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(254215848);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationRailItemColors4 = navigationRailItemColors3;
                            function8 = function7;
                            r7 = 1;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(254215849);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                            final NavigationRailItemColors navigationRailItemColors11117 = navigationRailItemColors3;
                            final boolean z11111115 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function111111 = function7;
                            navigationRailItemColors4 = navigationRailItemColors11117;
                            function8 = function111111;
                            r7 = 1;
                            ComposableLambda composableLambdaRememberComposableLambda111111116 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                    }
                                    ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors11117.m2779textColorWaAFU9c$material3(z, z11111115), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function111111, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m5322unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda111111116;
                        }
                        boolean z11111116 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierM1099defaultMinSizeVpY3zN4$default112 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier114, z, mutableInteractionSource4, null, z11111116, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                        float f114 = NavigationRailItemWidth;
                        Modifier modifierM1121widthInVpY3zN4$default112 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default112, f114, 0.0f, 2, null);
                        Alignment center112 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy112 = BoxKt.maybeCachedBoxMeasurePolicy(center112, r7);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default112);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4432constructorimpl.getInserting()) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationRailItemColors navigationRailItemColors11118 = navigationRailItemColors4;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity112 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume112 = composerStartRestartGroup.consume(localDensity112);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density112 = (Density) objConsume112;
                        jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density112.mo425roundToPx0680j_4(f114) - density112.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                        Unit unit112 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final MappedInteractionSource mappedInteractionSource112 = (MappedInteractionSource) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1825624334);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                            value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1825528978);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                            value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposableLambda composableLambdaRememberComposableLambda111111117 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource112, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda111111118 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors11118, value), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function111112 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationRailItemLayout(composableLambdaRememberComposableLambda111111117, composableLambdaRememberComposableLambda111111118, composableLambdaRememberComposableLambda111111115, composableLambda, z11111114, function111112, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        navigationRailItemColors2 = navigationRailItemColors11118;
                        composer2 = composerStartRestartGroup;
                        z8 = z11111114;
                        z7 = z11111116;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier114;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        mutableInteractionSource2 = mutableInteractionSource;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                        z8 = z5;
                        function6 = function5;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i3 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    }
                    i12 = i3;
                    Modifier modifier115 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(253288608);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1947832599);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    boolean z11111117 = z10;
                    ComposableLambda composableLambdaRememberComposableLambda111111119 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(254215848);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationRailItemColors4 = navigationRailItemColors3;
                        function8 = function7;
                        r7 = 1;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(254215849);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                        final NavigationRailItemColors navigationRailItemColors11119 = navigationRailItemColors3;
                        final boolean z11111118 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function111113 = function7;
                        navigationRailItemColors4 = navigationRailItemColors11119;
                        function8 = function111113;
                        r7 = 1;
                        ComposableLambda composableLambdaRememberComposableLambda1111111110 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                }
                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors11119.m2779textColorWaAFU9c$material3(z, z11111118), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function111113, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m5322unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda1111111110;
                    }
                    boolean z11111119 = z9;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierM1099defaultMinSizeVpY3zN4$default113 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier115, z, mutableInteractionSource4, null, z11111119, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                    float f115 = NavigationRailItemWidth;
                    Modifier modifierM1121widthInVpY3zN4$default113 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default113, f115, 0.0f, 2, null);
                    Alignment center113 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy113 = BoxKt.maybeCachedBoxMeasurePolicy(center113, r7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default113);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4432constructorimpl.getInserting()) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance113 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationRailItemColors navigationRailItemColors111110 = navigationRailItemColors4;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity113 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume113 = composerStartRestartGroup.consume(localDensity113);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density113 = (Density) objConsume113;
                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density113.mo425roundToPx0680j_4(f115) - density113.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                    Unit unit113 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MappedInteractionSource mappedInteractionSource113 = (MappedInteractionSource) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposableLambda composableLambdaRememberComposableLambda1111111111 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource113, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda1111111112 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors111110, value), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function111114 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationRailItemLayout(composableLambdaRememberComposableLambda1111111111, composableLambdaRememberComposableLambda1111111112, composableLambdaRememberComposableLambda111111119, composableLambda, z11111117, function111114, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    navigationRailItemColors2 = navigationRailItemColors111110;
                    composer2 = composerStartRestartGroup;
                    z8 = z11111117;
                    z7 = z11111119;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier115;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableInteractionSource2 = mutableInteractionSource;
                    z7 = z4;
                    composer2 = composerStartRestartGroup;
                    z8 = z5;
                    function6 = function5;
                    navigationRailItemColors2 = navigationRailItemColors;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            z5 = z3;
            c = ' ';
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i11;
                }
                if ((i3 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    }
                    i12 = i3;
                    Modifier modifier116 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(253288608);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1947832599);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    boolean z111111110 = z10;
                    ComposableLambda composableLambdaRememberComposableLambda1111111113 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(254215848);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationRailItemColors4 = navigationRailItemColors3;
                        function8 = function7;
                        r7 = 1;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(254215849);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                        final NavigationRailItemColors navigationRailItemColors111111 = navigationRailItemColors3;
                        final boolean z111111111 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function111115 = function7;
                        navigationRailItemColors4 = navigationRailItemColors111111;
                        function8 = function111115;
                        r7 = 1;
                        ComposableLambda composableLambdaRememberComposableLambda1111111114 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                }
                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors111111.m2779textColorWaAFU9c$material3(z, z111111111), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function111115, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m5322unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda1111111114;
                    }
                    boolean z111111112 = z9;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierM1099defaultMinSizeVpY3zN4$default114 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier116, z, mutableInteractionSource4, null, z111111112, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                    float f116 = NavigationRailItemWidth;
                    Modifier modifierM1121widthInVpY3zN4$default114 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default114, f116, 0.0f, 2, null);
                    Alignment center114 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy114 = BoxKt.maybeCachedBoxMeasurePolicy(center114, r7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default114);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4432constructorimpl.getInserting()) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance114 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationRailItemColors navigationRailItemColors111112 = navigationRailItemColors4;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity114 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume114 = composerStartRestartGroup.consume(localDensity114);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density114 = (Density) objConsume114;
                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density114.mo425roundToPx0680j_4(f116) - density114.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                    Unit unit114 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MappedInteractionSource mappedInteractionSource114 = (MappedInteractionSource) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposableLambda composableLambdaRememberComposableLambda1111111115 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource114, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda1111111116 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors111112, value), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function111116 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationRailItemLayout(composableLambdaRememberComposableLambda1111111115, composableLambdaRememberComposableLambda1111111116, composableLambdaRememberComposableLambda1111111113, composableLambda, z111111110, function111116, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    navigationRailItemColors2 = navigationRailItemColors111112;
                    composer2 = composerStartRestartGroup;
                    z8 = z111111110;
                    z7 = z111111112;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier116;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableInteractionSource2 = mutableInteractionSource;
                    z7 = z4;
                    composer2 = composerStartRestartGroup;
                    z8 = z5;
                    function6 = function5;
                    navigationRailItemColors2 = navigationRailItemColors;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i3 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                        mutableInteractionSource = null;
                    } else {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                        mutableInteractionSource = null;
                    } else {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                    }
                }
                i12 = i3;
                Modifier modifier117 = modifier2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                }
                if (mutableInteractionSource == null) {
                    composerStartRestartGroup.startReplaceGroup(253288608);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1947832599);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                boolean z111111113 = z10;
                ComposableLambda composableLambdaRememberComposableLambda1111111117 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                if (function7 == null) {
                    composerStartRestartGroup.startReplaceGroup(254215848);
                    composerStartRestartGroup.endReplaceGroup();
                    navigationRailItemColors4 = navigationRailItemColors3;
                    function8 = function7;
                    r7 = 1;
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(254215849);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                    final NavigationRailItemColors navigationRailItemColors111113 = navigationRailItemColors3;
                    final boolean z111111114 = z9;
                    final Function2<? super Composer, ? super Integer, Unit> function111117 = function7;
                    navigationRailItemColors4 = navigationRailItemColors111113;
                    function8 = function111117;
                    r7 = 1;
                    ComposableLambda composableLambdaRememberComposableLambda1111111118 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                            }
                            ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors111113.m2779textColorWaAFU9c$material3(z, z111111114), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function111117, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        private static final long invoke$lambda$0(State<Color> state) {
                            return state.getValue().m5322unboximpl();
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda1111111118;
                }
                boolean z111111115 = z9;
                mutableInteractionSource4 = mutableInteractionSource3;
                Modifier modifierM1099defaultMinSizeVpY3zN4$default115 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier117, z, mutableInteractionSource4, null, z111111115, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                float f117 = NavigationRailItemWidth;
                Modifier modifierM1121widthInVpY3zN4$default115 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default115, f117, 0.0f, 2, null);
                Alignment center115 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy115 = BoxKt.maybeCachedBoxMeasurePolicy(center115, r7);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default115);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4432constructorimpl.getInserting()) {
                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance115 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                NavigationRailItemColors navigationRailItemColors111114 = navigationRailItemColors4;
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                ProvidableCompositionLocal<Density> localDensity115 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume115 = composerStartRestartGroup.consume(localDensity115);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density115 = (Density) objConsume115;
                jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density115.mo425roundToPx0680j_4(f117) - density115.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                Unit unit115 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MappedInteractionSource mappedInteractionSource115 = (MappedInteractionSource) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (function8 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1825624334);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                    value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1825528978);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                    value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposableLambda composableLambdaRememberComposableLambda1111111119 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i14) {
                        ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                        }
                        BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource115, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda11111111110 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors111114, value), composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function0 function111118 = (Function0) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                NavigationRailItemLayout(composableLambdaRememberComposableLambda1111111119, composableLambdaRememberComposableLambda11111111110, composableLambdaRememberComposableLambda1111111117, composableLambda, z111111113, function111118, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                navigationRailItemColors2 = navigationRailItemColors111114;
                composer2 = composerStartRestartGroup;
                z8 = z111111113;
                z7 = z111111115;
                mutableInteractionSource2 = mutableInteractionSource;
                modifier2 = modifier117;
                function6 = function8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                mutableInteractionSource2 = mutableInteractionSource;
                z7 = z4;
                composer2 = composerStartRestartGroup;
                z8 = z5;
                function6 = function5;
                navigationRailItemColors2 = navigationRailItemColors;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        z4 = z2;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                function5 = function3;
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                z5 = z3;
                if ((i & 1572864) == 0) {
                    c = ' ';
                    if (composerStartRestartGroup.changed(z5)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i11 = 67108864;
                        } else {
                            i11 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                        if ((i & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                z4 = true;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                                mutableInteractionSource = null;
                            } else {
                                navigationRailItemColors3 = navigationRailItemColorsColors;
                                z9 = z4;
                                z10 = z5;
                                function7 = function5;
                            }
                        }
                        i12 = i3;
                        Modifier modifier118 = modifier2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                        }
                        if (mutableInteractionSource == null) {
                            composerStartRestartGroup.startReplaceGroup(253288608);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1947832599);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                        boolean z111111116 = z10;
                        ComposableLambda composableLambdaRememberComposableLambda11111111111 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                        if (function7 == null) {
                            composerStartRestartGroup.startReplaceGroup(254215848);
                            composerStartRestartGroup.endReplaceGroup();
                            navigationRailItemColors4 = navigationRailItemColors3;
                            function8 = function7;
                            r7 = 1;
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(254215849);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                            final NavigationRailItemColors navigationRailItemColors111115 = navigationRailItemColors3;
                            final boolean z111111117 = z9;
                            final Function2<? super Composer, ? super Integer, Unit> function111119 = function7;
                            navigationRailItemColors4 = navigationRailItemColors111115;
                            function8 = function111119;
                            r7 = 1;
                            ComposableLambda composableLambdaRememberComposableLambda11111111112 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i14) {
                                    ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                    }
                                    ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors111115.m2779textColorWaAFU9c$material3(z, z111111117), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function111119, composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }

                                private static final long invoke$lambda$0(State<Color> state) {
                                    return state.getValue().m5322unboximpl();
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda11111111112;
                        }
                        boolean z111111118 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        Modifier modifierM1099defaultMinSizeVpY3zN4$default116 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier118, z, mutableInteractionSource4, null, z111111118, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                        float f118 = NavigationRailItemWidth;
                        Modifier modifierM1121widthInVpY3zN4$default116 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default116, f118, 0.0f, 2, null);
                        Alignment center116 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy116 = BoxKt.maybeCachedBoxMeasurePolicy(center116, r7);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default116);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM4432constructorimpl.getInserting()) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance116 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        NavigationRailItemColors navigationRailItemColors111116 = navigationRailItemColors4;
                        stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        if (z) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                        ProvidableCompositionLocal<Density> localDensity116 = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume116 = composerStartRestartGroup.consume(localDensity116);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Density density116 = (Density) objConsume116;
                        jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density116.mo425roundToPx0680j_4(f118) - density116.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                        Unit unit116 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final MappedInteractionSource mappedInteractionSource116 = (MappedInteractionSource) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (function8 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1825624334);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                            value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1825528978);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                            value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposableLambda composableLambdaRememberComposableLambda11111111113 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                                }
                                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource116, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda11111111114 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors111116, value), composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function1111110 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        NavigationRailItemLayout(composableLambdaRememberComposableLambda11111111113, composableLambdaRememberComposableLambda11111111114, composableLambdaRememberComposableLambda11111111111, composableLambda, z111111116, function1111110, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        navigationRailItemColors2 = navigationRailItemColors111116;
                        composer2 = composerStartRestartGroup;
                        z8 = z111111116;
                        z7 = z111111118;
                        mutableInteractionSource2 = mutableInteractionSource;
                        modifier2 = modifier118;
                        function6 = function8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        mutableInteractionSource2 = mutableInteractionSource;
                        z7 = z4;
                        composer2 = composerStartRestartGroup;
                        z8 = z5;
                        function6 = function5;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i3 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    }
                    i12 = i3;
                    Modifier modifier119 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(253288608);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1947832599);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    boolean z111111119 = z10;
                    ComposableLambda composableLambdaRememberComposableLambda11111111115 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(254215848);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationRailItemColors4 = navigationRailItemColors3;
                        function8 = function7;
                        r7 = 1;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(254215849);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                        final NavigationRailItemColors navigationRailItemColors111117 = navigationRailItemColors3;
                        final boolean z1111111110 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function1111111 = function7;
                        navigationRailItemColors4 = navigationRailItemColors111117;
                        function8 = function1111111;
                        r7 = 1;
                        ComposableLambda composableLambdaRememberComposableLambda11111111116 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                }
                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors111117.m2779textColorWaAFU9c$material3(z, z1111111110), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1111111, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m5322unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda11111111116;
                    }
                    boolean z1111111111 = z9;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierM1099defaultMinSizeVpY3zN4$default117 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier119, z, mutableInteractionSource4, null, z1111111111, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                    float f119 = NavigationRailItemWidth;
                    Modifier modifierM1121widthInVpY3zN4$default117 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default117, f119, 0.0f, 2, null);
                    Alignment center117 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy117 = BoxKt.maybeCachedBoxMeasurePolicy(center117, r7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default117);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4432constructorimpl.getInserting()) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance117 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationRailItemColors navigationRailItemColors111118 = navigationRailItemColors4;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity117 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume117 = composerStartRestartGroup.consume(localDensity117);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density117 = (Density) objConsume117;
                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density117.mo425roundToPx0680j_4(f119) - density117.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                    Unit unit117 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MappedInteractionSource mappedInteractionSource117 = (MappedInteractionSource) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposableLambda composableLambdaRememberComposableLambda11111111117 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource117, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda11111111118 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors111118, value), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function1111112 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationRailItemLayout(composableLambdaRememberComposableLambda11111111117, composableLambdaRememberComposableLambda11111111118, composableLambdaRememberComposableLambda11111111115, composableLambda, z111111119, function1111112, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    navigationRailItemColors2 = navigationRailItemColors111118;
                    composer2 = composerStartRestartGroup;
                    z8 = z111111119;
                    z7 = z1111111111;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier119;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableInteractionSource2 = mutableInteractionSource;
                    z7 = z4;
                    composer2 = composerStartRestartGroup;
                    z8 = z5;
                    function6 = function5;
                    navigationRailItemColors2 = navigationRailItemColors;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            z5 = z3;
            c = ' ';
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i11;
                }
                if ((i3 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    }
                    i12 = i3;
                    Modifier modifier1110 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(253288608);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1947832599);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    boolean z1111111112 = z10;
                    ComposableLambda composableLambdaRememberComposableLambda11111111119 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(254215848);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationRailItemColors4 = navigationRailItemColors3;
                        function8 = function7;
                        r7 = 1;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(254215849);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                        final NavigationRailItemColors navigationRailItemColors111119 = navigationRailItemColors3;
                        final boolean z1111111113 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function1111113 = function7;
                        navigationRailItemColors4 = navigationRailItemColors111119;
                        function8 = function1111113;
                        r7 = 1;
                        ComposableLambda composableLambdaRememberComposableLambda111111111110 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                }
                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors111119.m2779textColorWaAFU9c$material3(z, z1111111113), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1111113, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m5322unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda111111111110;
                    }
                    boolean z1111111114 = z9;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierM1099defaultMinSizeVpY3zN4$default118 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier1110, z, mutableInteractionSource4, null, z1111111114, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                    float f1110 = NavigationRailItemWidth;
                    Modifier modifierM1121widthInVpY3zN4$default118 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default118, f1110, 0.0f, 2, null);
                    Alignment center118 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy118 = BoxKt.maybeCachedBoxMeasurePolicy(center118, r7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default118);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4432constructorimpl.getInserting()) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance118 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationRailItemColors navigationRailItemColors1111110 = navigationRailItemColors4;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity118 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume118 = composerStartRestartGroup.consume(localDensity118);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density118 = (Density) objConsume118;
                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density118.mo425roundToPx0680j_4(f1110) - density118.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                    Unit unit118 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MappedInteractionSource mappedInteractionSource118 = (MappedInteractionSource) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposableLambda composableLambdaRememberComposableLambda111111111111 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource118, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda111111111112 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors1111110, value), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function1111114 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationRailItemLayout(composableLambdaRememberComposableLambda111111111111, composableLambdaRememberComposableLambda111111111112, composableLambdaRememberComposableLambda11111111119, composableLambda, z1111111112, function1111114, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    navigationRailItemColors2 = navigationRailItemColors1111110;
                    composer2 = composerStartRestartGroup;
                    z8 = z1111111112;
                    z7 = z1111111114;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier1110;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableInteractionSource2 = mutableInteractionSource;
                    z7 = z4;
                    composer2 = composerStartRestartGroup;
                    z8 = z5;
                    function6 = function5;
                    navigationRailItemColors2 = navigationRailItemColors;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i3 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                        mutableInteractionSource = null;
                    } else {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                        mutableInteractionSource = null;
                    } else {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                    }
                }
                i12 = i3;
                Modifier modifier1111 = modifier2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                }
                if (mutableInteractionSource == null) {
                    composerStartRestartGroup.startReplaceGroup(253288608);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1947832599);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                boolean z1111111115 = z10;
                ComposableLambda composableLambdaRememberComposableLambda111111111113 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                if (function7 == null) {
                    composerStartRestartGroup.startReplaceGroup(254215848);
                    composerStartRestartGroup.endReplaceGroup();
                    navigationRailItemColors4 = navigationRailItemColors3;
                    function8 = function7;
                    r7 = 1;
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(254215849);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                    final NavigationRailItemColors navigationRailItemColors1111111 = navigationRailItemColors3;
                    final boolean z1111111116 = z9;
                    final Function2<? super Composer, ? super Integer, Unit> function1111115 = function7;
                    navigationRailItemColors4 = navigationRailItemColors1111111;
                    function8 = function1111115;
                    r7 = 1;
                    ComposableLambda composableLambdaRememberComposableLambda111111111114 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                            }
                            ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors1111111.m2779textColorWaAFU9c$material3(z, z1111111116), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1111115, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        private static final long invoke$lambda$0(State<Color> state) {
                            return state.getValue().m5322unboximpl();
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda111111111114;
                }
                boolean z1111111117 = z9;
                mutableInteractionSource4 = mutableInteractionSource3;
                Modifier modifierM1099defaultMinSizeVpY3zN4$default119 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier1111, z, mutableInteractionSource4, null, z1111111117, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                float f1111 = NavigationRailItemWidth;
                Modifier modifierM1121widthInVpY3zN4$default119 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default119, f1111, 0.0f, 2, null);
                Alignment center119 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy119 = BoxKt.maybeCachedBoxMeasurePolicy(center119, r7);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default119);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4432constructorimpl.getInserting()) {
                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance119 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                NavigationRailItemColors navigationRailItemColors1111112 = navigationRailItemColors4;
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                ProvidableCompositionLocal<Density> localDensity119 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume119 = composerStartRestartGroup.consume(localDensity119);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density119 = (Density) objConsume119;
                jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density119.mo425roundToPx0680j_4(f1111) - density119.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                Unit unit119 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MappedInteractionSource mappedInteractionSource119 = (MappedInteractionSource) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (function8 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1825624334);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                    value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1825528978);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                    value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposableLambda composableLambdaRememberComposableLambda111111111115 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i14) {
                        ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                        }
                        BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource119, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda111111111116 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors1111112, value), composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function0 function1111116 = (Function0) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                NavigationRailItemLayout(composableLambdaRememberComposableLambda111111111115, composableLambdaRememberComposableLambda111111111116, composableLambdaRememberComposableLambda111111111113, composableLambda, z1111111115, function1111116, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                navigationRailItemColors2 = navigationRailItemColors1111112;
                composer2 = composerStartRestartGroup;
                z8 = z1111111115;
                z7 = z1111111117;
                mutableInteractionSource2 = mutableInteractionSource;
                modifier2 = modifier1111;
                function6 = function8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                mutableInteractionSource2 = mutableInteractionSource;
                z7 = z4;
                composer2 = composerStartRestartGroup;
                z8 = z5;
                function6 = function5;
                navigationRailItemColors2 = navigationRailItemColors;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        function5 = function3;
        i8 = i2 & 64;
        if (i8 != 0) {
            z5 = z3;
            if ((i & 1572864) == 0) {
                c = ' ';
                if (composerStartRestartGroup.changed(z5)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i11;
                }
                if ((i3 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                    if ((i & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            z4 = true;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                            mutableInteractionSource = null;
                        } else {
                            navigationRailItemColors3 = navigationRailItemColorsColors;
                            z9 = z4;
                            z10 = z5;
                            function7 = function5;
                        }
                    }
                    i12 = i3;
                    Modifier modifier1112 = modifier2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                    }
                    if (mutableInteractionSource == null) {
                        composerStartRestartGroup.startReplaceGroup(253288608);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1947832599);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                    boolean z1111111118 = z10;
                    ComposableLambda composableLambdaRememberComposableLambda111111111117 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                    if (function7 == null) {
                        composerStartRestartGroup.startReplaceGroup(254215848);
                        composerStartRestartGroup.endReplaceGroup();
                        navigationRailItemColors4 = navigationRailItemColors3;
                        function8 = function7;
                        r7 = 1;
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(254215849);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                        final NavigationRailItemColors navigationRailItemColors1111113 = navigationRailItemColors3;
                        final boolean z1111111119 = z9;
                        final Function2<? super Composer, ? super Integer, Unit> function1111117 = function7;
                        navigationRailItemColors4 = navigationRailItemColors1111113;
                        function8 = function1111117;
                        r7 = 1;
                        ComposableLambda composableLambdaRememberComposableLambda111111111118 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i14) {
                                ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                                if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                                }
                                ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors1111113.m2779textColorWaAFU9c$material3(z, z1111111119), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1111117, composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            private static final long invoke$lambda$0(State<Color> state) {
                                return state.getValue().m5322unboximpl();
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda111111111118;
                    }
                    boolean z11111111110 = z9;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    Modifier modifierM1099defaultMinSizeVpY3zN4$default1110 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier1112, z, mutableInteractionSource4, null, z11111111110, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                    float f1112 = NavigationRailItemWidth;
                    Modifier modifierM1121widthInVpY3zN4$default1110 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default1110, f1112, 0.0f, 2, null);
                    Alignment center1110 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1110 = BoxKt.maybeCachedBoxMeasurePolicy(center1110, r7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default1110);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM4432constructorimpl.getInserting()) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance1110 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    NavigationRailItemColors navigationRailItemColors1111114 = navigationRailItemColors4;
                    stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    if (z) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                    ProvidableCompositionLocal<Density> localDensity1110 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume1110 = composerStartRestartGroup.consume(localDensity1110);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Density density1110 = (Density) objConsume1110;
                    jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density1110.mo425roundToPx0680j_4(f1112) - density1110.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                    Unit unit1110 = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MappedInteractionSource mappedInteractionSource1110 = (MappedInteractionSource) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (function8 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1825624334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                        value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1825528978);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                        value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposableLambda composableLambdaRememberComposableLambda111111111119 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                            }
                            BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource1110, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda1111111111110 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors1111114, value), composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function1111118 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    NavigationRailItemLayout(composableLambdaRememberComposableLambda111111111119, composableLambdaRememberComposableLambda1111111111110, composableLambdaRememberComposableLambda111111111117, composableLambda, z1111111118, function1111118, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    navigationRailItemColors2 = navigationRailItemColors1111114;
                    composer2 = composerStartRestartGroup;
                    z8 = z1111111118;
                    z7 = z11111111110;
                    mutableInteractionSource2 = mutableInteractionSource;
                    modifier2 = modifier1112;
                    function6 = function8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableInteractionSource2 = mutableInteractionSource;
                    z7 = z4;
                    composer2 = composerStartRestartGroup;
                    z8 = z5;
                    function6 = function5;
                    navigationRailItemColors2 = navigationRailItemColors;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i3 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                        mutableInteractionSource = null;
                    } else {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                        mutableInteractionSource = null;
                    } else {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                    }
                }
                i12 = i3;
                Modifier modifier1113 = modifier2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                }
                if (mutableInteractionSource == null) {
                    composerStartRestartGroup.startReplaceGroup(253288608);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1947832599);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                boolean z11111111111 = z10;
                ComposableLambda composableLambdaRememberComposableLambda1111111111111 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                if (function7 == null) {
                    composerStartRestartGroup.startReplaceGroup(254215848);
                    composerStartRestartGroup.endReplaceGroup();
                    navigationRailItemColors4 = navigationRailItemColors3;
                    function8 = function7;
                    r7 = 1;
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(254215849);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                    final NavigationRailItemColors navigationRailItemColors1111115 = navigationRailItemColors3;
                    final boolean z11111111112 = z9;
                    final Function2<? super Composer, ? super Integer, Unit> function1111119 = function7;
                    navigationRailItemColors4 = navigationRailItemColors1111115;
                    function8 = function1111119;
                    r7 = 1;
                    ComposableLambda composableLambdaRememberComposableLambda1111111111112 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                            }
                            ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors1111115.m2779textColorWaAFU9c$material3(z, z11111111112), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function1111119, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        private static final long invoke$lambda$0(State<Color> state) {
                            return state.getValue().m5322unboximpl();
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda1111111111112;
                }
                boolean z11111111113 = z9;
                mutableInteractionSource4 = mutableInteractionSource3;
                Modifier modifierM1099defaultMinSizeVpY3zN4$default1111 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier1113, z, mutableInteractionSource4, null, z11111111113, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                float f1113 = NavigationRailItemWidth;
                Modifier modifierM1121widthInVpY3zN4$default1111 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default1111, f1113, 0.0f, 2, null);
                Alignment center1111 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111 = BoxKt.maybeCachedBoxMeasurePolicy(center1111, r7);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default1111);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4432constructorimpl.getInserting()) {
                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance1111 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                NavigationRailItemColors navigationRailItemColors1111116 = navigationRailItemColors4;
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                ProvidableCompositionLocal<Density> localDensity1111 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume1111 = composerStartRestartGroup.consume(localDensity1111);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density1111 = (Density) objConsume1111;
                jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density1111.mo425roundToPx0680j_4(f1113) - density1111.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                Unit unit1111 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MappedInteractionSource mappedInteractionSource1111 = (MappedInteractionSource) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (function8 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1825624334);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                    value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1825528978);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                    value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposableLambda composableLambdaRememberComposableLambda1111111111113 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i14) {
                        ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                        }
                        BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource1111, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda1111111111114 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors1111116, value), composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function0 function11111110 = (Function0) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                NavigationRailItemLayout(composableLambdaRememberComposableLambda1111111111113, composableLambdaRememberComposableLambda1111111111114, composableLambdaRememberComposableLambda1111111111111, composableLambda, z11111111111, function11111110, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                navigationRailItemColors2 = navigationRailItemColors1111116;
                composer2 = composerStartRestartGroup;
                z8 = z11111111111;
                z7 = z11111111113;
                mutableInteractionSource2 = mutableInteractionSource;
                modifier2 = modifier1113;
                function6 = function8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                mutableInteractionSource2 = mutableInteractionSource;
                z7 = z4;
                composer2 = composerStartRestartGroup;
                z8 = z5;
                function6 = function5;
                navigationRailItemColors2 = navigationRailItemColors;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        z5 = z3;
        c = ' ';
        if ((i & 12582912) != 0) {
            i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
        }
        i10 = i2 & 256;
        if (i10 != 0) {
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i11 = 67108864;
                } else {
                    i11 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i3 |= i11;
            }
            if ((i3 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
                if ((i & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                        mutableInteractionSource = null;
                    } else {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                        mutableInteractionSource = null;
                    } else {
                        navigationRailItemColors3 = navigationRailItemColorsColors;
                        z9 = z4;
                        z10 = z5;
                        function7 = function5;
                    }
                }
                i12 = i3;
                Modifier modifier1114 = modifier2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                }
                if (mutableInteractionSource == null) {
                    composerStartRestartGroup.startReplaceGroup(253288608);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1947832599);
                    composerStartRestartGroup.endReplaceGroup();
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
                boolean z11111111114 = z10;
                ComposableLambda composableLambdaRememberComposableLambda1111111111115 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
                if (function7 == null) {
                    composerStartRestartGroup.startReplaceGroup(254215848);
                    composerStartRestartGroup.endReplaceGroup();
                    navigationRailItemColors4 = navigationRailItemColors3;
                    function8 = function7;
                    r7 = 1;
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(254215849);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                    final NavigationRailItemColors navigationRailItemColors1111117 = navigationRailItemColors3;
                    final boolean z11111111115 = z9;
                    final Function2<? super Composer, ? super Integer, Unit> function11111111 = function7;
                    navigationRailItemColors4 = navigationRailItemColors1111117;
                    function8 = function11111111;
                    r7 = 1;
                    ComposableLambda composableLambdaRememberComposableLambda1111111111116 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i14) {
                            ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                            if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                            }
                            ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors1111117.m2779textColorWaAFU9c$material3(z, z11111111115), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11111111, composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        private static final long invoke$lambda$0(State<Color> state) {
                            return state.getValue().m5322unboximpl();
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda1111111111116;
                }
                boolean z11111111116 = z9;
                mutableInteractionSource4 = mutableInteractionSource3;
                Modifier modifierM1099defaultMinSizeVpY3zN4$default1112 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier1114, z, mutableInteractionSource4, null, z11111111116, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
                float f1114 = NavigationRailItemWidth;
                Modifier modifierM1121widthInVpY3zN4$default1112 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default1112, f1114, 0.0f, 2, null);
                Alignment center1112 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1112 = BoxKt.maybeCachedBoxMeasurePolicy(center1112, r7);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default1112);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM4432constructorimpl.getInserting()) {
                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance1112 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                NavigationRailItemColors navigationRailItemColors1111118 = navigationRailItemColors4;
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                ProvidableCompositionLocal<Density> localDensity1112 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume1112 = composerStartRestartGroup.consume(localDensity1112);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density1112 = (Density) objConsume1112;
                jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density1112.mo425roundToPx0680j_4(f1114) - density1112.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                Unit unit1112 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MappedInteractionSource mappedInteractionSource1112 = (MappedInteractionSource) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (function8 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1825624334);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                    value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1825528978);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                    value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposableLambda composableLambdaRememberComposableLambda1111111111117 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i14) {
                        ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                        }
                        BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource1112, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda1111111111118 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors1111118, value), composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function0 function11111112 = (Function0) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                NavigationRailItemLayout(composableLambdaRememberComposableLambda1111111111117, composableLambdaRememberComposableLambda1111111111118, composableLambdaRememberComposableLambda1111111111115, composableLambda, z11111111114, function11111112, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                navigationRailItemColors2 = navigationRailItemColors1111118;
                composer2 = composerStartRestartGroup;
                z8 = z11111111114;
                z7 = z11111111116;
                mutableInteractionSource2 = mutableInteractionSource;
                modifier2 = modifier1114;
                function6 = function8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                mutableInteractionSource2 = mutableInteractionSource;
                z7 = z4;
                composer2 = composerStartRestartGroup;
                z8 = z5;
                function6 = function5;
                navigationRailItemColors2 = navigationRailItemColors;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 100663296;
        if ((i3 & 38347923) != 38347922) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "207@9366L8");
            if ((i & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    z4 = true;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    z5 = true;
                }
                if ((i2 & 128) != 0) {
                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    navigationRailItemColorsColors = navigationRailItemColors;
                }
                if (i10 != 0) {
                    navigationRailItemColors3 = navigationRailItemColorsColors;
                    z9 = z4;
                    z10 = z5;
                    function7 = function5;
                    mutableInteractionSource = null;
                } else {
                    navigationRailItemColors3 = navigationRailItemColorsColors;
                    z9 = z4;
                    z10 = z5;
                    function7 = function5;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    z4 = true;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    z5 = true;
                }
                if ((i2 & 128) != 0) {
                    navigationRailItemColorsColors = NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    navigationRailItemColorsColors = navigationRailItemColors;
                }
                if (i10 != 0) {
                    navigationRailItemColors3 = navigationRailItemColorsColors;
                    z9 = z4;
                    z10 = z5;
                    function7 = function5;
                    mutableInteractionSource = null;
                } else {
                    navigationRailItemColors3 = navigationRailItemColorsColors;
                    z9 = z4;
                    z10 = z5;
                    function7 = function5;
                }
            }
            i12 = i3;
            Modifier modifier1115 = modifier2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1620317701, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
            }
            if (mutableInteractionSource == null) {
                composerStartRestartGroup.startReplaceGroup(253288608);
                ComposerKt.sourceInformation(composerStartRestartGroup, "211@9518L39");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1947833250, "CC(remember):NavigationRail.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue4;
            } else {
                composerStartRestartGroup.startReplaceGroup(1947832599);
                composerStartRestartGroup.endReplaceGroup();
                mutableInteractionSource3 = mutableInteractionSource;
            }
            finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
            boolean z11111111117 = z10;
            ComposableLambda composableLambdaRememberComposableLambda1111111111119 = ComposableLambdaKt.rememberComposableLambda(206057749, true, new NavigationRailKt$NavigationRailItem$styledIcon$1(navigationRailItemColors3, z, z9, finiteAnimationSpecValue, function7, z10, function4), composerStartRestartGroup, 54);
            if (function7 == null) {
                composerStartRestartGroup.startReplaceGroup(254215848);
                composerStartRestartGroup.endReplaceGroup();
                navigationRailItemColors4 = navigationRailItemColors3;
                function8 = function7;
                r7 = 1;
                composableLambda = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(254215849);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*230@10466L534");
                final NavigationRailItemColors navigationRailItemColors1111119 = navigationRailItemColors3;
                final boolean z11111111118 = z9;
                final Function2<? super Composer, ? super Integer, Unit> function11111113 = function7;
                navigationRailItemColors4 = navigationRailItemColors1111119;
                function8 = function11111113;
                r7 = 1;
                ComposableLambda composableLambdaRememberComposableLambda11111111111110 = ComposableLambdaKt.rememberComposableLambda(-2056532825, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i14) {
                        ComposerKt.sourceInformation(composer3, "C231@10543L5,233@10602L198,237@10817L169:NavigationRail.kt#uh7d8r");
                        if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2056532825, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
                        }
                        ProvideContentColorTextStyleKt.m3451ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(SingleValueAnimationKt.m155animateColorAsStateeuL9pac(navigationRailItemColors1111119.m2779textColorWaAFU9c$material3(z, z11111111118), finiteAnimationSpecValue, null, null, composer3, 0, 12)), TypographyKt.getValue(NavigationRailVerticalItemTokens.INSTANCE.getLabelTextFont(), composer3, 6), function11111113, composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    private static final long invoke$lambda$0(State<Color> state) {
                        return state.getValue().m5322unboximpl();
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
                composableLambda = composableLambdaRememberComposableLambda11111111111110;
            }
            boolean z11111111119 = z9;
            mutableInteractionSource4 = mutableInteractionSource3;
            Modifier modifierM1099defaultMinSizeVpY3zN4$default1113 = SizeKt.m1099defaultMinSizeVpY3zN4$default(SelectableKt.m1339selectableO2vRcR0(modifier1115, z, mutableInteractionSource4, null, z11111111119, Role.m7335boximpl(Role.INSTANCE.m7349getTabo7Vup1c()), function1), 0.0f, NavigationRailItemHeight, r7, null);
            float f1115 = NavigationRailItemWidth;
            Modifier modifierM1121widthInVpY3zN4$default1113 = SizeKt.m1121widthInVpY3zN4$default(modifierM1099defaultMinSizeVpY3zN4$default1113, f1115, 0.0f, 2, null);
            Alignment center1113 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1113 = BoxKt.maybeCachedBoxMeasurePolicy(center1113, r7);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1121widthInVpY3zN4$default1113);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy1113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM4432constructorimpl.getInserting()) {
                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance1113 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1826939198, "C264@11812L7,261@11582L252,270@12124L7,267@11897L249,277@12430L7,283@12745L128,297@13310L237,305@13596L285,319@14147L32,320@14217L31,313@13891L368:NavigationRail.kt#uh7d8r");
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            NavigationRailItemColors navigationRailItemColors11111110 = navigationRailItemColors4;
            stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f2, MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composerStartRestartGroup, 6), 0.0f, null, null, composerStartRestartGroup, 0, 28);
            ProvidableCompositionLocal<Density> localDensity1113 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume1113 = composerStartRestartGroup.consume(localDensity1113);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Density density1113 = (Density) objConsume1113;
            jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits((density1113.mo425roundToPx0680j_4(f1115) - density1113.mo425roundToPx0680j_4(NavigationRailVerticalItemTokens.INSTANCE.m4019getActiveIndicatorWidthD9Ej5fM())) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            Unit unit1113 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474539147, "CC(remember):NavigationRail.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(mutableInteractionSource4) | composerStartRestartGroup.changed(jM5059constructorimpl);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new MappedInteractionSource(mutableInteractionSource4, jM5059constructorimpl, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MappedInteractionSource mappedInteractionSource1113 = (MappedInteractionSource) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (function8 != null) {
                composerStartRestartGroup.startReplaceGroup(-1825624334);
                ComposerKt.sourceInformation(composerStartRestartGroup, "289@13007L5");
                value = ShapesKt.getValue(NavigationRailBaselineItemTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1825528978);
                ComposerKt.sourceInformation(composerStartRestartGroup, "291@13076L5");
                value = ShapesKt.getValue(ShapeKeyTokens.CornerFull, composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposableLambda composableLambdaRememberComposableLambda11111111111111 = ComposableLambdaKt.rememberComposableLambda(455696046, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i14) {
                    ComposerKt.sourceInformation(composer3, "C298@13328L205:NavigationRail.kt#uh7d8r");
                    if (!composer3.shouldExecute((i14 & 3) != 2, i14 & 1)) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(455696046, i14, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
                    }
                    BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutIdKt.layoutId(Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource1113, RippleKt.m2846rippleH2RKhps$default(false, 0.0f, 0L, 7, null)), composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda11111111111112 = ComposableLambdaKt.rememberComposableLambda(2137606782, true, new NavigationRailKt$NavigationRailItem$1$indicator$1(stateAnimateFloatAsState, navigationRailItemColors11111110, value), composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474494379, "CC(remember):NavigationRail.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(((Number) stateAnimateFloatAsState.getValue()).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function11111114 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -474492140, "CC(remember):NavigationRail.kt#9igjgp");
            zChanged3 = composerStartRestartGroup.changed(stateAnimateFloatAsState2);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(((Number) stateAnimateFloatAsState2.getValue()).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NavigationRailItemLayout(composableLambdaRememberComposableLambda11111111111111, composableLambdaRememberComposableLambda11111111111112, composableLambdaRememberComposableLambda1111111111119, composableLambda, z11111111117, function11111114, (Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i12 >> 6)) | 438);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            navigationRailItemColors2 = navigationRailItemColors11111110;
            composer2 = composerStartRestartGroup;
            z8 = z11111111117;
            z7 = z11111111119;
            mutableInteractionSource2 = mutableInteractionSource;
            modifier2 = modifier1115;
            function6 = function8;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            mutableInteractionSource2 = mutableInteractionSource;
            z7 = z4;
            composer2 = composerStartRestartGroup;
            z8 = z5;
            function6 = function5;
            navigationRailItemColors2 = navigationRailItemColors;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NavigationRailKt.NavigationRailItem$lambda$11(z, function0, function2, modifier2, z7, function6, z8, navigationRailItemColors2, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void NavigationRailItemLayout(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final Function2<? super Composer, ? super Integer, Unit> function5, final boolean z, final Function0<Float> function0, final Function0<Float> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-759267492);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavigationRailItemLayout)N(indicatorRipple,indicator,icon,label,alwaysShowLabel,alphaAnimationProgress,sizeAnimationProgress)576@25709L2050,558@25188L2571:NavigationRail.kt#uh7d8r");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
        }
        if (!composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-759267492, i2, -1, "androidx.compose.material3.NavigationRailItemLayout (NavigationRail.kt:557)");
            }
            Modifier modifierBadgeBounds = BadgeKt.badgeBounds(Modifier.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 488409630, "CC(remember):NavigationRail.kt#9igjgp");
            int i3 = 57344 & i2;
            boolean z2 = ((3670016 & i2) == 1048576) | ((i2 & 7168) == 2048) | (i3 == 16384);
            MeasurePolicy measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || measurePolicyRememberedValue == Composer.INSTANCE.getEmpty()) {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo38measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                        Measurable measurable;
                        Placeable placeableMo6782measureBRTryo0;
                        float fCoerceAtLeast = RangesKt.coerceAtLeast(function1.invoke().floatValue(), 0.0f);
                        long jM8067copyZbe2FdA$default = Constraints.m8067copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
                        List<? extends Measurable> list2 = list;
                        int size = list2.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            Measurable measurable2 = list.get(i4);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "icon")) {
                                Placeable placeableMo6782measureBRTryo1 = measurable2.mo6782measureBRTryo0(jM8067copyZbe2FdA$default);
                                int width = placeableMo6782measureBRTryo1.getWidth() + measureScope.mo425roundToPx0680j_4(Dp.m8124constructorimpl(NavigationRailKt.IndicatorHorizontalPadding * 2.0f));
                                int iRoundToInt = MathKt.roundToInt(width * fCoerceAtLeast);
                                int height = placeableMo6782measureBRTryo1.getHeight() + measureScope.mo425roundToPx0680j_4(Dp.m8124constructorimpl((function5 == null ? NavigationRailKt.IndicatorVerticalPaddingNoLabel : NavigationRailKt.IndicatorVerticalPaddingWithLabel) * 2.0f));
                                int size2 = list2.size();
                                for (int i5 = 0; i5 < size2; i5++) {
                                    Measurable measurable3 = list.get(i5);
                                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), "indicatorRipple")) {
                                        Placeable placeableMo6782measureBRTryo2 = measurable3.mo6782measureBRTryo0(Constraints.INSTANCE.m8087fixedJhjzzOo(width, height));
                                        int size3 = list2.size();
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 >= size3) {
                                                measurable = null;
                                                break;
                                            }
                                            measurable = list.get(i6);
                                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "indicator")) {
                                                break;
                                            }
                                            i6++;
                                        }
                                        Measurable measurable4 = measurable;
                                        Placeable placeableMo6782measureBRTryo3 = measurable4 != null ? measurable4.mo6782measureBRTryo0(Constraints.INSTANCE.m8087fixedJhjzzOo(iRoundToInt, height)) : null;
                                        if (function5 != null) {
                                            int size4 = list2.size();
                                            int i7 = 0;
                                            while (true) {
                                                if (i7 < size4) {
                                                    Measurable measurable5 = list.get(i7);
                                                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable5), "label")) {
                                                        placeableMo6782measureBRTryo0 = measurable5.mo6782measureBRTryo0(jM8067copyZbe2FdA$default);
                                                        break;
                                                    }
                                                    i7++;
                                                } else {
                                                    ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
                                                    throw new KotlinNothingValueException();
                                                }
                                            }
                                        } else {
                                            placeableMo6782measureBRTryo0 = null;
                                        }
                                        if (function5 == null) {
                                            return NavigationRailKt.m2785placeIconX9ElhV4(measureScope, placeableMo6782measureBRTryo1, placeableMo6782measureBRTryo2, placeableMo6782measureBRTryo3, j);
                                        }
                                        Intrinsics.checkNotNull(placeableMo6782measureBRTryo0);
                                        return NavigationRailKt.m2786placeLabelAndIconzUg2_y0(measureScope, placeableMo6782measureBRTryo0, placeableMo6782measureBRTryo1, placeableMo6782measureBRTryo2, placeableMo6782measureBRTryo3, j, z, fCoerceAtLeast);
                                    }
                                }
                                ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
                                throw new KotlinNothingValueException();
                            }
                        }
                        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
                        throw new KotlinNothingValueException();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) measurePolicyRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierBadgeBounds);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = i2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4432constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4432constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 772983468, "C561@25271L17,562@25301L11,564@25326L50:NavigationRail.kt#uh7d8r");
            function2.invoke(composerStartRestartGroup, Integer.valueOf(i4 & 14));
            function3.invoke(composerStartRestartGroup, Integer.valueOf((i4 >> 3) & 14));
            Modifier modifierLayoutId = LayoutIdKt.layoutId(Modifier.INSTANCE, IconLayoutIdTag);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierLayoutId);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM4432constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM4432constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM4432constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM4432constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1280363716, "C564@25368L6:NavigationRail.kt#uh7d8r");
            function4.invoke(composerStartRestartGroup, Integer.valueOf((i4 >> 6) & 14));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (function5 != null) {
                composerStartRestartGroup.startReplaceGroup(773116085);
                ComposerKt.sourceInformation(composerStartRestartGroup, "568@25502L109,567@25427L250");
                Modifier modifierLayoutId2 = LayoutIdKt.layoutId(Modifier.INSTANCE, LabelLayoutIdTag);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 579131360, "CC(remember):NavigationRail.kt#9igjgp");
                boolean z3 = (i3 == 16384) | ((i4 & 458752) == 131072);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NavigationRailKt.NavigationRailItemLayout$lambda$17$lambda$15$lambda$14(z, function0, (GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId2, (Function1) objRememberedValue);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierGraphicsLayer);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM4432constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM4432constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM4432constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM4432constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -995857944, "C572@25652L7:NavigationRail.kt#uh7d8r");
                function5.invoke(composerStartRestartGroup, Integer.valueOf((i4 >> 9) & 14));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(773387087);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NavigationRailKt.NavigationRailItemLayout$lambda$18(function2, function3, function4, function5, z, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit NavigationRailItemLayout$lambda$17$lambda$15$lambda$14(boolean z, Function0 function0, GraphicsLayerScope graphicsLayerScope) {
        graphicsLayerScope.setAlpha(z ? 1.0f : ((Number) function0.invoke()).floatValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: placeIcon-X9ElhV4, reason: not valid java name */
    public static final MeasureResult m2785placeIconX9ElhV4(MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, long j) {
        final int iM8094constrainWidthK40F9xA = ConstraintsKt.m8094constrainWidthK40F9xA(j, Math.max(placeable.getWidth(), Math.max(placeable2.getWidth(), placeable3 != null ? placeable3.getWidth() : 0)));
        final int iM8093constrainHeightK40F9xA = ConstraintsKt.m8093constrainHeightK40F9xA(j, measureScope.mo425roundToPx0680j_4(NavigationRailItemHeight));
        final int width = (iM8094constrainWidthK40F9xA - placeable.getWidth()) / 2;
        final int height = (iM8093constrainHeightK40F9xA - placeable.getHeight()) / 2;
        final int width2 = (iM8094constrainWidthK40F9xA - placeable2.getWidth()) / 2;
        final int height2 = (iM8093constrainHeightK40F9xA - placeable2.getHeight()) / 2;
        return MeasureScope.layout$default(measureScope, iM8094constrainWidthK40F9xA, iM8093constrainHeightK40F9xA, null, new Function1() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationRailKt.placeIcon_X9ElhV4$lambda$20(placeable3, placeable, width, height, placeable2, width2, height2, iM8094constrainWidthK40F9xA, iM8093constrainHeightK40F9xA, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    static final Unit placeIcon_X9ElhV4$lambda$20(Placeable placeable, Placeable placeable2, int i, int i2, Placeable placeable3, int i3, int i4, int i5, int i6, Placeable.PlacementScope placementScope) {
        if (placeable != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, (i5 - placeable.getWidth()) / 2, (i6 - placeable.getHeight()) / 2, 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i, i2, 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, i3, i4, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: placeLabelAndIcon-zUg2_y0, reason: not valid java name */
    public static final MeasureResult m2786placeLabelAndIconzUg2_y0(final MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, final Placeable placeable4, long j, final boolean z, final float f) {
        float height = placeable2.getHeight();
        float f2 = IndicatorVerticalPaddingWithLabel;
        float f3 = height + measureScope.mo431toPx0680j_4(f2);
        float f4 = NavigationRailItemVerticalPadding;
        float f5 = f3 + measureScope.mo431toPx0680j_4(f4) + placeable.getHeight();
        final float fCoerceAtLeast = RangesKt.coerceAtLeast((Constraints.m8078getMinHeightimpl(j) - f5) / 2.0f, measureScope.mo431toPx0680j_4(f2));
        float f6 = f5 + (fCoerceAtLeast * 2.0f);
        final float height2 = ((z ? fCoerceAtLeast : (f6 - placeable2.getHeight()) / 2.0f) - fCoerceAtLeast) * (1.0f - f);
        final float height3 = placeable2.getHeight() + fCoerceAtLeast + measureScope.mo431toPx0680j_4(f2) + measureScope.mo431toPx0680j_4(f4);
        final int iM8094constrainWidthK40F9xA = ConstraintsKt.m8094constrainWidthK40F9xA(j, Math.max(placeable2.getWidth(), Math.max(placeable.getWidth(), placeable4 != null ? placeable4.getWidth() : 0)));
        final int width = (iM8094constrainWidthK40F9xA - placeable.getWidth()) / 2;
        final int width2 = (iM8094constrainWidthK40F9xA - placeable2.getWidth()) / 2;
        final int width3 = (iM8094constrainWidthK40F9xA - placeable3.getWidth()) / 2;
        final float f7 = fCoerceAtLeast - measureScope.mo431toPx0680j_4(f2);
        return MeasureScope.layout$default(measureScope, iM8094constrainWidthK40F9xA, MathKt.roundToInt(f6), null, new Function1() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationRailKt.placeLabelAndIcon_zUg2_y0$lambda$22(placeable4, z, f, placeable, width, height3, height2, placeable2, width2, fCoerceAtLeast, placeable3, width3, f7, iM8094constrainWidthK40F9xA, measureScope, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    static final Unit placeLabelAndIcon_zUg2_y0$lambda$22(Placeable placeable, boolean z, float f, Placeable placeable2, int i, float f2, float f3, Placeable placeable3, int i2, float f4, Placeable placeable4, int i3, float f5, int i4, MeasureScope measureScope, Placeable.PlacementScope placementScope) {
        if (placeable != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, (i4 - placeable.getWidth()) / 2, MathKt.roundToInt((f4 - measureScope.mo431toPx0680j_4(IndicatorVerticalPaddingWithLabel)) + f3), 0.0f, 4, null);
        }
        if (z || f != 0.0f) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i, MathKt.roundToInt(f2 + f3), 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, i2, MathKt.roundToInt(f4 + f3), 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, i3, MathKt.roundToInt(f5 + f3), 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public static final float getNavigationRailVerticalPadding() {
        return NavigationRailVerticalPadding;
    }

    public static final float getNavigationRailItemWidth() {
        return NavigationRailItemWidth;
    }

    public static final float getNavigationRailItemHeight() {
        return NavigationRailItemHeight;
    }

    public static final float getNavigationRailItemVerticalPadding() {
        return NavigationRailItemVerticalPadding;
    }

    public static final ProvidableCompositionLocal<NavigationRailOverride> getLocalNavigationRailOverride() {
        return LocalNavigationRailOverride;
    }
}
