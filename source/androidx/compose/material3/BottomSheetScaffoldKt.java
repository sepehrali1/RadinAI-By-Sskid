package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.DraggableAnchors;
import androidx.compose.material3.internal.DraggableAnchorsConfig;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.profileinstaller.ProfileVerifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u0087\u0002\u0010\u0000\u001a\u00020\u00012\u001c\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\f2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016¢\u0006\u0002\b\u00052\u0019\b\u0002\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00112\b\b\u0002\u0010\u001d\u001a\u00020\u00112\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b \u0010!\u001a!\u0010\"\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u001bH\u0007¢\u0006\u0002\u0010&\u001a7\u0010'\u001a\u00020$2\b\b\u0002\u0010(\u001a\u00020)2\u0014\b\u0002\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0002\u0010+\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010,\u001a\u008a\u0001\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0013\u00103\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016¢\u0006\u0002\b\u00052\u001c\u0010\u001e\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0004\b4\u00105\u001aq\u00106\u001a\u00020\u00012\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016¢\u0006\u0002\b\u00052\u0011\u00107\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u00052\u0011\u00108\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u00052\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u00052\f\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00162\u0006\u0010;\u001a\u00020$H\u0003¢\u0006\u0002\u0010<\u001a\u0014\u0010=\u001a\u00020\b*\u00020\b2\u0006\u0010.\u001a\u00020$H\u0000\u001a\u0014\u0010>\u001a\u00020\b*\u00020\b2\u0006\u0010.\u001a\u00020$H\u0000¨\u0006?"}, d2 = {"BottomSheetScaffold", "", "sheetContent", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "scaffoldState", "Landroidx/compose/material3/BottomSheetScaffoldState;", "sheetPeekHeight", "Landroidx/compose/ui/unit/Dp;", "sheetMaxWidth", "sheetShape", "Landroidx/compose/ui/graphics/Shape;", "sheetContainerColor", "Landroidx/compose/ui/graphics/Color;", "sheetContentColor", "sheetTonalElevation", "sheetShadowElevation", "sheetDragHandle", "Lkotlin/Function0;", "sheetSwipeEnabled", "", "topBar", "snackbarHost", "Landroidx/compose/material3/SnackbarHostState;", "containerColor", "contentColor", "content", "Landroidx/compose/foundation/layout/PaddingValues;", "BottomSheetScaffold-sdMYb0k", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/BottomSheetScaffoldState;FFLandroidx/compose/ui/graphics/Shape;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "rememberBottomSheetScaffoldState", "bottomSheetState", "Landroidx/compose/material3/SheetState;", "snackbarHostState", "(Landroidx/compose/material3/SheetState;Landroidx/compose/material3/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/BottomSheetScaffoldState;", "rememberStandardBottomSheetState", "initialValue", "Landroidx/compose/material3/SheetValue;", "confirmValueChange", "skipHiddenState", "(Landroidx/compose/material3/SheetValue;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SheetState;", "StandardBottomSheet", "state", "peekHeight", "shape", "tonalElevation", "shadowElevation", "dragHandle", "StandardBottomSheet-w7I5h1o", "(Landroidx/compose/material3/SheetState;FFZLandroidx/compose/ui/graphics/Shape;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BottomSheetScaffoldLayout", "body", "bottomSheet", "sheetOffset", "", "sheetState", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/SheetState;Landroidx/compose/runtime/Composer;I)V", "verticalScaleUp", "verticalScaleDown", "material3"}, k = 2, mv = {2, 0, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class BottomSheetScaffoldKt {

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SheetValue.values().length];
            try {
                iArr[SheetValue.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SheetValue.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SheetValue.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit BottomSheetScaffoldLayout$lambda$16(Function2 function2, Function2 function3, Function2 function4, Function2 function5, Function0 function0, SheetState sheetState, int i, Composer composer, int i2) {
        BottomSheetScaffoldLayout(function2, function3, function4, function5, function0, sheetState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit BottomSheetScaffold_sdMYb0k$lambda$1(Function3 function3, Modifier modifier, BottomSheetScaffoldState bottomSheetScaffoldState, float f, float f2, Shape shape, long j, long j2, float f3, float f4, Function2 function2, boolean z, Function2 function4, Function3 function5, long j3, long j4, Function3 function6, int i, int i2, int i3, Composer composer, int i4) {
        m2196BottomSheetScaffoldsdMYb0k(function3, modifier, bottomSheetScaffoldState, f, f2, shape, j, j2, f3, f4, function2, z, function4, function5, j3, j4, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    static final Unit StandardBottomSheet_w7I5h1o$lambda$14(SheetState sheetState, float f, float f2, boolean z, Shape shape, long j, long j2, float f3, float f4, Function2 function2, Function3 function3, int i, int i2, Composer composer, int i3) {
        m2197StandardBottomSheetw7I5h1o(sheetState, f, f2, z, shape, j, j2, f3, f4, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    static final boolean rememberStandardBottomSheetState$lambda$5$lambda$4(SheetValue sheetValue) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0130  */
    /* JADX WARN: Code duplicated, block: B:104:0x013a  */
    /* JADX WARN: Code duplicated, block: B:105:0x013d  */
    /* JADX WARN: Code duplicated, block: B:110:0x014a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0151  */
    /* JADX WARN: Code duplicated, block: B:113:0x0155  */
    /* JADX WARN: Code duplicated, block: B:115:0x015f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0162  */
    /* JADX WARN: Code duplicated, block: B:118:0x0167  */
    /* JADX WARN: Code duplicated, block: B:121:0x0171  */
    /* JADX WARN: Code duplicated, block: B:122:0x0176  */
    /* JADX WARN: Code duplicated, block: B:124:0x017a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0184  */
    /* JADX WARN: Code duplicated, block: B:127:0x0187  */
    /* JADX WARN: Code duplicated, block: B:129:0x018c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0196  */
    /* JADX WARN: Code duplicated, block: B:133:0x0199  */
    /* JADX WARN: Code duplicated, block: B:135:0x019f  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:140:0x01af  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:160:0x01eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:167:0x0201  */
    /* JADX WARN: Code duplicated, block: B:170:0x020a  */
    /* JADX WARN: Code duplicated, block: B:172:0x020f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0215  */
    /* JADX WARN: Code duplicated, block: B:176:0x021a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0220  */
    /* JADX WARN: Code duplicated, block: B:180:0x0226  */
    /* JADX WARN: Code duplicated, block: B:181:0x0229  */
    /* JADX WARN: Code duplicated, block: B:185:0x0238  */
    /* JADX WARN: Code duplicated, block: B:189:0x0245  */
    /* JADX WARN: Code duplicated, block: B:192:0x024e  */
    /* JADX WARN: Code duplicated, block: B:194:0x025e  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:218:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:221:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:224:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:226:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:229:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:232:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:235:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:237:0x0300  */
    /* JADX WARN: Code duplicated, block: B:238:0x0306  */
    /* JADX WARN: Code duplicated, block: B:240:0x030a  */
    /* JADX WARN: Code duplicated, block: B:241:0x0311  */
    /* JADX WARN: Code duplicated, block: B:243:0x0315  */
    /* JADX WARN: Code duplicated, block: B:244:0x031c  */
    /* JADX WARN: Code duplicated, block: B:246:0x0320  */
    /* JADX WARN: Code duplicated, block: B:247:0x0323  */
    /* JADX WARN: Code duplicated, block: B:249:0x0327  */
    /* JADX WARN: Code duplicated, block: B:250:0x032a  */
    /* JADX WARN: Code duplicated, block: B:252:0x032e  */
    /* JADX WARN: Code duplicated, block: B:253:0x0335  */
    /* JADX WARN: Code duplicated, block: B:256:0x033b  */
    /* JADX WARN: Code duplicated, block: B:257:0x034f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0359  */
    /* JADX WARN: Code duplicated, block: B:261:0x0366  */
    /* JADX WARN: Code duplicated, block: B:265:0x0377  */
    /* JADX WARN: Code duplicated, block: B:268:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:271:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:272:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:275:0x0411  */
    /* JADX WARN: Code duplicated, block: B:277:0x041f  */
    /* JADX WARN: Code duplicated, block: B:280:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:282:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:285:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x0101  */
    /* JADX WARN: Code duplicated, block: B:89:0x010b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0110  */
    /* JADX WARN: Code duplicated, block: B:92:0x0116  */
    /* JADX WARN: Code duplicated, block: B:94:0x011c  */
    /* JADX WARN: Code duplicated, block: B:95:0x011f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0129  */
    /* JADX INFO: renamed from: BottomSheetScaffold-sdMYb0k, reason: not valid java name */
    public static final void m2196BottomSheetScaffoldsdMYb0k(final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Modifier modifier, BottomSheetScaffoldState bottomSheetScaffoldState, float f, float f2, Shape shape, long j, long j2, float f3, float f4, Function2<? super Composer, ? super Integer, Unit> function2, boolean z, Function2<? super Composer, ? super Integer, Unit> function4, Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function5, long j3, long j4, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function6, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        BottomSheetScaffoldState bottomSheetScaffoldState2;
        int i5;
        float fM2194getSheetPeekHeightD9Ej5fM;
        int i6;
        int i7;
        int i8;
        float fM2193getSheetMaxWidthD9Ej5fM;
        int i9;
        Shape expandedShape;
        long containerColor;
        long jM2346contentColorForek8zF_U;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z2;
        final Modifier modifier2;
        final Function2<? super Composer, ? super Integer, Unit> function7;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function8;
        final long j5;
        final long j6;
        final float f5;
        final float f6;
        final Shape shape2;
        final long j7;
        final BottomSheetScaffoldState bottomSheetScaffoldState3;
        final long j8;
        final float f7;
        final float f8;
        final boolean z3;
        final Function2<? super Composer, ? super Integer, Unit> function9;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        BottomSheetScaffoldState bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
        float fM8124constructorimpl;
        float fM2191getElevationD9Ej5fM;
        Function2<? super Composer, ? super Integer, Unit> lambda$1392012807$material3;
        boolean z4;
        Function2<? super Composer, ? super Integer, Unit> function10;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> lambda$1768941633$material3;
        long surface;
        long j9;
        long j10;
        int i28;
        Modifier modifier3;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM4432constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int i29;
        int i30;
        int i31;
        int i32;
        Composer composerStartRestartGroup = composer.startRestartGroup(920075480);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(BottomSheetScaffold)N(sheetContent,modifier,scaffoldState,sheetPeekHeight:c#ui.unit.Dp,sheetMaxWidth:c#ui.unit.Dp,sheetShape,sheetContainerColor:c#ui.graphics.Color,sheetContentColor:c#ui.graphics.Color,sheetTonalElevation:c#ui.unit.Dp,sheetShadowElevation:c#ui.unit.Dp,sheetDragHandle,sheetSwipeEnabled,topBar,snackbarHost,containerColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,content)136@7263L1424:BottomSheetScaffold.kt#uh7d8r");
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(function3) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i33 = i3 & 2;
        if (i33 == 0) {
            if ((i & 48) == 0) {
                i4 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i3 & 4) == 0) {
                    bottomSheetScaffoldState2 = bottomSheetScaffoldState;
                    int i34 = composerStartRestartGroup.changed(bottomSheetScaffoldState2) ? 256 : 128;
                    i4 |= i34;
                } else {
                    bottomSheetScaffoldState2 = bottomSheetScaffoldState;
                }
                i4 |= i34;
            } else {
                bottomSheetScaffoldState2 = bottomSheetScaffoldState;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    fM2194getSheetPeekHeightD9Ej5fM = f;
                    if (composerStartRestartGroup.changed(fM2194getSheetPeekHeightD9Ej5fM)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                i8 = 8192;
                if (i7 != 0) {
                    if ((i & 24576) == 0) {
                        fM2193getSheetMaxWidthD9Ej5fM = f2;
                        if (composerStartRestartGroup.changed(fM2193getSheetMaxWidthD9Ej5fM)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        expandedShape = shape;
                        if ((i3 & 32) == 0 || !composerStartRestartGroup.changed(expandedShape)) {
                            i32 = 65536;
                        } else {
                            i32 = 131072;
                        }
                        i4 |= i32;
                    } else {
                        expandedShape = shape;
                    }
                    if ((i & 1572864) == 0) {
                        containerColor = j;
                        if ((i3 & 64) == 0 || !composerStartRestartGroup.changed(containerColor)) {
                            i31 = 524288;
                        } else {
                            i31 = 1048576;
                        }
                        i4 |= i31;
                    } else {
                        containerColor = j;
                    }
                    if ((i & 12582912) == 0) {
                        jM2346contentColorForek8zF_U = j2;
                        if ((i3 & 128) == 0 || !composerStartRestartGroup.changed(jM2346contentColorForek8zF_U)) {
                            i30 = 4194304;
                        } else {
                            i30 = 8388608;
                        }
                        i4 |= i30;
                    } else {
                        jM2346contentColorForek8zF_U = j2;
                    }
                    i10 = i3 & 256;
                    if (i10 != 0) {
                        i4 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(f3)) {
                            i11 = 67108864;
                        } else {
                            i11 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i4 |= i11;
                    }
                    i12 = i3 & 512;
                    if (i12 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(f4)) {
                                i13 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i13 = GroupFlagsKt.IsMovableContentFlag;
                            }
                            i4 |= i13;
                        }
                        i14 = i3 & 1024;
                        if (i14 != 0) {
                            i15 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerStartRestartGroup.changedInstance(function2)) {
                                i16 = 4;
                            } else {
                                i16 = 2;
                            }
                            i15 = i2 | i16;
                        } else {
                            i15 = i2;
                        }
                        i17 = i3 & 2048;
                        if (i17 != 0) {
                            i15 |= 48;
                        } else if ((i2 & 48) != 0) {
                            if (composerStartRestartGroup.changed(z)) {
                                i18 = 32;
                            } else {
                                i18 = 16;
                            }
                            i15 |= i18;
                        }
                        i19 = i15;
                        i20 = i3 & 4096;
                        if (i20 != 0) {
                            i22 = i19 | 384;
                        } else {
                            i21 = i19;
                            if ((i2 & 384) != 0) {
                                if (composerStartRestartGroup.changedInstance(function4)) {
                                    i23 = 256;
                                } else {
                                    i23 = 128;
                                }
                                i21 |= i23;
                            }
                            i22 = i21;
                        }
                        i24 = i3 & 8192;
                        if (i24 != 0) {
                            i26 = i22 | 3072;
                        } else {
                            i25 = i22;
                            if ((i2 & 3072) == 0) {
                                i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                            } else {
                                i26 = i25;
                            }
                        }
                        if ((i2 & 24576) != 0) {
                            if ((i3 & 16384) == 0 && composerStartRestartGroup.changed(j3)) {
                                i8 = 16384;
                            }
                            i26 |= i8;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0 || !composerStartRestartGroup.changed(j4)) {
                                i29 = 65536;
                            } else {
                                i29 = 131072;
                            }
                            i26 |= i29;
                        }
                        if ((i3 & 65536) != 0) {
                            i26 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i27 = 1048576;
                            } else {
                                i27 = 524288;
                            }
                            i26 |= i27;
                        }
                        if ((306783379 & i4) == 306783378 || (i26 & 599187) != 599186) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i33 != 0) {
                                    companion = Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if ((i3 & 4) != 0) {
                                    bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                    i4 &= -897;
                                } else {
                                    bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                                }
                                if (i5 != 0) {
                                    fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                                }
                                if (i7 != 0) {
                                    fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                                }
                                if ((i3 & 32) != 0) {
                                    expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                                    i4 &= -458753;
                                }
                                if ((i3 & 64) != 0) {
                                    containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                                    i4 &= -3670017;
                                }
                                if ((i3 & 128) != 0) {
                                    jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                                    i4 &= -29360129;
                                }
                                if (i10 != 0) {
                                    fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                                } else {
                                    fM8124constructorimpl = f3;
                                }
                                if (i12 != 0) {
                                    fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                                } else {
                                    fM2191getElevationD9Ej5fM = f4;
                                }
                                if (i14 != 0) {
                                    lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                                } else {
                                    lambda$1392012807$material3 = function2;
                                }
                                if (i17 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i20 != 0) {
                                    function10 = null;
                                } else {
                                    function10 = function4;
                                }
                                if (i24 != 0) {
                                    lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                                } else {
                                    lambda$1768941633$material3 = function5;
                                }
                                if ((i3 & 16384) != 0) {
                                    i26 &= -57345;
                                    surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                                } else {
                                    surface = j3;
                                }
                                if ((32768 & i3) != 0) {
                                    long jM2346contentColorForek8zF_U2 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                                    i26 &= -458753;
                                    j9 = jM2346contentColorForek8zF_U2;
                                } else {
                                    j9 = j4;
                                }
                                j10 = surface;
                                i28 = i26;
                                modifier3 = companion;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 4) != 0) {
                                    i4 &= -897;
                                }
                                if ((i3 & 32) != 0) {
                                    i4 &= -458753;
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                }
                                if ((i3 & 128) != 0) {
                                    i4 &= -29360129;
                                }
                                if ((i3 & 16384) != 0) {
                                    i26 &= -57345;
                                }
                                if ((32768 & i3) != 0) {
                                    i26 &= -458753;
                                }
                                modifier3 = modifier;
                                fM2191getElevationD9Ej5fM = f4;
                                lambda$1392012807$material3 = function2;
                                z4 = z;
                                function10 = function4;
                                lambda$1768941633$material3 = function5;
                                j10 = j3;
                                j9 = j4;
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                                i28 = i26;
                                fM8124constructorimpl = f3;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                            }
                            long j11 = j10;
                            Modifier modifierM285backgroundbw27NRU$default = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j11, null, 2, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            Modifier modifier4 = modifier3;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            float f9 = fM2194getSheetPeekHeightD9Ej5fM;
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f9, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f5 = f9;
                            f6 = fM2193getSheetMaxWidthD9Ej5fM;
                            bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                            shape2 = expandedShape;
                            j7 = containerColor;
                            f7 = fM8124constructorimpl;
                            f8 = fM2191getElevationD9Ej5fM;
                            j8 = jM2346contentColorForek8zF_U;
                            modifier2 = modifier4;
                            function8 = lambda$1768941633$material3;
                            j5 = j11;
                            function7 = lambda$1392012807$material3;
                            function9 = function10;
                            z3 = z4;
                            j6 = j9;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            modifier2 = modifier;
                            function7 = function2;
                            function8 = function5;
                            j5 = j3;
                            j6 = j4;
                            f5 = fM2194getSheetPeekHeightD9Ej5fM;
                            f6 = fM2193getSheetMaxWidthD9Ej5fM;
                            shape2 = expandedShape;
                            j7 = containerColor;
                            bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                            j8 = jM2346contentColorForek8zF_U;
                            f7 = f3;
                            f8 = f4;
                            z3 = z;
                            function9 = function4;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i14 = i3 & 1024;
                    if (i14 != 0) {
                        i15 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i16 = 4;
                        } else {
                            i16 = 2;
                        }
                        i15 = i2 | i16;
                    } else {
                        i15 = i2;
                    }
                    i17 = i3 & 2048;
                    if (i17 != 0) {
                        i15 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i15 |= i18;
                    }
                    i19 = i15;
                    i20 = i3 & 4096;
                    if (i20 != 0) {
                        i22 = i19 | 384;
                    } else {
                        i21 = i19;
                        if ((i2 & 384) != 0) {
                            if (composerStartRestartGroup.changedInstance(function4)) {
                                i23 = 256;
                            } else {
                                i23 = 128;
                            }
                            i21 |= i23;
                        }
                        i22 = i21;
                    }
                    i24 = i3 & 8192;
                    if (i24 != 0) {
                        i26 = i22 | 3072;
                    } else {
                        i25 = i22;
                        if ((i2 & 3072) == 0) {
                            i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i8 = 16384;
                        }
                        i26 |= i8;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i29 = 65536;
                        } else {
                            i29 = 65536;
                        }
                        i26 |= i29;
                    }
                    if ((i3 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i27 = 1048576;
                        } else {
                            i27 = 524288;
                        }
                        i26 |= i27;
                    }
                    if ((306783379 & i4) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                        if ((i & 1) != 0) {
                            if (i33 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if ((i3 & 4) != 0) {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                            }
                            if (i5 != 0) {
                                fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                            }
                            if (i7 != 0) {
                                fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                            }
                            if ((i3 & 32) != 0) {
                                expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                                i4 &= -458753;
                            }
                            if ((i3 & 64) != 0) {
                                containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                                i4 &= -3670017;
                            }
                            if ((i3 & 128) != 0) {
                                jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            }
                            if (i10 != 0) {
                                fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                            } else {
                                fM8124constructorimpl = f3;
                            }
                            if (i12 != 0) {
                                fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                            } else {
                                fM2191getElevationD9Ej5fM = f4;
                            }
                            if (i14 != 0) {
                                lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                            } else {
                                lambda$1392012807$material3 = function2;
                            }
                            if (i17 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i20 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i24 != 0) {
                                lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                            } else {
                                lambda$1768941633$material3 = function5;
                            }
                            if ((i3 & 16384) != 0) {
                                i26 &= -57345;
                                surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                            } else {
                                surface = j3;
                            }
                            if ((32768 & i3) != 0) {
                                long jM2346contentColorForek8zF_U3 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                                i26 &= -458753;
                                j9 = jM2346contentColorForek8zF_U3;
                            } else {
                                j9 = j4;
                            }
                            j10 = surface;
                            i28 = i26;
                            modifier3 = companion;
                        } else {
                            if (i33 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if ((i3 & 4) != 0) {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                            }
                            if (i5 != 0) {
                                fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                            }
                            if (i7 != 0) {
                                fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                            }
                            if ((i3 & 32) != 0) {
                                expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                                i4 &= -458753;
                            }
                            if ((i3 & 64) != 0) {
                                containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                                i4 &= -3670017;
                            }
                            if ((i3 & 128) != 0) {
                                jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            }
                            if (i10 != 0) {
                                fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                            } else {
                                fM8124constructorimpl = f3;
                            }
                            if (i12 != 0) {
                                fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                            } else {
                                fM2191getElevationD9Ej5fM = f4;
                            }
                            if (i14 != 0) {
                                lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                            } else {
                                lambda$1392012807$material3 = function2;
                            }
                            if (i17 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i20 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i24 != 0) {
                                lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                            } else {
                                lambda$1768941633$material3 = function5;
                            }
                            if ((i3 & 16384) != 0) {
                                i26 &= -57345;
                                surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                            } else {
                                surface = j3;
                            }
                            if ((32768 & i3) != 0) {
                                long jM2346contentColorForek8zF_U4 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                                i26 &= -458753;
                                j9 = jM2346contentColorForek8zF_U4;
                            } else {
                                j9 = j4;
                            }
                            j10 = surface;
                            i28 = i26;
                            modifier3 = companion;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                        }
                        long j12 = j10;
                        Modifier modifierM285backgroundbw27NRU$default2 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j12, null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        Modifier modifier5 = modifier3;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        float f10 = fM2194getSheetPeekHeightD9Ej5fM;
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                        CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f10, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f10;
                        f6 = fM2193getSheetMaxWidthD9Ej5fM;
                        bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                        shape2 = expandedShape;
                        j7 = containerColor;
                        f7 = fM8124constructorimpl;
                        f8 = fM2191getElevationD9Ej5fM;
                        j8 = jM2346contentColorForek8zF_U;
                        modifier2 = modifier5;
                        function8 = lambda$1768941633$material3;
                        j5 = j12;
                        function7 = lambda$1392012807$material3;
                        function9 = function10;
                        z3 = z4;
                        j6 = j9;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier2 = modifier;
                        function7 = function2;
                        function8 = function5;
                        j5 = j3;
                        j6 = j4;
                        f5 = fM2194getSheetPeekHeightD9Ej5fM;
                        f6 = fM2193getSheetMaxWidthD9Ej5fM;
                        shape2 = expandedShape;
                        j7 = containerColor;
                        bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                        j8 = jM2346contentColorForek8zF_U;
                        f7 = f3;
                        f8 = f4;
                        z3 = z;
                        function9 = function4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                fM2193getSheetMaxWidthD9Ej5fM = f2;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    expandedShape = shape;
                    if ((i3 & 32) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i4 |= i32;
                } else {
                    expandedShape = shape;
                }
                if ((i & 1572864) == 0) {
                    containerColor = j;
                    if ((i3 & 64) == 0) {
                        i31 = 524288;
                    } else {
                        i31 = 524288;
                    }
                    i4 |= i31;
                } else {
                    containerColor = j;
                }
                if ((i & 12582912) == 0) {
                    jM2346contentColorForek8zF_U = j2;
                    if ((i3 & 128) == 0) {
                        i30 = 4194304;
                    } else {
                        i30 = 4194304;
                    }
                    i4 |= i30;
                } else {
                    jM2346contentColorForek8zF_U = j2;
                }
                i10 = i3 & 256;
                if (i10 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f3)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 512;
                if (i12 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i13 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i13 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 1024;
                    if (i14 != 0) {
                        i15 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i16 = 4;
                        } else {
                            i16 = 2;
                        }
                        i15 = i2 | i16;
                    } else {
                        i15 = i2;
                    }
                    i17 = i3 & 2048;
                    if (i17 != 0) {
                        i15 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i15 |= i18;
                    }
                    i19 = i15;
                    i20 = i3 & 4096;
                    if (i20 != 0) {
                        i22 = i19 | 384;
                    } else {
                        i21 = i19;
                        if ((i2 & 384) != 0) {
                            if (composerStartRestartGroup.changedInstance(function4)) {
                                i23 = 256;
                            } else {
                                i23 = 128;
                            }
                            i21 |= i23;
                        }
                        i22 = i21;
                    }
                    i24 = i3 & 8192;
                    if (i24 != 0) {
                        i26 = i22 | 3072;
                    } else {
                        i25 = i22;
                        if ((i2 & 3072) == 0) {
                            i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i8 = 16384;
                        }
                        i26 |= i8;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i29 = 65536;
                        } else {
                            i29 = 65536;
                        }
                        i26 |= i29;
                    }
                    if ((i3 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i27 = 1048576;
                        } else {
                            i27 = 524288;
                        }
                        i26 |= i27;
                    }
                    if ((306783379 & i4) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                        if ((i & 1) != 0) {
                            if (i33 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if ((i3 & 4) != 0) {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                            }
                            if (i5 != 0) {
                                fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                            }
                            if (i7 != 0) {
                                fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                            }
                            if ((i3 & 32) != 0) {
                                expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                                i4 &= -458753;
                            }
                            if ((i3 & 64) != 0) {
                                containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                                i4 &= -3670017;
                            }
                            if ((i3 & 128) != 0) {
                                jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            }
                            if (i10 != 0) {
                                fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                            } else {
                                fM8124constructorimpl = f3;
                            }
                            if (i12 != 0) {
                                fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                            } else {
                                fM2191getElevationD9Ej5fM = f4;
                            }
                            if (i14 != 0) {
                                lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                            } else {
                                lambda$1392012807$material3 = function2;
                            }
                            if (i17 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i20 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i24 != 0) {
                                lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                            } else {
                                lambda$1768941633$material3 = function5;
                            }
                            if ((i3 & 16384) != 0) {
                                i26 &= -57345;
                                surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                            } else {
                                surface = j3;
                            }
                            if ((32768 & i3) != 0) {
                                long jM2346contentColorForek8zF_U5 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                                i26 &= -458753;
                                j9 = jM2346contentColorForek8zF_U5;
                            } else {
                                j9 = j4;
                            }
                            j10 = surface;
                            i28 = i26;
                            modifier3 = companion;
                        } else {
                            if (i33 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if ((i3 & 4) != 0) {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                            }
                            if (i5 != 0) {
                                fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                            }
                            if (i7 != 0) {
                                fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                            }
                            if ((i3 & 32) != 0) {
                                expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                                i4 &= -458753;
                            }
                            if ((i3 & 64) != 0) {
                                containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                                i4 &= -3670017;
                            }
                            if ((i3 & 128) != 0) {
                                jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            }
                            if (i10 != 0) {
                                fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                            } else {
                                fM8124constructorimpl = f3;
                            }
                            if (i12 != 0) {
                                fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                            } else {
                                fM2191getElevationD9Ej5fM = f4;
                            }
                            if (i14 != 0) {
                                lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                            } else {
                                lambda$1392012807$material3 = function2;
                            }
                            if (i17 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i20 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i24 != 0) {
                                lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                            } else {
                                lambda$1768941633$material3 = function5;
                            }
                            if ((i3 & 16384) != 0) {
                                i26 &= -57345;
                                surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                            } else {
                                surface = j3;
                            }
                            if ((32768 & i3) != 0) {
                                long jM2346contentColorForek8zF_U6 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                                i26 &= -458753;
                                j9 = jM2346contentColorForek8zF_U6;
                            } else {
                                j9 = j4;
                            }
                            j10 = surface;
                            i28 = i26;
                            modifier3 = companion;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                        }
                        long j13 = j10;
                        Modifier modifierM285backgroundbw27NRU$default3 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j13, null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        Modifier modifier6 = modifier3;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default3);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        float f11 = fM2194getSheetPeekHeightD9Ej5fM;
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                        CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f11, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f11;
                        f6 = fM2193getSheetMaxWidthD9Ej5fM;
                        bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                        shape2 = expandedShape;
                        j7 = containerColor;
                        f7 = fM8124constructorimpl;
                        f8 = fM2191getElevationD9Ej5fM;
                        j8 = jM2346contentColorForek8zF_U;
                        modifier2 = modifier6;
                        function8 = lambda$1768941633$material3;
                        j5 = j13;
                        function7 = lambda$1392012807$material3;
                        function9 = function10;
                        z3 = z4;
                        j6 = j9;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier2 = modifier;
                        function7 = function2;
                        function8 = function5;
                        j5 = j3;
                        j6 = j4;
                        f5 = fM2194getSheetPeekHeightD9Ej5fM;
                        f6 = fM2193getSheetMaxWidthD9Ej5fM;
                        shape2 = expandedShape;
                        j7 = containerColor;
                        bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                        j8 = jM2346contentColorForek8zF_U;
                        f7 = f3;
                        f8 = f4;
                        z3 = z;
                        function9 = function4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i14 = i3 & 1024;
                if (i14 != 0) {
                    i15 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i2 | i16;
                } else {
                    i15 = i2;
                }
                i17 = i3 & 2048;
                if (i17 != 0) {
                    i15 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i15 |= i18;
                }
                i19 = i15;
                i20 = i3 & 4096;
                if (i20 != 0) {
                    i22 = i19 | 384;
                } else {
                    i21 = i19;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i21 |= i23;
                    }
                    i22 = i21;
                }
                i24 = i3 & 8192;
                if (i24 != 0) {
                    i26 = i22 | 3072;
                } else {
                    i25 = i22;
                    if ((i2 & 3072) == 0) {
                        i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                    } else {
                        i26 = i25;
                    }
                }
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i8 = 16384;
                    }
                    i26 |= i8;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i29 = 65536;
                    } else {
                        i29 = 65536;
                    }
                    i26 |= i29;
                }
                if ((i3 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i26 |= i27;
                }
                if ((306783379 & i4) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                    if ((i & 1) != 0) {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U7 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U7;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    } else {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U8 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U8;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                    }
                    long j14 = j10;
                    Modifier modifierM285backgroundbw27NRU$default4 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j14, null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    Modifier modifier7 = modifier3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    float f12 = fM2194getSheetPeekHeightD9Ej5fM;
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                    CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f12, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f12;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    f7 = fM8124constructorimpl;
                    f8 = fM2191getElevationD9Ej5fM;
                    j8 = jM2346contentColorForek8zF_U;
                    modifier2 = modifier7;
                    function8 = lambda$1768941633$material3;
                    j5 = j14;
                    function7 = lambda$1392012807$material3;
                    function9 = function10;
                    z3 = z4;
                    j6 = j9;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier2 = modifier;
                    function7 = function2;
                    function8 = function5;
                    j5 = j3;
                    j6 = j4;
                    f5 = fM2194getSheetPeekHeightD9Ej5fM;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                    j8 = jM2346contentColorForek8zF_U;
                    f7 = f3;
                    f8 = f4;
                    z3 = z;
                    function9 = function4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            fM2194getSheetPeekHeightD9Ej5fM = f;
            i7 = i3 & 16;
            i8 = 8192;
            if (i7 != 0) {
                if ((i & 24576) == 0) {
                    fM2193getSheetMaxWidthD9Ej5fM = f2;
                    if (composerStartRestartGroup.changed(fM2193getSheetMaxWidthD9Ej5fM)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    expandedShape = shape;
                    if ((i3 & 32) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i4 |= i32;
                } else {
                    expandedShape = shape;
                }
                if ((i & 1572864) == 0) {
                    containerColor = j;
                    if ((i3 & 64) == 0) {
                        i31 = 524288;
                    } else {
                        i31 = 524288;
                    }
                    i4 |= i31;
                } else {
                    containerColor = j;
                }
                if ((i & 12582912) == 0) {
                    jM2346contentColorForek8zF_U = j2;
                    if ((i3 & 128) == 0) {
                        i30 = 4194304;
                    } else {
                        i30 = 4194304;
                    }
                    i4 |= i30;
                } else {
                    jM2346contentColorForek8zF_U = j2;
                }
                i10 = i3 & 256;
                if (i10 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f3)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 512;
                if (i12 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i13 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i13 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 1024;
                    if (i14 != 0) {
                        i15 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i16 = 4;
                        } else {
                            i16 = 2;
                        }
                        i15 = i2 | i16;
                    } else {
                        i15 = i2;
                    }
                    i17 = i3 & 2048;
                    if (i17 != 0) {
                        i15 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i15 |= i18;
                    }
                    i19 = i15;
                    i20 = i3 & 4096;
                    if (i20 != 0) {
                        i22 = i19 | 384;
                    } else {
                        i21 = i19;
                        if ((i2 & 384) != 0) {
                            if (composerStartRestartGroup.changedInstance(function4)) {
                                i23 = 256;
                            } else {
                                i23 = 128;
                            }
                            i21 |= i23;
                        }
                        i22 = i21;
                    }
                    i24 = i3 & 8192;
                    if (i24 != 0) {
                        i26 = i22 | 3072;
                    } else {
                        i25 = i22;
                        if ((i2 & 3072) == 0) {
                            i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i8 = 16384;
                        }
                        i26 |= i8;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i29 = 65536;
                        } else {
                            i29 = 65536;
                        }
                        i26 |= i29;
                    }
                    if ((i3 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i27 = 1048576;
                        } else {
                            i27 = 524288;
                        }
                        i26 |= i27;
                    }
                    if ((306783379 & i4) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                        if ((i & 1) != 0) {
                            if (i33 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if ((i3 & 4) != 0) {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                            }
                            if (i5 != 0) {
                                fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                            }
                            if (i7 != 0) {
                                fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                            }
                            if ((i3 & 32) != 0) {
                                expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                                i4 &= -458753;
                            }
                            if ((i3 & 64) != 0) {
                                containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                                i4 &= -3670017;
                            }
                            if ((i3 & 128) != 0) {
                                jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            }
                            if (i10 != 0) {
                                fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                            } else {
                                fM8124constructorimpl = f3;
                            }
                            if (i12 != 0) {
                                fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                            } else {
                                fM2191getElevationD9Ej5fM = f4;
                            }
                            if (i14 != 0) {
                                lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                            } else {
                                lambda$1392012807$material3 = function2;
                            }
                            if (i17 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i20 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i24 != 0) {
                                lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                            } else {
                                lambda$1768941633$material3 = function5;
                            }
                            if ((i3 & 16384) != 0) {
                                i26 &= -57345;
                                surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                            } else {
                                surface = j3;
                            }
                            if ((32768 & i3) != 0) {
                                long jM2346contentColorForek8zF_U9 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                                i26 &= -458753;
                                j9 = jM2346contentColorForek8zF_U9;
                            } else {
                                j9 = j4;
                            }
                            j10 = surface;
                            i28 = i26;
                            modifier3 = companion;
                        } else {
                            if (i33 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if ((i3 & 4) != 0) {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                            }
                            if (i5 != 0) {
                                fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                            }
                            if (i7 != 0) {
                                fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                            }
                            if ((i3 & 32) != 0) {
                                expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                                i4 &= -458753;
                            }
                            if ((i3 & 64) != 0) {
                                containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                                i4 &= -3670017;
                            }
                            if ((i3 & 128) != 0) {
                                jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            }
                            if (i10 != 0) {
                                fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                            } else {
                                fM8124constructorimpl = f3;
                            }
                            if (i12 != 0) {
                                fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                            } else {
                                fM2191getElevationD9Ej5fM = f4;
                            }
                            if (i14 != 0) {
                                lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                            } else {
                                lambda$1392012807$material3 = function2;
                            }
                            if (i17 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i20 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i24 != 0) {
                                lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                            } else {
                                lambda$1768941633$material3 = function5;
                            }
                            if ((i3 & 16384) != 0) {
                                i26 &= -57345;
                                surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                            } else {
                                surface = j3;
                            }
                            if ((32768 & i3) != 0) {
                                long jM2346contentColorForek8zF_U10 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                                i26 &= -458753;
                                j9 = jM2346contentColorForek8zF_U10;
                            } else {
                                j9 = j4;
                            }
                            j10 = surface;
                            i28 = i26;
                            modifier3 = companion;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                        }
                        long j15 = j10;
                        Modifier modifierM285backgroundbw27NRU$default5 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j15, null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        Modifier modifier8 = modifier3;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default5);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        float f13 = fM2194getSheetPeekHeightD9Ej5fM;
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                        CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f13, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f13;
                        f6 = fM2193getSheetMaxWidthD9Ej5fM;
                        bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                        shape2 = expandedShape;
                        j7 = containerColor;
                        f7 = fM8124constructorimpl;
                        f8 = fM2191getElevationD9Ej5fM;
                        j8 = jM2346contentColorForek8zF_U;
                        modifier2 = modifier8;
                        function8 = lambda$1768941633$material3;
                        j5 = j15;
                        function7 = lambda$1392012807$material3;
                        function9 = function10;
                        z3 = z4;
                        j6 = j9;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier2 = modifier;
                        function7 = function2;
                        function8 = function5;
                        j5 = j3;
                        j6 = j4;
                        f5 = fM2194getSheetPeekHeightD9Ej5fM;
                        f6 = fM2193getSheetMaxWidthD9Ej5fM;
                        shape2 = expandedShape;
                        j7 = containerColor;
                        bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                        j8 = jM2346contentColorForek8zF_U;
                        f7 = f3;
                        f8 = f4;
                        z3 = z;
                        function9 = function4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i14 = i3 & 1024;
                if (i14 != 0) {
                    i15 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i2 | i16;
                } else {
                    i15 = i2;
                }
                i17 = i3 & 2048;
                if (i17 != 0) {
                    i15 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i15 |= i18;
                }
                i19 = i15;
                i20 = i3 & 4096;
                if (i20 != 0) {
                    i22 = i19 | 384;
                } else {
                    i21 = i19;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i21 |= i23;
                    }
                    i22 = i21;
                }
                i24 = i3 & 8192;
                if (i24 != 0) {
                    i26 = i22 | 3072;
                } else {
                    i25 = i22;
                    if ((i2 & 3072) == 0) {
                        i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                    } else {
                        i26 = i25;
                    }
                }
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i8 = 16384;
                    }
                    i26 |= i8;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i29 = 65536;
                    } else {
                        i29 = 65536;
                    }
                    i26 |= i29;
                }
                if ((i3 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i26 |= i27;
                }
                if ((306783379 & i4) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                    if ((i & 1) != 0) {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U11 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U11;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    } else {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U12 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U12;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                    }
                    long j16 = j10;
                    Modifier modifierM285backgroundbw27NRU$default6 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j16, null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    Modifier modifier9 = modifier3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default6);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    float f14 = fM2194getSheetPeekHeightD9Ej5fM;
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                    CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f14, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f14;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    f7 = fM8124constructorimpl;
                    f8 = fM2191getElevationD9Ej5fM;
                    j8 = jM2346contentColorForek8zF_U;
                    modifier2 = modifier9;
                    function8 = lambda$1768941633$material3;
                    j5 = j16;
                    function7 = lambda$1392012807$material3;
                    function9 = function10;
                    z3 = z4;
                    j6 = j9;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier2 = modifier;
                    function7 = function2;
                    function8 = function5;
                    j5 = j3;
                    j6 = j4;
                    f5 = fM2194getSheetPeekHeightD9Ej5fM;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                    j8 = jM2346contentColorForek8zF_U;
                    f7 = f3;
                    f8 = f4;
                    z3 = z;
                    function9 = function4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            fM2193getSheetMaxWidthD9Ej5fM = f2;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                expandedShape = shape;
                if ((i3 & 32) == 0) {
                    i32 = 65536;
                } else {
                    i32 = 65536;
                }
                i4 |= i32;
            } else {
                expandedShape = shape;
            }
            if ((i & 1572864) == 0) {
                containerColor = j;
                if ((i3 & 64) == 0) {
                    i31 = 524288;
                } else {
                    i31 = 524288;
                }
                i4 |= i31;
            } else {
                containerColor = j;
            }
            if ((i & 12582912) == 0) {
                jM2346contentColorForek8zF_U = j2;
                if ((i3 & 128) == 0) {
                    i30 = 4194304;
                } else {
                    i30 = 4194304;
                }
                i4 |= i30;
            } else {
                jM2346contentColorForek8zF_U = j2;
            }
            i10 = i3 & 256;
            if (i10 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f3)) {
                    i11 = 67108864;
                } else {
                    i11 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i11;
            }
            i12 = i3 & 512;
            if (i12 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i13 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i13 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 1024;
                if (i14 != 0) {
                    i15 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i2 | i16;
                } else {
                    i15 = i2;
                }
                i17 = i3 & 2048;
                if (i17 != 0) {
                    i15 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i15 |= i18;
                }
                i19 = i15;
                i20 = i3 & 4096;
                if (i20 != 0) {
                    i22 = i19 | 384;
                } else {
                    i21 = i19;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i21 |= i23;
                    }
                    i22 = i21;
                }
                i24 = i3 & 8192;
                if (i24 != 0) {
                    i26 = i22 | 3072;
                } else {
                    i25 = i22;
                    if ((i2 & 3072) == 0) {
                        i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                    } else {
                        i26 = i25;
                    }
                }
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i8 = 16384;
                    }
                    i26 |= i8;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i29 = 65536;
                    } else {
                        i29 = 65536;
                    }
                    i26 |= i29;
                }
                if ((i3 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i26 |= i27;
                }
                if ((306783379 & i4) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                    if ((i & 1) != 0) {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U13 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U13;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    } else {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U14 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U14;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                    }
                    long j17 = j10;
                    Modifier modifierM285backgroundbw27NRU$default7 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j17, null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    Modifier modifier10 = modifier3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default7);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    float f15 = fM2194getSheetPeekHeightD9Ej5fM;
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                    CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f15, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f15;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    f7 = fM8124constructorimpl;
                    f8 = fM2191getElevationD9Ej5fM;
                    j8 = jM2346contentColorForek8zF_U;
                    modifier2 = modifier10;
                    function8 = lambda$1768941633$material3;
                    j5 = j17;
                    function7 = lambda$1392012807$material3;
                    function9 = function10;
                    z3 = z4;
                    j6 = j9;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier2 = modifier;
                    function7 = function2;
                    function8 = function5;
                    j5 = j3;
                    j6 = j4;
                    f5 = fM2194getSheetPeekHeightD9Ej5fM;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                    j8 = jM2346contentColorForek8zF_U;
                    f7 = f3;
                    f8 = f4;
                    z3 = z;
                    function9 = function4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i14 = i3 & 1024;
            if (i14 != 0) {
                i15 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i2 | i16;
            } else {
                i15 = i2;
            }
            i17 = i3 & 2048;
            if (i17 != 0) {
                i15 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i15 |= i18;
            }
            i19 = i15;
            i20 = i3 & 4096;
            if (i20 != 0) {
                i22 = i19 | 384;
            } else {
                i21 = i19;
                if ((i2 & 384) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i21 |= i23;
                }
                i22 = i21;
            }
            i24 = i3 & 8192;
            if (i24 != 0) {
                i26 = i22 | 3072;
            } else {
                i25 = i22;
                if ((i2 & 3072) == 0) {
                    i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                } else {
                    i26 = i25;
                }
            }
            if ((i2 & 24576) != 0) {
                if ((i3 & 16384) == 0) {
                    i8 = 16384;
                }
                i26 |= i8;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i29 = 65536;
                } else {
                    i29 = 65536;
                }
                i26 |= i29;
            }
            if ((i3 & 65536) != 0) {
                i26 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i27 = 1048576;
                } else {
                    i27 = 524288;
                }
                i26 |= i27;
            }
            if ((306783379 & i4) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                if ((i & 1) != 0) {
                    if (i33 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if ((i3 & 4) != 0) {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                    }
                    if (i5 != 0) {
                        fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                    }
                    if (i7 != 0) {
                        fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                    }
                    if ((i3 & 32) != 0) {
                        expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    }
                    if (i10 != 0) {
                        fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                    } else {
                        fM8124constructorimpl = f3;
                    }
                    if (i12 != 0) {
                        fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                    } else {
                        fM2191getElevationD9Ej5fM = f4;
                    }
                    if (i14 != 0) {
                        lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                    } else {
                        lambda$1392012807$material3 = function2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i20 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i24 != 0) {
                        lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                    } else {
                        lambda$1768941633$material3 = function5;
                    }
                    if ((i3 & 16384) != 0) {
                        i26 &= -57345;
                        surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                    } else {
                        surface = j3;
                    }
                    if ((32768 & i3) != 0) {
                        long jM2346contentColorForek8zF_U15 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                        i26 &= -458753;
                        j9 = jM2346contentColorForek8zF_U15;
                    } else {
                        j9 = j4;
                    }
                    j10 = surface;
                    i28 = i26;
                    modifier3 = companion;
                } else {
                    if (i33 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if ((i3 & 4) != 0) {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                    }
                    if (i5 != 0) {
                        fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                    }
                    if (i7 != 0) {
                        fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                    }
                    if ((i3 & 32) != 0) {
                        expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    }
                    if (i10 != 0) {
                        fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                    } else {
                        fM8124constructorimpl = f3;
                    }
                    if (i12 != 0) {
                        fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                    } else {
                        fM2191getElevationD9Ej5fM = f4;
                    }
                    if (i14 != 0) {
                        lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                    } else {
                        lambda$1392012807$material3 = function2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i20 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i24 != 0) {
                        lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                    } else {
                        lambda$1768941633$material3 = function5;
                    }
                    if ((i3 & 16384) != 0) {
                        i26 &= -57345;
                        surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                    } else {
                        surface = j3;
                    }
                    if ((32768 & i3) != 0) {
                        long jM2346contentColorForek8zF_U16 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                        i26 &= -458753;
                        j9 = jM2346contentColorForek8zF_U16;
                    } else {
                        j9 = j4;
                    }
                    j10 = surface;
                    i28 = i26;
                    modifier3 = companion;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                }
                long j18 = j10;
                Modifier modifierM285backgroundbw27NRU$default8 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j18, null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                Modifier modifier11 = modifier3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default8);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                float f16 = fM2194getSheetPeekHeightD9Ej5fM;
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f16, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f16;
                f6 = fM2193getSheetMaxWidthD9Ej5fM;
                bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                shape2 = expandedShape;
                j7 = containerColor;
                f7 = fM8124constructorimpl;
                f8 = fM2191getElevationD9Ej5fM;
                j8 = jM2346contentColorForek8zF_U;
                modifier2 = modifier11;
                function8 = lambda$1768941633$material3;
                j5 = j18;
                function7 = lambda$1392012807$material3;
                function9 = function10;
                z3 = z4;
                j6 = j9;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
                function7 = function2;
                function8 = function5;
                j5 = j3;
                j6 = j4;
                f5 = fM2194getSheetPeekHeightD9Ej5fM;
                f6 = fM2193getSheetMaxWidthD9Ej5fM;
                shape2 = expandedShape;
                j7 = containerColor;
                bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                j8 = jM2346contentColorForek8zF_U;
                f7 = f3;
                f8 = f4;
                z3 = z;
                function9 = function4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0) {
                bottomSheetScaffoldState2 = bottomSheetScaffoldState;
                if (composerStartRestartGroup.changed(bottomSheetScaffoldState2)) {
                }
                i4 |= i34;
            } else {
                bottomSheetScaffoldState2 = bottomSheetScaffoldState;
            }
            i4 |= i34;
        } else {
            bottomSheetScaffoldState2 = bottomSheetScaffoldState;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i & 3072) == 0) {
                fM2194getSheetPeekHeightD9Ej5fM = f;
                if (composerStartRestartGroup.changed(fM2194getSheetPeekHeightD9Ej5fM)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            i8 = 8192;
            if (i7 != 0) {
                if ((i & 24576) == 0) {
                    fM2193getSheetMaxWidthD9Ej5fM = f2;
                    if (composerStartRestartGroup.changed(fM2193getSheetMaxWidthD9Ej5fM)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    expandedShape = shape;
                    if ((i3 & 32) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i4 |= i32;
                } else {
                    expandedShape = shape;
                }
                if ((i & 1572864) == 0) {
                    containerColor = j;
                    if ((i3 & 64) == 0) {
                        i31 = 524288;
                    } else {
                        i31 = 524288;
                    }
                    i4 |= i31;
                } else {
                    containerColor = j;
                }
                if ((i & 12582912) == 0) {
                    jM2346contentColorForek8zF_U = j2;
                    if ((i3 & 128) == 0) {
                        i30 = 4194304;
                    } else {
                        i30 = 4194304;
                    }
                    i4 |= i30;
                } else {
                    jM2346contentColorForek8zF_U = j2;
                }
                i10 = i3 & 256;
                if (i10 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f3)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 512;
                if (i12 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(f4)) {
                            i13 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i13 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 1024;
                    if (i14 != 0) {
                        i15 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i16 = 4;
                        } else {
                            i16 = 2;
                        }
                        i15 = i2 | i16;
                    } else {
                        i15 = i2;
                    }
                    i17 = i3 & 2048;
                    if (i17 != 0) {
                        i15 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i15 |= i18;
                    }
                    i19 = i15;
                    i20 = i3 & 4096;
                    if (i20 != 0) {
                        i22 = i19 | 384;
                    } else {
                        i21 = i19;
                        if ((i2 & 384) != 0) {
                            if (composerStartRestartGroup.changedInstance(function4)) {
                                i23 = 256;
                            } else {
                                i23 = 128;
                            }
                            i21 |= i23;
                        }
                        i22 = i21;
                    }
                    i24 = i3 & 8192;
                    if (i24 != 0) {
                        i26 = i22 | 3072;
                    } else {
                        i25 = i22;
                        if ((i2 & 3072) == 0) {
                            i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i8 = 16384;
                        }
                        i26 |= i8;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i29 = 65536;
                        } else {
                            i29 = 65536;
                        }
                        i26 |= i29;
                    }
                    if ((i3 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i27 = 1048576;
                        } else {
                            i27 = 524288;
                        }
                        i26 |= i27;
                    }
                    if ((306783379 & i4) == 306783378) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                        if ((i & 1) != 0) {
                            if (i33 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if ((i3 & 4) != 0) {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                            }
                            if (i5 != 0) {
                                fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                            }
                            if (i7 != 0) {
                                fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                            }
                            if ((i3 & 32) != 0) {
                                expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                                i4 &= -458753;
                            }
                            if ((i3 & 64) != 0) {
                                containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                                i4 &= -3670017;
                            }
                            if ((i3 & 128) != 0) {
                                jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            }
                            if (i10 != 0) {
                                fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                            } else {
                                fM8124constructorimpl = f3;
                            }
                            if (i12 != 0) {
                                fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                            } else {
                                fM2191getElevationD9Ej5fM = f4;
                            }
                            if (i14 != 0) {
                                lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                            } else {
                                lambda$1392012807$material3 = function2;
                            }
                            if (i17 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i20 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i24 != 0) {
                                lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                            } else {
                                lambda$1768941633$material3 = function5;
                            }
                            if ((i3 & 16384) != 0) {
                                i26 &= -57345;
                                surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                            } else {
                                surface = j3;
                            }
                            if ((32768 & i3) != 0) {
                                long jM2346contentColorForek8zF_U17 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                                i26 &= -458753;
                                j9 = jM2346contentColorForek8zF_U17;
                            } else {
                                j9 = j4;
                            }
                            j10 = surface;
                            i28 = i26;
                            modifier3 = companion;
                        } else {
                            if (i33 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if ((i3 & 4) != 0) {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                                i4 &= -897;
                            } else {
                                bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                            }
                            if (i5 != 0) {
                                fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                            }
                            if (i7 != 0) {
                                fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                            }
                            if ((i3 & 32) != 0) {
                                expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                                i4 &= -458753;
                            }
                            if ((i3 & 64) != 0) {
                                containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                                i4 &= -3670017;
                            }
                            if ((i3 & 128) != 0) {
                                jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                                i4 &= -29360129;
                            }
                            if (i10 != 0) {
                                fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                            } else {
                                fM8124constructorimpl = f3;
                            }
                            if (i12 != 0) {
                                fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                            } else {
                                fM2191getElevationD9Ej5fM = f4;
                            }
                            if (i14 != 0) {
                                lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                            } else {
                                lambda$1392012807$material3 = function2;
                            }
                            if (i17 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i20 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i24 != 0) {
                                lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                            } else {
                                lambda$1768941633$material3 = function5;
                            }
                            if ((i3 & 16384) != 0) {
                                i26 &= -57345;
                                surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                            } else {
                                surface = j3;
                            }
                            if ((32768 & i3) != 0) {
                                long jM2346contentColorForek8zF_U18 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                                i26 &= -458753;
                                j9 = jM2346contentColorForek8zF_U18;
                            } else {
                                j9 = j4;
                            }
                            j10 = surface;
                            i28 = i26;
                            modifier3 = companion;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                        }
                        long j19 = j10;
                        Modifier modifierM285backgroundbw27NRU$default9 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j19, null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        Modifier modifier12 = modifier3;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default9);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        float f17 = fM2194getSheetPeekHeightD9Ej5fM;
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                        CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f17, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f17;
                        f6 = fM2193getSheetMaxWidthD9Ej5fM;
                        bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                        shape2 = expandedShape;
                        j7 = containerColor;
                        f7 = fM8124constructorimpl;
                        f8 = fM2191getElevationD9Ej5fM;
                        j8 = jM2346contentColorForek8zF_U;
                        modifier2 = modifier12;
                        function8 = lambda$1768941633$material3;
                        j5 = j19;
                        function7 = lambda$1392012807$material3;
                        function9 = function10;
                        z3 = z4;
                        j6 = j9;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier2 = modifier;
                        function7 = function2;
                        function8 = function5;
                        j5 = j3;
                        j6 = j4;
                        f5 = fM2194getSheetPeekHeightD9Ej5fM;
                        f6 = fM2193getSheetMaxWidthD9Ej5fM;
                        shape2 = expandedShape;
                        j7 = containerColor;
                        bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                        j8 = jM2346contentColorForek8zF_U;
                        f7 = f3;
                        f8 = f4;
                        z3 = z;
                        function9 = function4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i14 = i3 & 1024;
                if (i14 != 0) {
                    i15 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i2 | i16;
                } else {
                    i15 = i2;
                }
                i17 = i3 & 2048;
                if (i17 != 0) {
                    i15 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i15 |= i18;
                }
                i19 = i15;
                i20 = i3 & 4096;
                if (i20 != 0) {
                    i22 = i19 | 384;
                } else {
                    i21 = i19;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i21 |= i23;
                    }
                    i22 = i21;
                }
                i24 = i3 & 8192;
                if (i24 != 0) {
                    i26 = i22 | 3072;
                } else {
                    i25 = i22;
                    if ((i2 & 3072) == 0) {
                        i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                    } else {
                        i26 = i25;
                    }
                }
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i8 = 16384;
                    }
                    i26 |= i8;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i29 = 65536;
                    } else {
                        i29 = 65536;
                    }
                    i26 |= i29;
                }
                if ((i3 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i26 |= i27;
                }
                if ((306783379 & i4) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                    if ((i & 1) != 0) {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U19 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U19;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    } else {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U110 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U110;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                    }
                    long j110 = j10;
                    Modifier modifierM285backgroundbw27NRU$default10 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j110, null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    Modifier modifier13 = modifier3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default10);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    float f18 = fM2194getSheetPeekHeightD9Ej5fM;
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                    CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f18, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f18;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    f7 = fM8124constructorimpl;
                    f8 = fM2191getElevationD9Ej5fM;
                    j8 = jM2346contentColorForek8zF_U;
                    modifier2 = modifier13;
                    function8 = lambda$1768941633$material3;
                    j5 = j110;
                    function7 = lambda$1392012807$material3;
                    function9 = function10;
                    z3 = z4;
                    j6 = j9;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier2 = modifier;
                    function7 = function2;
                    function8 = function5;
                    j5 = j3;
                    j6 = j4;
                    f5 = fM2194getSheetPeekHeightD9Ej5fM;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                    j8 = jM2346contentColorForek8zF_U;
                    f7 = f3;
                    f8 = f4;
                    z3 = z;
                    function9 = function4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            fM2193getSheetMaxWidthD9Ej5fM = f2;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                expandedShape = shape;
                if ((i3 & 32) == 0) {
                    i32 = 65536;
                } else {
                    i32 = 65536;
                }
                i4 |= i32;
            } else {
                expandedShape = shape;
            }
            if ((i & 1572864) == 0) {
                containerColor = j;
                if ((i3 & 64) == 0) {
                    i31 = 524288;
                } else {
                    i31 = 524288;
                }
                i4 |= i31;
            } else {
                containerColor = j;
            }
            if ((i & 12582912) == 0) {
                jM2346contentColorForek8zF_U = j2;
                if ((i3 & 128) == 0) {
                    i30 = 4194304;
                } else {
                    i30 = 4194304;
                }
                i4 |= i30;
            } else {
                jM2346contentColorForek8zF_U = j2;
            }
            i10 = i3 & 256;
            if (i10 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f3)) {
                    i11 = 67108864;
                } else {
                    i11 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i11;
            }
            i12 = i3 & 512;
            if (i12 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i13 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i13 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 1024;
                if (i14 != 0) {
                    i15 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i2 | i16;
                } else {
                    i15 = i2;
                }
                i17 = i3 & 2048;
                if (i17 != 0) {
                    i15 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i15 |= i18;
                }
                i19 = i15;
                i20 = i3 & 4096;
                if (i20 != 0) {
                    i22 = i19 | 384;
                } else {
                    i21 = i19;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i21 |= i23;
                    }
                    i22 = i21;
                }
                i24 = i3 & 8192;
                if (i24 != 0) {
                    i26 = i22 | 3072;
                } else {
                    i25 = i22;
                    if ((i2 & 3072) == 0) {
                        i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                    } else {
                        i26 = i25;
                    }
                }
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i8 = 16384;
                    }
                    i26 |= i8;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i29 = 65536;
                    } else {
                        i29 = 65536;
                    }
                    i26 |= i29;
                }
                if ((i3 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i26 |= i27;
                }
                if ((306783379 & i4) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                    if ((i & 1) != 0) {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U111 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U111;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    } else {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U112 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U112;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                    }
                    long j111 = j10;
                    Modifier modifierM285backgroundbw27NRU$default11 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j111, null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    Modifier modifier14 = modifier3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default11);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    float f19 = fM2194getSheetPeekHeightD9Ej5fM;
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                    CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f19, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f19;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    f7 = fM8124constructorimpl;
                    f8 = fM2191getElevationD9Ej5fM;
                    j8 = jM2346contentColorForek8zF_U;
                    modifier2 = modifier14;
                    function8 = lambda$1768941633$material3;
                    j5 = j111;
                    function7 = lambda$1392012807$material3;
                    function9 = function10;
                    z3 = z4;
                    j6 = j9;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier2 = modifier;
                    function7 = function2;
                    function8 = function5;
                    j5 = j3;
                    j6 = j4;
                    f5 = fM2194getSheetPeekHeightD9Ej5fM;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                    j8 = jM2346contentColorForek8zF_U;
                    f7 = f3;
                    f8 = f4;
                    z3 = z;
                    function9 = function4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i14 = i3 & 1024;
            if (i14 != 0) {
                i15 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i2 | i16;
            } else {
                i15 = i2;
            }
            i17 = i3 & 2048;
            if (i17 != 0) {
                i15 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i15 |= i18;
            }
            i19 = i15;
            i20 = i3 & 4096;
            if (i20 != 0) {
                i22 = i19 | 384;
            } else {
                i21 = i19;
                if ((i2 & 384) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i21 |= i23;
                }
                i22 = i21;
            }
            i24 = i3 & 8192;
            if (i24 != 0) {
                i26 = i22 | 3072;
            } else {
                i25 = i22;
                if ((i2 & 3072) == 0) {
                    i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                } else {
                    i26 = i25;
                }
            }
            if ((i2 & 24576) != 0) {
                if ((i3 & 16384) == 0) {
                    i8 = 16384;
                }
                i26 |= i8;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i29 = 65536;
                } else {
                    i29 = 65536;
                }
                i26 |= i29;
            }
            if ((i3 & 65536) != 0) {
                i26 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i27 = 1048576;
                } else {
                    i27 = 524288;
                }
                i26 |= i27;
            }
            if ((306783379 & i4) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                if ((i & 1) != 0) {
                    if (i33 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if ((i3 & 4) != 0) {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                    }
                    if (i5 != 0) {
                        fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                    }
                    if (i7 != 0) {
                        fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                    }
                    if ((i3 & 32) != 0) {
                        expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    }
                    if (i10 != 0) {
                        fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                    } else {
                        fM8124constructorimpl = f3;
                    }
                    if (i12 != 0) {
                        fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                    } else {
                        fM2191getElevationD9Ej5fM = f4;
                    }
                    if (i14 != 0) {
                        lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                    } else {
                        lambda$1392012807$material3 = function2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i20 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i24 != 0) {
                        lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                    } else {
                        lambda$1768941633$material3 = function5;
                    }
                    if ((i3 & 16384) != 0) {
                        i26 &= -57345;
                        surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                    } else {
                        surface = j3;
                    }
                    if ((32768 & i3) != 0) {
                        long jM2346contentColorForek8zF_U113 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                        i26 &= -458753;
                        j9 = jM2346contentColorForek8zF_U113;
                    } else {
                        j9 = j4;
                    }
                    j10 = surface;
                    i28 = i26;
                    modifier3 = companion;
                } else {
                    if (i33 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if ((i3 & 4) != 0) {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                    }
                    if (i5 != 0) {
                        fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                    }
                    if (i7 != 0) {
                        fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                    }
                    if ((i3 & 32) != 0) {
                        expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    }
                    if (i10 != 0) {
                        fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                    } else {
                        fM8124constructorimpl = f3;
                    }
                    if (i12 != 0) {
                        fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                    } else {
                        fM2191getElevationD9Ej5fM = f4;
                    }
                    if (i14 != 0) {
                        lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                    } else {
                        lambda$1392012807$material3 = function2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i20 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i24 != 0) {
                        lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                    } else {
                        lambda$1768941633$material3 = function5;
                    }
                    if ((i3 & 16384) != 0) {
                        i26 &= -57345;
                        surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                    } else {
                        surface = j3;
                    }
                    if ((32768 & i3) != 0) {
                        long jM2346contentColorForek8zF_U114 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                        i26 &= -458753;
                        j9 = jM2346contentColorForek8zF_U114;
                    } else {
                        j9 = j4;
                    }
                    j10 = surface;
                    i28 = i26;
                    modifier3 = companion;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                }
                long j112 = j10;
                Modifier modifierM285backgroundbw27NRU$default12 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j112, null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                Modifier modifier15 = modifier3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default12);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                float f110 = fM2194getSheetPeekHeightD9Ej5fM;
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f110, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f110;
                f6 = fM2193getSheetMaxWidthD9Ej5fM;
                bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                shape2 = expandedShape;
                j7 = containerColor;
                f7 = fM8124constructorimpl;
                f8 = fM2191getElevationD9Ej5fM;
                j8 = jM2346contentColorForek8zF_U;
                modifier2 = modifier15;
                function8 = lambda$1768941633$material3;
                j5 = j112;
                function7 = lambda$1392012807$material3;
                function9 = function10;
                z3 = z4;
                j6 = j9;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
                function7 = function2;
                function8 = function5;
                j5 = j3;
                j6 = j4;
                f5 = fM2194getSheetPeekHeightD9Ej5fM;
                f6 = fM2193getSheetMaxWidthD9Ej5fM;
                shape2 = expandedShape;
                j7 = containerColor;
                bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                j8 = jM2346contentColorForek8zF_U;
                f7 = f3;
                f8 = f4;
                z3 = z;
                function9 = function4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        fM2194getSheetPeekHeightD9Ej5fM = f;
        i7 = i3 & 16;
        i8 = 8192;
        if (i7 != 0) {
            if ((i & 24576) == 0) {
                fM2193getSheetMaxWidthD9Ej5fM = f2;
                if (composerStartRestartGroup.changed(fM2193getSheetMaxWidthD9Ej5fM)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                expandedShape = shape;
                if ((i3 & 32) == 0) {
                    i32 = 65536;
                } else {
                    i32 = 65536;
                }
                i4 |= i32;
            } else {
                expandedShape = shape;
            }
            if ((i & 1572864) == 0) {
                containerColor = j;
                if ((i3 & 64) == 0) {
                    i31 = 524288;
                } else {
                    i31 = 524288;
                }
                i4 |= i31;
            } else {
                containerColor = j;
            }
            if ((i & 12582912) == 0) {
                jM2346contentColorForek8zF_U = j2;
                if ((i3 & 128) == 0) {
                    i30 = 4194304;
                } else {
                    i30 = 4194304;
                }
                i4 |= i30;
            } else {
                jM2346contentColorForek8zF_U = j2;
            }
            i10 = i3 & 256;
            if (i10 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f3)) {
                    i11 = 67108864;
                } else {
                    i11 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i11;
            }
            i12 = i3 & 512;
            if (i12 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(f4)) {
                        i13 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i13 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 1024;
                if (i14 != 0) {
                    i15 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i2 | i16;
                } else {
                    i15 = i2;
                }
                i17 = i3 & 2048;
                if (i17 != 0) {
                    i15 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i15 |= i18;
                }
                i19 = i15;
                i20 = i3 & 4096;
                if (i20 != 0) {
                    i22 = i19 | 384;
                } else {
                    i21 = i19;
                    if ((i2 & 384) != 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i21 |= i23;
                    }
                    i22 = i21;
                }
                i24 = i3 & 8192;
                if (i24 != 0) {
                    i26 = i22 | 3072;
                } else {
                    i25 = i22;
                    if ((i2 & 3072) == 0) {
                        i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                    } else {
                        i26 = i25;
                    }
                }
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i8 = 16384;
                    }
                    i26 |= i8;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i29 = 65536;
                    } else {
                        i29 = 65536;
                    }
                    i26 |= i29;
                }
                if ((i3 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i27 = 1048576;
                    } else {
                        i27 = 524288;
                    }
                    i26 |= i27;
                }
                if ((306783379 & i4) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                    if ((i & 1) != 0) {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U115 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U115;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    } else {
                        if (i33 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if ((i3 & 4) != 0) {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                            i4 &= -897;
                        } else {
                            bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                        }
                        if (i5 != 0) {
                            fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                        }
                        if (i7 != 0) {
                            fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                        }
                        if ((i3 & 32) != 0) {
                            expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                            i4 &= -29360129;
                        }
                        if (i10 != 0) {
                            fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                        } else {
                            fM8124constructorimpl = f3;
                        }
                        if (i12 != 0) {
                            fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                        } else {
                            fM2191getElevationD9Ej5fM = f4;
                        }
                        if (i14 != 0) {
                            lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                        } else {
                            lambda$1392012807$material3 = function2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i20 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i24 != 0) {
                            lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                        } else {
                            lambda$1768941633$material3 = function5;
                        }
                        if ((i3 & 16384) != 0) {
                            i26 &= -57345;
                            surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                        } else {
                            surface = j3;
                        }
                        if ((32768 & i3) != 0) {
                            long jM2346contentColorForek8zF_U116 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                            i26 &= -458753;
                            j9 = jM2346contentColorForek8zF_U116;
                        } else {
                            j9 = j4;
                        }
                        j10 = surface;
                        i28 = i26;
                        modifier3 = companion;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                    }
                    long j113 = j10;
                    Modifier modifierM285backgroundbw27NRU$default13 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j113, null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    Modifier modifier16 = modifier3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default13);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    float f111 = fM2194getSheetPeekHeightD9Ej5fM;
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                    CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f111, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f111;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    f7 = fM8124constructorimpl;
                    f8 = fM2191getElevationD9Ej5fM;
                    j8 = jM2346contentColorForek8zF_U;
                    modifier2 = modifier16;
                    function8 = lambda$1768941633$material3;
                    j5 = j113;
                    function7 = lambda$1392012807$material3;
                    function9 = function10;
                    z3 = z4;
                    j6 = j9;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier2 = modifier;
                    function7 = function2;
                    function8 = function5;
                    j5 = j3;
                    j6 = j4;
                    f5 = fM2194getSheetPeekHeightD9Ej5fM;
                    f6 = fM2193getSheetMaxWidthD9Ej5fM;
                    shape2 = expandedShape;
                    j7 = containerColor;
                    bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                    j8 = jM2346contentColorForek8zF_U;
                    f7 = f3;
                    f8 = f4;
                    z3 = z;
                    function9 = function4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i14 = i3 & 1024;
            if (i14 != 0) {
                i15 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i2 | i16;
            } else {
                i15 = i2;
            }
            i17 = i3 & 2048;
            if (i17 != 0) {
                i15 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i15 |= i18;
            }
            i19 = i15;
            i20 = i3 & 4096;
            if (i20 != 0) {
                i22 = i19 | 384;
            } else {
                i21 = i19;
                if ((i2 & 384) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i21 |= i23;
                }
                i22 = i21;
            }
            i24 = i3 & 8192;
            if (i24 != 0) {
                i26 = i22 | 3072;
            } else {
                i25 = i22;
                if ((i2 & 3072) == 0) {
                    i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                } else {
                    i26 = i25;
                }
            }
            if ((i2 & 24576) != 0) {
                if ((i3 & 16384) == 0) {
                    i8 = 16384;
                }
                i26 |= i8;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i29 = 65536;
                } else {
                    i29 = 65536;
                }
                i26 |= i29;
            }
            if ((i3 & 65536) != 0) {
                i26 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i27 = 1048576;
                } else {
                    i27 = 524288;
                }
                i26 |= i27;
            }
            if ((306783379 & i4) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                if ((i & 1) != 0) {
                    if (i33 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if ((i3 & 4) != 0) {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                    }
                    if (i5 != 0) {
                        fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                    }
                    if (i7 != 0) {
                        fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                    }
                    if ((i3 & 32) != 0) {
                        expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    }
                    if (i10 != 0) {
                        fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                    } else {
                        fM8124constructorimpl = f3;
                    }
                    if (i12 != 0) {
                        fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                    } else {
                        fM2191getElevationD9Ej5fM = f4;
                    }
                    if (i14 != 0) {
                        lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                    } else {
                        lambda$1392012807$material3 = function2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i20 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i24 != 0) {
                        lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                    } else {
                        lambda$1768941633$material3 = function5;
                    }
                    if ((i3 & 16384) != 0) {
                        i26 &= -57345;
                        surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                    } else {
                        surface = j3;
                    }
                    if ((32768 & i3) != 0) {
                        long jM2346contentColorForek8zF_U117 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                        i26 &= -458753;
                        j9 = jM2346contentColorForek8zF_U117;
                    } else {
                        j9 = j4;
                    }
                    j10 = surface;
                    i28 = i26;
                    modifier3 = companion;
                } else {
                    if (i33 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if ((i3 & 4) != 0) {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                    }
                    if (i5 != 0) {
                        fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                    }
                    if (i7 != 0) {
                        fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                    }
                    if ((i3 & 32) != 0) {
                        expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    }
                    if (i10 != 0) {
                        fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                    } else {
                        fM8124constructorimpl = f3;
                    }
                    if (i12 != 0) {
                        fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                    } else {
                        fM2191getElevationD9Ej5fM = f4;
                    }
                    if (i14 != 0) {
                        lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                    } else {
                        lambda$1392012807$material3 = function2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i20 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i24 != 0) {
                        lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                    } else {
                        lambda$1768941633$material3 = function5;
                    }
                    if ((i3 & 16384) != 0) {
                        i26 &= -57345;
                        surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                    } else {
                        surface = j3;
                    }
                    if ((32768 & i3) != 0) {
                        long jM2346contentColorForek8zF_U118 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                        i26 &= -458753;
                        j9 = jM2346contentColorForek8zF_U118;
                    } else {
                        j9 = j4;
                    }
                    j10 = surface;
                    i28 = i26;
                    modifier3 = companion;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                }
                long j114 = j10;
                Modifier modifierM285backgroundbw27NRU$default14 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j114, null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                Modifier modifier17 = modifier3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default14);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                float f112 = fM2194getSheetPeekHeightD9Ej5fM;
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f112, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f112;
                f6 = fM2193getSheetMaxWidthD9Ej5fM;
                bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                shape2 = expandedShape;
                j7 = containerColor;
                f7 = fM8124constructorimpl;
                f8 = fM2191getElevationD9Ej5fM;
                j8 = jM2346contentColorForek8zF_U;
                modifier2 = modifier17;
                function8 = lambda$1768941633$material3;
                j5 = j114;
                function7 = lambda$1392012807$material3;
                function9 = function10;
                z3 = z4;
                j6 = j9;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
                function7 = function2;
                function8 = function5;
                j5 = j3;
                j6 = j4;
                f5 = fM2194getSheetPeekHeightD9Ej5fM;
                f6 = fM2193getSheetMaxWidthD9Ej5fM;
                shape2 = expandedShape;
                j7 = containerColor;
                bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                j8 = jM2346contentColorForek8zF_U;
                f7 = f3;
                f8 = f4;
                z3 = z;
                function9 = function4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        fM2193getSheetMaxWidthD9Ej5fM = f2;
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            expandedShape = shape;
            if ((i3 & 32) == 0) {
                i32 = 65536;
            } else {
                i32 = 65536;
            }
            i4 |= i32;
        } else {
            expandedShape = shape;
        }
        if ((i & 1572864) == 0) {
            containerColor = j;
            if ((i3 & 64) == 0) {
                i31 = 524288;
            } else {
                i31 = 524288;
            }
            i4 |= i31;
        } else {
            containerColor = j;
        }
        if ((i & 12582912) == 0) {
            jM2346contentColorForek8zF_U = j2;
            if ((i3 & 128) == 0) {
                i30 = 4194304;
            } else {
                i30 = 4194304;
            }
            i4 |= i30;
        } else {
            jM2346contentColorForek8zF_U = j2;
        }
        i10 = i3 & 256;
        if (i10 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(f3)) {
                i11 = 67108864;
            } else {
                i11 = GroupFlagsKt.HasAuxSlotFlag;
            }
            i4 |= i11;
        }
        i12 = i3 & 512;
        if (i12 != 0) {
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changed(f4)) {
                    i13 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i13 = GroupFlagsKt.IsMovableContentFlag;
                }
                i4 |= i13;
            }
            i14 = i3 & 1024;
            if (i14 != 0) {
                i15 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i2 | i16;
            } else {
                i15 = i2;
            }
            i17 = i3 & 2048;
            if (i17 != 0) {
                i15 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i15 |= i18;
            }
            i19 = i15;
            i20 = i3 & 4096;
            if (i20 != 0) {
                i22 = i19 | 384;
            } else {
                i21 = i19;
                if ((i2 & 384) != 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i21 |= i23;
                }
                i22 = i21;
            }
            i24 = i3 & 8192;
            if (i24 != 0) {
                i26 = i22 | 3072;
            } else {
                i25 = i22;
                if ((i2 & 3072) == 0) {
                    i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
                } else {
                    i26 = i25;
                }
            }
            if ((i2 & 24576) != 0) {
                if ((i3 & 16384) == 0) {
                    i8 = 16384;
                }
                i26 |= i8;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i29 = 65536;
                } else {
                    i29 = 65536;
                }
                i26 |= i29;
            }
            if ((i3 & 65536) != 0) {
                i26 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i27 = 1048576;
                } else {
                    i27 = 524288;
                }
                i26 |= i27;
            }
            if ((306783379 & i4) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
                if ((i & 1) != 0) {
                    if (i33 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if ((i3 & 4) != 0) {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                    }
                    if (i5 != 0) {
                        fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                    }
                    if (i7 != 0) {
                        fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                    }
                    if ((i3 & 32) != 0) {
                        expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    }
                    if (i10 != 0) {
                        fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                    } else {
                        fM8124constructorimpl = f3;
                    }
                    if (i12 != 0) {
                        fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                    } else {
                        fM2191getElevationD9Ej5fM = f4;
                    }
                    if (i14 != 0) {
                        lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                    } else {
                        lambda$1392012807$material3 = function2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i20 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i24 != 0) {
                        lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                    } else {
                        lambda$1768941633$material3 = function5;
                    }
                    if ((i3 & 16384) != 0) {
                        i26 &= -57345;
                        surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                    } else {
                        surface = j3;
                    }
                    if ((32768 & i3) != 0) {
                        long jM2346contentColorForek8zF_U119 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                        i26 &= -458753;
                        j9 = jM2346contentColorForek8zF_U119;
                    } else {
                        j9 = j4;
                    }
                    j10 = surface;
                    i28 = i26;
                    modifier3 = companion;
                } else {
                    if (i33 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if ((i3 & 4) != 0) {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                        i4 &= -897;
                    } else {
                        bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                    }
                    if (i5 != 0) {
                        fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                    }
                    if (i7 != 0) {
                        fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                    }
                    if ((i3 & 32) != 0) {
                        expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i4 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                        i4 &= -29360129;
                    }
                    if (i10 != 0) {
                        fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                    } else {
                        fM8124constructorimpl = f3;
                    }
                    if (i12 != 0) {
                        fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                    } else {
                        fM2191getElevationD9Ej5fM = f4;
                    }
                    if (i14 != 0) {
                        lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                    } else {
                        lambda$1392012807$material3 = function2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i20 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i24 != 0) {
                        lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                    } else {
                        lambda$1768941633$material3 = function5;
                    }
                    if ((i3 & 16384) != 0) {
                        i26 &= -57345;
                        surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                    } else {
                        surface = j3;
                    }
                    if ((32768 & i3) != 0) {
                        long jM2346contentColorForek8zF_U1110 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                        i26 &= -458753;
                        j9 = jM2346contentColorForek8zF_U1110;
                    } else {
                        j9 = j4;
                    }
                    j10 = surface;
                    i28 = i26;
                    modifier3 = companion;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
                }
                long j115 = j10;
                Modifier modifierM285backgroundbw27NRU$default15 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j115, null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                Modifier modifier18 = modifier3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default15);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                float f113 = fM2194getSheetPeekHeightD9Ej5fM;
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f113, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f113;
                f6 = fM2193getSheetMaxWidthD9Ej5fM;
                bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
                shape2 = expandedShape;
                j7 = containerColor;
                f7 = fM8124constructorimpl;
                f8 = fM2191getElevationD9Ej5fM;
                j8 = jM2346contentColorForek8zF_U;
                modifier2 = modifier18;
                function8 = lambda$1768941633$material3;
                j5 = j115;
                function7 = lambda$1392012807$material3;
                function9 = function10;
                z3 = z4;
                j6 = j9;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier2 = modifier;
                function7 = function2;
                function8 = function5;
                j5 = j3;
                j6 = j4;
                f5 = fM2194getSheetPeekHeightD9Ej5fM;
                f6 = fM2193getSheetMaxWidthD9Ej5fM;
                shape2 = expandedShape;
                j7 = containerColor;
                bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                j8 = jM2346contentColorForek8zF_U;
                f7 = f3;
                f8 = f4;
                z3 = z;
                function9 = function4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 805306368;
        i14 = i3 & 1024;
        if (i14 != 0) {
            i15 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i15 = i2 | i16;
        } else {
            i15 = i2;
        }
        i17 = i3 & 2048;
        if (i17 != 0) {
            i15 |= 48;
        } else if ((i2 & 48) != 0) {
            if (composerStartRestartGroup.changed(z)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i15 |= i18;
        }
        i19 = i15;
        i20 = i3 & 4096;
        if (i20 != 0) {
            i22 = i19 | 384;
        } else {
            i21 = i19;
            if ((i2 & 384) != 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i23 = 256;
                } else {
                    i23 = 128;
                }
                i21 |= i23;
            }
            i22 = i21;
        }
        i24 = i3 & 8192;
        if (i24 != 0) {
            i26 = i22 | 3072;
        } else {
            i25 = i22;
            if ((i2 & 3072) == 0) {
                i26 = i25 | (composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024);
            } else {
                i26 = i25;
            }
        }
        if ((i2 & 24576) != 0) {
            if ((i3 & 16384) == 0) {
                i8 = 16384;
            }
            i26 |= i8;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
            if ((i3 & 32768) == 0) {
                i29 = 65536;
            } else {
                i29 = 65536;
            }
            i26 |= i29;
        }
        if ((i3 & 65536) != 0) {
            i26 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function6)) {
                i27 = 1048576;
            } else {
                i27 = 524288;
            }
            i26 |= i27;
        }
        if ((306783379 & i4) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "120@6376L34,123@6578L13,124@6646L14,125@6693L36,132@7125L11,133@7172L31");
            if ((i & 1) != 0) {
                if (i33 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if ((i3 & 4) != 0) {
                    bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                }
                if (i5 != 0) {
                    fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                }
                if (i7 != 0) {
                    fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                }
                if ((i3 & 32) != 0) {
                    expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                    i4 &= -458753;
                }
                if ((i3 & 64) != 0) {
                    containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i4 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                    i4 &= -29360129;
                }
                if (i10 != 0) {
                    fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                } else {
                    fM8124constructorimpl = f3;
                }
                if (i12 != 0) {
                    fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                } else {
                    fM2191getElevationD9Ej5fM = f4;
                }
                if (i14 != 0) {
                    lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                } else {
                    lambda$1392012807$material3 = function2;
                }
                if (i17 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i20 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i24 != 0) {
                    lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                } else {
                    lambda$1768941633$material3 = function5;
                }
                if ((i3 & 16384) != 0) {
                    i26 &= -57345;
                    surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                } else {
                    surface = j3;
                }
                if ((32768 & i3) != 0) {
                    long jM2346contentColorForek8zF_U1111 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                    i26 &= -458753;
                    j9 = jM2346contentColorForek8zF_U1111;
                } else {
                    j9 = j4;
                }
                j10 = surface;
                i28 = i26;
                modifier3 = companion;
            } else {
                if (i33 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if ((i3 & 4) != 0) {
                    bottomSheetScaffoldStateRememberBottomSheetScaffoldState = rememberBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                    i4 &= -897;
                } else {
                    bottomSheetScaffoldStateRememberBottomSheetScaffoldState = bottomSheetScaffoldState2;
                }
                if (i5 != 0) {
                    fM2194getSheetPeekHeightD9Ej5fM = BottomSheetDefaults.INSTANCE.m2194getSheetPeekHeightD9Ej5fM();
                }
                if (i7 != 0) {
                    fM2193getSheetMaxWidthD9Ej5fM = BottomSheetDefaults.INSTANCE.m2193getSheetMaxWidthD9Ej5fM();
                }
                if ((i3 & 32) != 0) {
                    expandedShape = BottomSheetDefaults.INSTANCE.getExpandedShape(composerStartRestartGroup, 6);
                    i4 &= -458753;
                }
                if ((i3 & 64) != 0) {
                    containerColor = BottomSheetDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i4 &= -3670017;
                }
                if ((i3 & 128) != 0) {
                    jM2346contentColorForek8zF_U = ColorSchemeKt.m2346contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i4 >> 18) & 14);
                    i4 &= -29360129;
                }
                if (i10 != 0) {
                    fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                } else {
                    fM8124constructorimpl = f3;
                }
                if (i12 != 0) {
                    fM2191getElevationD9Ej5fM = BottomSheetDefaults.INSTANCE.m2191getElevationD9Ej5fM();
                } else {
                    fM2191getElevationD9Ej5fM = f4;
                }
                if (i14 != 0) {
                    lambda$1392012807$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1392012807$material3();
                } else {
                    lambda$1392012807$material3 = function2;
                }
                if (i17 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i20 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i24 != 0) {
                    lambda$1768941633$material3 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$1768941633$material3();
                } else {
                    lambda$1768941633$material3 = function5;
                }
                if ((i3 & 16384) != 0) {
                    i26 &= -57345;
                    surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                } else {
                    surface = j3;
                }
                if ((32768 & i3) != 0) {
                    long jM2346contentColorForek8zF_U1112 = ColorSchemeKt.m2346contentColorForek8zF_U(surface, composerStartRestartGroup, (i26 >> 12) & 14);
                    i26 &= -458753;
                    j9 = jM2346contentColorForek8zF_U1112;
                } else {
                    j9 = j4;
                }
                j10 = surface;
                i28 = i26;
                modifier3 = companion;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(920075480, i4, i28, "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:135)");
            }
            long j116 = j10;
            Modifier modifierM285backgroundbw27NRU$default16 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), j116, null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            Modifier modifier19 = modifier3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default16);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            float f114 = fM2194getSheetPeekHeightD9Ej5fM;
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1080463218, "C139@7540L1141,139@7474L1207:BottomSheetScaffold.kt#uh7d8r");
            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m5302boximpl(j9)), ComposableLambdaKt.rememberComposableLambda(999829022, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1$1(bottomSheetScaffoldStateRememberBottomSheetScaffoldState, function10, function6, f114, fM2193getSheetMaxWidthD9Ej5fM, z4, expandedShape, containerColor, jM2346contentColorForek8zF_U, fM8124constructorimpl, fM2191getElevationD9Ej5fM, lambda$1392012807$material3, function3, lambda$1768941633$material3), composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f5 = f114;
            f6 = fM2193getSheetMaxWidthD9Ej5fM;
            bottomSheetScaffoldState3 = bottomSheetScaffoldStateRememberBottomSheetScaffoldState;
            shape2 = expandedShape;
            j7 = containerColor;
            f7 = fM8124constructorimpl;
            f8 = fM2191getElevationD9Ej5fM;
            j8 = jM2346contentColorForek8zF_U;
            modifier2 = modifier19;
            function8 = lambda$1768941633$material3;
            j5 = j116;
            function7 = lambda$1392012807$material3;
            function9 = function10;
            z3 = z4;
            j6 = j9;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
            function7 = function2;
            function8 = function5;
            j5 = j3;
            j6 = j4;
            f5 = fM2194getSheetPeekHeightD9Ej5fM;
            f6 = fM2193getSheetMaxWidthD9Ej5fM;
            shape2 = expandedShape;
            j7 = containerColor;
            bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
            j8 = jM2346contentColorForek8zF_U;
            f7 = f3;
            f8 = f4;
            z3 = z;
            function9 = function4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BottomSheetScaffoldKt.BottomSheetScaffold_sdMYb0k$lambda$1(function3, modifier2, bottomSheetScaffoldState3, f5, f6, shape2, j7, j8, f7, f8, function7, z3, function9, function8, j5, j6, function6, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final BottomSheetScaffoldState rememberBottomSheetScaffoldState(SheetState sheetState, SnackbarHostState snackbarHostState, Composer composer, int i, int i2) {
        Composer composer2;
        ComposerKt.sourceInformationMarkerStart(composer, -1474606134, "C(rememberBottomSheetScaffoldState)N(bottomSheetState,snackbarHostState)189@9451L34,190@9530L32,192@9605L197:BottomSheetScaffold.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            composer2 = composer;
            sheetState = rememberStandardBottomSheetState(null, null, false, composer2, 0, 7);
        } else {
            composer2 = composer;
        }
        if ((i2 & 2) != 0) {
            ComposerKt.sourceInformationMarkerStart(composer2, 242719018, "CC(remember):BottomSheetScaffold.kt#9igjgp");
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new SnackbarHostState();
                composer2.updateRememberedValue(objRememberedValue);
            }
            snackbarHostState = (SnackbarHostState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer2);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1474606134, i, -1, "androidx.compose.material3.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:191)");
        }
        ComposerKt.sourceInformationMarkerStart(composer2, 242721583, "CC(remember):BottomSheetScaffold.kt#9igjgp");
        boolean z = ((((i & 14) ^ 6) > 4 && composer2.changed(sheetState)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && composer2.changed(snackbarHostState)) || (i & 48) == 32);
        Object objRememberedValue2 = composer2.rememberedValue();
        if (z || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new BottomSheetScaffoldState(sheetState, snackbarHostState);
            composer2.updateRememberedValue(objRememberedValue2);
        }
        BottomSheetScaffoldState bottomSheetScaffoldState = (BottomSheetScaffoldState) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        return bottomSheetScaffoldState;
    }

    public static final SheetState rememberStandardBottomSheetState(SheetValue sheetValue, Function1<? super SheetValue, Boolean> function1, boolean z, Composer composer, int i, int i2) {
        Function1<? super SheetValue, Boolean> function2;
        ComposerKt.sourceInformationMarkerStart(composer, 678511581, "C(rememberStandardBottomSheetState)N(initialValue,confirmValueChange,skipHiddenState)212@10383L8,215@10438L154:BottomSheetScaffold.kt#uh7d8r");
        SheetValue sheetValue2 = (i2 & 1) != 0 ? SheetValue.PartiallyExpanded : sheetValue;
        if ((i2 & 2) != 0) {
            ComposerKt.sourceInformationMarkerStart(composer, -785394011, "CC(remember):BottomSheetScaffold.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(BottomSheetScaffoldKt.rememberStandardBottomSheetState$lambda$5$lambda$4((SheetValue) obj));
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            function2 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
        } else {
            function2 = function1;
        }
        boolean z2 = (i2 & 4) != 0 ? true : z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(678511581, i, -1, "androidx.compose.material3.rememberStandardBottomSheetState (BottomSheetScaffold.kt:215)");
        }
        SheetState sheetStateM2922rememberSheetStateAGcomas = SheetDefaultsKt.m2922rememberSheetStateAGcomas(false, function2, sheetValue2, z2, 0.0f, 0.0f, composer, (i & 112) | ((i << 6) & 896) | ((i << 3) & 7168), 49);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return sheetStateM2922rememberSheetStateAGcomas;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x0194  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:120:0x020e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0243  */
    /* JADX WARN: Code duplicated, block: B:124:0x0245  */
    /* JADX WARN: Code duplicated, block: B:129:0x0259  */
    /* JADX WARN: Code duplicated, block: B:132:0x02cb  */
    /* JADX INFO: renamed from: StandardBottomSheet-w7I5h1o, reason: not valid java name */
    public static final void m2197StandardBottomSheetw7I5h1o(final SheetState sheetState, final float f, final float f2, final boolean z, final Shape shape, final long j, final long j2, final float f3, final float f4, final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Composer composer2;
        int i5;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        Orientation orientation;
        final float fMo431toPx0680j_4;
        Modifier.Companion companionNestedScroll$default;
        boolean z2;
        boolean zChanged;
        Object objRememberedValue2;
        boolean zChanged2;
        Object objRememberedValue3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2108849428);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StandardBottomSheet)N(state,peekHeight:c#ui.unit.Dp,sheetMaxWidth:c#ui.unit.Dp,sheetSwipeEnabled,shape,containerColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,tonalElevation:c#ui.unit.Dp,shadowElevation:c#ui.unit.Dp,dragHandle,content)238@11171L7,239@11265L7,240@11356L7,242@11380L159,242@11369L170,248@11557L24,250@11666L7,271@12473L1938,322@15222L4372,265@12198L7396:BottomSheetScaffold.kt#uh7d8r");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(sheetState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(shape) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(j2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changed(f3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerStartRestartGroup.changed(f4) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        }
        if ((805306368 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? GroupFlagsKt.HasMovableContentFlag : GroupFlagsKt.IsMovableContentFlag;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changedInstance(function3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if (!composerStartRestartGroup.shouldExecute(((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2108849428, i3, i4, "androidx.compose.material3.StandardBottomSheet (BottomSheetScaffold.kt:235)");
            }
            final FiniteAnimationSpec finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultSpatial, composerStartRestartGroup, 6);
            final FiniteAnimationSpec finiteAnimationSpecValue2 = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultSpatial, composerStartRestartGroup, 6);
            final FiniteAnimationSpec finiteAnimationSpecValue3 = MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 620288715, "CC(remember):BottomSheetScaffold.kt#9igjgp");
            int i6 = i3 & 14;
            boolean zChangedInstance = (i6 == 4) | composerStartRestartGroup.changedInstance(finiteAnimationSpecValue2) | composerStartRestartGroup.changedInstance(finiteAnimationSpecValue3) | composerStartRestartGroup.changedInstance(finiteAnimationSpecValue);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                i5 = i3;
            } else {
                i5 = i3;
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.SideEffect((Function0) objRememberedValue4, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                orientation = Orientation.Vertical;
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                fMo431toPx0680j_4 = ((Density) objConsume).mo431toPx0680j_4(f);
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(2049456610);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "254@11804L327");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    AnchoredDraggableState<SheetValue> anchoredDraggableState$material3 = sheetState.getAnchoredDraggableState$material3();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 620302451, "CC(remember):BottomSheetScaffold.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(anchoredDraggableState$material3);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(sheetState, orientation, new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BottomSheetScaffoldKt.StandardBottomSheet_w7I5h1o$lambda$10$lambda$9(coroutineScope, sheetState, ((Float) obj).floatValue());
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    companionNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(companion, (NestedScrollConnection) objRememberedValue3, null, 2, null);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(2049851798);
                    composerStartRestartGroup.endReplaceGroup();
                    companionNestedScroll$default = Modifier.INSTANCE;
                }
                Modifier modifierThen = SizeKt.m1105requiredHeightInVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m1121widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, f2, 1, null), 0.0f, 1, null), f, 0.0f, 2, null).then(companionNestedScroll$default);
                AnchoredDraggableState<SheetValue> anchoredDraggableState$material4 = sheetState.getAnchoredDraggableState$material3();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 620325470, "CC(remember):BottomSheetScaffold.kt#9igjgp");
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerStartRestartGroup.changed(fMo431toPx0680j_4);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BottomSheetScaffoldKt.StandardBottomSheet_w7I5h1o$lambda$13$lambda$12(sheetState, fMo431toPx0680j_4, (IntSize) obj, (Constraints) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i7 = i5 >> 9;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m3013SurfaceT9BRK9s(verticalScaleUp(AnchoredDraggableKt.anchoredDraggable$default(AnchoredDraggableKt.draggableAnchors(modifierThen, anchoredDraggableState$material4, orientation, (Function2) objRememberedValue2), sheetState.getAnchoredDraggableState$material3(), orientation, z, false, null, 24, null), sheetState), shape, j, j2, f3, f4, null, ComposableLambdaKt.rememberComposableLambda(1508311921, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i8) {
                        ComposerKt.sourceInformation(composer3, "C323@15232L4356:BottomSheetScaffold.kt#uh7d8r");
                        if (!composer3.shouldExecute((i8 & 3) != 2, i8 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1508311921, i8, -1, "androidx.compose.material3.StandardBottomSheet.<anonymous> (BottomSheetScaffold.kt:323)");
                        }
                        Modifier modifierVerticalScaleDown = BottomSheetScaffoldKt.verticalScaleDown(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), sheetState);
                        Function2<Composer, Integer, Unit> function4 = function2;
                        Function3<ColumnScope, Composer, Integer, Unit> function5 = function3;
                        SheetState sheetState2 = sheetState;
                        CoroutineScope coroutineScope2 = coroutineScope;
                        boolean z3 = z;
                        ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierVerticalScaleDown);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composer3);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM4432constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4432constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1044090540, "C399@19569L9:BottomSheetScaffold.kt#uh7d8r");
                        if (function4 != null) {
                            composer3.startReplaceGroup(-1044068159);
                            ComposerKt.sourceInformation(composer3, "332@15663L54,333@15759L48,334@15848L47,335@15934L3608,335@15912L3630");
                            Strings.Companion companion2 = Strings.INSTANCE;
                            String strM3532getString2EP1pXo = Strings_androidKt.m3532getString2EP1pXo(Strings.m3453constructorimpl(R.string.m3c_bottom_sheet_collapse_description), composer3, 0);
                            Strings.Companion companion3 = Strings.INSTANCE;
                            String strM3532getString2EP1pXo2 = Strings_androidKt.m3532getString2EP1pXo(Strings.m3453constructorimpl(R.string.m3c_bottom_sheet_dismiss_description), composer3, 0);
                            Strings.Companion companion4 = Strings.INSTANCE;
                            SheetDefaultsKt.DragHandleWithTooltip(columnScopeInstance, ComposableLambdaKt.rememberComposableLambda(-511691176, true, new BottomSheetScaffoldKt$StandardBottomSheet$3$1$1(sheetState2, coroutineScope2, z3, Strings_androidKt.m3532getString2EP1pXo(Strings.m3453constructorimpl(R.string.m3c_bottom_sheet_expand_description), composer3, 0), strM3532getString2EP1pXo, strM3532getString2EP1pXo2, function4), composer3, 54), composer3, 54);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-1040260677);
                            composer3.endReplaceGroup();
                        }
                        function5.invoke(columnScopeInstance, composer3, 6);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composer2, (i7 & 112) | 12582912 | (i7 & 896) | (i7 & 7168) | (57344 & i7) | (i7 & 458752), 64);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            objRememberedValue4 = new Function0() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BottomSheetScaffoldKt.StandardBottomSheet_w7I5h1o$lambda$7$lambda$6(sheetState, finiteAnimationSpecValue2, finiteAnimationSpecValue3, finiteAnimationSpecValue);
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.SideEffect((Function0) objRememberedValue4, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            orientation = Orientation.Vertical;
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            fMo431toPx0680j_4 = ((Density) objConsume2).mo431toPx0680j_4(f);
            if (z) {
                composerStartRestartGroup.startReplaceGroup(2049456610);
                ComposerKt.sourceInformation(composerStartRestartGroup, "254@11804L327");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                AnchoredDraggableState<SheetValue> anchoredDraggableState$material5 = sheetState.getAnchoredDraggableState$material3();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 620302451, "CC(remember):BottomSheetScaffold.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(anchoredDraggableState$material5);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue3 = SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(sheetState, orientation, new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BottomSheetScaffoldKt.StandardBottomSheet_w7I5h1o$lambda$10$lambda$9(coroutineScope, sheetState, ((Float) obj).floatValue());
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(sheetState, orientation, new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BottomSheetScaffoldKt.StandardBottomSheet_w7I5h1o$lambda$10$lambda$9(coroutineScope, sheetState, ((Float) obj).floatValue());
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                companionNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(companion2, (NestedScrollConnection) objRememberedValue3, null, 2, null);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(2049851798);
                composerStartRestartGroup.endReplaceGroup();
                companionNestedScroll$default = Modifier.INSTANCE;
            }
            Modifier modifierThen2 = SizeKt.m1105requiredHeightInVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m1121widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, f2, 1, null), 0.0f, 1, null), f, 0.0f, 2, null).then(companionNestedScroll$default);
            AnchoredDraggableState<SheetValue> anchoredDraggableState$material6 = sheetState.getAnchoredDraggableState$material3();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 620325470, "CC(remember):BottomSheetScaffold.kt#9igjgp");
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            zChanged = z2 | composerStartRestartGroup.changed(fMo431toPx0680j_4);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetScaffoldKt.StandardBottomSheet_w7I5h1o$lambda$13$lambda$12(sheetState, fMo431toPx0680j_4, (IntSize) obj, (Constraints) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetScaffoldKt.StandardBottomSheet_w7I5h1o$lambda$13$lambda$12(sheetState, fMo431toPx0680j_4, (IntSize) obj, (Constraints) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i8 = i5 >> 9;
            composer2 = composerStartRestartGroup;
            SurfaceKt.m3013SurfaceT9BRK9s(verticalScaleUp(AnchoredDraggableKt.anchoredDraggable$default(AnchoredDraggableKt.draggableAnchors(modifierThen2, anchoredDraggableState$material6, orientation, (Function2) objRememberedValue2), sheetState.getAnchoredDraggableState$material3(), orientation, z, false, null, 24, null), sheetState), shape, j, j2, f3, f4, null, ComposableLambdaKt.rememberComposableLambda(1508311921, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    ComposerKt.sourceInformation(composer3, "C323@15232L4356:BottomSheetScaffold.kt#uh7d8r");
                    if (!composer3.shouldExecute((i9 & 3) != 2, i9 & 1)) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1508311921, i9, -1, "androidx.compose.material3.StandardBottomSheet.<anonymous> (BottomSheetScaffold.kt:323)");
                    }
                    Modifier modifierVerticalScaleDown = BottomSheetScaffoldKt.verticalScaleDown(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), sheetState);
                    Function2<Composer, Integer, Unit> function4 = function2;
                    Function3<ColumnScope, Composer, Integer, Unit> function5 = function3;
                    SheetState sheetState2 = sheetState;
                    CoroutineScope coroutineScope2 = coroutineScope;
                    boolean z3 = z;
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierVerticalScaleDown);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composer3);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM4432constructorimpl.getInserting() || !Intrinsics.areEqual(composerM4432constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM4432constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM4432constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1044090540, "C399@19569L9:BottomSheetScaffold.kt#uh7d8r");
                    if (function4 != null) {
                        composer3.startReplaceGroup(-1044068159);
                        ComposerKt.sourceInformation(composer3, "332@15663L54,333@15759L48,334@15848L47,335@15934L3608,335@15912L3630");
                        Strings.Companion companion3 = Strings.INSTANCE;
                        String strM3532getString2EP1pXo = Strings_androidKt.m3532getString2EP1pXo(Strings.m3453constructorimpl(R.string.m3c_bottom_sheet_collapse_description), composer3, 0);
                        Strings.Companion companion4 = Strings.INSTANCE;
                        String strM3532getString2EP1pXo2 = Strings_androidKt.m3532getString2EP1pXo(Strings.m3453constructorimpl(R.string.m3c_bottom_sheet_dismiss_description), composer3, 0);
                        Strings.Companion companion5 = Strings.INSTANCE;
                        SheetDefaultsKt.DragHandleWithTooltip(columnScopeInstance, ComposableLambdaKt.rememberComposableLambda(-511691176, true, new BottomSheetScaffoldKt$StandardBottomSheet$3$1$1(sheetState2, coroutineScope2, z3, Strings_androidKt.m3532getString2EP1pXo(Strings.m3453constructorimpl(R.string.m3c_bottom_sheet_expand_description), composer3, 0), strM3532getString2EP1pXo, strM3532getString2EP1pXo2, function4), composer3, 54), composer3, 54);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-1040260677);
                        composer3.endReplaceGroup();
                    }
                    function5.invoke(columnScopeInstance, composer3, 6);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, (i8 & 112) | 12582912 | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BottomSheetScaffoldKt.StandardBottomSheet_w7I5h1o$lambda$14(sheetState, f, f2, z, shape, j, j2, f3, f4, function2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit StandardBottomSheet_w7I5h1o$lambda$7$lambda$6(SheetState sheetState, FiniteAnimationSpec finiteAnimationSpec, FiniteAnimationSpec finiteAnimationSpec2, FiniteAnimationSpec finiteAnimationSpec3) {
        sheetState.setShowMotionSpec$material3(finiteAnimationSpec);
        sheetState.setHideMotionSpec$material3(finiteAnimationSpec2);
        sheetState.setAnchoredDraggableMotionSpec$material3(finiteAnimationSpec3);
        return Unit.INSTANCE;
    }

    static final Unit StandardBottomSheet_w7I5h1o$lambda$10$lambda$9(CoroutineScope coroutineScope, SheetState sheetState, float f) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new BottomSheetScaffoldKt$StandardBottomSheet$nestedScroll$1$1$1(sheetState, f, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Pair StandardBottomSheet_w7I5h1o$lambda$13$lambda$12(final SheetState sheetState, final float f, IntSize intSize, Constraints constraints) {
        final float fM8076getMaxHeightimpl = Constraints.m8076getMaxHeightimpl(constraints.getValue());
        final float fM8299unboximpl = (int) (intSize.m8299unboximpl() & 4294967295L);
        DraggableAnchors DraggableAnchors = AnchoredDraggableKt.DraggableAnchors(new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomSheetScaffoldKt.StandardBottomSheet_w7I5h1o$lambda$13$lambda$12$lambda$11(sheetState, fM8076getMaxHeightimpl, f, fM8299unboximpl, (DraggableAnchorsConfig) obj);
            }
        });
        SheetValue targetValue = sheetState.getAnchoredDraggableState$material3().getTargetValue();
        int i = WhenMappings.$EnumSwitchMapping$0[targetValue.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (DraggableAnchors.hasAnchorFor(SheetValue.Expanded)) {
                    targetValue = SheetValue.Expanded;
                } else if (DraggableAnchors.hasAnchorFor(SheetValue.PartiallyExpanded)) {
                    targetValue = SheetValue.PartiallyExpanded;
                } else if (DraggableAnchors.hasAnchorFor(SheetValue.Hidden)) {
                    targetValue = SheetValue.Hidden;
                }
            } else if (DraggableAnchors.hasAnchorFor(SheetValue.PartiallyExpanded)) {
                targetValue = SheetValue.PartiallyExpanded;
            } else if (DraggableAnchors.hasAnchorFor(SheetValue.Expanded)) {
                targetValue = SheetValue.Expanded;
            } else if (DraggableAnchors.hasAnchorFor(SheetValue.Hidden)) {
                targetValue = SheetValue.Hidden;
            }
        } else if (DraggableAnchors.hasAnchorFor(SheetValue.Hidden)) {
            targetValue = SheetValue.Hidden;
        }
        return TuplesKt.to(DraggableAnchors, targetValue);
    }

    static final Unit StandardBottomSheet_w7I5h1o$lambda$13$lambda$12$lambda$11(SheetState sheetState, float f, float f2, float f3, DraggableAnchorsConfig draggableAnchorsConfig) {
        if (!sheetState.getSkipPartiallyExpanded()) {
            draggableAnchorsConfig.at(SheetValue.PartiallyExpanded, f - f2);
        }
        if (f3 != f2) {
            draggableAnchorsConfig.at(SheetValue.Expanded, Math.max(f - f3, 0.0f));
        }
        if (!sheetState.getSkipHiddenState()) {
            draggableAnchorsConfig.at(SheetValue.Hidden, f);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BottomSheetScaffoldLayout(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final Function2<? super Composer, ? super Integer, Unit> function5, final Function0<Float> function0, final SheetState sheetState, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1217723575);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(BottomSheetScaffoldLayout)N(topBar,body,bottomSheet,snackbarHost,sheetOffset,sheetState)416@20022L1942,414@19911L2053:BottomSheetScaffold.kt#uh7d8r");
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
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(sheetState) ? 131072 : 65536;
        }
        if (!composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1217723575, i2, -1, "androidx.compose.material3.BottomSheetScaffoldLayout (BottomSheetScaffold.kt:413)");
            }
            Function2[] function2Arr = new Function2[4];
            function2Arr[0] = function2 == null ? ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.m2380getLambda$788244078$material3() : function2;
            function2Arr[1] = function3;
            function2Arr[2] = function4;
            function2Arr[3] = function5;
            List listListOf = CollectionsKt.listOf((Object[]) function2Arr);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2001235553, "CC(remember):BottomSheetScaffold.kt#9igjgp");
            boolean z = ((458752 & i2) == 131072) | ((i2 & 57344) == 16384);
            BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1 bottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || bottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                bottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1RememberedValue = new BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1(sheetState, function0);
                composerStartRestartGroup.updateRememberedValue(bottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1RememberedValue);
            }
            MultiContentMeasurePolicy multiContentMeasurePolicy = (MultiContentMeasurePolicy) bottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1RememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1399185516, "CC(Layout)P(!1,2)168@6883L62,165@6769L182:Layout.kt#80mrfh");
            Modifier.Companion companion = Modifier.INSTANCE;
            Function2<Composer, Integer, Unit> function2CombineAsVirtualLayouts = LayoutKt.combineAsVirtualLayouts(listListOf);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -290764973, "CC(remember):Layout.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(multiContentMeasurePolicy);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = MultiContentMeasurePolicyKt.createMeasurePolicy(multiContentMeasurePolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            function2CombineAsVirtualLayouts.invoke(composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BottomSheetScaffoldKt.BottomSheetScaffoldLayout$lambda$16(function2, function3, function4, function5, function0, sheetState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Modifier verticalScaleUp(Modifier modifier, final SheetState sheetState) {
        return GraphicsLayerModifierKt.graphicsLayer(modifier, new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomSheetScaffoldKt.verticalScaleUp$lambda$17(sheetState, (GraphicsLayerScope) obj);
            }
        });
    }

    static final Unit verticalScaleUp$lambda$17(SheetState sheetState, GraphicsLayerScope graphicsLayerScope) {
        float offset = sheetState.getAnchoredDraggableState$material3().getOffset();
        float fMinAnchor = sheetState.getAnchoredDraggableState$material3().getAnchors().minAnchor();
        float f = offset < fMinAnchor ? fMinAnchor - offset : 0.0f;
        graphicsLayerScope.setScaleY(f > 0.0f ? (Float.intBitsToFloat((int) (graphicsLayerScope.getSize() & 4294967295L)) + f) / Float.intBitsToFloat((int) (4294967295L & graphicsLayerScope.getSize())) : 1.0f);
        graphicsLayerScope.mo5513setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.5f, 0.0f));
        return Unit.INSTANCE;
    }

    public static final Modifier verticalScaleDown(Modifier modifier, final SheetState sheetState) {
        return GraphicsLayerModifierKt.graphicsLayer(modifier, new Function1() { // from class: androidx.compose.material3.BottomSheetScaffoldKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomSheetScaffoldKt.verticalScaleDown$lambda$18(sheetState, (GraphicsLayerScope) obj);
            }
        });
    }

    static final Unit verticalScaleDown$lambda$18(SheetState sheetState, GraphicsLayerScope graphicsLayerScope) {
        float offset = sheetState.getAnchoredDraggableState$material3().getOffset();
        float fMinAnchor = sheetState.getAnchoredDraggableState$material3().getAnchors().minAnchor();
        float f = offset < fMinAnchor ? fMinAnchor - offset : 0.0f;
        graphicsLayerScope.setScaleY(f > 0.0f ? 1.0f / ((Float.intBitsToFloat((int) (graphicsLayerScope.getSize() & 4294967295L)) + f) / Float.intBitsToFloat((int) (graphicsLayerScope.getSize() & 4294967295L))) : 1.0f);
        graphicsLayerScope.mo5513setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.5f, 0.0f));
        return Unit.INSTANCE;
    }
}
