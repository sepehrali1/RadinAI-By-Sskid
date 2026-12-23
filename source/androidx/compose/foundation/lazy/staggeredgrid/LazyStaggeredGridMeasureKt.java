package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.exifinterface.media.ExifInterface;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a5\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00030\u0007¢\u0006\u0002\b\bH\u0082\b¢\u0006\u0002\u0010\t\u001a\u001d\u0010\n\u001a\u00020\u000b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0002¢\u0006\u0002\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013H\u0082\b\u001a£\u0001\u0010\u0014\u001a\u00020\u0015*\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00012\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u000200H\u0000¢\u0006\u0004\b1\u00102\u001a,\u00103\u001a\u00020\u0015*\u0002042\u0006\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0001H\u0002\u001aK\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019*\u0002042\u0012\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010<\u001a\u0002072\u0006\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u001aH\u0002¢\u0006\u0002\u0010@\u001aG\u0010A\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0019*\u0002042\u0006\u0010B\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u00012\u0018\u0010D\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00110EH\u0082\b\u001aR\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019*\u0002042\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u00072!\u0010G\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010K\u001a\u00020\u0001H\u0082\b\u001a7\u0010L\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00192\b\b\u0002\u0010M\u001a\u00020\u00012\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u00110\u0007H\u0082\b\u001a(\u0010O\u001a\u00020\u0011*\u00020P2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00110\u0007H\u0082\b¢\u0006\u0004\bQ\u0010R\u001a\u0014\u0010S\u001a\u00020\u0011*\u0002072\u0006\u0010T\u001a\u00020\u001aH\u0002\u001a\u001b\u0010U\u001a\u00020\u001a*\u0002072\u0006\u0010V\u001a\u00020PH\u0002¢\u0006\u0004\bW\u0010X\u001a\u0016\u0010Y\u001a\u00020\u001a*\u0002072\b\b\u0002\u0010Z\u001a\u00020\u001aH\u0000\u001a2\u0010[\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\f2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u001a0\u0007H\u0082\b¢\u0006\u0002\u0010\\\u001a\f\u0010]\u001a\u00020\u001a*\u000207H\u0002\u001a!\u0010^\u001a\u000207*\u0002072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0007H\u0082\b\u001a\u001c\u0010_\u001a\u00020\u0011*\u0002042\u0006\u0010`\u001a\u0002072\u0006\u0010a\u001a\u00020\u001aH\u0002\u001a\u001c\u0010b\u001a\u00020\u001a*\u0002042\u0006\u0010c\u001a\u00020\u001a2\u0006\u0010d\u001a\u00020\u001aH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010e\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000¨\u0006f"}, d2 = {"DebugLoggingEnabled", "", "withDebugLogging", ExifInterface.GPS_DIRECTION_TRUE, "scope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "debugRender", "", "", "Lkotlin/collections/ArrayDeque;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "([Lkotlin/collections/ArrayDeque;)Ljava/lang/String;", "debugLog", "", ContentType.Message.TYPE, "Lkotlin/Function0;", "measureStaggeredGrid", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "pinnedItems", "", "", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "resolvedSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "isVertical", "reverseLayout", "contentOffset", "Landroidx/compose/ui/unit/IntOffset;", "mainAxisAvailableSize", "mainAxisSpacing", "beforeContentPadding", "afterContentPadding", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "isInLookaheadScope", "isLookingAhead", "approachLayoutInfo", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "measureStaggeredGrid-C6celF4", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZZJIIIILkotlinx/coroutines/CoroutineScope;ZZLandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;Landroidx/compose/ui/graphics/GraphicsContext;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "measure", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "initialScrollDelta", "initialItemIndices", "", "initialItemOffsets", "canRestartMeasure", "calculateVisibleItems", "measuredItems", "itemScrollOffsets", "mainAxisLayoutSize", "minOffset", "maxOffset", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;[Lkotlin/collections/ArrayDeque;[IIII)Ljava/util/List;", "itemsRetainedForLookahead", "lastVisibleItemIndex", "itemsCount", "position", "Lkotlin/Function2;", "calculateExtraItems", "filter", "Lkotlin/ParameterName;", "name", "itemIndex", "beforeVisibleBounds", "fastForEach", "reverse", "action", "forEach", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "forEach-nIS5qE8", "(JLkotlin/jvm/functions/Function1;)V", "offsetBy", "delta", "maxInRange", "indexRange", "maxInRange-jy6DScQ", "([IJ)I", "indexOfMinValue", "minBound", "indexOfMinBy", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "indexOfMaxValue", "transform", "ensureIndicesInRange", "indices", "itemCount", "findPreviousItemIndex", "item", "lane", "Unset", "foundation"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LazyStaggeredGridMeasureKt {
    private static final boolean DebugLoggingEnabled = false;
    private static final int Unset = Integer.MIN_VALUE;

    private static final void debugLog(Function0<String> function0) {
    }

    private static final <T> T withDebugLogging(LazyLayoutMeasureScope lazyLayoutMeasureScope, Function1<? super LazyLayoutMeasureScope, ? extends T> function1) {
        return function1.invoke(lazyLayoutMeasureScope);
    }

    private static final String debugRender(ArrayDeque<LazyStaggeredGridMeasuredItem>[] arrayDequeArr) {
        return "";
    }

    /* JADX INFO: renamed from: measureStaggeredGrid-C6celF4, reason: not valid java name */
    public static final LazyStaggeredGridMeasureResult m1294measureStaggeredGridC6celF4(LazyLayoutMeasureScope lazyLayoutMeasureScope, LazyStaggeredGridState lazyStaggeredGridState, List<Integer> list, LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, LazyStaggeredGridSlots lazyStaggeredGridSlots, long j, boolean z, boolean z2, long j2, int i, int i2, int i3, int i4, CoroutineScope coroutineScope, boolean z3, boolean z4, LazyStaggeredGridLayoutInfo lazyStaggeredGridLayoutInfo, GraphicsContext graphicsContext) {
        int i5;
        int iM1293maxInRangejy6DScQ;
        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext = new LazyStaggeredGridMeasureContext(lazyStaggeredGridState, list, lazyStaggeredGridItemProvider, lazyStaggeredGridSlots, j, z, lazyLayoutMeasureScope, i, j2, i3, i4, z2, i2, coroutineScope, z3, z4, lazyStaggeredGridLayoutInfo != null ? lazyStaggeredGridLayoutInfo.getVisibleItemsInfo() : null, graphicsContext, null);
        int[] iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation = lazyStaggeredGridState.updateScrollPositionIfTheFirstItemWasMoved$foundation(lazyStaggeredGridItemProvider, lazyStaggeredGridState.getScrollPosition().getIndices());
        int[] scrollOffsets = lazyStaggeredGridState.getScrollPosition().getScrollOffsets();
        if (iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation.length != lazyStaggeredGridMeasureContext.getLaneCount()) {
            lazyStaggeredGridMeasureContext.getLaneInfo().reset();
            int laneCount = lazyStaggeredGridMeasureContext.getLaneCount();
            int[] iArr = new int[laneCount];
            int i6 = 0;
            while (i6 < laneCount) {
                if (i6 >= iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation.length || (iM1293maxInRangejy6DScQ = iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation[i6]) == -1) {
                    iM1293maxInRangejy6DScQ = i6 == 0 ? 0 : m1293maxInRangejy6DScQ(iArr, SpanRange.m1304constructorimpl(0, i6)) + 1;
                }
                iArr[i6] = iM1293maxInRangejy6DScQ;
                lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iArr[i6], i6);
                i6++;
            }
            iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation = iArr;
        }
        if (scrollOffsets.length != lazyStaggeredGridMeasureContext.getLaneCount()) {
            int laneCount2 = lazyStaggeredGridMeasureContext.getLaneCount();
            int[] iArr2 = new int[laneCount2];
            int i7 = 0;
            while (i7 < laneCount2) {
                if (i7 < scrollOffsets.length) {
                    i5 = scrollOffsets[i7];
                } else {
                    i5 = i7 == 0 ? 0 : iArr2[i7 - 1];
                }
                iArr2[i7] = i5;
                i7++;
            }
            scrollOffsets = iArr2;
        }
        return measure(lazyStaggeredGridMeasureContext, Math.round(lazyStaggeredGridState.scrollToBeConsumed$foundation(z4)), iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation, scrollOffsets, true);
    }

    /* JADX WARN: Code duplicated, block: B:332:0x06a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:333:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:334:0x06af  */
    /* JADX WARN: Code duplicated, block: B:337:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:339:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:340:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:343:0x06d8 A[LOOP:23: B:336:0x06c0->B:343:0x06d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:347:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:348:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:351:0x0709  */
    /* JADX WARN: Code duplicated, block: B:352:0x070c  */
    /* JADX WARN: Code duplicated, block: B:354:0x0716  */
    /* JADX WARN: Code duplicated, block: B:356:0x0720 A[LOOP:21: B:315:0x0672->B:356:0x0720, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:357:0x072a  */
    /* JADX WARN: Code duplicated, block: B:382:0x0788  */
    /* JADX WARN: Code duplicated, block: B:392:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:394:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:395:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:398:0x07ab A[LOOP:26: B:391:0x079f->B:398:0x07ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:400:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:402:0x07be  */
    /* JADX WARN: Code duplicated, block: B:404:0x07df  */
    /* JADX WARN: Code duplicated, block: B:429:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:454:0x0910  */
    /* JADX WARN: Code duplicated, block: B:537:0x0732 A[EDGE_INSN: B:537:0x0732->B:358:0x0732 BREAK  A[LOOP:21: B:315:0x0672->B:356:0x0720], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x06db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:541:0x06dd A[EDGE_INSN: B:541:0x06dd->B:345:0x06dd BREAK  A[LOOP:23: B:336:0x06c0->B:343:0x06d8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:547:0x079a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:548:0x0752 A[SYNTHETIC] */
    private static final LazyStaggeredGridMeasureResult measure(final LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int[] iArr, int[] iArr2, boolean z) {
        char c;
        int i2;
        int iIndexOf;
        int i3;
        int i4;
        int i5;
        int[] iArr3;
        int[] iArr4;
        int i6;
        String str;
        int i7;
        int iM8094constrainWidthK40F9xA;
        int iM8076getMaxHeightimpl;
        List listEmptyList;
        int mainAxisSizeWithSpacings;
        ArrayList arrayList;
        int i8;
        int i9;
        boolean z2;
        boolean z3;
        boolean z4;
        ArrayList arrayList2;
        boolean z5;
        int lane;
        int length;
        int i10;
        boolean z6;
        boolean z7;
        boolean z8;
        LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo;
        int index;
        int iMin;
        ArrayList arrayList3;
        boolean z9;
        List<LazyStaggeredGridItemInfo> approachVisibleItems;
        int size;
        int i11;
        LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo2;
        LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo3;
        int lane2;
        int[] positions;
        int i12;
        int i13;
        boolean z10;
        boolean z11;
        boolean z12;
        int i14;
        int[] gaps;
        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
        final LazyLayoutMeasureScope measureScope = lazyStaggeredGridMeasureContext2.getMeasureScope();
        int itemCount = lazyStaggeredGridMeasureContext2.getItemProvider().getItemCount();
        if (itemCount <= 0 || lazyStaggeredGridMeasureContext2.getLaneCount() == 0) {
            int iM8079getMinWidthimpl = Constraints.m8079getMinWidthimpl(lazyStaggeredGridMeasureContext.getConstraints());
            int iM8078getMinHeightimpl = Constraints.m8078getMinHeightimpl(lazyStaggeredGridMeasureContext.getConstraints());
            lazyStaggeredGridMeasureContext.getState().getItemAnimator$foundation().onMeasured(0, iM8079getMinWidthimpl, iM8078getMinHeightimpl, new ArrayList(), lazyStaggeredGridMeasureContext.getMeasuredItemProvider().getKeyIndexMap(), lazyStaggeredGridMeasureContext.getMeasuredItemProvider(), lazyStaggeredGridMeasureContext.getIsVertical(), measureScope.isLookingAhead(), lazyStaggeredGridMeasureContext.getLaneCount(), lazyStaggeredGridMeasureContext.getIsInLookaheadScope(), 0, 0, lazyStaggeredGridMeasureContext.getCoroutineScope(), lazyStaggeredGridMeasureContext.getGraphicsContext());
            if (!measureScope.isLookingAhead()) {
                long jM1237getMinSizeToFitDisappearingItemsYbymL2g = lazyStaggeredGridMeasureContext.getState().getItemAnimator$foundation().m1237getMinSizeToFitDisappearingItemsYbymL2g();
                if (!IntSize.m8293equalsimpl0(jM1237getMinSizeToFitDisappearingItemsYbymL2g, IntSize.INSTANCE.m8300getZeroYbymL2g())) {
                    iM8079getMinWidthimpl = ConstraintsKt.m8094constrainWidthK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), (int) (jM1237getMinSizeToFitDisappearingItemsYbymL2g >> 32));
                    iM8078getMinHeightimpl = ConstraintsKt.m8093constrainHeightK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), (int) (jM1237getMinSizeToFitDisappearingItemsYbymL2g & 4294967295L));
                }
            }
            return new LazyStaggeredGridMeasureResult(iArr, iArr2, 0.0f, MeasureScope.layout$default(measureScope, iM8079getMinWidthimpl, iM8078getMinHeightimpl, null, new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LazyStaggeredGridMeasureKt.measure$lambda$0$0((Placeable.PlacementScope) obj);
                }
            }, 4, null), 0.0f, false, lazyStaggeredGridMeasureContext.getIsVertical(), false, lazyStaggeredGridMeasureContext.getResolvedSlots(), lazyStaggeredGridMeasureContext.getItemProvider().getSpanProvider(), measureScope, itemCount, CollectionsKt.emptyList(), IntSize.m8290constructorimpl((((long) Constraints.m8078getMinHeightimpl(lazyStaggeredGridMeasureContext.getConstraints())) & 4294967295L) | (((long) Constraints.m8079getMinWidthimpl(lazyStaggeredGridMeasureContext.getConstraints())) << 32)), -lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisSpacing(), lazyStaggeredGridMeasureContext.getCoroutineScope(), null);
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        String str2 = "copyOf(...)";
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(...)");
        ensureIndicesInRange(lazyStaggeredGridMeasureContext2, iArrCopyOf, itemCount);
        offsetBy(iArrCopyOf2, -i);
        int laneCount = lazyStaggeredGridMeasureContext2.getLaneCount();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[laneCount];
        for (int i15 = 0; i15 < laneCount; i15++) {
            arrayDequeArr[i15] = new ArrayDeque(16);
        }
        offsetBy(iArrCopyOf2, -lazyStaggeredGridMeasureContext2.getBeforeContentPadding());
        boolean z13 = false;
        while (true) {
            if (!measure$lambda$0$hasSpaceBeforeFirst(iArrCopyOf, iArrCopyOf2, lazyStaggeredGridMeasureContext2)) {
                c = ' ';
                i2 = 0;
                iIndexOf = -1;
                break;
            }
            iIndexOf = indexOfMaxValue(iArrCopyOf);
            c = ' ';
            int i16 = iArrCopyOf[iIndexOf];
            int length2 = iArrCopyOf2.length;
            for (int i17 = 0; i17 < length2; i17++) {
                if (iArrCopyOf[i17] != iArrCopyOf[iIndexOf]) {
                    int i18 = iArrCopyOf2[i17];
                    int i19 = iArrCopyOf2[iIndexOf];
                    if (i18 < i19) {
                        iArrCopyOf2[i17] = i19;
                    }
                }
            }
            i2 = 0;
            int iFindPreviousItemIndex = findPreviousItemIndex(lazyStaggeredGridMeasureContext2, i16, iIndexOf);
            if (iFindPreviousItemIndex < 0) {
                break;
            }
            long jM1288getSpanRangelOCCd4c = lazyStaggeredGridMeasureContext2.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), iFindPreviousItemIndex, iIndexOf);
            int i20 = (int) (jM1288getSpanRangelOCCd4c & 4294967295L);
            ArrayDeque[] arrayDequeArr2 = arrayDequeArr;
            boolean z14 = z13;
            int i21 = (int) (jM1288getSpanRangelOCCd4c >> 32);
            int i22 = i20 - i21;
            lazyStaggeredGridMeasureContext2.getLaneInfo().setLane(iFindPreviousItemIndex, i22 != 1 ? -2 : i21);
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ = lazyStaggeredGridMeasureContext2.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(iFindPreviousItemIndex, jM1288getSpanRangelOCCd4c);
            int iM1293maxInRangejy6DScQ = m1293maxInRangejy6DScQ(iArrCopyOf2, jM1288getSpanRangelOCCd4c);
            int[] gaps2 = i22 != 1 ? lazyStaggeredGridMeasureContext2.getLaneInfo().getGaps(iFindPreviousItemIndex) : null;
            boolean z15 = z14;
            while (i21 < i20) {
                iArrCopyOf[i21] = iFindPreviousItemIndex;
                int mainAxisSizeWithSpacings2 = iM1293maxInRangejy6DScQ + lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ.getMainAxisSizeWithSpacings() + (gaps2 == null ? 0 : gaps2[i21]);
                iArrCopyOf2[i21] = mainAxisSizeWithSpacings2;
                if (lazyStaggeredGridMeasureContext2.getMainAxisAvailableSize() + mainAxisSizeWithSpacings2 <= 0) {
                    z15 = true;
                }
                i21++;
            }
            arrayDequeArr = arrayDequeArr2;
            z13 = z15;
        }
        ArrayDeque[] arrayDequeArr3 = arrayDequeArr;
        boolean z16 = z13;
        int i23 = -lazyStaggeredGridMeasureContext2.getBeforeContentPadding();
        int i24 = iArrCopyOf2[i2];
        if (i24 < i23) {
            offsetBy(iArrCopyOf2, i23 - i24);
            i3 = i - (i23 - i24);
        } else {
            i3 = i;
        }
        offsetBy(iArrCopyOf2, lazyStaggeredGridMeasureContext2.getBeforeContentPadding());
        int i25 = -1;
        if (iIndexOf == -1) {
            iIndexOf = ArraysKt.indexOf(iArrCopyOf, i2);
        }
        if (iIndexOf != -1 && measure$lambda$0$misalignedStart(iArrCopyOf, lazyStaggeredGridMeasureContext2, iArrCopyOf2, iIndexOf) && z) {
            lazyStaggeredGridMeasureContext2.getLaneInfo().reset();
            int length3 = iArrCopyOf.length;
            int[] iArr5 = new int[length3];
            int i26 = 0;
            while (i26 < length3) {
                iArr5[i26] = i25;
                i26++;
                i25 = -1;
            }
            int length4 = iArrCopyOf2.length;
            int[] iArr6 = new int[length4];
            for (int i27 = 0; i27 < length4; i27++) {
                iArr6[i27] = iArrCopyOf2[iIndexOf];
            }
            return measure(lazyStaggeredGridMeasureContext2, i3, iArr5, iArr6, false);
        }
        int[] iArrCopyOf3 = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf3, "copyOf(...)");
        int length5 = iArrCopyOf2.length;
        int[] iArr7 = new int[length5];
        for (int i28 = 0; i28 < length5; i28++) {
            iArr7[i28] = -iArrCopyOf2[i28];
        }
        int mainAxisSpacing = lazyStaggeredGridMeasureContext2.getMainAxisSpacing() + i23;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(lazyStaggeredGridMeasureContext2.getMainAxisAvailableSize() + lazyStaggeredGridMeasureContext2.getAfterContentPadding(), 0);
        int iIndexOfMinValue$default = indexOfMinValue$default(iArrCopyOf3, 0, 1, null);
        int laneCount2 = 0;
        boolean z17 = z16;
        for (int i29 = -1; iIndexOfMinValue$default != i29 && laneCount2 < lazyStaggeredGridMeasureContext2.getLaneCount(); i29 = -1) {
            int i30 = iArrCopyOf3[iIndexOfMinValue$default];
            iIndexOfMinValue$default = indexOfMinValue(iArrCopyOf3, i30);
            laneCount2++;
            if (i30 >= 0) {
                int i31 = i3;
                long jM1288getSpanRangelOCCd4c2 = lazyStaggeredGridMeasureContext2.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), i30, iIndexOfMinValue$default);
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ2 = lazyStaggeredGridMeasureContext2.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(i30, jM1288getSpanRangelOCCd4c2);
                ArrayDeque[] arrayDequeArr4 = arrayDequeArr3;
                int[] iArr8 = iArrCopyOf;
                int[] iArr9 = iArrCopyOf2;
                int i32 = (int) (jM1288getSpanRangelOCCd4c2 & 4294967295L);
                int i33 = itemCount;
                int i34 = (int) (jM1288getSpanRangelOCCd4c2 >> c);
                int i35 = i32 - i34;
                lazyStaggeredGridMeasureContext2.getLaneInfo().setLane(i30, i35 != 1 ? -2 : i34);
                int iM1293maxInRangejy6DScQ2 = m1293maxInRangejy6DScQ(iArr7, jM1288getSpanRangelOCCd4c2);
                for (int i36 = i34; i36 < i32; i36++) {
                    iArr7[i36] = lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ2.getMainAxisSizeWithSpacings() + iM1293maxInRangejy6DScQ2;
                    iArrCopyOf3[i36] = i30;
                    arrayDequeArr4[i36].addLast(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ2);
                }
                if (iM1293maxInRangejy6DScQ2 < mainAxisSpacing && iArr7[i34] <= mainAxisSpacing) {
                    lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ2.setVisible(false);
                    z17 = true;
                }
                laneCount2 = i35 != 1 ? lazyStaggeredGridMeasureContext2.getLaneCount() : laneCount2;
                arrayDequeArr3 = arrayDequeArr4;
                i3 = i31;
                iArrCopyOf = iArr8;
                iArrCopyOf2 = iArr9;
                itemCount = i33;
            }
        }
        int i37 = i3;
        ArrayDeque[] arrayDequeArr5 = arrayDequeArr3;
        int[] iArr10 = iArrCopyOf;
        int[] iArr11 = iArrCopyOf2;
        int i38 = itemCount;
        loop9: while (true) {
            int i39 = 0;
            while (true) {
                if (i39 >= length5) {
                    for (int i40 = 0; i40 < laneCount; i40++) {
                        if (!arrayDequeArr5[i40].isEmpty()) {
                            i4 = i38;
                            i5 = 1;
                            break loop9;
                        }
                    }
                    break;
                }
                int i41 = iArr7[i39];
                if (i41 < iCoerceAtLeast || i41 <= 0) {
                    break;
                }
                i39++;
            }
            i5 = 1;
            int iIndexOfMinValue$default2 = indexOfMinValue$default(iArr7, 0, 1, null);
            int iMaxOrThrow = ArraysKt.maxOrThrow(iArrCopyOf3) + 1;
            i4 = i38;
            if (iMaxOrThrow >= i4) {
                break;
            }
            int i42 = length5;
            String str3 = str2;
            ArrayDeque[] arrayDequeArr6 = arrayDequeArr5;
            int i43 = iCoerceAtLeast;
            boolean z18 = z17;
            int i44 = i37;
            long jM1288getSpanRangelOCCd4c3 = lazyStaggeredGridMeasureContext2.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), iMaxOrThrow, iIndexOfMinValue$default2);
            int[] iArr12 = iArrCopyOf3;
            int i45 = (int) (jM1288getSpanRangelOCCd4c3 & 4294967295L);
            int i46 = (int) (jM1288getSpanRangelOCCd4c3 >> c);
            int i47 = i45 - i46;
            lazyStaggeredGridMeasureContext2.getLaneInfo().setLane(iMaxOrThrow, i47 != 1 ? -2 : i46);
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ3 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(iMaxOrThrow, jM1288getSpanRangelOCCd4c3);
            int iM1293maxInRangejy6DScQ3 = m1293maxInRangejy6DScQ(iArr7, jM1288getSpanRangelOCCd4c3);
            if (i47 != 1) {
                gaps = lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(iMaxOrThrow);
                if (gaps == null) {
                    gaps = new int[lazyStaggeredGridMeasureContext.getLaneCount()];
                }
            } else {
                gaps = null;
            }
            for (int i48 = i46; i48 < i45; i48++) {
                if (gaps != null) {
                    gaps[i48] = iM1293maxInRangejy6DScQ3 - iArr7[i48];
                }
                iArr12[i48] = iMaxOrThrow;
                iArr7[i48] = iM1293maxInRangejy6DScQ3 + lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ3.getMainAxisSizeWithSpacings();
                arrayDequeArr6[i48].addLast(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ3);
            }
            lazyStaggeredGridMeasureContext.getLaneInfo().setGaps(iMaxOrThrow, gaps);
            if (iM1293maxInRangejy6DScQ3 < mainAxisSpacing && iArr7[i46] <= mainAxisSpacing) {
                lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ3.setVisible(false);
            }
            lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
            iArrCopyOf3 = iArr12;
            iCoerceAtLeast = i43;
            i38 = i4;
            str2 = str3;
            z17 = z18;
            arrayDequeArr5 = arrayDequeArr6;
            length5 = i42;
            i37 = i44;
        }
        int i49 = 0;
        while (i49 < laneCount) {
            ArrayDeque arrayDeque = arrayDequeArr5[i49];
            while (arrayDeque.size() > i5 && !((LazyStaggeredGridMeasuredItem) arrayDeque.first()).getIsVisible()) {
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) arrayDeque.removeFirst();
                int[] gaps3 = lazyStaggeredGridMeasuredItem.getSpan() != i5 ? lazyStaggeredGridMeasureContext2.getLaneInfo().getGaps(lazyStaggeredGridMeasuredItem.getIndex()) : null;
                iArr11[i49] = iArr11[i49] - (lazyStaggeredGridMeasuredItem.getMainAxisSizeWithSpacings() + (gaps3 == null ? 0 : gaps3[i49]));
                i5 = 1;
            }
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = (LazyStaggeredGridMeasuredItem) arrayDeque.firstOrNull();
            iArr10[i49] = lazyStaggeredGridMeasuredItem2 != null ? lazyStaggeredGridMeasuredItem2.getIndex() : -1;
            i49++;
            i5 = 1;
        }
        for (int i50 : iArrCopyOf3) {
            if (i50 == i4 - 1) {
                offsetBy(iArr7, -lazyStaggeredGridMeasureContext2.getMainAxisSpacing());
                break;
            }
        }
        int i51 = 0;
        while (true) {
            if (i51 < length5) {
                if (iArr7[i51] >= lazyStaggeredGridMeasureContext2.getMainAxisAvailableSize()) {
                    i4 = i4;
                    i7 = i37;
                    i37 = i7;
                    iArr4 = iArr10;
                    iArr3 = iArr11;
                    iCoerceAtLeast = iCoerceAtLeast;
                    i6 = length5;
                    str = str2;
                    break;
                }
                i51++;
            } else {
                int mainAxisAvailableSize = lazyStaggeredGridMeasureContext2.getMainAxisAvailableSize() - iArr7[indexOfMaxValue(iArr7)];
                iArr3 = iArr11;
                offsetBy(iArr3, -mainAxisAvailableSize);
                offsetBy(iArr7, mainAxisAvailableSize);
                boolean z19 = false;
                loop31: while (true) {
                    int length6 = iArr3.length;
                    int i52 = 0;
                    while (true) {
                        if (i52 >= length6) {
                            iArr4 = iArr10;
                            break loop31;
                        }
                        if (iArr3[i52] < lazyStaggeredGridMeasureContext2.getBeforeContentPadding()) {
                            break;
                        }
                        i52++;
                        length5 = length5;
                        iArr10 = iArr10;
                        i37 = i37;
                    }
                    int iIndexOfMinValue$default3 = indexOfMinValue$default(iArr3, 0, 1, null);
                    int iIndexOfMaxValue = indexOfMaxValue(iArr10);
                    if (iIndexOfMinValue$default3 != iIndexOfMaxValue) {
                        if (iArr3[iIndexOfMinValue$default3] == iArr3[iIndexOfMaxValue]) {
                            iIndexOfMinValue$default3 = iIndexOfMaxValue;
                        } else {
                            z19 = true;
                        }
                    }
                    int i53 = iArr10[iIndexOfMinValue$default3];
                    if (i53 == -1) {
                        i53 = i4;
                    }
                    int iFindPreviousItemIndex2 = findPreviousItemIndex(lazyStaggeredGridMeasureContext2, i53, iIndexOfMinValue$default3);
                    if (iFindPreviousItemIndex2 < 0) {
                        iArr4 = iArr10;
                        if ((!z19 && !measure$lambda$0$misalignedStart(iArr4, lazyStaggeredGridMeasureContext2, iArr3, iIndexOfMinValue$default3)) || !z) {
                            break;
                        }
                        lazyStaggeredGridMeasureContext2.getLaneInfo().reset();
                        int length7 = iArr4.length;
                        int[] iArr13 = new int[length7];
                        for (int i54 = 0; i54 < length7; i54++) {
                            iArr13[i54] = -1;
                        }
                        int length8 = iArr3.length;
                        int[] iArr14 = new int[length8];
                        for (int i55 = 0; i55 < length8; i55++) {
                            iArr14[i55] = iArr3[iIndexOfMinValue$default3];
                        }
                        return measure(lazyStaggeredGridMeasureContext2, i37, iArr13, iArr14, false);
                    }
                    int i56 = i37;
                    int[] iArr15 = iArr10;
                    boolean z20 = z19;
                    int i57 = mainAxisAvailableSize;
                    long jM1288getSpanRangelOCCd4c4 = lazyStaggeredGridMeasureContext2.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), iFindPreviousItemIndex2, iIndexOfMinValue$default3);
                    int i58 = i4;
                    int i59 = length5;
                    int i60 = (int) (jM1288getSpanRangelOCCd4c4 & 4294967295L);
                    int i61 = iCoerceAtLeast;
                    String str4 = str2;
                    int i62 = (int) (jM1288getSpanRangelOCCd4c4 >> c);
                    int i63 = i60 - i62;
                    lazyStaggeredGridMeasureContext2.getLaneInfo().setLane(iFindPreviousItemIndex2, i63 != 1 ? -2 : i62);
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ4 = lazyStaggeredGridMeasureContext2.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(iFindPreviousItemIndex2, jM1288getSpanRangelOCCd4c4);
                    int iM1293maxInRangejy6DScQ4 = m1293maxInRangejy6DScQ(iArr3, jM1288getSpanRangelOCCd4c4);
                    int[] gaps4 = i63 != 1 ? lazyStaggeredGridMeasureContext2.getLaneInfo().getGaps(iFindPreviousItemIndex2) : null;
                    while (i62 < i60) {
                        if (iArr3[i62] != iM1293maxInRangejy6DScQ4) {
                            z20 = true;
                        }
                        arrayDequeArr5[i62].addFirst(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ4);
                        iArr15[i62] = iFindPreviousItemIndex2;
                        iArr3[i62] = iM1293maxInRangejy6DScQ4 + lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ4.getMainAxisSizeWithSpacings() + (gaps4 == null ? 0 : gaps4[i62]);
                        i62++;
                    }
                    mainAxisAvailableSize = i57;
                    str2 = str4;
                    z19 = z20;
                    length5 = i59;
                    iCoerceAtLeast = i61;
                    i4 = i58;
                    iArr10 = iArr15;
                    i37 = i56;
                }
                i6 = length5;
                str = str2;
                if (z19 && z) {
                    lazyStaggeredGridMeasureContext2.getLaneInfo().reset();
                    return measure(lazyStaggeredGridMeasureContext2, i37, iArr4, iArr3, false);
                }
                i7 = i37 + mainAxisAvailableSize;
                int i64 = iArr3[indexOfMinValue$default(iArr3, 0, 1, null)];
                if (i64 >= 0) {
                    break;
                }
                i7 += i64;
                offsetBy(iArr7, i64);
                offsetBy(iArr3, -i64);
                break;
            }
        }
        float fScrollToBeConsumed$foundation = lazyStaggeredGridMeasureContext2.getState().scrollToBeConsumed$foundation(measureScope.isLookingAhead());
        float f = (MathKt.getSign(Math.round(fScrollToBeConsumed$foundation)) != MathKt.getSign(i7) || Math.abs(Math.round(fScrollToBeConsumed$foundation)) < Math.abs(i7)) ? fScrollToBeConsumed$foundation : i7;
        float f2 = fScrollToBeConsumed$foundation - f;
        float f3 = 0.0f;
        if (measureScope.isLookingAhead() && i7 > i37 && f2 <= 0.0f) {
            f3 = (i7 - i37) + f2;
        }
        float f4 = f3;
        int[] iArrCopyOf4 = Arrays.copyOf(iArr3, iArr3.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf4, str);
        int length9 = iArrCopyOf4.length;
        for (int i65 = 0; i65 < length9; i65++) {
            iArrCopyOf4[i65] = -iArrCopyOf4[i65];
        }
        if (lazyStaggeredGridMeasureContext2.getBeforeContentPadding() > lazyStaggeredGridMeasureContext2.getMainAxisSpacing()) {
            for (int i66 = 0; i66 < laneCount; i66++) {
                ArrayDeque arrayDeque2 = arrayDequeArr5[i66];
                int size2 = arrayDeque2.size();
                int i67 = 0;
                while (i67 < size2) {
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem3 = (LazyStaggeredGridMeasuredItem) arrayDeque2.get(i67);
                    int[] gaps5 = lazyStaggeredGridMeasureContext2.getLaneInfo().getGaps(lazyStaggeredGridMeasuredItem3.getIndex());
                    int mainAxisSizeWithSpacings3 = lazyStaggeredGridMeasuredItem3.getMainAxisSizeWithSpacings() + (gaps5 == null ? 0 : gaps5[i66]);
                    if (i67 == CollectionsKt.getLastIndex(arrayDeque2) || (i14 = iArr3[i66]) == 0 || i14 < mainAxisSizeWithSpacings3) {
                        break;
                    }
                    iArr3[i66] = i14 - mainAxisSizeWithSpacings3;
                    i67++;
                    iArr4[i66] = ((LazyStaggeredGridMeasuredItem) arrayDeque2.get(i67)).getIndex();
                }
            }
        }
        int beforeContentPadding = lazyStaggeredGridMeasureContext2.getBeforeContentPadding() + lazyStaggeredGridMeasureContext2.getAfterContentPadding();
        if (lazyStaggeredGridMeasureContext2.getIsVertical()) {
            iM8094constrainWidthK40F9xA = Constraints.m8077getMaxWidthimpl(lazyStaggeredGridMeasureContext2.getConstraints());
        } else {
            iM8094constrainWidthK40F9xA = ConstraintsKt.m8094constrainWidthK40F9xA(lazyStaggeredGridMeasureContext2.getConstraints(), ArraysKt.maxOrThrow(iArr7) + beforeContentPadding);
        }
        int i68 = iM8094constrainWidthK40F9xA;
        if (lazyStaggeredGridMeasureContext2.getIsVertical()) {
            iM8076getMaxHeightimpl = ConstraintsKt.m8093constrainHeightK40F9xA(lazyStaggeredGridMeasureContext2.getConstraints(), ArraysKt.maxOrThrow(iArr7) + beforeContentPadding);
        } else {
            iM8076getMaxHeightimpl = Constraints.m8076getMaxHeightimpl(lazyStaggeredGridMeasureContext2.getConstraints());
        }
        int i69 = iM8076getMaxHeightimpl;
        int afterContentPadding = lazyStaggeredGridMeasureContext2.getAfterContentPadding() + (Math.min(lazyStaggeredGridMeasureContext2.getIsVertical() ? i69 : i68, lazyStaggeredGridMeasureContext2.getMainAxisAvailableSize()) - lazyStaggeredGridMeasureContext2.getBeforeContentPadding());
        int i70 = iArrCopyOf4[0];
        List<Integer> pinnedItems = lazyStaggeredGridMeasureContext2.getPinnedItems();
        int i71 = -1;
        int size3 = pinnedItems.size() - 1;
        if (size3 >= 0) {
            int i72 = size3;
            ArrayList arrayList4 = null;
            while (true) {
                int i73 = i72 - 1;
                int iIntValue = pinnedItems.get(i72).intValue();
                int lane3 = lazyStaggeredGridMeasureContext2.getLaneInfo().getLane(iIntValue);
                int i74 = i70;
                if (lane3 == -2 || lane3 == i71) {
                    int i75 = 0;
                    while (true) {
                        if (i75 < laneCount) {
                            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem4 = (LazyStaggeredGridMeasuredItem) arrayDequeArr5[i75].firstOrNull();
                            if ((lazyStaggeredGridMeasuredItem4 != null ? lazyStaggeredGridMeasuredItem4.getIndex() : -1) > iIntValue) {
                                i75++;
                            }
                        }
                    }
                } else {
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem5 = (LazyStaggeredGridMeasuredItem) arrayDequeArr5[lane3].firstOrNull();
                    z12 = (lazyStaggeredGridMeasuredItem5 != null ? lazyStaggeredGridMeasuredItem5.getIndex() : -1) > iIntValue;
                }
                if (z12) {
                    long jM1288getSpanRangelOCCd4c5 = lazyStaggeredGridMeasureContext2.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), iIntValue, 0);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ5 = lazyStaggeredGridMeasureContext2.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(iIntValue, jM1288getSpanRangelOCCd4c5);
                    int mainAxisSizeWithSpacings4 = i74 - lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ5.getMainAxisSizeWithSpacings();
                    lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ5.position(mainAxisSizeWithSpacings4, 0, afterContentPadding);
                    arrayList4.add(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ5);
                    i70 = mainAxisSizeWithSpacings4;
                } else {
                    i70 = i74;
                }
                if (i73 < 0) {
                    break;
                }
                iArrCopyOf4 = iArrCopyOf4;
                i72 = i73;
                i71 = -1;
            }
            listEmptyList = arrayList4;
        } else {
            iArrCopyOf4 = iArrCopyOf4;
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        int[] iArr16 = iArrCopyOf4;
        List list = listEmptyList;
        int i76 = iCoerceAtLeast;
        List<LazyStaggeredGridMeasuredItem> listCalculateVisibleItems = calculateVisibleItems(lazyStaggeredGridMeasureContext2, arrayDequeArr5, iArr16, afterContentPadding, i23, i76);
        int i77 = iArr16[0];
        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem6 = (LazyStaggeredGridMeasuredItem) CollectionsKt.lastOrNull((List) listCalculateVisibleItems);
        int index2 = lazyStaggeredGridMeasuredItem6 != null ? lazyStaggeredGridMeasuredItem6.getIndex() : -1;
        if (!measureScope.isLookingAhead() || lazyStaggeredGridMeasureContext2.getApproachVisibleItems() == null || lazyStaggeredGridMeasureContext2.getApproachVisibleItems().isEmpty()) {
            beforeContentPadding = beforeContentPadding;
            list = list;
            listCalculateVisibleItems = listCalculateVisibleItems;
            mainAxisSizeWithSpacings = i77;
            arrayList = null;
        } else {
            List<LazyStaggeredGridItemInfo> approachVisibleItems2 = lazyStaggeredGridMeasureContext2.getApproachVisibleItems();
            int size4 = approachVisibleItems2.size() - 1;
            while (true) {
                if (-1 >= size4) {
                    lazyStaggeredGridItemInfo = null;
                    break;
                }
                if (approachVisibleItems2.get(size4).getIndex() > index2 && (size4 == 0 || approachVisibleItems2.get(size4 - 1).getIndex() <= index2)) {
                    lazyStaggeredGridItemInfo = approachVisibleItems2.get(size4);
                    break;
                }
                size4--;
            }
            LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo4 = (LazyStaggeredGridItemInfo) CollectionsKt.last((List) lazyStaggeredGridMeasureContext2.getApproachVisibleItems());
            if (lazyStaggeredGridItemInfo != null && (index = lazyStaggeredGridItemInfo.getIndex()) <= (iMin = Math.min(lazyStaggeredGridItemInfo4.getIndex(), i4 - 1))) {
                int i78 = index;
                mainAxisSizeWithSpacings = i77;
                arrayList = null;
                while (true) {
                    if (arrayList != null) {
                        int size5 = arrayList.size();
                        int i79 = 0;
                        while (true) {
                            if (i79 >= size5) {
                                arrayList3 = arrayList;
                                z11 = false;
                                break;
                            }
                            arrayList3 = arrayList;
                            if (((LazyStaggeredGridMeasuredItem) arrayList.get(i79)).getIndex() == i78) {
                                z11 = true;
                                break;
                            }
                            i79++;
                            arrayList = arrayList3;
                        }
                        z9 = z11;
                        if (z9) {
                            arrayList = arrayList3;
                        } else {
                            if (arrayList3 == null) {
                                arrayList = new ArrayList();
                            } else {
                                arrayList = arrayList3;
                            }
                            approachVisibleItems = lazyStaggeredGridMeasureContext2.getApproachVisibleItems();
                            size = approachVisibleItems.size();
                            i11 = 0;
                            while (true) {
                                if (i11 < size) {
                                    lazyStaggeredGridItemInfo2 = null;
                                    break;
                                }
                                lazyStaggeredGridItemInfo2 = approachVisibleItems.get(i11);
                                i13 = i11;
                                if (lazyStaggeredGridItemInfo2.getIndex() == i78) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    break;
                                }
                                i11 = i13 + 1;
                            }
                            lazyStaggeredGridItemInfo3 = lazyStaggeredGridItemInfo2;
                            if (lazyStaggeredGridItemInfo3 != null) {
                                lane2 = lazyStaggeredGridItemInfo3.getLane();
                            } else {
                                lane2 = 0;
                            }
                            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ6 = lazyStaggeredGridMeasureContext2.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(i78, lazyStaggeredGridMeasureContext2.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), i78, lane2));
                            arrayList.add(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ6);
                            positions = lazyStaggeredGridMeasureContext2.getResolvedSlots().getPositions();
                            if (positions.length > lane2) {
                                i12 = positions[lane2];
                            } else {
                                i12 = 0;
                            }
                            lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ6.position(mainAxisSizeWithSpacings, i12, afterContentPadding);
                            mainAxisSizeWithSpacings += lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ6.getMainAxisSizeWithSpacings();
                        }
                        if (i78 != iMin) {
                            break;
                        }
                        i78++;
                        beforeContentPadding = beforeContentPadding;
                        list = list;
                        listCalculateVisibleItems = listCalculateVisibleItems;
                    } else {
                        arrayList3 = arrayList;
                    }
                    if (z9) {
                        if (arrayList3 == null) {
                            arrayList = new ArrayList();
                        } else {
                            arrayList = arrayList3;
                        }
                        approachVisibleItems = lazyStaggeredGridMeasureContext2.getApproachVisibleItems();
                        size = approachVisibleItems.size();
                        i11 = 0;
                        while (true) {
                            if (i11 < size) {
                                lazyStaggeredGridItemInfo2 = null;
                                break;
                            }
                            lazyStaggeredGridItemInfo2 = approachVisibleItems.get(i11);
                            i13 = i11;
                            if (lazyStaggeredGridItemInfo2.getIndex() == i78) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                break;
                                break;
                            }
                            i11 = i13 + 1;
                        }
                        lazyStaggeredGridItemInfo3 = lazyStaggeredGridItemInfo2;
                        if (lazyStaggeredGridItemInfo3 != null) {
                            lane2 = lazyStaggeredGridItemInfo3.getLane();
                        } else {
                            lane2 = 0;
                        }
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ7 = lazyStaggeredGridMeasureContext2.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(i78, lazyStaggeredGridMeasureContext2.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), i78, lane2));
                        arrayList.add(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ7);
                        positions = lazyStaggeredGridMeasureContext2.getResolvedSlots().getPositions();
                        if (positions.length > lane2) {
                            i12 = positions[lane2];
                        } else {
                            i12 = 0;
                        }
                        lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ7.position(mainAxisSizeWithSpacings, i12, afterContentPadding);
                        mainAxisSizeWithSpacings += lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ7.getMainAxisSizeWithSpacings();
                    } else {
                        arrayList = arrayList3;
                    }
                    if (i78 != iMin) {
                        break;
                        break;
                    }
                    i78++;
                    beforeContentPadding = beforeContentPadding;
                    list = list;
                    listCalculateVisibleItems = listCalculateVisibleItems;
                }
            } else {
                beforeContentPadding = beforeContentPadding;
                list = list;
                listCalculateVisibleItems = listCalculateVisibleItems;
                mainAxisSizeWithSpacings = i77;
                arrayList = null;
            }
        }
        List<Integer> pinnedItems2 = lazyStaggeredGridMeasureContext2.getPinnedItems();
        int size6 = pinnedItems2.size();
        int i80 = 0;
        ArrayList arrayListEmptyList = null;
        while (i80 < size6) {
            int iIntValue2 = pinnedItems2.get(i80).intValue();
            int i81 = i4;
            if (iIntValue2 >= i81) {
                arrayList2 = arrayList;
            } else {
                if (arrayList != null) {
                    int size7 = arrayList.size();
                    int i82 = 0;
                    while (true) {
                        if (i82 >= size7) {
                            arrayList2 = arrayList;
                            z7 = false;
                            break;
                        }
                        arrayList2 = arrayList;
                        if (((LazyStaggeredGridMeasuredItem) arrayList.get(i82)).getIndex() == iIntValue2) {
                            z7 = true;
                            break;
                        }
                        i82++;
                        arrayList = arrayList2;
                    }
                    z5 = z7;
                    if (!z5) {
                        lane = lazyStaggeredGridMeasureContext2.getLaneInfo().getLane(iIntValue2);
                        if (lane == -2 && lane != -1) {
                            z8 = iArrCopyOf3[lane] < iIntValue2;
                        } else {
                            length = iArrCopyOf3.length;
                            i10 = 0;
                            while (true) {
                                if (i10 < length) {
                                    if (iArrCopyOf3[i10] < iIntValue2) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (!z6) {
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                    if (z8) {
                        long jM1288getSpanRangelOCCd4c6 = lazyStaggeredGridMeasureContext2.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), iIntValue2, 0);
                        if (arrayListEmptyList == null) {
                            arrayListEmptyList = new ArrayList();
                        }
                        List list2 = arrayListEmptyList;
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ8 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(iIntValue2, jM1288getSpanRangelOCCd4c6);
                        lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ8.position(mainAxisSizeWithSpacings, 0, afterContentPadding);
                        mainAxisSizeWithSpacings += lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ8.getMainAxisSizeWithSpacings();
                        list2.add(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ8);
                        arrayListEmptyList = list2;
                    }
                    i80++;
                    lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                    arrayList = arrayList2;
                    pinnedItems2 = pinnedItems2;
                    size6 = size6;
                    i4 = i81;
                } else {
                    arrayList2 = arrayList;
                }
                if (!z5) {
                    lane = lazyStaggeredGridMeasureContext2.getLaneInfo().getLane(iIntValue2);
                    if (lane == -2) {
                    }
                    length = iArrCopyOf3.length;
                    i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            if (iArrCopyOf3[i10] < iIntValue2) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (!z6) {
                                i10++;
                            }
                        }
                    }
                }
                if (z8) {
                    long jM1288getSpanRangelOCCd4c7 = lazyStaggeredGridMeasureContext2.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), iIntValue2, 0);
                    if (arrayListEmptyList == null) {
                        arrayListEmptyList = new ArrayList();
                    }
                    List list3 = arrayListEmptyList;
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ9 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(iIntValue2, jM1288getSpanRangelOCCd4c7);
                    lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ9.position(mainAxisSizeWithSpacings, 0, afterContentPadding);
                    mainAxisSizeWithSpacings += lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ9.getMainAxisSizeWithSpacings();
                    list3.add(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ9);
                    arrayListEmptyList = list3;
                }
                i80++;
                lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                arrayList = arrayList2;
                pinnedItems2 = pinnedItems2;
                size6 = size6;
                i4 = i81;
            }
            if (z8) {
                long jM1288getSpanRangelOCCd4c8 = lazyStaggeredGridMeasureContext2.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), iIntValue2, 0);
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = new ArrayList();
                }
                List list4 = arrayListEmptyList;
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ10 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(iIntValue2, jM1288getSpanRangelOCCd4c8);
                lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ10.position(mainAxisSizeWithSpacings, 0, afterContentPadding);
                mainAxisSizeWithSpacings += lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ10.getMainAxisSizeWithSpacings();
                list4.add(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ10);
                arrayListEmptyList = list4;
            }
            i80++;
            lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
            arrayList = arrayList2;
            pinnedItems2 = pinnedItems2;
            size6 = size6;
            i4 = i81;
        }
        ArrayList arrayList5 = arrayList;
        int i83 = i4;
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        final ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll(list);
        arrayList6.addAll(listCalculateVisibleItems);
        if (arrayList5 != null) {
            arrayList6.addAll(arrayList5);
        }
        arrayList6.addAll(arrayListEmptyList);
        lazyStaggeredGridMeasureContext.getState().getItemAnimator$foundation().onMeasured((int) f, i68, i69, arrayList6, lazyStaggeredGridMeasureContext.getMeasuredItemProvider().getKeyIndexMap(), lazyStaggeredGridMeasureContext.getMeasuredItemProvider(), lazyStaggeredGridMeasureContext.getIsVertical(), measureScope.isLookingAhead(), lazyStaggeredGridMeasureContext.getLaneCount(), lazyStaggeredGridMeasureContext.getIsInLookaheadScope(), ArraysKt.minOrThrow(iArr3), ArraysKt.maxOrThrow(iArr7) + beforeContentPadding, lazyStaggeredGridMeasureContext.getCoroutineScope(), lazyStaggeredGridMeasureContext.getGraphicsContext());
        if (measureScope.isLookingAhead()) {
            i8 = i69;
            i9 = i68;
        } else {
            long jM1237getMinSizeToFitDisappearingItemsYbymL2g2 = lazyStaggeredGridMeasureContext.getState().getItemAnimator$foundation().m1237getMinSizeToFitDisappearingItemsYbymL2g();
            if (IntSize.m8293equalsimpl0(jM1237getMinSizeToFitDisappearingItemsYbymL2g2, IntSize.INSTANCE.m8300getZeroYbymL2g())) {
                i8 = i69;
                i9 = i68;
            } else {
                int i84 = lazyStaggeredGridMeasureContext.getIsVertical() ? i69 : i68;
                int iM8094constrainWidthK40F9xA2 = ConstraintsKt.m8094constrainWidthK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), Math.max(i68, (int) (jM1237getMinSizeToFitDisappearingItemsYbymL2g2 >> c)));
                int iM8093constrainHeightK40F9xA = ConstraintsKt.m8093constrainHeightK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), Math.max(i69, (int) (jM1237getMinSizeToFitDisappearingItemsYbymL2g2 & 4294967295L)));
                int i85 = lazyStaggeredGridMeasureContext.getIsVertical() ? iM8093constrainHeightK40F9xA : iM8094constrainWidthK40F9xA2;
                if (i85 != i84) {
                    int size8 = arrayList6.size();
                    for (int i86 = 0; i86 < size8; i86++) {
                        ((LazyStaggeredGridMeasuredItem) arrayList6.get(i86)).updateMainAxisLayoutSize(i85);
                    }
                }
                i9 = iM8094constrainWidthK40F9xA2;
                i8 = iM8093constrainHeightK40F9xA;
            }
        }
        int i87 = i6;
        int i88 = 0;
        while (true) {
            if (i88 >= i87) {
                z2 = false;
                break;
            }
            if (iArr7[i88] > lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) {
                z2 = true;
                break;
            }
            i88++;
        }
        if (z2) {
            z3 = true;
        } else {
            int length10 = iArrCopyOf3.length;
            int i89 = 0;
            while (true) {
                if (i89 >= length10) {
                    z4 = true;
                    break;
                }
                if (!(iArrCopyOf3[i89] < i83 + (-1))) {
                    z4 = false;
                    break;
                }
                i89++;
            }
            if (z4) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        final boolean reverseLayout = lazyStaggeredGridMeasureContext.getReverseLayout();
        final long contentOffset = lazyStaggeredGridMeasureContext.getContentOffset();
        return new LazyStaggeredGridMeasureResult(iArr4, iArr3, f, MeasureScope.layout$default(measureScope, i9, i8, null, new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LazyStaggeredGridMeasureKt.measure$lambda$0$37(lazyStaggeredGridMeasureContext, arrayList6, reverseLayout, contentOffset, measureScope, (Placeable.PlacementScope) obj);
            }
        }, 4, null), f4, z3, lazyStaggeredGridMeasureContext.getIsVertical(), z17, lazyStaggeredGridMeasureContext.getResolvedSlots(), lazyStaggeredGridMeasureContext.getItemProvider().getSpanProvider(), measureScope, i83, listCalculateVisibleItems, IntSize.m8290constructorimpl((((long) i9) << c) | (((long) i8) & 4294967295L)), i23, i76, lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisSpacing(), lazyStaggeredGridMeasureContext.getCoroutineScope(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure$lambda$0$0(Placeable.PlacementScope placementScope) {
        return Unit.INSTANCE;
    }

    private static final boolean measure$lambda$0$hasSpaceBeforeFirst(int[] iArr, int[] iArr2, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (iArr2[i] < Math.max(-lazyStaggeredGridMeasureContext.getMainAxisSpacing(), 0) && i2 > 0) {
                return true;
            }
        }
        return false;
    }

    private static final boolean measure$lambda$0$misalignedStart(int[] iArr, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr2, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[i2], i2) == -1 && iArr2[i2] != iArr2[i]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[i3], i3) != -1 && iArr2[i3] >= iArr2[i]) {
                return true;
            }
        }
        int lane = lazyStaggeredGridMeasureContext.getLaneInfo().getLane(0);
        return (lane == 0 || lane == -1 || lane == -2) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure$lambda$0$37(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, final List list, final boolean z, final long j, final LazyLayoutMeasureScope lazyLayoutMeasureScope, Placeable.PlacementScope placementScope) {
        placementScope.withMotionFrameOfReferencePlacement(new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LazyStaggeredGridMeasureKt.measure$lambda$0$37$0(list, z, j, lazyLayoutMeasureScope, (Placeable.PlacementScope) obj);
            }
        });
        ObservableScopeInvalidator.m1255attachToScopeimpl(lazyStaggeredGridMeasureContext.getState().m1302getPlacementScopeInvalidatorzYiylxw$foundation());
        return Unit.INSTANCE;
    }

    private static final List<LazyStaggeredGridMeasuredItem> calculateVisibleItems(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, ArrayDeque<LazyStaggeredGridMeasuredItem>[] arrayDequeArr, int[] iArr, int i, int i2, int i3) {
        int size = 0;
        for (ArrayDeque<LazyStaggeredGridMeasuredItem> arrayDeque : arrayDequeArr) {
            size += arrayDeque.size();
        }
        ArrayList arrayList = new ArrayList(size);
        while (true) {
            for (ArrayDeque<LazyStaggeredGridMeasuredItem> arrayDeque2 : arrayDequeArr) {
                if (!arrayDeque2.isEmpty()) {
                    int length = arrayDequeArr.length;
                    int i4 = -1;
                    int i5 = Integer.MAX_VALUE;
                    for (int i6 = 0; i6 < length; i6++) {
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemFirstOrNull = arrayDequeArr[i6].firstOrNull();
                        int index = lazyStaggeredGridMeasuredItemFirstOrNull != null ? lazyStaggeredGridMeasuredItemFirstOrNull.getIndex() : Integer.MAX_VALUE;
                        if (i5 > index) {
                            i4 = i6;
                            i5 = index;
                        }
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemRemoveFirst = arrayDequeArr[i4].removeFirst();
                    if (lazyStaggeredGridMeasuredItemRemoveFirst.getLane() == i4) {
                        long jM1304constructorimpl = SpanRange.m1304constructorimpl(lazyStaggeredGridMeasuredItemRemoveFirst.getLane(), lazyStaggeredGridMeasuredItemRemoveFirst.getSpan());
                        int iM1293maxInRangejy6DScQ = m1293maxInRangejy6DScQ(iArr, jM1304constructorimpl);
                        int i7 = lazyStaggeredGridMeasureContext.getResolvedSlots().getPositions()[i4];
                        if (lazyStaggeredGridMeasuredItemRemoveFirst.getMainAxisSize() + iM1293maxInRangejy6DScQ >= i2 && iM1293maxInRangejy6DScQ <= i3) {
                            lazyStaggeredGridMeasuredItemRemoveFirst.position(iM1293maxInRangejy6DScQ, i7, i);
                            arrayList.add(lazyStaggeredGridMeasuredItemRemoveFirst);
                        }
                        int i8 = (int) (jM1304constructorimpl & 4294967295L);
                        for (int i9 = (int) (jM1304constructorimpl >> 32); i9 < i8; i9++) {
                            iArr[i9] = lazyStaggeredGridMeasuredItemRemoveFirst.getMainAxisSizeWithSpacings() + iM1293maxInRangejy6DScQ;
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8 A[LOOP:3: B:35:0x0098->B:39:0x00a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac A[EDGE_INSN: B:62:0x00ac->B:41:0x00ac BREAK  A[LOOP:3: B:35:0x0098->B:39:0x00a8], SYNTHETIC] */
    private static final List<LazyStaggeredGridMeasuredItem> itemsRetainedForLookahead(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int i2, boolean z, Function2<? super LazyStaggeredGridMeasuredItem, ? super Integer, Unit> function2) {
        LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo;
        int index;
        int iMin;
        List<LazyStaggeredGridItemInfo> approachVisibleItems;
        int size;
        int i3;
        LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo2;
        LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo3;
        int lane;
        if (z && lazyStaggeredGridMeasureContext.getApproachVisibleItems() != null && !lazyStaggeredGridMeasureContext.getApproachVisibleItems().isEmpty()) {
            List<LazyStaggeredGridItemInfo> approachVisibleItems2 = lazyStaggeredGridMeasureContext.getApproachVisibleItems();
            int size2 = approachVisibleItems2.size();
            while (true) {
                size2--;
                if (-1 >= size2) {
                    lazyStaggeredGridItemInfo = null;
                    break;
                }
                if (approachVisibleItems2.get(size2).getIndex() > i && (size2 == 0 || approachVisibleItems2.get(size2 - 1).getIndex() <= i)) {
                    lazyStaggeredGridItemInfo = approachVisibleItems2.get(size2);
                    break;
                }
            }
            LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo4 = (LazyStaggeredGridItemInfo) CollectionsKt.last((List) lazyStaggeredGridMeasureContext.getApproachVisibleItems());
            if (lazyStaggeredGridItemInfo != null && (index = lazyStaggeredGridItemInfo.getIndex()) <= (iMin = Math.min(lazyStaggeredGridItemInfo4.getIndex(), i2 - 1))) {
                ArrayList arrayList = null;
                while (true) {
                    if (arrayList == null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        approachVisibleItems = lazyStaggeredGridMeasureContext.getApproachVisibleItems();
                        size = approachVisibleItems.size();
                        i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                lazyStaggeredGridItemInfo2 = null;
                                break;
                            }
                            lazyStaggeredGridItemInfo2 = approachVisibleItems.get(i3);
                            if (lazyStaggeredGridItemInfo2.getIndex() == index) {
                                break;
                                break;
                            }
                            i3++;
                        }
                        lazyStaggeredGridItemInfo3 = lazyStaggeredGridItemInfo2;
                        if (lazyStaggeredGridItemInfo3 != null) {
                            lane = lazyStaggeredGridItemInfo3.getLane();
                        } else {
                            lane = 0;
                        }
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(index, lazyStaggeredGridMeasureContext.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), index, lane));
                        arrayList.add(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ);
                        int[] positions = lazyStaggeredGridMeasureContext.getResolvedSlots().getPositions();
                        function2.invoke(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ, Integer.valueOf(positions.length > lane ? positions[lane] : 0));
                    } else {
                        int size3 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size3) {
                                if (arrayList.get(i4).getIndex() != index) {
                                    i4++;
                                }
                            } else {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                approachVisibleItems = lazyStaggeredGridMeasureContext.getApproachVisibleItems();
                                size = approachVisibleItems.size();
                                i3 = 0;
                                while (true) {
                                    if (i3 < size) {
                                        lazyStaggeredGridItemInfo2 = null;
                                        break;
                                    }
                                    lazyStaggeredGridItemInfo2 = approachVisibleItems.get(i3);
                                    if (lazyStaggeredGridItemInfo2.getIndex() == index) {
                                        break;
                                    }
                                    i3++;
                                }
                                lazyStaggeredGridItemInfo3 = lazyStaggeredGridItemInfo2;
                                if (lazyStaggeredGridItemInfo3 != null) {
                                    lane = lazyStaggeredGridItemInfo3.getLane();
                                } else {
                                    lane = 0;
                                }
                                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ2 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(index, lazyStaggeredGridMeasureContext.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), index, lane));
                                arrayList.add(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ2);
                                int[] positions2 = lazyStaggeredGridMeasureContext.getResolvedSlots().getPositions();
                                function2.invoke(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ2, Integer.valueOf(positions2.length > lane ? positions2[lane] : 0));
                            }
                        }
                    }
                    if (index == iMin) {
                        return arrayList;
                    }
                    index++;
                }
            }
        }
        return null;
    }

    private static final List<LazyStaggeredGridMeasuredItem> calculateExtraItems(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, Function1<? super LazyStaggeredGridMeasuredItem, Unit> function1, Function1<? super Integer, Boolean> function2, boolean z) {
        List<Integer> pinnedItems = lazyStaggeredGridMeasureContext.getPinnedItems();
        ArrayList arrayList = null;
        if (z) {
            int size = pinnedItems.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    int iIntValue = pinnedItems.get(size).intValue();
                    if (function2.invoke(Integer.valueOf(iIntValue)).booleanValue()) {
                        long jM1288getSpanRangelOCCd4c = lazyStaggeredGridMeasureContext.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue, 0);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(iIntValue, jM1288getSpanRangelOCCd4c);
                        function1.invoke(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ);
                        arrayList.add(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ);
                    }
                    if (i < 0) {
                        break;
                    }
                    size = i;
                }
            }
        } else {
            int size2 = pinnedItems.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iIntValue2 = pinnedItems.get(i2).intValue();
                if (function2.invoke(Integer.valueOf(iIntValue2)).booleanValue()) {
                    long jM1288getSpanRangelOCCd4c2 = lazyStaggeredGridMeasureContext.m1288getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue2, 0);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ2 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m1297getAndMeasurejy6DScQ(iIntValue2, jM1288getSpanRangelOCCd4c2);
                    function1.invoke(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ2);
                    arrayList.add(lazyStaggeredGridMeasuredItemM1297getAndMeasurejy6DScQ2);
                }
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX INFO: renamed from: forEach-nIS5qE8, reason: not valid java name */
    private static final void m1292forEachnIS5qE8(long j, Function1<? super Integer, Unit> function1) {
        int i = (int) (j & 4294967295L);
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            function1.invoke(Integer.valueOf(i2));
        }
    }

    private static final void offsetBy(int[] iArr, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = iArr[i2] + i;
        }
    }

    /* JADX INFO: renamed from: maxInRange-jy6DScQ, reason: not valid java name */
    private static final int m1293maxInRangejy6DScQ(int[] iArr, long j) {
        int i = (int) (j & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            iMax = Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    public static /* synthetic */ int indexOfMinValue$default(int[] iArr, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MIN_VALUE;
        }
        return indexOfMinValue(iArr, i);
    }

    public static final int indexOfMinValue(int[] iArr, int i) {
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = i + 1;
            int i6 = iArr[i4];
            if (i5 <= i6 && i6 < i3) {
                i2 = i4;
                i3 = i6;
            }
        }
        return i2;
    }

    private static final <T> int indexOfMinBy(T[] tArr, Function1<? super T, Integer> function1) {
        int length = tArr.length;
        int i = -1;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int iIntValue = function1.invoke(tArr[i3]).intValue();
            if (i2 > iIntValue) {
                i = i3;
                i2 = iIntValue;
            }
        }
        return i;
    }

    private static final int indexOfMaxValue(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i2 < i4) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    private static final int[] transform(int[] iArr, Function1<? super Integer, Integer> function1) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            iArr[i] = function1.invoke(Integer.valueOf(iArr[i])).intValue();
        }
        return iArr;
    }

    private static final void ensureIndicesInRange(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr, int i) {
        int length = iArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            while (true) {
                if (iArr[length] < i && lazyStaggeredGridMeasureContext.getLaneInfo().assignedToLane(iArr[length], length)) {
                    break;
                } else {
                    iArr[length] = findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[length], length);
                }
            }
            int i3 = iArr[length];
            if (i3 >= 0 && !lazyStaggeredGridMeasureContext.isFullSpan(lazyStaggeredGridMeasureContext.getItemProvider(), i3)) {
                if (lazyStaggeredGridMeasureContext.getLaneInfo().getLane(i3) == -2) {
                    int length2 = iArr.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            i4 = -1;
                            break;
                        } else if (iArr[i4] == i3) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    int i5 = i4 + 1;
                    if (i5 <= length) {
                        while (true) {
                            if (iArr[i5] == i3) {
                                iArr[i5] = findPreviousItemIndex(lazyStaggeredGridMeasureContext, i3, i5);
                            }
                            if (i5 == length) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    length = i4;
                }
                lazyStaggeredGridMeasureContext.getLaneInfo().setLane(i3, length);
            }
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }

    private static final int findPreviousItemIndex(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int i2) {
        return lazyStaggeredGridMeasureContext.getLaneInfo().findPreviousItemIndex(i, i2);
    }

    private static final <T> void fastForEach(List<? extends T> list, boolean z, Function1<? super T, Unit> function1) {
        if (z) {
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            while (true) {
                int i = size - 1;
                function1.invoke(list.get(size));
                if (i < 0) {
                    return;
                } else {
                    size = i;
                }
            }
        } else {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                function1.invoke(list.get(i2));
            }
        }
    }

    static /* synthetic */ void fastForEach$default(List list, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if (z) {
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            while (true) {
                int i2 = size - 1;
                function1.invoke(list.get(size));
                if (i2 < 0) {
                    return;
                } else {
                    size = i2;
                }
            }
        } else {
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                function1.invoke(list.get(i3));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure$lambda$0$37$0(List list, boolean z, long j, LazyLayoutMeasureScope lazyLayoutMeasureScope, Placeable.PlacementScope placementScope) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((LazyStaggeredGridMeasuredItem) list.get(i)).m1300placeGMOY1bU(placementScope, z, j, lazyLayoutMeasureScope.isLookingAhead());
        }
        return Unit.INSTANCE;
    }
}
